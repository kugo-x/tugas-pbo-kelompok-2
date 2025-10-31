import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Tower yang memanggil petir dari langit ke 3 monster.
 */
public class Tower3 extends Tower
{
    private int fireRateTimer = 0;
    private TombolJual tombolJualSaya = null;
    private final int HARGA_JUAL = 200;
    private Actor radiusSaya = null; // Penanda radius
    // --- Atur Kekuatan Tower di Sini ---
    private final int COOLDOWN = 60; // Cooldown (lebih lama, misal 2 detik)
    private final int RANGE = 120;    // Jangkauan tower
    
    // Jumlah maksimum target per serangan
    private final int MAX_TARGETS = 3; 
    
    // 1. Array untuk 2 set animasi
    private GreenfootImage[] idleFrames;
    private GreenfootImage[] castingFrames;
    
    // 2. Helper untuk animasi
    private int currentFrame = 0;
    private int animationTimer = 0;
    private final int ANIMATION_SPEED = 10; // Sesuaikan kecepatan animasi
    
    // 3. Penanda status (STATE)
    private boolean isCasting = false; 
    
    // <<< Jumlah Frame tiap animasi >>>
    private final int NUM_IDLE_FRAMES = 6;
    private final int NUM_CASTING_FRAMES = 8;
    
    public Tower3()
    {
        // === 1. MUAT GAMBAR IDLE ===
        idleFrames = new GreenfootImage[NUM_IDLE_FRAMES];
        for (int i = 0; i < NUM_IDLE_FRAMES; i++) {
            // <<< GANTI NAMA FILE INI >>>
            String filename = "mageidle_" + i + ".png";
            idleFrames[i] = new GreenfootImage(filename);
            idleFrames[i].scale(100, 100); 
        }
        
        // === 2. MUAT GAMBAR CASTING ===
        castingFrames = new GreenfootImage[NUM_CASTING_FRAMES];
        for (int i = 0; i < NUM_CASTING_FRAMES; i++) {
            // <<< GANTI NAMA FILE INI >>>
            String filename = "mageSerang_" + i + ".png";
            castingFrames[i] = new GreenfootImage(filename);
            castingFrames[i].scale(100, 100); 
        }
        
        // Atur gambar awal ke idle
        setImage(idleFrames[0]);
    }
    
    /**
     * Method Act - panggil method untuk deteksi musuh.
     */
    public void act()
    {
        if (isCasting) 
        {
            // Jika sedang merapal, JANGAN cari musuh.
            // Selesaikan dulu animasinya.
            animateCasting();
        } 
        else 
        {
            // Jika sedang diam, putar animasi idle
            // DAN cari musuh untuk diserang.
            animateIdle();
            deteksiMusuh();
        }
        cekKlik();
    }
    
    /**
     * Cari musuh, jika ada dan cooldown siap, panggil petir.
     */
    public void deteksiMusuh()
    {
        fireRateTimer++; // Timer selalu bertambah
        
        // Cek apakah cooldown sudah siap
        if (fireRateTimer > COOLDOWN)
        {
            fireRateTimer++; 
        
        if (fireRateTimer > COOLDOWN)
        {
            List<Monster> targets = getObjectsInRange(RANGE, Monster.class);
            
            if (!targets.isEmpty()) 
            {
                // --- KITA MENEMUKAN TARGET! ---
                
                // 1. Ubah status untuk memicu animasi
                isCasting = true;
                currentFrame = 0;
                animationTimer = 0; // Reset timer agar animasi cast mulai
                
                // 2. Tentukan jumlah petir (logika lama Anda)
                int boltsToCast = Math.min(targets.size(), MAX_TARGETS);
                
                // 3. Panggil petir (logika lama Anda)
                for (int i = 0; i < boltsToCast; i++)
                {
                    Monster target = targets.get(i);
                    getWorld().addObject(new LightningBolt(), target.getX(), target.getY());
                }
                
                // 4. Reset cooldown (logika lama Anda)
                fireRateTimer = 0;
                }
            }
        }
    }
    
    private void animateIdle() {
        if (animationTimer % ANIMATION_SPEED == 0) {
            // Logika modulo (%) agar animasi terus berputar
            currentFrame = (currentFrame + 1) % NUM_IDLE_FRAMES;
            setImage(idleFrames[currentFrame]);
        }
        animationTimer++;
    }
    
    private void animateCasting() {
        if (animationTimer % ANIMATION_SPEED == 0) {
            
            // Cek apakah animasi sudah selesai
            if (currentFrame >= NUM_CASTING_FRAMES) 
            {
                // 1. Animasi selesai, kembali ke status idle
                isCasting = false;
                currentFrame = 0; // Siapkan untuk animasi idle
                setImage(idleFrames[0]); // Kembali ke gambar idle pertama
                return;
            }
            
            // 2. Lanjutkan animasi
            setImage(castingFrames[currentFrame]);
            currentFrame++; // Jangan pakai modulo, agar animasi berhenti
        }
        animationTimer++;
    }
    
    private void cekKlik()
    {
        // Jika tower ini diklik DAN belum ada tombol jual...
        if (Greenfoot.mouseClicked(this) && tombolJualSaya == null)
        {
            // 1. Buat tombol jual baru
            // (Kita kirim 'radiusSaya' yang isinya 'null', tidak masalah)
            tombolJualSaya = new TombolJual(this, radiusSaya, HARGA_JUAL);
            
            // 2. Tambahkan tombol di atas tower
            getWorld().addObject(tombolJualSaya, getX(), getY() - 40); // 40 piksel di atas
        }
    }
}
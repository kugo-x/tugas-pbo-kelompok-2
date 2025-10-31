import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Write a description of class Tower2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */

public class Tower2 extends Tower
{
    // 1. Array untuk menampung gambar-gambar idle
    private GreenfootImage[] idleImages;
    
    // 2. Penanda frame mana yang sedang ditampilkan
    private int currentImage = 0;
    
    // 3. Timer untuk mengatur kecepatan animasi
    private int animationTimer = 0;
    
    // 4. Seberapa cepat animasi berganti (semakin besar angkanya, semakin lambat)
    //    Artinya, ganti gambar setiap 5 act cycle
    private final int ANIMATION_SPEED = 10;
    
    private int fireRateTimer = 0;
    // --- Atur Kekuatan Tower di Sini ---
    private final int COOLDOWN = 150; 
    // Jangkauan deteksi tower
    private final int RANGE = 150;
    
    //============================variable jual=====================
    private final int HARGA_JUAL = 150; 
    private TombolJual tombolJualSaya = null; // Penanda tombol
    private Actor radiusSaya = null; // Penanda radius
    //================================================================
    
    public Tower2()
    {
     int totalIdleFrames = 21; 
        
        idleImages = new GreenfootImage[totalIdleFrames]; // Buat array-nya
        
        // Loop untuk memuat semua gambar
        for (int i = 0; i < idleImages.length; i++) {
            // Ini akan memuat "monster1_idle_0.png", "monster1_idle_1.png", dst.
            String filename;
            if (i < 10) {
                filename = "Tower2_0" + i + ".png";
            } else {
                filename = "Tower2_" + i + ".png";
            }
            idleImages[i] = new GreenfootImage(filename);
            
            // (Opsional) Jika gambar Anda kebesaran, kecilkan di sini
            idleImages[i].scale(60, 60); 
        }
        
        // Atur gambar pertama sebagai gambar default
        setImage(idleImages[0]);   
    }
    
    public void act()
    {
        deteksiMusuh();
        animateIdle();
        cekKlik();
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
    
    public void deteksiMusuh()
    {
        fireRateTimer++; // Timer selalu bertambah
        
        // Cek apakah cooldown sudah siap
        if (fireRateTimer > COOLDOWN)
        {
            // 1. Ambil SEMUA monster dalam jangkauan (menggunakan List)
            List<Monster> targets = getObjectsInRange(RANGE, Monster.class);
            
            // 2. Cek apakah daftarnya TIDAK kosong (ada musuh)
            if (!targets.isEmpty()) 
            {
                // 3. Ambil monster PERTAMA dari daftar itu sebagai target
                Monster target = targets.get(0); 
                
                // 4. Lanjutkan sisa kode Anda untuk menembak...
                peluruTower2 peluru = new peluruTower2();
                getWorld().addObject(peluru, getX(), getY());
                peluru.turnTowards(target.getX(), target.getY());
                
                // 5. Reset cooldown
                fireRateTimer = 0;
            }
            // Jika 'targets.isEmpty()' (tidak ada musuh),
            // maka tidak terjadi apa-apa.
        }
    }
    
    private void animateIdle() {
        // Cek apakah sudah waktunya ganti frame
        // (animationTimer % ANIMATION_SPEED) akan bernilai 0 setiap 5 cycle
        if (animationTimer % ANIMATION_SPEED == 0) {
            
            // Pindah ke gambar berikutnya
            // (currentImage + 1) % idleImages.length
            // (0+1) % 4 = 1
            // (1+1) % 4 = 2
            // (2+1) % 4 = 3
            // (3+1) % 4 = 0  <-- Ini trik agar otomatis loop kembali ke 0
            currentImage = (currentImage + 1) % idleImages.length;
            setImage(idleImages[currentImage]);
        }
        
        // Tambah terus timernya
        animationTimer++;
    }
}

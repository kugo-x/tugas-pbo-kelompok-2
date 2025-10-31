import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Efek visual petir. Muncul, melukai monster di bawahnya,
 * memutar animasi, lalu menghilang.
 */
public class LightningBolt extends Actor
{
    // --- Atur Petir di Sini ---
    private final int DAMAGE = 75; // Damage per sambaran petir
    
    // --- Pengaturan Animasi ---
    private GreenfootImage[] frames;
    private int currentFrame = 0;
    private int animationTimer = 0;
    private final int ANIMATION_SPEED = 4; // Kecepatan animasi (makin kecil, makin cepat)
    
    // <<< GANTI ANGKA '7' DENGAN JUMLAH FRAME ANIMASI PETIR ANDA >>>
    private final int NUM_FRAMES = 9; 
    
    /**
     * Constructor: Muat semua gambar animasi petir.
     */
    public LightningBolt()
    {
        frames = new GreenfootImage[NUM_FRAMES];
        for (int i = 0; i < NUM_FRAMES; i++)
        {
            // <<< GANTI NAMA FILE INI SESUAI GAMBAR ANDA >>>
            // (Contoh: "petir_0.png", "petir_1.png", ...)
            String filename = "peluruPetir_" + i + ".png"; 
            
            frames[i] = new GreenfootImage(filename);
            
            // <<< SESUAIKAN UKURAN PETIR JIKA PERLU >>>
            // frames[i].scale(40, 100); 
        }
        
        setImage(frames[0]); // Tampilkan frame pertama
    }
    
    /**
     * Dipanggil Greenfoot saat objek ini ditambahkan ke dunia.
     * Ini adalah tempat kita melukai monster.
     */
    @Override
    protected void addedToWorld(World w)
    {
        // Cari monster TEPAT di posisi kita (0,0 offset)
        Monster target = (Monster) getOneObjectAtOffset(0, 0, Monster.class);
        
        // Jika ada monster, panggil takeDamage
        if (target != null)
        {
            target.takeDamage(DAMAGE);
        }
    }

    /**
     * Method Act - putar animasi.
     */
    public void act()
    {
        animationTimer++;
        if (animationTimer % ANIMATION_SPEED == 0)
        {
            currentFrame++;
            // Jika semua frame sudah ditampilkan
            if (currentFrame >= NUM_FRAMES)
            {
                // Hapus efek petir ini dari dunia
                if (getWorld() != null) {
                    getWorld().removeObject(this);
                }
            }
            else
            {
                // Tampilkan frame berikutnya
                setImage(frames[currentFrame]);
            }
        }
    }
}
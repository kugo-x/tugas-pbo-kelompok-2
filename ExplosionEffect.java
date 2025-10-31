import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ExplosionEffect here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ExplosionEffect extends Actor
{
    /**
     * Act - do whatever the ExplosionEffect wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private GreenfootImage[] frames; // Array untuk menyimpan semua frame animasi
    private int currentFrame = 0;   // Indeks frame yang sedang ditampilkan
    private int animationTimer = 0; // Timer untuk mengontrol kecepatan animasi
    
    // --- Atur Pengaturan Animasi di Sini ---
    private final int ANIMATION_SPEED = 10; // Kecepatan animasi (makin kecil, makin cepat)
    private final int NUM_FRAMES = 8;     // Jumlah total frame animasi ledakan Anda
    
    /**
     * Constructor: Muat semua gambar animasi ledakan.
     */
    public ExplosionEffect()
    {
        // <<< GANTI PREFIX NAMA FILE INI SESUAI GAMBAR LEDAKAN ANDA >>>
        // Misalnya: "explosion_0.png", "explosion_1.png", ...
        String prefix = "Eksplosion"; // Misalnya jika nama file Anda: explosion_0.png, explosion_1.png
        // Atau jika nama file Anda: Ledakan(0).png, Ledakan(1).png
        // maka "Ledakan(" dan ")."
        
        frames = new GreenfootImage[NUM_FRAMES];
        for (int i = 0; i < NUM_FRAMES; i++)
        {
            // Pastikan format nama file di sini sama persis dengan yang ada di folder images Anda.
            // Contoh jika nama file: explosion_0.png, explosion_1.png
            frames[i] = new GreenfootImage(prefix + i + ".png");
            
            // Contoh jika nama file: Ledakan(0).png, Ledakan(1).png
            // frames[i] = new GreenfootImage("Ledakan(" + i + ").png");

            // <<< SESUAIKAN UKURAN LEDAKAN JIKA PERLU >>>
            frames[i].scale(100, 100); 
        }
        
        setImage(frames[0]); // Tampilkan frame pertama sebagai awal
    }    
    public void act()
    {
        animationTimer++;
        if (animationTimer % ANIMATION_SPEED == 0)
        {
            currentFrame++;
            // Jika semua frame sudah ditampilkan
            if (currentFrame >= NUM_FRAMES)
            {
                // Hapus efek ledakan ini dari dunia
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

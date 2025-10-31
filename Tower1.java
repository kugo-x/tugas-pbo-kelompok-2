import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;
/**
 * Write a description of class tower1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Tower1 extends Tower
{
    /**
     * Act - do whatever the tower1 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    // 1. Array untuk menampung gambar-gambar idle
    private GreenfootImage[] idleImages;
    
    // 2. Penanda frame mana yang sedang ditampilkan
    private int currentImage = 0;
    
    // 3. Timer untuk mengatur kecepatan animasi
    private int animationTimer = 0;
    
    // 4. Seberapa cepat animasi berganti (semakin besar angkanya, semakin lambat)
    //    Artinya, ganti gambar setiap 5 act cycle
    private final int ANIMATION_SPEED = 10;
    private int fireRate = 0;
    
    //============================variable jual=====================
    private final int HARGA_JUAL = 25; // Setengah dari harga beli 50
    private TombolJual tombolJualSaya = null; // Penanda tombol
    private Actor radiusSaya = null; // Penanda radius
    //================================================================
    public Tower1()
    {
        int totalIdleFrames = 11; 
        
        idleImages = new GreenfootImage[totalIdleFrames]; // Buat array-nya
        
        // Loop untuk memuat semua gambar
        for (int i = 0; i < idleImages.length; i++) {
            // Ini akan memuat "monster1_idle_0.png", "monster1_idle_1.png", dst.
            String filename = "redmoontower(" + i + ").png";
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
            // 1. Cari radiusnya
            cariRadius();
            
            // 2. Buat tombol jual baru
            tombolJualSaya = new TombolJual(this, radiusSaya, HARGA_JUAL);
            
            // 3. Tambahkan tombol di atas tower
            getWorld().addObject(tombolJualSaya, getX(), getY() - 40); // 40 piksel di atas
        }
    }
    
    private void cariRadius()
    {
        if (radiusSaya == null) {
            // Asumsi radiusnya 'radiusTower1'
            radiusSaya = (Actor) getOneObjectAtOffset(0, 0, radiusTower1.class);
        }
    }
    
    public void deteksiMusuh()
    {
        fireRate ++;
        List <Monster> Musuh = getObjectsInRange(100, Monster.class);
        for(Monster tiapMusuh : Musuh)
        {
            if(fireRate>30)
            {
            peluruTower1 peluru = new peluruTower1();
            getWorld().addObject(peluru, getX(),getY());
            peluru.turnTowards(tiapMusuh.getX(), tiapMusuh.getY());
            fireRate = 0;
            }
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

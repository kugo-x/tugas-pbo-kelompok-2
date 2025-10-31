import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class BatuAir1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class BatuAir1 extends Dekorasi
{
    // Variabel untuk Animasi
    private GreenfootImage[] animationFrames; // Array untuk menampung gambar-gambar animasi pohon
    private int currentFrame = 0;             // Penanda frame mana yang sedang ditampilkan
    private int animationTimer = 0;           // Timer untuk mengatur kecepatan animasi
    
    // Kecepatan animasi (semakin besar angkanya, semakin lambat)
    // Coba nilai 10-20 untuk animasi yang terlihat 'halus'
    private final int ANIMATION_SPEED = 20; 
    
    /**
     * Constructor untuk kelas Pohon.
     * Di sini kita memuat semua gambar animasi pohon.
     */
    public BatuAir1()
    {
        // Ganti angka '5' dengan jumlah total gambar animasi pohon Anda.
        // Contoh: pohon_goyang_0.png, pohon_goyang_1.png, ..., pohon_goyang_4.png
        int totalAnimationFrames = 8; 
        
        animationFrames = new GreenfootImage[totalAnimationFrames]; 
        
        // Loop untuk memuat semua gambar
        for (int i = 0; i < animationFrames.length; i++) {
            // SESUAIKAN NAMA FILE INI DENGAN NAMA GAMBAR POHON ANDA
            // Contoh: "pohon_goyang_" + i + ".png"
            String filename = "BatuAir1" + i + ".png"; 
            
            animationFrames[i] = new GreenfootImage(filename);
            
            // (Opsional) Jika gambar Anda kebesaran, kecilkan di sini
            animationFrames[i].scale(80, 80); // Contoh ukuran
        }
        
        // Atur gambar pertama sebagai gambar default pohon
        setImage(animationFrames[0]);
    }
    
    /**
     * Method act() - Dipanggil Greenfoot setiap saat.
     * Di sini kita hanya memanggil method animasi.
     */
    public void act()
    {
        animate(); // Panggil method animasi pohon
    }
    
    /**
     * Method khusus untuk menjalankan animasi pohon.
     */
    private void animate() {
        // Cek apakah sudah waktunya ganti frame
        if (animationTimer % ANIMATION_SPEED == 0) {
            
            // Pindah ke gambar berikutnya, kembali ke 0 jika sudah mencapai akhir
            currentFrame = (currentFrame + 1) % animationFrames.length;
            setImage(animationFrames[currentFrame]);
        }
        
        // Tambah terus timernya
        animationTimer++;
    }
    
}

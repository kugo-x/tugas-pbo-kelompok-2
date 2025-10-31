import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class pohon here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Dekorasi extends Actor
{
    // Variabel untuk Animasi
    private GreenfootImage[] animationFrames; // Array untuk menampung gambar-gambar animasi pohon
    private int currentFrame = 0;             // Penanda frame mana yang sedang ditampilkan
    private int animationTimer = 0;           // Timer untuk mengatur kecepatan animasi
    
    // Kecepatan animasi (semakin besar angkanya, semakin lambat)
    // Coba nilai 10-20 untuk animasi yang terlihat 'halus'
    private final int ANIMATION_SPEED = 15; 
    
    /**
     * Constructor untuk kelas Pohon.
     * Di sini kita memuat semua gambar animasi pohon.
     */
    public Dekorasi()
    {
               
    
    }
    
    /**
     * Method act() - Dipanggil Greenfoot setiap saat.
     * Di sini kita hanya memanggil method animasi.
     */
    public void act()
    {
     // Panggil method animasi pohon
    }
    
    /**
     * Method khusus untuk menjalankan animasi pohon.
     */
    
    
}

import greenfoot.*;


/**
 * Menampilkan ronde permainan saat ini, yang bertambah setiap 1 menit.
 */
public class RondeDisplay extends Actor
{
    public RondeDisplay()
    {
        // Buat gambar awal saat objek dibuat
        updateImage();
    }
    
    public void act()
    {
        // Perbarui gambar setiap 'act' untuk memastikan
        // angkanya selalu sesuai dengan 'MyWorld.currentRound'
        updateImage();
    }
    
    /**
     * Perbarui gambar untuk menunjukkan ronde saat ini.
     */
    private void updateImage()
    {
        // Buat gambar baru
        GreenfootImage img = new GreenfootImage(125, 50); // Ukuran (lebar, tinggi)
        
        // Atur warna dan font
        img.setColor(Color.BLACK); // Pilih warna yang terlihat jelas
        img.setFont(new Font("Arial", true, false, 25)); // Font (Nama, Bold, Italic, Size)
        
        // Tulis teks ke gambar
        // Kita akan menggunakan MyWorld.currentRound untuk datanya
        img.drawString("Ronde: " + MyWorld.currentRound, 5, 30);
        
        // Terapkan gambar ini ke Aktor
        setImage(img);
    }
}
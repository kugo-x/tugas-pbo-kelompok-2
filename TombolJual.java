import greenfoot.*;

/**
 * Tombol ini muncul saat tower diklik.
 * Jika tombol ini diklik, ia akan "menjual" towernya.
 */
public class TombolJual extends Actor
{
    private Actor towerInduk; // Tower yang memiliki tombol ini
    private Actor radiusInduk; // Radius milik tower
    private int hargaJual;    // Uang yang didapat jika dijual
    
    /**
     * Constructor untuk TombolJual.
     * Membutuhkan info tower, radius, dan harga jualnya.
     */
    public TombolJual(Actor tower, Actor radius, int harga)
    {
        this.towerInduk = tower;
        this.radiusInduk = radius;
        this.hargaJual = harga;
        
        // Ganti nama file gambar tombol Anda
        setImage("tombol_jual.png"); 
        getImage().scale(30, 30); // Sesuaikan ukuran
    }
    
    public void act()
    {
        // Cek apakah TOMBOL INI diklik
        if (Greenfoot.mouseClicked(this))
        {
            // 1. Kembalikan uang
            MyWorld world = (MyWorld) getWorld();
            world.money += hargaJual;
            
            // 2. Hapus tower
            world.removeObject(towerInduk);
            
            // 3. Hapus radius (jika ada)
            if (radiusInduk != null) {
                world.removeObject(radiusInduk);
            }
            
            // 4. Hapus tombol ini sendiri
            world.removeObject(this);
        }
    }
}
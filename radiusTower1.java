import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class radiusMonster1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class radiusTower1 extends Actor

{
    /**
     * Act - do whatever the radiusMonster1 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private int waktuHilang = 0; 
    public void act()
    {
          waktuHilang++;
     if(waktuHilang >= 180)
     {
       getWorld().removeObject(this);  
     }
    }
    public radiusTower1()
    {
        // 1. Tentukan jangkauan (HARUS SAMA dengan jangkauan 'ferdiManurung')
        int jangkauan = 100;
        
        // 2. Buat gambar baru untuk menampung lingkaran
        // Ukuran gambar harus (diameter x diameter)
        int diameter = jangkauan * 2;
        GreenfootImage gambarLingkaran = new GreenfootImage(diameter, diameter);
        
        // 3. Atur warna gambar (misal, putih transparan)
        // (R, G, B, Alpha/Transparansi 0-255)
        gambarLingkaran.setColor(Color.RED); // 80 = agak transparan
        
        // 4. Gambar lingkaran di dalam gambar itu
        // (x, y, lebar, tinggi)
        gambarLingkaran.drawOval(0, 0, diameter - 1, diameter - 1);
        
        // 5. Terapkan gambar yang baru kita buat ini ke Aktor
        setImage(gambarLingkaran);
    }
}

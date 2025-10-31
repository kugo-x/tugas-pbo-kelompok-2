import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;
/**
 * Write a description of class peluruTower2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class peluruTower2 extends Actor
{
    private final int DAMAGE = 50; // Damage ledakan
    private final int RADIUS = 120; // Radius ledakan (dalam piksel)
    private final int SPEED = 4;   // Kecepatan terbang peluru
    public void act()
    {
        if (getWorld() == null) return; // Pengaman
        
        move(SPEED); // Atur kecepatan terbang peluru
        
        cekTabrakan();
    }
    
    private void cekTabrakan()
    {
        // Cek apakah menabrak monster
        Monster target = (Monster) getOneIntersectingObject(Monster.class);
        
        if (target != null || isAtEdge())
        {
            // Jika menabrak monster ATAU sampai ujung map
            meledak(); // Panggil ledakan
            
            if (getWorld() != null) {
                getWorld().removeObject(this); // Hapus peluru ini
            }
        }
    }
    
    private void meledak()
    {
        ExplosionEffect explosion = new ExplosionEffect();
        // Tambahkan ke dunia di posisi peluru meledak
        getWorld().addObject(explosion, getX(), getY());
        
        // Cari SEMUA monster dalam radius ledakan
        List<Monster> monstersInRange = getObjectsInRange(RADIUS, Monster.class);
        
        // Loop dan lukai mereka semua
        for (Monster m : monstersInRange)
        {
            // Panggil method public yang kita buat di Langkah 1
            m.takeDamage(DAMAGE);
        }
    }
}

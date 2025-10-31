import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Monster here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public abstract class Monster extends Actor
{
    /**
     * Act - do whatever the Monster wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    protected boolean isDying = false; 
    
    // Referensi ke world, ini juga umum untuk semua monster
    protected MyWorld world;
    public abstract void takeDamage(int damage);
    public void act()
    {
        // Add your action code here.
    }
    
    protected void addedToWorld(World w)
    {
        world = (MyWorld) w; 
    }
    
    protected void terkenaPeluruTower1()
    {
        if (isDying) return; // Abaikan jika sedang mati
        
        Actor peluru = getOneIntersectingObject(peluruTower1.class);
        if(peluru != null)
        {
            // Panggil method 'takeDamage' universal
            // 'takeDamage' akan diurus oleh Monster1 atau Monster2
            takeDamage(50); // (Ganti 50 jika damage-nya beda)
            
            getWorld().removeObject(peluru); 
        }
    }
    
}

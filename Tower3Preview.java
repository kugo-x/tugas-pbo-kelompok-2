import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Tower3Preview here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Tower3Preview extends Actor
{
    /**
     * Act - do whatever the Tower3Preview wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public Tower3Preview()
    {
        
        // Buat gambar ini 50% transparan agar terlihat seperti "ghost"
        getImage().setTransparency(150);
        getImage().scale(100, 100);
    }
    
    public void act()
    {
        
        followMouse();
    }
    private void followMouse()
    {
        // Cek apakah mouse ada di dalam world
        MouseInfo mi = Greenfoot.getMouseInfo();
        
        if (mi != null)
        {
            // --- Logika "Snap-to-Grid" ---
            // Ini adalah logika yang sama dengan yang Anda gunakan 
            // untuk menempatkan tower, agar preview-nya pas di grid.
            int x = (mi.getX() / 60) * 60 + 30;
            int y = (mi.getY() / 60) * 60 + 30; // Saya gunakan 30 agar pas
            
            // Atur lokasi preview ke posisi grid tersebut
            setLocation(x, y);
        }
    }
}

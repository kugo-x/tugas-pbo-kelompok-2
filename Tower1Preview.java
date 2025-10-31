import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class towerPreview here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Tower1Preview extends Actor

{
    /**
     * Act - do whatever the towerPreview wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public Tower1Preview()
    {
        // Ganti "tower_image.png" dengan nama file gambar Tower1 Anda
        setImage("redmoontower(1).png"); 
        
        // Buat gambar ini 50% transparan agar terlihat seperti "ghost"
        getImage().setTransparency(150);
        getImage().scale(60, 80);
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

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class nyawaDisplay here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class nyawaDisplay extends Actor
{
    /**
     * Act - do whatever the nyawaDisplay wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    MyWorld nyawa;
    public nyawaDisplay()
    {
        // Buat gambar awal
        updateImage();
    }
    public void act()
    {
        // Perbarui gambar setiap 'act' agar angkanya sesuai
        updateImage();
    }
    private void updateImage()
    {
        // Buat gambar baru
        setImage(new GreenfootImage("Nyawa: " + nyawa.nyawaPemain, 25,Color.BLACK,new Color(0,0,0,0) ));
        
    }
}

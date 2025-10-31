import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class peluruTower1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class peluruTower1 extends Actor

{
    /**
     * Act - do whatever the peluruTower1 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        move(5);
        sampaiUjung();
        
    }
    private void sampaiUjung()
    {
    if (isAtEdge()) // 'isAtEdge()' lebih mudah
        {
            getWorld().removeObject(this);
            return; 
        }
    }
}

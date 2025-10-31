import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class jalur here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class jalur extends Actor
{
    /**
     * Act - do whatever the jalur wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public int turn;
    public boolean straight; 
    public jalur(boolean straight)
    {
        getImage().scale(80, 80);
        //getImage().setTransparency(0);
        this.straight = straight;
    }
    public jalur(int turn)
    {
        getImage().scale(80, 80);
        //getImage().setTransparency(0);
        this.turn = turn;
    }
    public void act()
    {
        // Add your action code here.
    }
}

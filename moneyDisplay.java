import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class moneyDisplay here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class moneyDisplay extends Actor
{
    /**
     * Act - do whatever the moneyDisplay wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    MyWorld game;
    public moneyDisplay()
    {
        setImage(new GreenfootImage("Money: " + game.money, 25,Color.BLACK,new Color(0,0,0,0) ));
    }
    public void act()
    {
        setImage(new GreenfootImage("Money: " + game.money, 25,Color.BLACK,new Color(0,0,0,0) ));
        
    }
}

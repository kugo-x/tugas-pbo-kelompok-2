import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class go here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
    /**
     * Act - do whatever the go wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Tombol "Go" – berpindah dari layar HowPlay ke MyWorld (game utama).
 */
public class go extends Button {
private HowPlay howWorld;
    public go(HowPlay howWorld) {
        super("SolidArrow-Right.png");
        this.howWorld = howWorld;; // pastikan file go.png ada di folder images
    }

    @Override
    public void onClick() {
        howWorld.stopMusic();
        Greenfoot.setWorld(new MyWorld()); 
    }
}

import greenfoot.*;

public abstract class Button extends Actor implements clickable {
    private GreenfootImage originalImage;
    private boolean isHovered = false;

    public Button(String imagePath) {
        originalImage = new GreenfootImage(imagePath);
        setImage(originalImage);
    }

    public void act() {
        checkHover();
        if (Greenfoot.mouseClicked(this)) {
            onClick();
        }
    }

    private void checkHover() {
        MouseInfo mouse = Greenfoot.getMouseInfo();

        if (mouse != null && Greenfoot.mouseMoved(this)) {
            if (!isHovered) {
                GreenfootImage hoverImg = new GreenfootImage(originalImage);
                hoverImg.scale((int)(hoverImg.getWidth() * 1.1), (int)(hoverImg.getHeight() * 1.1));
                setImage(hoverImg);
                isHovered = true;
            }
        } else if (isHovered && Greenfoot.mouseMoved(null)) {
            setImage(originalImage);
            isHovered = false;
        }
    }

    public abstract void onClick();
}

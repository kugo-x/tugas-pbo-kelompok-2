import greenfoot.*;

public class Play extends Button {
    private Home homeWorld;

    public Play(Home homeWorld) {
        super("Play@2x.png");
        this.homeWorld = homeWorld;
    }

    @Override
    public void onClick() {
        homeWorld.stopMusic();
        Greenfoot.setWorld(new HowPlay()); // ⚠️ Pastikan kelas ini ada dan huruf besar sesuai!
    }
}

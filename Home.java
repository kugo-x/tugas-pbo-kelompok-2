import greenfoot.*;

public class Home extends World {
    private static GreenfootSound bgm = new GreenfootSound("Pokemon Ruby_Sapphire_Emerald- Littleroot Town.mp3");

    public Home() {
        super(800, 800, 1);
        prepare();
        bgm.playLoop(); // mainkan musik
    }

    public static void stopMusic() {
        bgm.stop();
    }

    private void prepare() {
        Play playButton = new Play(this); // kirim world aktif ke tombol
        addObject(playButton, 400, 600);
    }
}

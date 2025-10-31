import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class HowPlay extends World
{
    private static GreenfootSound bgm = new GreenfootSound("Pokemon Ruby_Sapphire_Emerald- Littleroot Town.mp3");

    public HowPlay()
    {    
        super(800, 800, 1);
        bgm.playLoop(); // mainkan musik
        
        showText("🎮 HOW TO PLAY 🎮", 420, 100);
        showText("1. Tekan tombol '1','2','3','4','5' untuk memilih Tower.", 420, 200);
        showText("2. Klik area TANAH untuk menempatkan tower.", 420, 250);
        showText("3. Tekan 'ESC' untuk membatalkan tower.", 420, 300);
        showText("4. Cegah musuh mencapai ujung map!", 420, 350);
        showText("5. Setiap ronde baru dimulai otomatis.", 420, 400);
        
        prepare();
    }

    public static void stopMusic() {
        bgm.stop();
    }

    private void prepare()
    {
        go go = new go(this); // pastikan kelas ini ada
        addObject(go, 653, 608);
    }
}

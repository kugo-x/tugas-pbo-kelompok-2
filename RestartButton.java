import greenfoot.*;

/**
 * Tombol untuk mengulang permainan dari awal.
 */
public class RestartButton extends Button {
    public RestartButton() {
        super("Repeat-Right@2x.png"); // ganti dengan gambar tombol restart kamu
    }

    @Override
    public void onClick() {
        Greenfoot.setWorld(new MyWorld());
    }
}

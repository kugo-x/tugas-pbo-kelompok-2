import greenfoot.*;

/**
 * Tombol untuk kembali ke halaman Home.
 */
public class HomeButton extends Button {
    public HomeButton() {
        super("Exit@2x.png"); // ganti dengan nama file gambar tombol home kamu
    }

    @Override
    public void onClick() {
        Greenfoot.setWorld(new Home());
    }
}

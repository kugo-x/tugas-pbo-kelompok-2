import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;
/**
 * Write a description of class Monster1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Monster2 extends Monster
{
    /**
     * Act - do whatever the Monster1 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private int Hp = 400;
    private int damage = 5;
    
    //Dying Animation
    private GreenfootImage[] dyingImagesRight;
    private GreenfootImage[] dyingImagesLeft;
    //==================================================================//
    //Idle animation
    private GreenfootImage[] idleImagesRight; 
    // TAMBAHKAN INI (untuk gambar hadap kiri):
    private GreenfootImage[] idleImagesLeft;
    // TAMBAHKAN INI (untuk melacak arah):
    private boolean isFacingRight = true;
    // 2. Penanda frame mana yang sedang ditampilkan
    private int currentImage = 0;
    // 3. Timer untuk mengatur kecepatan animasi
    private int animationTimer = 0;
    // 4. Seberapa cepat animasi berganti (semakin besar angkanya, semakin lambat)
    //    Artinya, ganti gambar setiap 5 act cycle
    private final int ANIMATION_SPEED = 5;
    // UNTUK BERGERAK SESUAI JALUR
    private int moveDirection = 0;
    private int moveTimer = 0; // Timer untuk menunda gerakan
    private final int MOVE_DELAY = 2; // Ganti gambar setiap 2 cycle
    public Monster2()
    {
     //===============================IDLE============================//
     int totalIdleFrames = 18; 
        // Loop untuk memuat semua gambar
        // --- Bagian 1: Muat gambar hadap KANAN (seperti sebelumnya) ---
        // UBAH NAMA VARIABELNYA:
        idleImagesRight = new GreenfootImage[totalIdleFrames]; 
        
        for (int i = 0; i < idleImagesRight.length; i++) {
            String filename;
            if (i < 10) {
                filename = "0_Monster_Walking_00" + i + ".png";
            } else {
                filename = "0_Monster_Walking_0" + i + ".png";
            }
            idleImagesRight[i] = new GreenfootImage(filename);
            idleImagesRight[i].scale(50, 60); 
        }
        
        // --- Bagian 2: Buat gambar hadap KIRI (BARU) ---
        idleImagesLeft = new GreenfootImage[totalIdleFrames];
        for (int i = 0; i < idleImagesLeft.length; i++) {
            // 1. Buat salinan dari gambar kanan
            idleImagesLeft[i] = new GreenfootImage(idleImagesRight[i]);
            // 2. Cerminkan salinan itu secara horizontal
            idleImagesLeft[i].mirrorHorizontally();
        }
        // Atur gambar pertama sebagai gambar default
       
        
     //===============================DYING============================//
     int totalDyingFrames = 18; 
        
        dyingImagesRight = new GreenfootImage[totalDyingFrames];
        dyingImagesLeft = new GreenfootImage[totalDyingFrames];
        
        for (int i = 0; i < dyingImagesRight.length; i++) {
            // SESUAIKAN NAMA FILE INI
            String filename;
            if (i < 10) {
                filename = "0_Monster_Dying_00" + i + ".png";
            } else {
                filename = "0_Monster_Dying_0" + i + ".png";
            }
            
            dyingImagesRight[i] = new GreenfootImage(filename);
            // Samakan ukurannya dengan animasi jalan
            dyingImagesRight[i].scale(50, 50); 
            
            // Buat versi cerminnya
            dyingImagesLeft[i] = new GreenfootImage(dyingImagesRight[i]);
            dyingImagesLeft[i].mirrorHorizontally();
        }
        
      setImage(idleImagesRight[0]);
    }
    protected void addedToWorld(World w)
    {
        // 'w' adalah dunia tempat monster ini ditambahkan
        world = (MyWorld) w; 
    }
    
    public void takeDamage(int damage) {
        // Jika sedang sekarat, jangan proses damage lagi
        if (isDying) {
            return;
        }
        
        Hp = Hp - damage; // Kurangi HP
        
        // Cek apakah monster mati
        if (Hp <= 0 && !isDying)
        {
            isDying = true;         // 1. Tandai 'sekarat'
            
            // Cek 'world' dulu sebelum menambah uang
            if (world != null) {
                world.money += 20;  // 2. Tambahkan uang
            }
            
            // 3. Siapkan animasi mati
            animationTimer = 0;
            currentImage = 0; 
        }
    }
    
    private void bergerakSesuaiJalur()
    {
        List <jalur> Jalur90 = getObjectsAtOffset(-30, 0, jalur.class);
        for(jalur semuaJalur: Jalur90)
        {
          if(semuaJalur.straight == false && moveDirection == 0)
          {
            moveDirection = semuaJalur.turn;
            
          }
        }
        List <jalur> Jalur0 = getObjectsAtOffset(0,-30, jalur.class);
        for(jalur semuaJalur: Jalur0)
        {
          if(semuaJalur.straight == false && moveDirection == 90)
          {
            moveDirection = semuaJalur.turn;
          }
        }
        List <jalur> Jalur180 = getObjectsAtOffset(0, 30, jalur.class);
        for(jalur semuaJalur: Jalur180)
        {
          if(semuaJalur.straight == false && moveDirection == 270)
          {
            moveDirection = semuaJalur.turn;
          }
        }
        List <jalur> Jalur270 = getObjectsAtOffset(30,0, jalur.class);
        for(jalur semuaJalur: Jalur270)
        {
          if(semuaJalur.straight == false && moveDirection == 180)
          {
            moveDirection = semuaJalur.turn;
          }
        }
        // --- Bagian 2: Terapkan Pergerakan ---
        // Kita gunakan 'setLocation()' BUKAN 'move(1)'
        if (moveTimer % MOVE_DELAY == 0) 
        {
            int speed = 1; 
            
            if (moveDirection == 0) {
                setLocation(getX() + speed, getY()); // Bergerak ke kanan
                isFacingRight = true; // <-- TAMBAHKAN INI
            } 
            else if (moveDirection == 90) {
                setLocation(getX(), getY() + speed); // Bergerak ke bawah
                // (Jangan tambahkan apa-apa di sini, biarkan hadapnya tetap)
            } 
            else if (moveDirection == 180) {
                setLocation(getX() - speed, getY()); // Bergerak ke kiri
                isFacingRight = false; // <-- TAMBAHKAN INI
            } 
            else if (moveDirection == 270) {
                setLocation(getX(), getY() - speed); // Bergerak ke atas
                // (Jangan tambahkan apa-apa di sini, biarkan hadapnya tetap)
            }
        }
        moveTimer++;
    }
    private void sampaiUjung()
    {
    if (getX() >= getWorld().getWidth() - 10) 
        {
            MyWorld world = (MyWorld) getWorld();
            
            // Panggil metode dengan mengirimkan variabel 'damage'
            world.monsterMencapaiUjung(damage); 
            
            world.removeObject(this);
            return; 
        }
    }
    
    private void animateIdle() {
        // Cek apakah sudah waktunya ganti frame
        // (animationTimer % ANIMATION_SPEED) akan bernilai 0 setiap 5 cycle
        if (animationTimer % ANIMATION_SPEED == 0) {
            
            // Pindah ke gambar berikutnya
            // (currentImage + 1) % idleImages.length
            // (0+1) % 4 = 1
            // (1+1) % 4 = 2
            // (2+1) % 4 = 3
            // (3+1) % 4 = 0  <-- Ini trik agar otomatis loop kembali ke 0
            currentImage = (currentImage + 1) % idleImagesRight.length;
            if (isFacingRight) {
                setImage(idleImagesRight[currentImage]);
            } else {
                setImage(idleImagesLeft[currentImage]);
            }
        }
        animationTimer++;
    }
    
    private void animateDying() {
        
        // Kita pakai ANIMATION_SPEED yang sama (atau buat variabel baru)
        if (animationTimer % ANIMATION_SPEED == 0) {
            
            // Set gambar mati berdasarkan arah hadap terakhir
            if (isFacingRight) {
                setImage(dyingImagesRight[currentImage]);
            } else {
                setImage(dyingImagesLeft[currentImage]);
            }
            
            currentImage++; // Pindah ke frame berikutnya
        }
        animationTimer++;
        
        // Cek apakah animasi sudah selesai
        if (currentImage >= dyingImagesRight.length) {
            // Animasi selesai, SEKARANG baru hapus objeknya
            getWorld().removeObject(this);
        }
    }
    
    public void act()
    {
       if (getWorld() == null) { // Cek keamanan di awal
            return;
        } 
        
        if (isDying) 
        {
            // --- JIKA SEDANG SEKARAT ---
            // Hentikan semua (jangan bergerak, jangan cek peluru)
            // HANYA putar animasi mati.
            animateDying();
        } 
        else 
        {
            // --- JIKA MASIH HIDUP ---
            // Lakukan semua hal normal
            bergerakSesuaiJalur();
            terkenaPeluruTower1(); // Method ini akan mengubah 'isDying' jika HP=0
           
            sampaiUjung(); // Cek 'sampaiUjung'
            
            // Cek lagi jika 'sampaiUjung' menghapus objek
            if (getWorld() == null) {
                return; 
            }
            
            // Hanya putar animasi jalan JIKA tidak baru saja mati
            if (!isDying) {
                animateIdle(); // (Ini animasi jalan Anda)
            }
        }
    }
    
}

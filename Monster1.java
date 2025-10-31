import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Versi upgrade dari Monster1 dengan animasi lengkap dan gerakan baru.
 */
public class Monster1 extends Monster
{
    // --- Variabel Dasar ---
    private int Hp = 200; // HP asli dari Monster1
    private int damage = 1; // Damage asli dari Monster1
    
    // --- Variabel Gerakan (BARU) ---
    private int moveDirection = 0; // 0=Kanan, 90=Bawah, 180=Kiri, 270=Atas
    
    // --- Variabel Animasi Jalan/Idle (BARU) ---
    private GreenfootImage[] idleImagesRight;
    private GreenfootImage[] idleImagesLeft;
    private boolean isFacingRight = true;
    private int currentImage = 0;
    private int animationTimer = 0;
    private final int ANIMATION_SPEED = 10; // Sesuaikan kecepatan animasi
    
    // --- Variabel Animasi Mati (BARU) ---
    private GreenfootImage[] dyingImagesRight;
    private GreenfootImage[] dyingImagesLeft;

    
    /**
     * Constructor Monster1: Memuat SEMUA aset gambar.
     */
    public Monster1()
    {
        // === 1. MUAT GAMBAR JALAN (IDLE) ===
        
        // <<< GANTI ANGKA '8' INI dengan jumlah frame jalan/idle Monster1 >>>
        int totalIdleFrames = 18; 
        
        idleImagesRight = new GreenfootImage[totalIdleFrames];
        idleImagesLeft = new GreenfootImage[totalIdleFrames];
       
        for (int i = 0; i < idleImagesRight.length; i++) {
            // <<< GANTI NAMA FILE INI sesuai gambar Monster1 Anda >>>
            // (Contoh: "monster1_walk_0.png", "monster1_walk_1.png", dst)
            String filename = "terbangMonster2" + i + ".png"; 
            
            idleImagesRight[i] = new GreenfootImage(filename);
            idleImagesRight[i].scale(60, 60); // <<< SESUAIKAN UKURAN >>>
            
            // Buat versi cerminnya
            idleImagesLeft[i] = new GreenfootImage(idleImagesRight[i]);
            idleImagesLeft[i].mirrorHorizontally();
        }
        
        // === 2. MUAT GAMBAR MATI ===
        
        // <<< GANTI ANGKA '5' INI dengan jumlah frame mati Monster1 >>>
        int totalDyingFrames = 19; 
        
        dyingImagesRight = new GreenfootImage[totalDyingFrames];
        dyingImagesLeft = new GreenfootImage[totalDyingFrames];
        
        for (int i = 0; i < dyingImagesRight.length; i++) {
            // <<< GANTI NAMA FILE INI sesuai gambar mati Monster1 Anda >>>
            // (Contoh: "monster1_die_0.png", "monster1_die_1.png", dst)
            String filename = "matiMonster2_" + i + ".png"; 
            
            dyingImagesRight[i] = new GreenfootImage(filename);
            dyingImagesRight[i].scale(90, 90); // <<< SESUAIKAN UKURAN >>>
            
            // Buat versi cerminnya
            dyingImagesLeft[i] = new GreenfootImage(dyingImagesRight[i]);
            dyingImagesLeft[i].mirrorHorizontally();
        }
        
        // Atur gambar awal
        setImage(idleImagesRight[0]);
    }

    /**
     * Simpan referensi ke MyWorld saat ditambahkan.
     */

    //------------------------------------------------------------------
    // BAGIAN LOGIKA UTAMA
    //------------------------------------------------------------------

    /**
     * Otak utama dari Monster1.
     */
    public void act()
    {
        if (getWorld() == null) return; // Pengaman jika objek dihapus
        
        if (isDying) 
        {
            // Jika sedang sekarat, HANYA putar animasi mati.
            animateDying();
        } 
        else 
        {
            // Jika masih hidup, lakukan semua hal normal
            bergerakSesuaiJalur();
            terkenaPeluruTower1(); // Cek peluru biasa (peluruTower2 cek via takeDamage)
    
            sampaiUjung(); 
            
            // Pengaman jika 'sampaiUjung' menghapus objek
            if (getWorld() == null) return; 
            
            // Cek jika 'terkenaPeluru' baru saja membunuh kita
            if (!isDying) {
                animateIdle(); // Putar animasi jalan
            }
        }
    }

    /**
     * 💥 Method WAJIB untuk memenuhi kontrak 'Monster'.
     * Ini dipanggil oleh peluru AoE (peluruTower2).
     */
    @Override
    public void takeDamage(int damage)
    {
        if (isDying) return; // Jangan lukai jika sudah mati
        
        Hp = Hp - damage;
        
        // Cek apakah mati DAN belum ditandai sekarat
        if (Hp <= 0 && !isDying) 
        {
            isDying = true;         // 1. Tandai sekarat
            if (world != null) {
                world.money += 10;  // 2. Tambah uang (10 untuk Monster1)
            }
            // 3. Siapkan animasi mati dari awal
            animationTimer = 0;
            currentImage = 0;
            // (Objek akan dihapus oleh animateDying())
        }
    }
    
    /**
     * Logika untuk terkena peluru biasa (Tower 1).
     */
    //------------------------------------------------------------------
    // BAGIAN GERAKAN DAN ANIMASI
    //------------------------------------------------------------------

    /**
     * 🚶‍♂️ Logika gerakan BARU (menggunakan setLocation).
     */
    private void bergerakSesuaiJalur()
    {
        // --- Bagian 1: Cek Belokan ---
        List <jalur> Jalur90 = getObjectsAtOffset(-30, 0, jalur.class);
        for(jalur semuaJalur: Jalur90) {
            if(semuaJalur.straight == false && moveDirection == 0) {
                moveDirection = semuaJalur.turn;
            }
        }
        
        List <jalur> Jalur0 = getObjectsAtOffset(0,-30, jalur.class);
        for(jalur semuaJalur: Jalur0) {
            if(semuaJalur.straight == false && moveDirection == 90) {
                moveDirection = semuaJalur.turn;
            }
        }
        
        List <jalur> Jalur180 = getObjectsAtOffset(0, 30, jalur.class);
        for(jalur semuaJalur: Jalur180) {
            if(semuaJalur.straight == false && moveDirection == 270) {
                moveDirection = semuaJalur.turn;
            }
        }
        
        List <jalur> Jalur270 = getObjectsAtOffset(30,0, jalur.class);
        for(jalur semuaJalur: Jalur270) {
            if(semuaJalur.straight == false && moveDirection == 180) {
                moveDirection = semuaJalur.turn;
            }
        }
        
        // --- Bagian 2: Terapkan Pergerakan ---
        // Sesuai kode lama Anda 'move(2)'
        int speed = 1; 
        
        if (moveDirection == 0) {
            setLocation(getX() + speed, getY()); // Bergerak ke kanan
            isFacingRight = true;
        } 
        else if (moveDirection == 90) {
            setLocation(getX(), getY() + speed); // Bergerak ke bawah
            // (Arah hadap tidak berubah)
        } 
        else if (moveDirection == 180) {
            setLocation(getX() - speed, getY()); // Bergerak ke kiri
            isFacingRight = false;
        } 
        else if (moveDirection == 270) {
            setLocation(getX(), getY() - speed); // Bergerak ke atas
            // (Arah hadap tidak berubah)
        }
    }

    /**
     * 🎨 Memutar animasi jalan/idle.
     */
    private void animateIdle() {
        if (animationTimer % ANIMATION_SPEED == 0) {
            currentImage = (currentImage + 1) % idleImagesRight.length;
            
            // Pilih set gambar yang benar (kanan atau kiri)
            if (isFacingRight) {
                setImage(idleImagesRight[currentImage]);
            } else {
                setImage(idleImagesLeft[currentImage]);
            }
        }
        animationTimer++;
    }
    
    /**
     * 💀 Memutar animasi mati lalu menghapus objek.
     */
    private void animateDying() {
        if (animationTimer % ANIMATION_SPEED == 0) {
            
            // Pilih set gambar mati yang benar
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
            // Animasi selesai, hapus objek
            if (getWorld() != null) {
                getWorld().removeObject(this);
            }
        }
    }
    
    /**
     * Logika jika monster sampai di ujung jalur.
     */
    private void sampaiUjung()
    {
        // Cek jika hampir keluar layar di sisi kanan
        if (getX() >= getWorld().getWidth() - 10) 
        {
            if (world != null) {
                world.monsterMencapaiUjung(damage); // Kurangi nyawa
                world.removeObject(this);           // Hapus diri sendiri
            } else if (getWorld() != null) {
                // Pengaman jika 'world' null
                getWorld().removeObject(this);
            }
            return; 
        }
    }
}
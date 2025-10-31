import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{
    public static int money = 380;
    private int waktuSpawn = 0;
    public static int nyawaPemain = 100;
    public static int currentRound = 1;  // Mulai dari ronde 1
    private int roundTimer = 0;          // Timer untuk menghitung waktu ronde
    // Variabel ini akan menyimpan objek 'TowerPreview' kita
    private Tower1Preview activePreview1 = null;
    private Tower2Preview activePreview2 = null;
    private Tower3Preview activePreview3 = null;


    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    int map [][] = {{2,3,3 ,3 ,3,3,3 ,3,3,3 ,3,4,25,25 },
                    {7,8,8 ,8 ,1,1,8 ,8,8,8 ,1,6,25,25 },
                    {0,0,0 ,10,5,6,12,0,0,10,5,6,25,25 },
                    {2,3,4 ,0 ,5,6,0 ,2,4,0 ,5,6,25,25 },
                    {5,1,9 ,0 ,5,6,0 ,5,6,0 ,5,6,25,25 },
                    {5,6,10,11,5,6,0 ,5,6,0 ,5,6,25,25 },
                    {5,6,0 ,2 ,1,6,0 ,5,6,0 ,5,6,25,25 },
                    {5,6,0 ,5 ,1,6,0 ,5,6,0 ,5,6,25,25 },
                    {5,6,0 ,7 ,8,9,0 ,5,6,0 ,7,9,25,25 },
                    {5,6,12,0 ,0,0,13,5,6,12,0,0,25,25 },
                    {5,3,3 ,3 ,3,3,3 ,1,1,3 ,3,4,25,25 },
                    {5,1,1 ,1 ,1 ,1,1,1,1,1 ,1,6,25,25 },
                    {14,15,15,15 ,15 ,15,15,15,15,15 ,15,16,25,25 },
                    {17,17,17,17 ,17 ,17,17,17,17,17 ,17,17,25,25 },};
    
    private TombolJual tombolAktif = null;
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        
        super(840, 840,1); 
        
        jalurLevel1();
        groundKiriAtas();
        groundTengahAtas();
        groundKananAtas();
        groundKiriTengah();
        groundTengahTengah();
        groundKananTengah();
        groundKiriBawah();
        groundTengahBawah();
        groundKananBawah();
        jurangKiri();
        jurangTengah();
        jurangKanan();
        prepare();
        addObject(new moneyDisplay(), 780, 33);
        addObject(new nyawaDisplay(), 780, 93);
        addObject(new RondeDisplay(), 780, 153);
    }

    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    public void act()
    {
        addTower1();
        gelombangMusuh();
        handlePreview1();
        addTower2();
        handlePreview2();
        handlePreview3();
        addTower3();
        handleRoundTimer();
        waktuSpawn++;
        cekKlikDunia();

    }
    
    private void cekKlikDunia()
{
    // Jika mouse diklik pada area KOSONG (bukan UI atau Tower)
    if (Greenfoot.mouseClicked(this))
    {
        // Cari semua tombol jual yang mungkin ada
        List<TombolJual> tombol = getObjects(TombolJual.class);

        // Hapus semua tombol itu
        removeObjects(tombol);
    }
}
    
    //Method Jalur
    private void jalurLevel1()
    {
        for(int i = 0; i < 12;i++)
            for(int j = 0; j < 12;j++)
            {
                if (map[j][i] == 0)
                {
                    addObject(new jalur(true),30 + i *60,30 + j * 60); 
                }
                if (map[j][i] == 10)
                {
                    addObject(new jalur(90),30 + i *60,30 + j * 60); 
                }
                if (map[j][i] == 11)
                {
                    addObject(new jalur(180),30 + i *60,30 + j * 60); 
                }
                if (map[j][i] == 12)
                {
                    addObject(new jalur(0),30 + i *60,30 + j * 60); 
                }
                if (map[j][i] == 13)
                {
                    addObject(new jalur(270),30 + i *60,30 + j * 60); 
                }
            }
    }
    //Method Ground
    private void groundKiriAtas()
    {
        for(int i = 0; i < 12;i++)
            for(int j = 0; j < 12;j++)
            {
                if (map[j][i] == 2)
                {
                    addObject(new groundKiriAtas(),30 + i *60,30 + j * 60); 
                }

            }
    }

    private void groundTengahAtas()
    {
        for(int i = 0; i < 12;i++)
            for(int j = 0; j < 12;j++)
            {
                if (map[j][i] == 3)
                {
                    addObject(new groundTengahAtas(),30 + i *60,30 + j * 60); 
                }

            }
    }

    private void groundKananAtas()
    {
        for(int i = 0; i < 12;i++)
            for(int j = 0; j < 12;j++)
            {
                if (map[j][i] == 4)
                {
                    addObject(new groundKananAtas(),30 + i *60,30 + j * 60); 
                }

            }
    }

    private void groundKiriTengah()
    {
        for(int i = 0; i < 12;i++)
            for(int j = 0; j < 12;j++)
            {
                if (map[j][i] == 5)
                {
                    addObject(new groundKiriTengah(),30 + i *60,30 + j * 60); 
                }

            }
    }

    private void groundTengahTengah()
    {
        for(int i = 0; i < 12;i++)
            for(int j = 0; j < 12;j++)
            {
                if (map[j][i] == 1)
                {
                    addObject(new groundTengahTengah(),30 + i *60,30 + j * 60); 
                }

            }
    }

    private void groundKananTengah()
    {
        for(int i = 0; i < 12;i++)
            for(int j = 0; j < 12;j++)
            {
                if (map[j][i] == 6)
                {
                    addObject(new groundKananTengah(),30 + i *60,30 + j * 60); 
                }

            }
    }

    private void groundKiriBawah()
    {
        for(int i = 0; i < 12;i++)
            for(int j = 0; j < 12;j++)
            {
                if (map[j][i] == 7)
                {
                    addObject(new groundKiriBawah(),30 + i *60,30 + j * 60); 
                }

            }
    }

    private void groundTengahBawah()
    {
        for(int i = 0; i < 13;i++)
            for(int j = 0; j < 13;j++)
            {
                if (map[j][i] == 8)
                {
                    addObject(new groundTengahBawah(),30 + i *60,30 + j * 60); 
                }

            }
    }

    private void groundKananBawah()
    {
        for(int i = 0; i < 12;i++)
            for(int j = 0; j < 12;j++)
            {
                if (map[j][i] == 9)
                {
                    addObject(new groundKananBawah(),30 + i *60,30 + j * 60); 
                }

            }
    }
    
    private void jurangKiri()
    {
        for(int i = 0; i < 13;i++)
            for(int j = 0; j < 13;j++)
            {
                if (map[j][i] == 14)
                {
                    addObject(new jurangKiri(),30 + i *60,30 + j * 60); 
                }

            }
    }
    private void jurangTengah()
    {
        for(int i = 0; i < 13;i++)
            for(int j = 0; j < 13;j++)
            {
                if (map[j][i] == 15)
                {
                    addObject(new jurangTengah(),30 + i *60,30 + j * 60); 
                }

            }
    }
    private void jurangKanan()
    {
        for(int i = 0; i < 13;i++)
            for(int j = 0; j < 13;j++)
            {
                if (map[j][i] == 16)
                {
                    addObject(new jurangKanan(),30 + i *60,30 + j * 60); 
                }

            }
    }
    

    public void addTower1()
    {
        if(Greenfoot.mouseClicked(null) && activePreview1 != null)
        {
            // Ambil posisi grid dari 'activePreview' (yang sudah di-snap)
            int x = activePreview1.getX();
            int y = activePreview1.getY(); 
            // --- PENGECEKAN PENTING: Tidak boleh di atas jalur ---
            List<jalur> path = getObjectsAt(x, y, jalur.class);
            List<Tower> existingTower = getObjectsAt(x, y, Tower.class);

            if (!path.isEmpty()) // JIKA ADA JALUR
            {
                showText("Tidak bisa menempatkan di atas jalur!", 420, 420);
            }
            else if (!existingTower.isEmpty()) // JIKA SUDAH ADA TOWER
            {
                showText("Sudah ada tower di lokasi ini!", 420, 420);
            }
            else if (money < 120) // JIKA UANG TIDAK CUKUP
            {
                showText("Your money is not enough", 420, 420);
            }  
            else
            {
                money = money - 120;
                addObject(new radiusTower1(),(Greenfoot.getMouseInfo().getX()/60) * 60 + 30, (Greenfoot.getMouseInfo().getY()/60) * 60 + 20);
                addObject(new Tower1(),(Greenfoot.getMouseInfo().getX()/60) * 60 + 30, (Greenfoot.getMouseInfo().getY()/60) * 60 + 20);
                removeObject(activePreview1);
                activePreview1 = null;
                showText("", 420, 800); 
                showText("", 420, 420);
            }
        }
    }
    
    public void addTower2()
    {
        if(Greenfoot.mouseClicked(null) && activePreview2 != null)
        {
            // Ambil posisi grid dari 'activePreview' (yang sudah di-snap)
            int x = activePreview2.getX();
            int y = activePreview2.getY(); 
            // --- PENGECEKAN PENTING: Tidak boleh di atas jalur ---
            List<jalur> path = getObjectsAt(x, y, jalur.class);
            List<Tower> existingTower = getObjectsAt(x, y, Tower.class);
            if (!path.isEmpty()) // JIKA ADA JALUR
            {
                showText("Tidak bisa menempatkan di atas jalur!", 420, 420);
            }
            else if (!existingTower.isEmpty()) // JIKA SUDAH ADA TOWER
            {
                showText("Sudah ada tower di lokasi ini!", 420, 420);
            }
            else if (money < 400) // JIKA UANG TIDAK CUKUP
            {
                showText("Your money is not enough", 420, 420);
            }  
            else
            {
                money = money - 400;
                addObject(new radiusTower2(),(Greenfoot.getMouseInfo().getX()/60) * 60 + 30, (Greenfoot.getMouseInfo().getY()/60) * 60 + 20);
                addObject(new Tower2(),(Greenfoot.getMouseInfo().getX()/60) * 60 + 30, (Greenfoot.getMouseInfo().getY()/60) * 60 + 20);
                removeObject(activePreview2);
                activePreview2 = null;
                showText("", 420, 800); 
                showText("", 420, 420);
            }
        }
    }
    
    public void addTower3()
    {
        if(Greenfoot.mouseClicked(null) && activePreview3 != null)
        {
            // Ambil posisi grid dari 'activePreview' (yang sudah di-snap)
            int x = activePreview3.getX();
            int y = activePreview3.getY(); 
            // --- PENGECEKAN PENTING: Tidak boleh di atas jalur ---
            List<jalur> path = getObjectsAt(x, y, jalur.class);
            List<Tower> existingTower = getObjectsAt(x, y, Tower.class);
            if (!path.isEmpty()) // JIKA ADA JALUR
            {
                showText("Tidak bisa menempatkan di atas jalur!", 420, 420);
            }
            else if (!existingTower.isEmpty()) // JIKA SUDAH ADA TOWER
            {
                showText("Sudah ada tower di lokasi ini!", 420, 420);
            }
            else if (money < 500) // JIKA UANG TIDAK CUKUP
            {
                showText("Your money is not enough", 420, 420);
            }  
            else
            {
                money = money - 500;
                addObject(new radiusTower3(),(Greenfoot.getMouseInfo().getX()/60) * 60 + 30, (Greenfoot.getMouseInfo().getY()/60) * 60 + 20);
                addObject(new Tower3(),(Greenfoot.getMouseInfo().getX()/60) * 60 + 30, (Greenfoot.getMouseInfo().getY()/60) * 60 + 20);
                removeObject(activePreview3);
                activePreview3 = null;
                showText("", 420, 800); 
                showText("", 420, 420);
            }
        }
    }
    
    /**
     * Mengelola pembuatan dan penghapusan TowerPreview (ghost).
     */
    private void handlePreview1()
    {
        // Jika '1' ditekan DAN belum ada preview...
        if (Greenfoot.isKeyDown("1") && activePreview1 == null && activePreview2 == null && activePreview3 == null)
        {
            // ...buat preview baru dan tambahkan ke world
            activePreview1 = new Tower1Preview();
            addObject(activePreview1, 100, 100); // Posisi awal tidak penting
            showText("Mode: Menempatkan Tower 1", 420, 800);
        }

        // Jika 'escape' ditekan DAN ada preview...
        if (Greenfoot.isKeyDown("escape") && activePreview1 != null)
        {
            // ...batalkan placement, hapus preview
            removeObject(activePreview1);
            activePreview1 = null; // Setel ulang variabel
            showText("", 420, 800);
            showText("", 420, 420); // Hapus pesan error
        }
    }
    
    private void handlePreview2()
    {
        // Jika '1' ditekan DAN belum ada preview...
        if (Greenfoot.isKeyDown("2") && activePreview2 == null && activePreview1 == null && activePreview3 == null)
        {
            // ...buat preview baru dan tambahkan ke world
            
            activePreview2 = new Tower2Preview();
            addObject(activePreview2, 100, 100); // Posisi awal tidak penting
            showText("Mode: Menempatkan Tower 2", 420, 800);
        }

        // Jika 'escape' ditekan DAN ada preview...
        if (Greenfoot.isKeyDown("escape") && activePreview2 != null )
        {
            // ...batalkan placement, hapus preview
            removeObject(activePreview2);
            activePreview2 = null; // Setel ulang variabel
            showText("", 420, 800);
            showText("", 420, 420); // Hapus pesan error
        }
    }
    
    private void handlePreview3()
    {

        // Jika '1' ditekan DAN belum ada preview...
        if (Greenfoot.isKeyDown("3") && activePreview1 == null && activePreview2 == null && activePreview3 == null)
        {
            // ...buat preview baru dan tambahkan ke world
            activePreview3 = new Tower3Preview();
            addObject(activePreview3, 100, 100); // Posisi awal tidak penting
            showText("Mode: Menempatkan Tower 1", 420, 800);
        }

        // Jika 'escape' ditekan DAN ada preview...
        if (Greenfoot.isKeyDown("escape") && activePreview3 != null)
        {
            // ...batalkan placement, hapus preview
            removeObject(activePreview3);
            activePreview3 = null; // Setel ulang variabel
            showText("", 420, 800);
            showText("", 420, 420); // Hapus pesan error
        }
    }
    
    public void gelombangMusuh()
    {
        // Jika ini adalah act pertama (detik 0), jangan lakukan apa-apa
        if (waktuSpawn == 0) 
        {
            return; // Langsung keluar dari metode
        }

        // Logika spawn normal akan berjalan mulai act ke-1, dst.
        //ronde 1
        if(waktuSpawn <= 6000)
        {
            if(waktuSpawn % 60 == 0) 
            {
                addObject(new Monster1(), 0, 150);
            }
            if(waktuSpawn % 330 == 0)
            {
               addObject(new Monster2(), 0, 150);
            }
        }//Ronde 2 
        else if (waktuSpawn >= 6000 && waktuSpawn <= 12000)
        {
            if(waktuSpawn % 30 == 0) 
            {
                addObject(new Monster1(), 0, 150);
            }
            if(waktuSpawn % 200 == 0)
            {
                addObject(new Monster2(), 0, 150);
            }             
        }//Ronde 3 
        else if (waktuSpawn >= 12000 && waktuSpawn <=18000)
        {
           if(waktuSpawn % 30 == 0) 
            {
                addObject(new Monster1(), 0, 150);
            }
            if(waktuSpawn % 150 == 0)
            {
                addObject(new Monster2(), 0, 150);
            } 
            if(waktuSpawn % 300 == 0)
            {
                addObject(new Monster3(), 0, 150);
            }   
        }//Ronde 4
        else if (waktuSpawn >= 18000 && waktuSpawn <=24000)
        {
           if(waktuSpawn % 300 == 0) 
            {
                addObject(new Monster1(), 0, 150);
            }
            if(waktuSpawn % 50 == 0)
            {
                addObject(new Monster2(), 0, 150);
            }
            if(waktuSpawn % 150 == 0)
            {
                addObject(new Monster3(), 0, 150);
            }   
        }//Ronde 5
        else if (waktuSpawn >= 24000 && waktuSpawn <=30000)
        {
           if(waktuSpawn % 25 == 0) 
            {
                addObject(new Monster1(), 0, 150);
            }
            if(waktuSpawn % 50 == 0)
            {
                addObject(new Monster2(), 0, 150);
            }
            if(waktuSpawn % 100 == 0)
            {
                addObject(new Monster3(), 0, 150);
            }  
        } else {
        showText("Kamu menang", 420, 420);
            Greenfoot.stop();
        }
    } 

    private void handleRoundTimer()
    {
        roundTimer++; // Tambah timer setiap 'act'

        // Cek apakah sudah 1 menit
        // 1 menit = 60 detik
        // 60 detik * 60 act/detik (kecepatan normal Greenfoot) = 3600 'act'
        if (roundTimer >= 6000)
        {
            currentRound++;    // Naikkan ronde
            roundTimer = 0;    // Reset timer kembali ke 0
        }else 
        {
        currentRound = 5;
        }
    }

    public void monsterMencapaiUjung(int damage) 
    {   
        // Kurangi nyawa berdasarkan 'damage' yang dikirim
        nyawaPemain = nyawaPemain - damage; 

        if (nyawaPemain <= 0)
        {
            nyawaPemain = 0; // Pastikan nyawa tidak tampil negatif
            showText("GAME OVER", 420, 420);
            Greenfoot.stop();
        }
    }

    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        addObject(new Menu(), 779, 417);
        
        BatuAir1 batuAir1 = new BatuAir1();
        addObject(batuAir1,77,812);
        BatuAir2 batuAir2 = new BatuAir2();
        addObject(batuAir2,577,814);
        batuAir2.setLocation(604,812);
        BatuAir2 batuAir22 = new BatuAir2();
        addObject(batuAir22,136,797);
        batuAir22.setLocation(132,800);
        batuAir22.setLocation(-2,792);
        batuAir22.setLocation(7,798);
        BatuAir1 batuAir12 = new BatuAir1();
        addObject(batuAir12,288,820);
        batuAir12.setLocation(474,832);
        batuAir12.setLocation(420,833);
        BatuAir1 batuAir13 = new BatuAir1();
        addObject(batuAir13,302,810);
        batuAir13.setLocation(291,812);
        batuAir13.setLocation(298,805);
        batuAir13.setLocation(298,796);
        batuAir13.setLocation(305,797);
        batuAir13.setLocation(304,788);
        BatuAir2 batuAir23 = new BatuAir2();
        addObject(batuAir23,244,802);
        batuAir23.setLocation(265,801);
        batuAir13.setLocation(268,800);
        batuAir13.setLocation(272,808);
        batuAir13.setLocation(276,800);
        batuAir13.setLocation(274,803);
        batuAir13.setLocation(248,812);
        batuAir13.setLocation(192,824);
        batuAir13.setLocation(261,797);
        batuAir23.setLocation(224,806);
        Pohon1 pohon1 = new Pohon1();
        addObject(pohon1,177,675);
        Pohon1 pohon12 = new Pohon1();
        addObject(pohon12,227,645);
        batuAir12.setLocation(431,809);
        batuAir12.setLocation(430,816);
        
        int jumlahPohon = 70; 

        for (int i = 0; i < jumlahPohon; i++)
        {
            // 1. Dapatkan X acak (antara 0 dan 720 inklusif)
            int randomX = Greenfoot.getRandomNumber(720); 

            // 2. Dapatkan Y acak (antara 660 dan 720 inklusif)
            int randomY = Greenfoot.getRandomNumber(19) + 690; 

            // 3. PILIH TIPE POHON SECARA ACAK
            if (Greenfoot.getRandomNumber(2) == 0) 
            {
                // Jika acak = 0, tambahkan Pohon tipe 1
                // (Pastikan nama kelas Anda 'Pohon')
                addObject(new Pohon1(), randomX, randomY);
            }
            else
            {
                // Jika acak = 1, tambahkan Pohon tipe 2
                // (GANTI 'Pohon2' DENGAN NAMA KELAS POHON KEDUA ANDA)
                addObject(new Pohon2(), randomX, randomY); 
            }
        }
        
        for (int i = 0; i < jumlahPohon; i++)
        {
            // 1. Dapatkan X acak (antara 0 dan 720 inklusif)
            int randomX = Greenfoot.getRandomNumber(720); 

            // 2. Dapatkan Y acak (antara 660 dan 720 inklusif)
            int randomY = Greenfoot.getRandomNumber(60); 

            // 3. PILIH TIPE POHON SECARA ACAK
            if (Greenfoot.getRandomNumber(2) == 0) 
            {
                // Jika acak = 0, tambahkan Pohon tipe 1
                // (Pastikan nama kelas Anda 'Pohon')
                addObject(new Pohon1(), randomX, randomY);
            }
            else
            {
                // Jika acak = 1, tambahkan Pohon tipe 2
                // (GANTI 'Pohon2' DENGAN NAMA KELAS POHON KEDUA ANDA)
                addObject(new Pohon2(), randomX, randomY); 
            }
        }
    }
}

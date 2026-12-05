import java.util.Scanner;
class Lagu {
   private String judul;
   private String artis;
   private double durasi; // dalam menit


   // Constructor: mengisi atribut saat objek dibuat
   public Lagu(String judul, String artis, double durasi) {
       this.judul = judul;
       this.artis = artis;
       setDurasi(durasi); // lewat setter agar tervalidasi
   }


   // ----- Getter -----
   public String getJudul() { return judul; }
   public String getArtis() { return artis; }
   public double getDurasi() { return durasi; }


   // ----- Setter -----
   public void setJudul(String judul) { this.judul = judul; }
   public void setArtis(String artis) { this.artis = artis; }


   // Setter durasi dengan validasi: durasi tidak boleh negatif
   public void setDurasi(double durasi) {
       this.durasi = (durasi < 0) ? 0 : durasi;
   }


   // Menampilkan informasi lengkap lagu
   public void tampilkanInfo() {
       System.out.println("Judul  : " + judul);
       System.out.println("Artis  : " + artis);
       System.out.println("Durasi : " + durasi + " menit");
   }
}


// ==========================================================
// CLASS PLAYLIST
// Menyimpan kumpulan objek Lagu menggunakan ARRAY.
// Dipakai bersama oleh Admin dan Member.
// ==========================================================
class Playlist {
   private Lagu[] daftarLagu;  // array penyimpan objek Lagu
   private int jumlahLagu;     // jumlah lagu yang terisi


   public Playlist(int kapasitas) {
       daftarLagu = new Lagu[kapasitas];
       jumlahLagu = 0;
   }


   public int getJumlahLagu() { return jumlahLagu; }


   public Lagu getLagu(int index) {
       if (index >= 0 && index < jumlahLagu) return daftarLagu[index];
       return null;
   }


   // Menambah lagu ke posisi kosong pertama di array.
   // Mengembalikan false bila array sudah penuh.
   public boolean tambah(Lagu lagu) {
       if (jumlahLagu >= daftarLagu.length) return false;
       daftarLagu[jumlahLagu] = lagu;
       jumlahLagu++;
       return true;
   }


   // Menghitung rata-rata durasi: total durasi / jumlah lagu
   public double hitungRataRataDurasi() {
       if (jumlahLagu == 0) return 0;
       double total = 0;
       for (int i = 0; i < jumlahLagu; i++) {
           total += daftarLagu[i].getDurasi();
       }
       return total / jumlahLagu;
   }
}


// ==========================================================
// CLASS USER (Parent Class) - Soal 2
// Class induk bagi Admin dan Member.
// ==========================================================
abstract class User {
   private String nama;
   protected Playlist playlist; // playlist bersama yang diakses user


   public User(String nama, Playlist playlist) {
       this.nama = nama;
       this.playlist = playlist;
   }


   public String getNama() { return nama; }
   public void setNama(String nama) { this.nama = nama; }


   // Method yang sama-sama dimiliki Admin dan Member (diwariskan)
   // Menelusuri array dan menampilkan seluruh lagu.
   public void lihatDaftarLagu() {
       System.out.println("\n===== DAFTAR LAGU =====");
       if (playlist.getJumlahLagu() == 0) {
           System.out.println("Playlist masih kosong.");
           return;
       }
       for (int i = 0; i < playlist.getJumlahLagu(); i++) {
           Lagu l = playlist.getLagu(i);
           System.out.println((i + 1) + ". " + l.getJudul() + " - "
                   + l.getArtis() + " (" + l.getDurasi() + " menit)");
       }
   }


   // POLYMORPHISM: method abstrak, diimplementasikan berbeda
   // oleh setiap class turunan.
   public abstract void tampilkanAkses();
}


// ==========================================================
// CLASS ADMIN (Child Class dari User)
// Hak akses: menambah lagu dan melihat daftar lagu.
// ==========================================================
class Admin extends User {


   public Admin(String nama, Playlist playlist) {
       super(nama, playlist);
   }


   // Menambah lagu baru ke playlist (array)
   public void tambahLagu(String judul, String artis, double durasi) {
       Lagu baru = new Lagu(judul, artis, durasi);
       if (playlist.tambah(baru)) {
           System.out.println("Lagu \"" + judul + "\" berhasil ditambahkan.");
       } else {
           System.out.println("Gagal: playlist penuh.");
       }
   }


   // Override: hak akses khusus Admin
   @Override
   public void tampilkanAkses() {
       System.out.println("\n[ADMIN] " + getNama());
       System.out.println("Hak akses: tambah lagu & lihat daftar lagu.");
   }
}


// ==========================================================
// CLASS MEMBER (Child Class dari User)
// Hak akses: melihat daftar, mencari lagu, melihat detail,
// dan menghitung rata-rata durasi.
// ==========================================================
class Member extends User {


   public Member(String nama, Playlist playlist) {
       super(nama, playlist);
   }


   // Mencari lagu berdasarkan judul (tidak peka huruf besar/kecil,
   // boleh sebagian judul). Linear search pada array.
   public void cariLagu(String kataKunci) {
       System.out.println("\n===== HASIL PENCARIAN: \"" + kataKunci + "\" =====");
       boolean ditemukan = false;
       for (int i = 0; i < playlist.getJumlahLagu(); i++) {
           Lagu l = playlist.getLagu(i);
           if (l.getJudul().toLowerCase().contains(kataKunci.toLowerCase())) {
               System.out.println("--- Lagu ke-" + (i + 1) + " ---");
               l.tampilkanInfo();
               ditemukan = true;
           }
       }
       if (!ditemukan) System.out.println("Lagu tidak ditemukan.");
   }


   // Menampilkan detail lagu berdasarkan nomor urut
   public void lihatDetail(int nomor) {
       Lagu l = playlist.getLagu(nomor - 1);
       System.out.println("\n===== DETAIL LAGU =====");
       if (l == null) System.out.println("Nomor lagu tidak valid.");
       else l.tampilkanInfo();
   }


   // Menampilkan rata-rata durasi semua lagu
   public void tampilkanRataRataDurasi() {
       System.out.printf("%nRata-rata durasi lagu: %.2f menit%n",
               playlist.hitungRataRataDurasi());
   }


   // Override: hak akses khusus Member
   @Override
   public void tampilkanAkses() {
       System.out.println("\n[MEMBER] " + getNama());
       System.out.println("Hak akses: lihat daftar, cari lagu, lihat detail, rata-rata durasi.");
   }
}


// ==========================================================
// CLASS UTAMA
// ==========================================================
public class PlaylistOOP {
   public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
       Playlist playlist = new Playlist(100);


       // Data awal contoh
       playlist.tambah(new Lagu("Perfect", "Ed Sheeran", 4.23));
       playlist.tambah(new Lagu("Hati-Hati di Jalan", "Tulus", 4.10));
       playlist.tambah(new Lagu("Co-Pilot", "Hindia", 3.45));


       Admin admin = new Admin("Admin Playlist", playlist);
       Member member = new Member("Pengguna Playlist", playlist);


       // POLYMORPHISM: referensi bertipe User, perilaku sesuai objek aslinya
       User[] semuaUser = { admin, member };
       System.out.println("=== DEMO POLYMORPHISM ===");
       for (User u : semuaUser) u.tampilkanAkses();


       int pilih;
       do {
           System.out.println("\n===== SISTEM PLAYLIST MUSIK =====");
           System.out.println("1. Masuk sebagai Admin");
           System.out.println("2. Masuk sebagai Member");
           System.out.println("0. Keluar");
           System.out.print("Pilih: ");
           pilih = bacaInt(in);


           if (pilih == 1) menuAdmin(in, admin);
           else if (pilih == 2) menuMember(in, member);
       } while (pilih != 0);


       System.out.println("Terima kasih!");
       in.close();
   }


   // Menu untuk Admin
   static void menuAdmin(Scanner in, Admin admin) {
       int p;
       do {
           admin.tampilkanAkses();
           System.out.println("1. Tambah lagu");
           System.out.println("2. Lihat daftar lagu");
           System.out.println("0. Kembali");
           System.out.print("Pilih: ");
           p = bacaInt(in);
           if (p == 1) {
               System.out.print("Judul  : ");
               String judul = in.nextLine();
               System.out.print("Artis  : ");
               String artis = in.nextLine();
               System.out.print("Durasi (menit): ");
               double durasi = bacaDouble(in);
               admin.tambahLagu(judul, artis, durasi);
           } else if (p == 2) {
               admin.lihatDaftarLagu();
           }
       } while (p != 0);
   }


   // Menu untuk Member
   static void menuMember(Scanner in, Member member) {
       int p;
       do {
           member.tampilkanAkses();
           System.out.println("1. Lihat daftar lagu");
           System.out.println("2. Cari lagu berdasarkan judul");
           System.out.println("3. Lihat detail lagu");
           System.out.println("4. Rata-rata durasi lagu");
           System.out.println("0. Kembali");
           System.out.print("Pilih: ");
           p = bacaInt(in);
           if (p == 1) {
               member.lihatDaftarLagu();
           } else if (p == 2) {
               System.out.print("Masukkan judul: ");
               member.cariLagu(in.nextLine());
           } else if (p == 3) {
               System.out.print("Nomor lagu: ");
               member.lihatDetail(bacaInt(in));
           } else if (p == 4) {
               member.tampilkanRataRataDurasi();
           }
       } while (p != 0);
   }


   // Membaca integer dengan aman (input salah -> -1)
   static int bacaInt(Scanner in) {
       try { return Integer.parseInt(in.nextLine().trim()); }
       catch (NumberFormatException e) { return -1; }
   }


   // Membaca double dengan aman (input salah -> 0)
   static double bacaDouble(Scanner in) {
       try { return Double.parseDouble(in.nextLine().trim().replace(',', '.')); }
       catch (NumberFormatException e) { return 0; }
   }
}

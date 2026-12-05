public class Lagu {
    // Atribut dibuat private
    private String judul;
    private String artis;
    private double durasi; // satuan menit

    // Constructor: menginisialisasi atribut objek Lagu dan memanggil setDurasi() untuk validasi
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        setDurasi(durasi);
    }

    // Getter dan Setter untuk atribut judul
    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    // Getter dan Setter untuk atribut artis
    public String getArtis() {
        return artis;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }

    // Getter dan Setter untuk atribut durasi
    public double getDurasi() {
        return durasi;
    }

    // Validasi setter: menolak nilai negatif (durasi diatur ke 0 dan pesan peringatan dicetak)
    public void setDurasi(double durasi) {
        if (durasi < 0) {
            this.durasi = 0;
            System.out.println("Peringatan: Durasi tidak boleh negatif! Durasi diatur ke 0.");
        } else {
            this.durasi = durasi;
        }
    }

    // Method untuk menampilkan informasi lengkap lagu
    public void tampilkanInfo() {
        System.out.println("Judul: " + judul + " | Artis: " + artis + " | Durasi: " + durasi + " menit");
    }

    // Fungsi utama (main) untuk menguji pembuatan objek dan method pada Class Lagu
    public static void main(String[] args) {
        System.out.println("=== CLASS LAGU ===");

        // 1. Membuat objek Lagu dengan data
        Lagu Lagu1 = new Lagu("Perfect", "Ed Sheeran", 4.23);
        Lagu Lagu2 = new Lagu("Hati-Hati di Jalan", "Tulus", 4.1);
        Lagu Lagu3 = new Lagu("Co-Pilot", "Hindia", 3.45);
        Lagu Lagu4 = new Lagu("Selamat", "Endank Soekamti", 3.5);

        // Menampilkan informasi lengkap lagu
        Lagu1.tampilkanInfo();
        Lagu2.tampilkanInfo();

        // 2. Menguji perubahan data menggunakan setter
        System.out.println("\n---Sett Lagu ---");
        Lagu2.setJudul("Hati-Hati di Jalan");
        Lagu2.setDurasi(4.1);
        System.out.println("Judul baru lagu 2 : " + Lagu2.getJudul());
        Lagu2.tampilkanInfo();

        // 3. Menguji validasi durasi negatif
        System.out.println("\n--- Durasi Negatif ---");
        Lagu4= new Lagu(" Test Lagu ", "Artis Test", -2.5);
        Lagu4.tampilkanInfo();
    }
}
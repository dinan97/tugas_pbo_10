package no6pertemuan10;
abstract class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }
    public String getInfoProduk() {
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}

class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "KOMIK | " + super.getInfoProduk() + ", Jumlah Halaman: " + jumlahHalaman;
    }
}

class Games extends Produk {
    private int waktuMain;

    public Games(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "GAMES | " + super.getInfoProduk() + ", Waktu Main: " + waktuMain + " Jam";
    }
}

public class No6Pertemuan10 {

    public static void main(String[] args) {
         Komik komik1 = new Komik("Naruto", "Masashi Kishimoto", 200);
        Games game1 = new Games("Elden Ring", "Hidetaka Miyazaki", 100);

        System.out.println("--- DAFTAR PRODUK (ABSTRACT CLASS) ---");
        System.out.println(komik1.getInfoProduk());
        System.out.println(game1.getInfoProduk());
    }
    
}
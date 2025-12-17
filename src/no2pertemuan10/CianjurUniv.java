package no2pertemuan10;
interface DataUniversitas {
    void tampilkanInformasi();
}

// 2. Class utama yang mengimplementasikan interface
public class CianjurUniv implements DataUniversitas {

    // Data sesuai tabel pada soal
    private final String nama = "Universitas Suryakancana";
    private final String alamat = "Pasir Gede";
    private final String telepon = "08123-3210-3123";
    private final String provinsi = "Java Barat";
    private final String negara = "Indonesia";

    // Override metode dari interface
    @Override
    public void tampilkanInformasi() {
        System.out.println("------------------------------------------");
        System.out.println("         Data Universitas Cianjur         ");
        System.out.println("------------------------------------------");
        System.out.printf("%-18s : %s\n", "Nama Universitas", nama);
        System.out.printf("%-18s : %s\n", "Alamat", alamat);
        System.out.printf("%-18s : %s\n", "Telepon", telepon);
        System.out.printf("%-18s : %s\n", "Provinsi", provinsi);
        System.out.printf("%-18s : %s\n", "Negara", negara);
        System.out.println("------------------------------------------");
    }
    public static void main(String[] args) {
        CianjurUniv univ = new CianjurUniv();
        univ.tampilkanInformasi();
    }
    
}

// 1. Definisi Interface
interface DataUniversitas {
    void tampilkanInformasi();
}

// 2. Class utama yang mengimplementasikan interface
public class CianjurUniv implements DataUniversitas {

    // Data sesuai tabel pada soal
    private final String nama = "Universitas Suryakancana";
    private final String alamat = "Pasir Gede";
    private final String telepon = "08123-3210-3123";
    private final String provinsi = "Java Barat";
    private final String negara = "Indonesia";

    // Override metode dari interface
    public void tampilkanInformasi() {
        System.out.println("------------------------------------------");
        System.out.println("         Data Universitas Cianjur         ");
        System.out.println("------------------------------------------");
        System.out.printf("%-18s : %s\n", "Nama Universitas", nama);
        System.out.printf("%-18s : %s\n", "Alamat", alamat);
        System.out.printf("%-18s : %s\n", "Telepon", telepon);
        System.out.printf("%-18s : %s\n", "Provinsi", provinsi);
        System.out.printf("%-18s : %s\n", "Negara", negara);
        System.out.println("------------------------------------------");
    }

    // 3. Main method untuk menjalankan program
    public static void main(String[] args) {
        CianjurUniv univ = new CianjurUniv();
        univ.tampilkanInformasi();
    }
}
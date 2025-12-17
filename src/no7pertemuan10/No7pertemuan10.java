package no7pertemuan10;
// Kelas Induk (Superclass)
class Kendaraan {
    protected String model;

    public Kendaraan(String model) {
        this.model = model;
    }

    public void informasi() {
        System.out.println("Model Kendaraan: " + model);
    }
}

// Subclass Mobil
class Mobil extends Kendaraan {
    private String nama;
    private String jenis;

    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("[Mobil] Nama: " + nama + ", Jenis: " + jenis + ", Model: " + model);
    }
}

// Subclass Pesawat
class Pesawat extends Kendaraan {
    private String nama;
    private String jenis;

    public Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("[Pesawat] Nama: " + nama + ", Jenis: " + jenis + ", Model: " + model);
    }
}

// Subclass Kapal Laut
class KapalLaut extends Kendaraan {
    private String nama;
    private String jenis;

    public KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("[Kapal Laut] Nama: " + nama + ", Jenis: " + jenis + ", Model: " + model);
    }
}

public class No7pertemuan10 {
    public static void main(String[] args) {
         Mobil m = new Mobil("2023", "Toyota Avanza", "MPV");
        Pesawat p = new Pesawat("2020", "Boeing 737", "Komersial");
        KapalLaut k = new KapalLaut("2018", "Dewaruci", "Latih Layar");

        System.out.println(" Daftar Informasi Kendaraan : ");
        m.informasi();
        p.informasi();
        k.informasi();
    }
    
}
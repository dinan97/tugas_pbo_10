package no1pertemuan10;
class Bentuk {
    public double luas() {
        return 0;
    }
}

// class Turunan Persegi Panjang
class PersegiPanjang extends Bentuk {
    double panjang, lebar;

    public PersegiPanjang(double p, double l) {
        this.panjang = p;
        this.lebar = l;
    }

    @Override
    public double luas() {
        return panjang * lebar;
    }
}

// class Turunan Bujur Sangkar
class BujurSangkar extends Bentuk {
    double sisi;

    public BujurSangkar(double s) {
        this.sisi = s;
    }

    @Override
    public double luas() {
        return sisi * sisi;
    }
}

// class Turunan Segitiga
class Segitiga extends Bentuk {
    double alas, tinggi;

    public Segitiga(double a, double t) {
        this.alas = a;
        this.tinggi = t;
    }

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }
}

//  class Turunan Lingkaran
class Lingkaran extends Bentuk {
    double r;

    public Lingkaran(double r) {
        this.r = r;
    }

    @Override
    public double luas() {
        return Math.PI * r * r;
    }
}
public class No1pertemuan10 {
    public static void main(String[] args) {
        Bentuk persegiPanjang = new PersegiPanjang(10, 5);
        Bentuk bujurSangkar = new BujurSangkar(4);
        Bentuk segitiga = new Segitiga(6, 8);
        Bentuk lingkaran = new Lingkaran(7);

        // Menampilkan Output
        System.out.println(" Hasil Perhitungan Luas : ");
        System.out.println("Luas Persegi Panjang : " + persegiPanjang.luas());
        System.out.println("Luas Bujur Sangkar   : " + bujurSangkar.luas());
        System.out.println("Luas Segitiga        : " + segitiga.luas());
        System.out.println("Luas Lingkaran       : " + String.format("%.2f", lingkaran.luas()));
    }
    
}
package BiayaParkirKendaraan;
public class Kendaraan {

    // Menyimpan nama dan tarif kendaraan
    protected String jenis;
    protected int tarif;

    // Constructor
    public Kendaraan(String jenis, int tarif) {
        this.jenis = jenis;
        this.tarif = tarif;
    }

    // Mengambil nama kendaraan
    public String jenisKendaraan() {
        return jenis;
    }

    // Method untuk menghitung biaya parkir
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

package Pertemuan_12;


public class DataPasien {

    // Atribut dibuat private agar tidak bisa diakses langsung dari luar class
    private String nama;
    private int umur;
    private String layanan;
    private String poli;

    // Constructor untuk mengisi data awal pasien
    public DataPasien(String nama, int umur, String layanan, String poli) {
        this.nama = nama;
        this.umur = umur;
        this.layanan = layanan;
        this.poli = poli;
    }

    // Getter untuk mengambil data pasien
    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public String getLayanan() {
        return layanan;
    }

    public String getPoli() {
        return poli;
    }

    // Method untuk menghitung total pembayaran
    public int hitungPembayaran(int harga) {
        return harga;
    }

    // Method untuk menampilkan data pasien
    public void tampilkanData() {
        System.out.println("Nama Pasien   : " + nama);
        System.out.println("Umur          : " + umur);
        System.out.println("Jenis Layanan : " + layanan);
        System.out.println("Poli          : " + poli);
    }
}

package Pertemuan_12;


public class PasienBPJS extends DataPasien {

    // Constructor untuk mengisi data pasien BPJS
    public PasienBPJS(String nama, int umur, String layanan, String poli) {
        super(nama, umur, layanan, poli);
    }

    // Override method pembayaran untuk pasien BPJS
    @Override
    public int hitungPembayaran(int harga) {
        return 0;
    }

    // Method untuk menampilkan jenis pasien
    public void tampilkanJenis() {
        System.out.println("Jenis Pasien  : BPJS");
    }
}

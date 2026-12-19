package Pertemuan_12;


public class PasienUmum extends DataPasien {

    // Constructor menggunakan super untuk memanggil constructor parent
    public PasienUmum(String nama, int umur, String layanan, String poli) {
        super(nama, umur, layanan, poli);
    }

    // Override method pembayaran untuk pasien umum
    @Override
    public int hitungPembayaran(int harga) {
        return harga;
    }

    // Method untuk menampilkan jenis pasien
    public void tampilkanJenis() {
        System.out.println("Jenis Pasien  : Umum");
    }
}


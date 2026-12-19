public class PasienUmum extends DataPasien {

    // Constructor menerima data dari Main
    public PasienUmum(String nama, int umur, String poli, int harga) {

        // Memanggil constructor milik parent class
        super(nama, umur, poli, harga);
    }

    // Override method pembayaran dari parent
    @Override
    public void pembayaran() {
        System.out.println("=== DATA PASIEN ===");
        System.out.println("Nama Pasien: " + getNama());
        System.out.println("Umur: " + getUmur());
        System.out.println("Poli: " + getPoli());
        System.out.println("Jenis Pasien: Umum");

        // Pasien umum membayar sesuai harga poli
        System.out.println("Total Pembayaran: Rp" + getHarga());
    }
}

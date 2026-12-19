
public class PasienBPJS extends DataPasien {

    // Constructor menerima data dari Main
    public PasienBPJS(String nama, int umur, String poli, int harga) {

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
        System.out.println("Jenis Pasien: BPJS");

        // Simulasi jika layanan dijamin BPJS
        System.out.println("Biaya Pasien: Rp0");
        System.out.println("Biaya ditanggung BPJS");
    }
}

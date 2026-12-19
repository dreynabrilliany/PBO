public class DataPasien {

    // Atribut dibuat private agar tidak bisa diakses langsung dari luar class
    private String nama;
    private int umur;
    private String poli;
    private int harga;

    // Constructor untuk mengisi data pasien
    public DataPasien(String nama, int umur, String poli, int harga) {
        this.nama = nama;
        this.umur = umur;
        this.poli = poli;
        this.harga = harga;
    }

    // Getter untuk mengambil data pasien
    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public String getPoli() {
        return poli;
    }

    public int getHarga() {
        return harga;
    }

    // Method yang nantinya di-override oleh child class
    public void pembayaran() {
        System.out.println("Melakukan pembayaran pasien");
    }
}

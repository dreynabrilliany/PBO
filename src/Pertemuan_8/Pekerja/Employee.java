public class Employee {
    String nama;
    int gaji;

    // Constructor
    public Employee(String nama, int gaji) {
        this.nama = nama;
        this.gaji = gaji;
    }

    // Method untuk menampilkan data
    public void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Gaji: Rp" + gaji);
    }
}
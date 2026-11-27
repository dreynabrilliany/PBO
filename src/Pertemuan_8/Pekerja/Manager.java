public class Manager extends Employee {

    public Manager(String nama, int gaji) {
        super(nama, gaji);
    }

    public void bekerja() {
        System.out.println("Pekerjaan: Mengatur karyawan");
    }
}
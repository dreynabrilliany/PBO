public class Programmer extends Employee {

    public Programmer(String nama, int gaji) {
        super(nama, gaji);
    }

    public void bekerja() {
        System.out.println("Pekerjaan: Membuat program");
    }
}
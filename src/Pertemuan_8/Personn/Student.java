package Personn;
public class Student extends Person {
    String jurusan;

    public Student(String nama, int umur, String jurusan) {
        super(nama, umur);
        this.jurusan = jurusan;
    }

    public void tampilkanJurusan() {
        System.out.println("Jurusan: " + jurusan);
    }
}
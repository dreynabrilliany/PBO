package Personn;

public class Teacher extends Person {
    String mataPelajaran;

    public Teacher(String nama, int umur, String mataPelajaran) {
        super(nama, umur);
        this.mataPelajaran = mataPelajaran;
    }

    public void tampilkanPelajaran() {
        System.out.println("Mata Pelajaran: " + mataPelajaran);
    }
}
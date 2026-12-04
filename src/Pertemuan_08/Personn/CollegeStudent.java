package Personn;

public class CollegeStudent extends Student {
    String nim;

    public CollegeStudent(String nama, int umur, String jurusan, String nim) {
        super(nama, umur, jurusan);
        this.nim = nim;
    }

    public void tampilkanNim() {
        System.out.println("NIM: " + nim);
    }
}
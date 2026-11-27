package Personn;
public class Main {
    public static void main(String[] args) {

        CollegeStudent mahasiswa = new CollegeStudent(
            "Dreyna", 19, "Sistem Informasi", "20250803072"
        );

        Teacher guru = new Teacher(
            "Qori", 35, "Pemrograman berorientasi objek"
        );

        System.out.println("=== DATA MAHASISWA ===");
        mahasiswa.tampilkanData();
        mahasiswa.tampilkanJurusan();
        mahasiswa.tampilkanNim();

        System.out.println();

        System.out.println("=== DATA GURU ===");
        guru.tampilkanData();
        guru.tampilkanPelajaran();
    }
}
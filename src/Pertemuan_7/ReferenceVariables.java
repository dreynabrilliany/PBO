public class ReferenceVariables {
    static class Mahasiswa {
        String nama;
        int umur;
    }

    static void tampilkanData(Mahasiswa m) {
        System.out.println("Nama mahasiswa: " + m.nama);
        System.out.println("Umur mahasiswa: " + m.umur);
    }

    public static void main(String[] args) {
        Mahasiswa mahasiswa1 = new Mahasiswa();

        mahasiswa1.nama = "Audryna";
        mahasiswa1.umur = 19;

        System.out.println("Program dimulai");

        tampilkanData(mahasiswa1);

        System.out.println("Program selesai");
    }
}

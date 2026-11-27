public class CallingSequence {

    // Method ketiga
    static void method3() {
        System.out.println("Dokumen sedang dicetak");
        System.out.println("Dokumen selesai dicetak");
    }

    // Method kedua
    static void method2() {
        System.out.println("Memilih dokumen");

        // Memanggil method3
        method3();

        System.out.println("Kembali ke pemilihan dokumen");
    }

    // Method utama
    public static void main(String[] args) {
        System.out.println("Program dimulai");

        // Memanggil method2
        method2();

        System.out.println("Kembali ke Main");
        System.out.println("Program selesai");
    }
}
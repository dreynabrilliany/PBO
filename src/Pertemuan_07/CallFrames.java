public class CallFrames {

    // Method untuk menghitung luas
    static void hitungLuas(int panjang, int lebar) {
        int luas = panjang * lebar;

        System.out.println("Panjang: " + panjang + " cm");
        System.out.println("Lebar: " + lebar + " cm");
        System.out.println("Luas persegi panjang: " + luas + " cm2");
    }

    // Method utama
    public static void main(String[] args) {
        int panjang = 10;
        int lebar = 5;

        System.out.println("Program dimulai");

        hitungLuas(panjang, lebar);

        System.out.println("Program selesai");
    }
}

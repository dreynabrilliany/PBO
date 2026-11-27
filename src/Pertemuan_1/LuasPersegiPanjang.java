public class LuasPersegiPanjang {

    // Fungsi
    static double hitungLuas(double panjang, double lebar) {
        return panjang * lebar;
    }

    public static void main(String[] args) {

        double panjang = 20;   // nilai panjang
        double lebar = 10;     // nilai lebar
        double luas = hitungLuas(panjang, lebar);

        System.out.println("Panjang = " + panjang + ", Lebar = " + lebar);
        System.out.println("Luas Persegi Panjang = " + luas);
    }
}
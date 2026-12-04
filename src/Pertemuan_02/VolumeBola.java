import java.util.Scanner;

public class VolumeBola {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double r, t, volume;

        System.out.print("Masukkan jari-jari: ");
        r = input.nextDouble();

        System.out.print("Masukkan tinggi: ");
        t = input.nextDouble();

        volume = (4.0 / 3.0) * Math.PI * r * r * r;

        System.out.println("Hasilnya: " + volume);

        input.close();
    }
}
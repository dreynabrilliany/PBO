package BiayaParkirKendaraan;
public class Motor extends Kendaraan {

    // Constructor dengan tarif motor Rp2.000 per jam
    public Motor() {
        super("Motor", 2000);
    }

    // Override method hitungBiaya
    @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

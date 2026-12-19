package BiayaParkirKendaraan;
public class Mobil extends Kendaraan {

    // Constructor dengan tarif mobil Rp5.000 per jam
    public Mobil() {
        super("Mobil", 5000);
    }

    // Override method hitungBiaya
    @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

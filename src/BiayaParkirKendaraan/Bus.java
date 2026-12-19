package BiayaParkirKendaraan;
public class Bus extends Kendaraan {

    // Constructor dengan tarif bus Rp10.000 per jam
    public Bus() {
        super("Bus", 10000);
    }

    // Override method hitungBiaya
    @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}


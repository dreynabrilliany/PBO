package Pertemuan_10;
public class Herbivora extends Hewan {

    public Herbivora(String jenis, int umur, String habitat, String keunikan) {
        super(jenis, umur, habitat, keunikan);
    }

    @Override
    protected void makan() {
        System.out.println(getJenis() + " memakan tumbuhan.");
    }
}
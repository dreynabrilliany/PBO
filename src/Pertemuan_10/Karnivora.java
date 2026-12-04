package Pertemuan_10;
public class Karnivora extends Hewan {

    public Karnivora(String jenis, int umur, String habitat, String keunikan) {
        super(jenis, umur, habitat, keunikan);
    }

    @Override
    protected void makan() {
        System.out.println(getJenis() + " memakan daging.");
    }
}
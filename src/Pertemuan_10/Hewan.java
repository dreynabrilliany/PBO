package Pertemuan_10;
public class Hewan {
    private String jenis;
    protected int umur;
    private String habitat;
    protected String keunikan;

    // konstruktor
    public Hewan(String jenis, int umur, String habitat, String keunikan) {
        this.jenis = jenis;
        this.umur = umur;
        this.habitat = habitat;
        this.keunikan = keunikan;
    }

    // getter dan setter
    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public String getKeunikan() {
        return keunikan;
    }

    public void setKeunikan(String keunikan) {
        this.keunikan = keunikan;
    }

    // private method
    private void tampilkanKeunikan() {
        System.out.println("Keunikan: " + keunikan);
    }

    // public method
    public void tampilkanData() {
        System.out.println("Jenis: " + jenis);
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Habitat: " + habitat);
        tampilkanKeunikan();
    }

    // protected method
    protected void makan() {
        System.out.println("Hewan sedang makan.");
    }

    public void tampilkanAktivitas() {
        makan();
    }
}

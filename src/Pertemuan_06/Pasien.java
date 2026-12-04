public class Pasien {
    //Encapsulation
    private String nama;
    private int umur;
    private String poli;
    private String layanan;
    private int bpjs;
    private int harga;

    // Constructor
    public Pasien(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    // Setter
    public void setPoli(String poli) {
        this.poli = poli;
    }

    public void setLayanan(String layanan) {
        this.layanan = layanan;
    }

    public void setBpjs(int bpjs) {
        this.bpjs = bpjs;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public String getPoli() {
        return poli;
    }

    public String getLayanan() {
        return layanan;
    }

    public int getBpjs() {
        return bpjs;
    }

    public int getHarga() {
        return harga;
    }
}
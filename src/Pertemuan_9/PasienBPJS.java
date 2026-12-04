
public class PasienBPJS extends DataPasien {

    private String metodePembayaran;

    public PasienBPJS() {
        metodePembayaran = "BPJS";
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }
}

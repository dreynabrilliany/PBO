
public class PasienUmum extends DataPasien {

    private String metodePembayaran;

    public PasienUmum() {
        metodePembayaran = "Cash";
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }
}

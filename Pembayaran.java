public class Pembayaran {
    private String idPembayaran;
    private double jumlah;
    private String metode;
    private String status;

    public Pembayaran(String idPembayaran, double jumlah, String metode, String status) {
        this.idPembayaran = idPembayaran;
        this.jumlah = jumlah;
        this.metode = metode;
        this.status = status;
    }

    public void prosesBayar() {
        System.out.println("Memproses pembayaran sejumlah " + jumlah + " melalui " + metode);
    }
}

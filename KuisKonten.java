public class KuisKonten extends Konten {
    private int jumlahSoal;

    public KuisKonten(String idKonten, String judul, int jumlahSoal) {
        super(idKonten, judul);
        this.jumlahSoal = jumlahSoal;
    }

    @Override
    public void tampilkan() {
        System.out.println("Menampilkan kuis: " + getJudul() + " (" + jumlahSoal + " soal)");
    }
}

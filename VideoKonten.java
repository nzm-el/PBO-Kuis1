public class VideoKonten extends Konten {
    private int durasi;

    public VideoKonten(String idKonten, String judul, int durasi) {
        super(idKonten, judul);
        this.durasi = durasi;
    }

    @Override
    public void tampilkan() {
        System.out.println("Menampilkan video: " + getJudul() + " (Durasi: " + durasi + " menit)");
    }
}

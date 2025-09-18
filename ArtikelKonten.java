public class ArtikelKonten extends Konten {
    private int panjangText;

    public ArtikelKonten(String idKonten, String judul, int panjangText) {
        super(idKonten, judul);
        this.panjangText = panjangText;
    }

    @Override
    public void tampilkan() {
        System.out.println("Menampilkan artikel: " + getJudul() + " (" + panjangText + " kata)");
    }
}

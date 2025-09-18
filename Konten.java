public abstract class Konten {
    private String idKonten;
    private String judul;

    public Konten(String idKonten, String judul) {
        this.idKonten = idKonten;
        this.judul = judul;
    }

    public String getJudul() {
        return judul;
    }

    public abstract void tampilkan();
}

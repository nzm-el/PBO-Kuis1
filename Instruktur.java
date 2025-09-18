public class Instruktur extends User {
    public Instruktur(String id, String nama, String email) {
        super(id, nama, email);
    }

    public void buatKonten(Konten konten) {
        System.out.println(getNama() + " membuat konten: " + konten.getJudul());
    }
}

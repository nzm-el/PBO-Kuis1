public class Peserta extends User {
    public Peserta(String id, String nama, String email) {
        super(id, nama, email);
    }

    public void daftarKursus(Kursus kursus) {
        System.out.println(getNama() + " mendaftar pada kursus: " + kursus.getNamaKursus());
    }
}

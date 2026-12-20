package UAS;

public class Donatur {
    public String idDonatur;
    public String nama;
    public String jenis;
    public String kontak;

    public Donatur(String idDonatur, String nama, String jenis, String kontak) {
        this.idDonatur = idDonatur;
        this.nama = nama;
        this.jenis = jenis;
        this.kontak = kontak;
    }

    @Override
    public String toString() {
        return String.format("[%s] %-25s | %-12s | %s", idDonatur, nama, jenis, kontak);
    }
}
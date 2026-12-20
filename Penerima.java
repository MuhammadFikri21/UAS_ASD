package UAS;

public class Penerima {
    public String idPenerima;
    public String nama;
    public String titikTujuan;
    public int kebutuhanKg;

    public Penerima(String idPenerima, String nama, String titikTujuan, int kebutuhanKg) {
        this.idPenerima = idPenerima;
        this.nama = nama;
        this.titikTujuan = titikTujuan;
        this.kebutuhanKg = kebutuhanKg;
    }

    @Override
    public String toString() {
        return String.format("[%s] %-22s | Tujuan: %-16s | Kebutuhan: %d kg",
                idPenerima, nama, titikTujuan, kebutuhanKg);
    }
}
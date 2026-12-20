package UAS;

public class BarangDonasi {

    public String idBarang;
    public String nama;
    public String kategori;
    public int stokKg;
    public int sisaHariKedaluwarsa;
    public String idDonatur;

    public BarangDonasi(String idBarang, String nama, String kategori, int stokKg, int sisaHariKedaluwarsa, String idDonatur) {
        this.idBarang = idBarang;
        this.nama = nama;
        this.kategori = kategori;
        this.stokKg = stokKg;
        this.sisaHariKedaluwarsa = sisaHariKedaluwarsa;
        this.idDonatur = idDonatur;
    }

    @Override
    public String toString() {
        return String.format("[%s] %-22s | %-10s | %3d kg | Exp: %2d hari | Donatur: %s",
                idBarang, nama, kategori, stokKg, sisaHariKedaluwarsa, idDonatur);
    }
}

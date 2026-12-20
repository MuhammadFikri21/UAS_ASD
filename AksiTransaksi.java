package UAS;

public class AksiTransaksi {
    public String jenis;
    public String keterangan;
    public BarangDonasi barang;
    public Donatur donatur;
    public Relawan relawan;

    public AksiTransaksi(String jenis, String keterangan, BarangDonasi barang) {
        this.jenis = jenis;
        this.keterangan = keterangan;
        this.barang = barang;
    }

    public AksiTransaksi(String jenis, String keterangan, Donatur donatur) {
        this.jenis = jenis;
        this.keterangan = keterangan;
        this.donatur = donatur;
    }

    public AksiTransaksi(String jenis, String keterangan, Relawan relawan) {
        this.jenis = jenis;
        this.keterangan = keterangan;
        this.relawan = relawan;
    }

    @Override
    public String toString() {
        return jenis + " -> " + keterangan;
    }
}
package UAS;

public class Relawan {
    public String idRelawan;
    public String nama;
    public String armada;
    public int totalTugas;

    public Relawan(String idRelawan, String nama, String armada) {
        this.idRelawan = idRelawan;
        this.nama = nama;
        this.armada = armada;
        this.totalTugas = 0;
    }

    @Override
    public String toString() {
        return String.format("[%s] %-16s | Armada: %-10s | Tugas selesai: %d",
                idRelawan, nama, armada, totalTugas);
    }
}
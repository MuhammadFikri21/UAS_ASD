package UAS;

public class DonationLinkedList {

    public static class Node {

        public BarangDonasi data;
        public Node next;

        public Node(BarangDonasi data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;

    public DonationLinkedList() {
        this.head = null;
        this.tail = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public Node getHead() {
        return head;
    }

    public void insertDepan(BarangDonasi data) {
        Node baru = new Node(data);
        if (isEmpty()) {
            head = tail = baru;
        } else {
            baru.next = head;
            head = baru;
        }
    }

    public void insertBelakang(BarangDonasi data) {
        Node baru = new Node(data);
        if (isEmpty()) {
            head = tail = baru;
        } else {
            tail.next = baru;
            tail = baru;
        }
    }

    public BarangDonasi hapusById(String idBarang) {
        if (isEmpty()) {
            return null;
        }

        if (head.data.idBarang.equalsIgnoreCase(idBarang)) {
            BarangDonasi dihapus = head.data;
            if (head == tail) {
                head = tail = null;
            } else {
                head = head.next;
            }
            return dihapus;
        }

        Node bantu = head;
        while (bantu.next != null && !bantu.next.data.idBarang.equalsIgnoreCase(idBarang)) {
            bantu = bantu.next;
        }

        if (bantu.next == null) {
            return null;
        }

        BarangDonasi dihapus = bantu.next.data;
        if (bantu.next == tail) {
            tail = bantu;
        }
        bantu.next = bantu.next.next;
        return dihapus;
    }

    public BarangDonasi cari(String kataKunci) {
        Node bantu = head;
        String key = kataKunci.toLowerCase();
        while (bantu != null) {
            if (bantu.data.idBarang.toLowerCase().equals(key)
                    || bantu.data.nama.toLowerCase().contains(key)) {
                return bantu.data;
            }
            bantu = bantu.next;
        }
        return null;
    }

    public void tampil() {
        if (isEmpty()) {
            System.out.println("  Belum ada data barang donasi.");
            return;
        }
        System.out.println("+----+--------+------------------------+------------+----------+----------+---------+");
        System.out.printf("| %-2s | %-6s | %-22s | %-10s | %-8s | %-8s | %-7s |\n",
                "No", "ID", "Nama Barang", "Kategori", "Stok", "Exp", "Donatur");
        System.out.println("+----+--------+------------------------+------------+----------+----------+---------+");
        Node bantu = head;
        int no = 1;
        while (bantu != null) {
            BarangDonasi b = bantu.data;
            System.out.printf("| %-2d | %-6s | %-22s | %-10s | %-8s | %-8s | %-7s |\n",
                    no++,
                    b.idBarang,
                    b.nama,
                    b.kategori,
                    b.stokKg + " kg",
                    b.sisaHariKedaluwarsa + " hari",
                    b.idDonatur);
            bantu = bantu.next;
        }
        System.out.println("+----+--------+------------------------+------------+----------+----------+---------+");
    }

    public int totalStokRekursif() {
        return totalStokRekursif(head);
    }

    private int totalStokRekursif(Node n) {
        if (n == null) {
            return 0;
        }
        return n.data.stokKg + totalStokRekursif(n.next);
    }

    public int tampilHampirKedaluwarsaRekursif(int batasHari) {
        System.out.println("+--------+------------------------+------------+----------+----------+---------+");
        System.out.printf("| %-6s | %-22s | %-10s | %-8s | %-8s | %-7s |\n",
                "ID", "Nama Barang", "Kategori", "Stok", "Exp", "Donatur");
        System.out.println("+--------+------------------------+------------+----------+----------+---------+");

        Node sortedHead = kumpulkanTerurut(head, batasHari, null);
        int jumlah = cetakTerurutRekursif(sortedHead);

        if (jumlah == 0) {
            System.out.printf("| %-76s |\n", "Tidak ada barang yang hampir kedaluwarsa.");
        }
        System.out.println("+--------+------------------------+------------+----------+----------+---------+");
        return jumlah;
    }

    private Node kumpulkanTerurut(Node n, int batasHari, Node sortedHead) {
        if (n == null) {
            return sortedHead;
        }
        if (n.data.sisaHariKedaluwarsa <= batasHari) {
            sortedHead = insertUrutExp(sortedHead, n.data);
        }
        return kumpulkanTerurut(n.next, batasHari, sortedHead);
    }

    private Node insertUrutExp(Node sortedHead, BarangDonasi b) {
        if (sortedHead == null || b.sisaHariKedaluwarsa < sortedHead.data.sisaHariKedaluwarsa) {
            Node baru = new Node(b);
            baru.next = sortedHead;
            return baru;
        }
        sortedHead.next = insertUrutExp(sortedHead.next, b);
        return sortedHead;
    }

    private int cetakTerurutRekursif(Node n) {
        if (n == null) {
            return 0;
        }
        BarangDonasi b = n.data;
        System.out.printf("| %-6s | %-22s | %-10s | %-8s | %-8s | %-7s |\n",
                b.idBarang,
                b.nama,
                b.kategori,
                b.stokKg + " kg",
                b.sisaHariKedaluwarsa + " hari",
                b.idDonatur);
        return 1 + cetakTerurutRekursif(n.next);
    }

    private int tampilHampirKedaluwarsaRekursif(Node n, int batasHari) {
        if (n == null) {
            return 0;
        }
        int hitung = 0;
        if (n.data.sisaHariKedaluwarsa <= batasHari) {
            BarangDonasi b = n.data;
            System.out.printf("| %-6s | %-22s | %-10s | %-8s | %-8s | %-7s |\n",
                    b.idBarang,
                    b.nama,
                    b.kategori,
                    b.stokKg + " kg",
                    b.sisaHariKedaluwarsa + " hari",
                    b.idDonatur);
            hitung = 1;
        }
        return hitung + tampilHampirKedaluwarsaRekursif(n.next, batasHari);
    }

}

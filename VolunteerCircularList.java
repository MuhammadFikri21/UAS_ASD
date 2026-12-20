package UAS;

public class VolunteerCircularList {
    private static class Node {
        Relawan data;
        Node next;

        Node(Relawan data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;

    public VolunteerCircularList() {
        this.head = null;
        this.tail = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void insert(Relawan data) {
        Node baru = new Node(data);
        if (isEmpty()) {
            head = tail = baru;
            baru.next = baru;
        } else {
            tail.next = baru;
            tail = baru;
            tail.next = head;
        }
    }

    public Relawan hapus(String idRelawan) {
        if (isEmpty()) return null;

        if (head == tail) {
            if (head.data.idRelawan.equalsIgnoreCase(idRelawan)) {
                Relawan hapus = head.data;
                head = tail = null;
                return hapus;
            }
            return null;
        }

        if (head.data.idRelawan.equalsIgnoreCase(idRelawan)) {
            Relawan hapus = head.data;
            head = head.next;
            tail.next = head;
            return hapus;
        }

        Node bantu = head;
        do {
            if (bantu.next.data.idRelawan.equalsIgnoreCase(idRelawan)) {
                Relawan hapus = bantu.next.data;
                if (bantu.next == tail) {
                    tail = bantu;
                }
                bantu.next = bantu.next.next;
                tail.next = head;
                return hapus;
            }
            bantu = bantu.next;
        } while (bantu != head);

        return null;
    }

    public Relawan putarBerikutnya() {
        if (isEmpty()) return null;
        Relawan bertugas = head.data;
        bertugas.totalTugas++;
        tail = head;
        head = head.next;
        return bertugas;
    }

    public void tampil() {
        if (isEmpty()) {
            System.out.println("  Belum ada relawan terdaftar.");
            return;
        }
        System.out.println("+----+--------+------------------+------------+-------+--------------------+");
        System.out.printf("| %-2s | %-6s | %-16s | %-10s | %-5s | %-18s |\n",
                "No", "ID", "Nama Relawan", "Armada", "Tugas", "Status");
        System.out.println("+----+--------+------------------+------------+-------+--------------------+");
        Node bantu = head;
        int urutan = 1;
        do {
            Relawan r = bantu.data;
            String status = (bantu == head) ? "Giliran Berikutnya" : "Menunggu";
            System.out.printf("| %-2d | %-6s | %-16s | %-10s | %-5d | %-18s |\n",
                    urutan++,
                    r.idRelawan,
                    r.nama,
                    r.armada,
                    r.totalTugas,
                    status);
            bantu = bantu.next;
        } while (bantu != head);
        System.out.println("+----+--------+------------------+------------+-------+--------------------+");
    }
}
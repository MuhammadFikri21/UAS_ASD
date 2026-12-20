package UAS;

public class RecipientQueue {
    private Penerima[] data;
    private int front;
    private int rear;
    private int count;

    public RecipientQueue(int kapasitas) {
        this.data = new Penerima[kapasitas];
        this.front = 0;
        this.rear = -1;
        this.count = 0;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == data.length;
    }

    public boolean enqueue(Penerima p) {
        if (isFull()) {
            System.out.println("  [Queue penuh] Antrean penerima sudah mencapai kapasitas maksimum.");
            return false;
        }
        rear = (rear + 1) % data.length;
        data[rear] = p;
        count++;
        return true;
    }

    public Penerima dequeue() {
        if (isEmpty()) return null;
        Penerima p = data[front];
        front = (front + 1) % data.length;
        count--;
        return p;
    }

    public Penerima peek() {
        if (isEmpty()) return null;
        return data[front];
    }

    public void clear() {
        front = 0;
        rear = -1;
        count = 0;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("  Antrean penerima saat ini kosong.");
            return;
        }
        System.out.println("+----+--------+------------------------+------------------+-----------+");
        System.out.printf("| %-2s | %-6s | %-22s | %-16s | %-9s |\n",
                "No", "ID", "Nama Penerima", "Titik Tujuan", "Kebutuhan");
        System.out.println("+----+--------+------------------------+------------------+-----------+");
        for (int i = 0; i < count; i++) {
            Penerima p = data[(front + i) % data.length];
            System.out.printf("| %-2d | %-6s | %-22s | %-16s | %-9s |\n",
                    (i + 1),
                    p.idPenerima,
                    p.nama,
                    p.titikTujuan,
                    p.kebutuhanKg + " kg");
        }
        System.out.println("+----+--------+------------------------+------------------+-----------+");
    }
}
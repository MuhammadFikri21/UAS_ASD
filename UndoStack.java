package UAS;

public class UndoStack {
    private AksiTransaksi[] data;
    private int top;

    public UndoStack(int kapasitas) {
        this.data = new AksiTransaksi[kapasitas];
        this.top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == data.length - 1;
    }

    public boolean push(AksiTransaksi aksi) {
        if (isFull()) {
            System.out.println("  [Stack Undo penuh] Riwayat terlama tidak dapat ditambahkan.");
            return false;
        }
        data[++top] = aksi;
        return true;
    }

    public AksiTransaksi pop() {
        if (isEmpty()) return null;
        return data[top--];
    }

    public AksiTransaksi peek() {
        if (isEmpty()) return null;
        return data[top];
    }

    public void clear() {
        top = -1;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("  (Riwayat aksi kosong)");
            return;
        }
        System.out.println("  [ATAS / TERBARU]");
        for (int i = top; i >= 0; i--) {
            System.out.printf("  %d. %s%n", (top - i + 1), data[i]);
        }
        System.out.println("  [DASAR / TERLAMA]");
    }
}
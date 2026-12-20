package UAS;

public class DonorBST {
    private static class Node {
        Donatur data;
        Node left, right;

        Node(Donatur data) {
            this.data = data;
        }
    }

    private Node root;

    public DonorBST() {
        this.root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void insert(Donatur d) {
        root = insertRec(root, d);
    }

    private Node insertRec(Node n, Donatur d) {
        if (n == null) return new Node(d);
        int cmp = d.idDonatur.compareToIgnoreCase(n.data.idDonatur);
        if (cmp < 0) {
            n.left = insertRec(n.left, d);
        } else if (cmp > 0) {
            n.right = insertRec(n.right, d);
        }
        return n;
    }

    public Donatur search(String idDonatur) {
        Node n = root;
        while (n != null) {
            int cmp = idDonatur.compareToIgnoreCase(n.data.idDonatur);
            if (cmp == 0) return n.data;
            n = (cmp < 0) ? n.left : n.right;
        }
        return null;
    }

    public boolean delete(String idDonatur) {
        if (search(idDonatur) == null) return false;
        root = deleteRec(root, idDonatur);
        return true;
    }

    private Node deleteRec(Node n, String id) {
        if (n == null) return null;
        int cmp = id.compareToIgnoreCase(n.data.idDonatur);
        if (cmp < 0) {
            n.left = deleteRec(n.left, id);
        } else if (cmp > 0) {
            n.right = deleteRec(n.right, id);
        } else {
            if (n.left == null) return n.right;
            if (n.right == null) return n.left;
            Node successor = minNode(n.right);
            n.data = successor.data;
            n.right = deleteRec(n.right, successor.data.idDonatur);
        }
        return n;
    }

    private Node minNode(Node n) {
        while (n.left != null) n = n.left;
        return n;
    }

    public Donatur min() {
        if (isEmpty()) return null;
        return minNode(root).data;
    }

    public Donatur max() {
        if (isEmpty()) return null;
        Node n = root;
        while (n.right != null) n = n.right;
        return n.data;
    }

    private void cetakHeaderTabel() {
        System.out.println("+--------+--------------------------+--------------+-------------+");
        System.out.printf("| %-6s | %-24s | %-12s | %-11s |\n",
                "ID", "Nama Donatur", "Jenis", "Kontak");
        System.out.println("+--------+--------------------------+--------------+-------------+");
    }

    private void cetakBaris(Donatur d) {
        System.out.printf("| %-6s | %-24s | %-12s | %-11s |\n",
                d.idDonatur, d.nama, d.jenis, d.kontak);
    }

    private void cetakFooterTabel() {
        System.out.println("+--------+--------------------------+--------------+-------------+");
    }

    public void inorder() {
        if (isEmpty()) {
            System.out.println("  Data donatur kosong.");
            return;
        }
        cetakHeaderTabel();
        inorderRec(root);
        cetakFooterTabel();
    }

    private void inorderRec(Node n) {
        if (n == null) return;
        inorderRec(n.left);
        cetakBaris(n.data);
        inorderRec(n.right);
    }

    public void preorder() {
        if (isEmpty()) {
            System.out.println("  Data donatur kosong.");
            return;
        }
        cetakHeaderTabel();
        preorderRec(root);
        cetakFooterTabel();
    }

    private void preorderRec(Node n) {
        if (n == null) return;
        cetakBaris(n.data);
        preorderRec(n.left);
        preorderRec(n.right);
    }

    public void postorder() {
        if (isEmpty()) {
            System.out.println("  Data donatur kosong.");
            return;
        }
        cetakHeaderTabel();
        postorderRec(root);
        cetakFooterTabel();
    }

    private void postorderRec(Node n) {
        if (n == null) return;
        postorderRec(n.left);
        postorderRec(n.right);
        cetakBaris(n.data);
    }
}
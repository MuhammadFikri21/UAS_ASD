package UAS;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class DistributionGraph {
    private final String[] namaSimpul;
    private final List<List<int[]>> adj;

    public DistributionGraph(String[] namaSimpul) {
        this.namaSimpul = namaSimpul;
        this.adj = new ArrayList<>();
        for (int i = 0; i < namaSimpul.length; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public String[] getNamaSimpul() {
        return namaSimpul;
    }

    public int cariIndeks(String nama) {
        for (int i = 0; i < namaSimpul.length; i++) {
            if (namaSimpul[i].equalsIgnoreCase(nama.trim())) return i;
        }
        return -1;
    }

    public void addEdge(String a, String b, int jarakKm) {
        int u = cariIndeks(a);
        int v = cariIndeks(b);
        if (u == -1 || v == -1) return;
        adj.get(u).add(new int[]{v, jarakKm});
        adj.get(v).add(new int[]{u, jarakKm});
    }

    public void tampilAdjacencyList() {
        for (int i = 0; i < namaSimpul.length; i++) {
            System.out.printf("  %-18s -> ", namaSimpul[i]);
            for (int[] e : adj.get(i)) {
                System.out.printf("%s(%d km)  ", namaSimpul[e[0]], e[1]);
            }
            System.out.println();
        }
    }

    public List<String> bfs(String mulai) {
        List<String> hasil = new ArrayList<>();
        int s = cariIndeks(mulai);
        if (s == -1) return hasil;

        boolean[] visited = new boolean[namaSimpul.length];
        int[] queue = new int[namaSimpul.length];
        int front = 0, rear = 0;

        visited[s] = true;
        queue[rear++] = s;

        while (front < rear) {
            int u = queue[front++];
            hasil.add(namaSimpul[u]);
            for (int[] e : adj.get(u)) {
                if (!visited[e[0]]) {
                    visited[e[0]] = true;
                    queue[rear++] = e[0];
                }
            }
        }
        return hasil;
    }

    public List<String> dfs(String mulai) {
        List<String> hasil = new ArrayList<>();
        int s = cariIndeks(mulai);
        if (s == -1) return hasil;

        boolean[] visited = new boolean[namaSimpul.length];
        dfsRec(s, visited, hasil);
        return hasil;
    }

    private void dfsRec(int u, boolean[] visited, List<String> hasil) {
        visited[u] = true;
        hasil.add(namaSimpul[u]);
        for (int[] e : adj.get(u)) {
            if (!visited[e[0]]) {
                dfsRec(e[0], visited, hasil);
            }
        }
    }

    public boolean isTerhubung() {
        if (namaSimpul.length == 0) return true;
        return bfs(namaSimpul[0]).size() == namaSimpul.length;
    }

    public void cariRuteTerpendek(String asal, String tujuan) {
        int s = cariIndeks(asal);
        int t = cariIndeks(tujuan);
        if (s == -1 || t == -1) {
            System.out.println("  Titik asal atau tujuan tidak ditemukan.");
            return;
        }

        int n = namaSimpul.length;
        int INF = 1_000_000;
        int[] jarak = new int[n];
        int[] prev = new int[n];
        boolean[] selesai = new boolean[n];

        Arrays.fill(jarak, INF);
        Arrays.fill(prev, -1);
        jarak[s] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{s, 0});

        while (!pq.isEmpty()) {
            int u = pq.poll()[0];
            if (selesai[u]) continue;
            selesai[u] = true;

            for (int[] e : adj.get(u)) {
                int v = e[0];
                int w = e[1];
                if (jarak[u] + w < jarak[v]) {
                    jarak[v] = jarak[u] + w;
                    prev[v] = u;
                    pq.offer(new int[]{v, jarak[v]});
                }
            }
        }

        if (jarak[t] >= INF) {
            System.out.println("  Tidak ada rute dari " + asal + " ke " + tujuan + " (graf tak terhubung).");
            return;
        }

        List<String> rute = new ArrayList<>();
        for (int curr = t; curr != -1; curr = prev[curr]) {
            rute.add(0, namaSimpul[curr]);
        }
        System.out.println("  Rute terpendek: " + String.join(" -> ", rute));
        System.out.println("  Total jarak   : " + jarak[t] + " km");
    }
}
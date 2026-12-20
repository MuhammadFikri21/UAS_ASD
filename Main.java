package UAS;

import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final DonationLinkedList daftarBarang = new DonationLinkedList();
    private static final VolunteerCircularList daftarRelawan = new VolunteerCircularList();
    private static final UndoStack riwayatUndo = new UndoStack(20);
    private static final RecipientQueue antreanPenerima = new RecipientQueue(20);
    private static final DonorBST bstDonatur = new DonorBST();
    private static DistributionGraph petaDistribusi;

    private static int autoBarang = 21;
    private static int autoPenerima = 5;

    public static void main(String[] args) {
        initDataAwal();

        int pilihan;
        do {
            tampilMenu();
            pilihan = bacaInt("Pilih menu (0-8): ");
            System.out.println();

            switch (pilihan) {
                case 1:
                    menuBarang();
                    break;
                case 2:
                    menuRekursi();
                    break;
                case 3:
                    menuAntreanPenerima();
                    break;
                case 4:
                    menuRelawan();
                    break;
                case 5:
                    menuDonaturBST();
                    break;
                case 6:
                    menuGrafRute();
                    break;
                case 7:
                    prosesDistribusiTerpadu();
                    break;
                case 8:
                    menuUndo();
                    break;
                case 0:
                    System.out.println("Keluar dari program.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);
    }

    private static void tampilMenu() {
        System.out.println("\n==========================================================");
        System.out.println("       SiLumbung - Bank Pangan & Distribusi Donasi        ");
        System.out.println("==========================================================");
        System.out.println("1. Data Barang Donasi");
        System.out.println("2. Laporan Stok & Kedaluwarsa");
        System.out.println("3. Antrean Penerima");
        System.out.println("4. Giliran Relawan");
        System.out.println("5. Data Donatur");
        System.out.println("6. Peta & Rute Distribusi");
        System.out.println("7. Proses Pengiriman Terpadu");
        System.out.println("8. Riwayat & Undo Aksi");
        System.out.println("0. Keluar");
        System.out.println("==========================================================");
    }

    private static void menuBarang() {
        int p;
        do {
            System.out.println("--- MENU BARANG DONASI ---");
            System.out.println("1. Tampilkan semua barang");
            System.out.println("2. Tambah barang di depan");
            System.out.println("3. Tambah barang di belakang");
            System.out.println("4. Cari barang");
            System.out.println("5. Hapus barang berdasarkan ID");
            System.out.println("0. Kembali");
            p = bacaInt("Pilih: ");

            switch (p) {
                case 1:
                    daftarBarang.tampil();
                    break;
                case 2:
                case 3:
                    String id = String.format("BRG%03d", autoBarang++);
                    System.out.print("Nama barang: ");
                    String nama = sc.nextLine();
                    System.out.print("Kategori (Sembako/Segar/SiapSaji): ");
                    String kat = sc.nextLine();
                    int stok = bacaInt("Stok (kg): ");
                    int exp = bacaInt("Sisa hari kedaluwarsa: ");
                    System.out.print("ID Donatur (mis. DNR01): ");
                    String idD = sc.nextLine().toUpperCase();

                    BarangDonasi b = new BarangDonasi(id, nama, kat, stok, exp, idD);
                    if (p == 2) {
                        daftarBarang.insertDepan(b);
                    } else {
                        daftarBarang.insertBelakang(b);
                    }
                    riwayatUndo.push(new AksiTransaksi("TAMBAH_BARANG", "Tambah " + b.idBarang + " (" + b.nama + ")", b));
                    System.out.println("Berhasil ditambahkan: " + b);
                    break;
                case 4:
                    System.out.print("Masukkan ID atau nama barang: ");
                    BarangDonasi hasil = daftarBarang.cari(sc.nextLine());
                    System.out.println(hasil != null ? "Ditemukan: " + hasil : "Barang tidak ditemukan.");
                    break;
                case 5:
                    System.out.print("Masukkan ID barang yang dihapus: ");
                    BarangDonasi hapus = daftarBarang.hapusById(sc.nextLine());
                    if (hapus != null) {
                        riwayatUndo.push(new AksiTransaksi("HAPUS_BARANG", "Hapus " + hapus.idBarang + " (" + hapus.nama + ")", hapus));
                        System.out.println("Dihapus: " + hapus);
                    } else {
                        System.out.println("Barang tidak ditemukan.");
                    }
                    break;
                case 0:
                    System.out.println("Kembali ke menu utama.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
                    break;
            }
            if (p != 0) {
                System.out.println();
            }
        } while (p != 0);
    }

    private static void menuRekursi() {
        int p;
        do {
            System.out.println("--- LAPORAN STOK & KEDALUWARSA ---");
            System.out.println("1. Lihat total seluruh stok pangan");
            System.out.println("2. Cek barang hampir kedaluwarsa");
            System.out.println("0. Kembali");
            p = bacaInt("Pilih: ");

            switch (p) {
                case 1:
                    int totalKg = daftarBarang.totalStokRekursif();
                    System.out.println("Total seluruh stok pangan: " + totalKg + " kg");
                    break;
                case 2:
                    int batas = bacaInt("Tampilkan barang dengan sisa kedaluwarsa <= berapa hari? ");
                    int jumlah = daftarBarang.tampilHampirKedaluwarsaRekursif(batas);
                    System.out.println("Jumlah item hampir kedaluwarsa: " + jumlah + " item");
                    break;
                case 0:
                    System.out.println("Kembali ke menu utama.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
                    break;
            }
            if (p != 0) {
                System.out.println();
            }
        } while (p != 0);
    }

    private static void menuAntreanPenerima() {
        int p;
        do {
            System.out.println("--- ANTREAN PENERIMA BANTUAN ---");
            System.out.println("1. Tampilkan antrean");
            System.out.println("2. Daftarkan penerima ke antrean");
            System.out.println("3. Panggil penerima terdepan");
            System.out.println("4. Lihat penerima terdepan");
            System.out.println("5. Kosongkan antrean");
            System.out.println("0. Kembali");
            p = bacaInt("Pilih: ");

            switch (p) {
                case 1:
                    antreanPenerima.print();
                    break;
                case 2:
                    String id = String.format("PNR%03d", autoPenerima++);
                    System.out.print("Nama penerima/dapur umum: ");
                    String nama = sc.nextLine();
                    System.out.println("Titik tersedia: " + String.join(", ", petaDistribusi.getNamaSimpul()));
                    System.out.print("Titik tujuan: ");
                    String titik = sc.nextLine();
                    int kg = bacaInt("Kebutuhan (kg): ");
                    Penerima pen = new Penerima(id, nama, titik, kg);
                    if (antreanPenerima.enqueue(pen)) {
                        System.out.println("Masuk antrean: " + pen);
                    }
                    break;
                case 3:
                    Penerima keluar = antreanPenerima.dequeue();
                    System.out.println(keluar != null ? "Dipanggil: " + keluar : "Antrean kosong.");
                    break;
                case 4:
                    Penerima depan = antreanPenerima.peek();
                    System.out.println(depan != null ? "Terdepan: " + depan : "Antrean kosong.");
                    break;
                case 5:
                    antreanPenerima.clear();
                    System.out.println("Antrean telah dikosongkan.");
                    break;
                case 0:
                    System.out.println("Kembali ke menu utama.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
                    break;
            }
            if (p != 0) {
                System.out.println();
            }
        } while (p != 0);
    }

    private static void menuRelawan() {
        int p;
        do {
            System.out.println("--- GILIRAN RELAWAN PENGANTAR ---");
            System.out.println("1. Tampilkan rotasi relawan");
            System.out.println("2. Tambah relawan");
            System.out.println("3. Putar & tugaskan relawan berikutnya");
            System.out.println("4. Hapus relawan");
            System.out.println("0. Kembali");
            p = bacaInt("Pilih: ");

            switch (p) {
                case 1:
                    daftarRelawan.tampil();
                    break;
                case 2:
                    System.out.print("ID Relawan: ");
                    String id = sc.nextLine().toUpperCase();
                    System.out.print("Nama Relawan: ");
                    String nama = sc.nextLine();
                    System.out.print("Armada: ");
                    String armada = sc.nextLine();
                    daftarRelawan.insert(new Relawan(id, nama, armada));
                    System.out.println("Relawan ditambahkan.");
                    break;
                case 3:
                    Relawan r = daftarRelawan.putarBerikutnya();
                    if (r != null) {
                        riwayatUndo.push(new AksiTransaksi("TUGAS_RELAWAN", "Tugaskan " + r.nama, r));
                        System.out.println("Bertugas sekarang: " + r);
                    } else {
                        System.out.println("Belum ada relawan.");
                    }
                    break;
                case 4:
                    System.out.print("ID Relawan yang dihapus: ");
                    Relawan h = daftarRelawan.hapus(sc.nextLine());
                    System.out.println(h != null ? "Dihapus: " + h : "Relawan tidak ditemukan.");
                    break;
                case 0:
                    System.out.println("Kembali ke menu utama.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
                    break;
            }
            if (p != 0) {
                System.out.println();
            }
        } while (p != 0);
    }

    private static void menuDonaturBST() {
        int p;
        do {
            System.out.println("--- DATA DONATUR ---");
            System.out.println("1. Tampilkan Inorder (terurut ID)");
            System.out.println("2. Tampilkan Preorder");
            System.out.println("3. Tampilkan Postorder");
            System.out.println("4. Cari Donatur berdasarkan ID");
            System.out.println("5. Tambah Donatur");
            System.out.println("6. Hapus Donatur");
            System.out.println("7. Min & Max ID Donatur");
            System.out.println("0. Kembali");
            p = bacaInt("Pilih: ");

            switch (p) {
                case 1:
                    bstDonatur.inorder();
                    break;
                case 2:
                    bstDonatur.preorder();
                    break;
                case 3:
                    bstDonatur.postorder();
                    break;
                case 4:
                    System.out.print("Masukkan ID Donatur (mis. DNR01): ");
                    Donatur d = bstDonatur.search(sc.nextLine());
                    System.out.println(d != null ? "Ditemukan: " + d : "Donatur tidak ditemukan.");
                    break;
                case 5:
                    System.out.print("ID Donatur (mis. DNR01): ");
                    String id = sc.nextLine().toUpperCase();
                    System.out.print("Nama Donatur: ");
                    String nama = sc.nextLine();
                    System.out.print("Jenis (Restoran/Supermarket/Individu): ");
                    String jenis = sc.nextLine();
                    System.out.print("Kontak: ");
                    String kontak = sc.nextLine();
                    Donatur donBaru = new Donatur(id, nama, jenis, kontak);
                    bstDonatur.insert(donBaru);
                    riwayatUndo.push(new AksiTransaksi("TAMBAH_DONATUR", "Tambah donatur " + id, donBaru));
                    System.out.println("Donatur ditambahkan.");
                    break;
                case 6:
                    System.out.print("ID Donatur yang dihapus: ");
                    String idHapus = sc.nextLine();
                    System.out.println(bstDonatur.delete(idHapus)
                            ? "Donatur " + idHapus.toUpperCase() + " berhasil dihapus."
                            : "Donatur tidak ditemukan.");
                    break;
                case 7:
                    System.out.println("Min: " + bstDonatur.min());
                    System.out.println("Max: " + bstDonatur.max());
                    break;
                case 0:
                    System.out.println("Kembali ke menu utama.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
                    break;
            }
            if (p != 0) {
                System.out.println();
            }
        } while (p != 0);
    }

    private static void menuGrafRute() {
        int p;
        do {
            System.out.println("--- PETA & RUTE DISTRIBUSI ---");
            System.out.println("1. Tampilkan daftar jalur");
            System.out.println("2. Penelusuran BFS dari Gudang_Pusat");
            System.out.println("3. Penelusuran DFS dari Gudang_Pusat");
            System.out.println("4. Cek keterhubungan peta");
            System.out.println("5. Cari rute terpendek");
            System.out.println("0. Kembali");
            p = bacaInt("Pilih: ");

            switch (p) {
                case 1:
                    petaDistribusi.tampilAdjacencyList();
                    break;
                case 2:
                    System.out.println("BFS: " + String.join(" -> ", petaDistribusi.bfs("Gudang_Pusat")));
                    break;
                case 3:
                    System.out.println("DFS: " + String.join(" -> ", petaDistribusi.dfs("Gudang_Pusat")));
                    break;
                case 4:
                    System.out.println("Status peta: " + (petaDistribusi.isTerhubung() ? "TERHUBUNG" : "TIDAK TERHUBUNG"));
                    break;
                case 5:
                    System.out.println("Titik tersedia: " + String.join(", ", petaDistribusi.getNamaSimpul()));
                    System.out.print("Titik asal  : ");
                    String asal = sc.nextLine();
                    System.out.print("Titik tujuan: ");
                    String tujuan = sc.nextLine();
                    petaDistribusi.cariRuteTerpendek(asal, tujuan);
                    break;
                case 0:
                    System.out.println("Kembali ke menu utama.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
                    break;
            }
            if (p != 0) {
                System.out.println();
            }
        } while (p != 0);
    }
    
    private static void prosesDistribusiTerpadu() {
        System.out.println("--- PROSES 1 PENGIRIMAN TERPADU ---");
        Penerima pen = antreanPenerima.dequeue();
        if (pen == null) {
            System.out.println("  Tidak ada penerima di antrean.");
            return;
        }
        Relawan rel = daftarRelawan.putarBerikutnya();
        if (rel == null) {
            System.out.println("  Tidak ada relawan yang tersedia.");
            antreanPenerima.enqueue(pen);
            return;
        }

        System.out.println("  Penerima dilayani : " + pen);
        System.out.println("  Relawan bertugas  : " + rel.nama + " (" + rel.armada + ")");
        petaDistribusi.cariRuteTerpendek("Gudang_Pusat", pen.titikTujuan);
        riwayatUndo.push(new AksiTransaksi("TUGAS_RELAWAN", "Kirim ke " + pen.nama + " oleh " + rel.nama, rel));
    }

    private static void menuUndo() {
        int p;
        do {
            System.out.println("--- RIWAYAT & UNDO AKSI ---");
            System.out.println("1. Lihat riwayat aksi");
            System.out.println("2. Batalkan aksi terakhir");
            System.out.println("3. Lihat aksi teratas");
            System.out.println("4. Kosongkan riwayat");
            System.out.println("0. Kembali");
            p = bacaInt("Pilih: ");

            switch (p) {
                case 1:
                    riwayatUndo.print();
                    break;
                case 2:
                    AksiTransaksi aksi = riwayatUndo.pop();
                    if (aksi == null) {
                        System.out.println("Tidak ada aksi untuk dibatalkan.");
                        break;
                    }
                    switch (aksi.jenis) {
                        case "TAMBAH_BARANG":
                            daftarBarang.hapusById(aksi.barang.idBarang);
                            break;
                        case "HAPUS_BARANG":
                            daftarBarang.insertBelakang(aksi.barang);
                            break;
                        case "TAMBAH_DONATUR":
                            bstDonatur.delete(aksi.donatur.idDonatur);
                            break;
                        case "TUGAS_RELAWAN":
                            if (aksi.relawan.totalTugas > 0) {
                                aksi.relawan.totalTugas--;
                            }
                            break;
                    }
                    System.out.println("Berhasil dibatalkan: " + aksi);
                    break;
                case 3:
                    AksiTransaksi top = riwayatUndo.peek();
                    System.out.println(top != null ? "Aksi terakhir: " + top : "Riwayat kosong.");
                    break;
                case 4:
                    riwayatUndo.clear();
                    System.out.println("Riwayat undo dikosongkan.");
                    break;
                case 0:
                    System.out.println("Kembali ke menu utama.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
                    break;
            }
            if (p != 0) {
                System.out.println();
            }
        } while (p != 0);
    }

    private static int bacaInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("  Masukkan angka yang valid.");
            }
        }
    }

    private static void initDataAwal() {
        bstDonatur.insert(new Donatur("DNR05", "Resto Barokah", "Restoran", "0812-1005"));
        bstDonatur.insert(new Donatur("DNR02", "Supermarket Hemat", "Supermarket", "0812-1002"));
        bstDonatur.insert(new Donatur("DNR08", "Katering Melati", "Katering", "0812-1008"));
        bstDonatur.insert(new Donatur("DNR01", "Toko Roti Ceria", "Bakery", "0812-1001"));
        bstDonatur.insert(new Donatur("DNR03", "Pasar Segar Mart", "Supermarket", "0812-1003"));
        bstDonatur.insert(new Donatur("DNR06", "Hotel Mulia", "Hotel", "0812-1006"));
        bstDonatur.insert(new Donatur("DNR09", "Hamba Allah", "Individu", "0812-1009"));
        bstDonatur.insert(new Donatur("DNR04", "Warung Nusantara", "Restoran", "0812-1004"));
        bstDonatur.insert(new Donatur("DNR07", "Gudang Bulog Mitra", "Instansi", "0812-1007"));

        daftarBarang.insertBelakang(new BarangDonasi("BRG001", "Beras Medium", "Sembako", 50, 90, "DNR07"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG002", "Roti Tawar", "SiapSaji", 10, 2, "DNR01"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG003", "Telur Ayam", "Segar", 15, 7, "DNR02"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG004", "Minyak Goreng", "Sembako", 25, 120, "DNR03"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG005", "Nasi Kotak", "SiapSaji", 20, 1, "DNR05"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG006", "Sayur Bayam", "Segar", 8, 2, "DNR03"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG007", "Gula Pasir", "Sembako", 30, 180, "DNR07"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG008", "Susu UHT", "Sembako", 18, 45, "DNR02"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG009", "Ayam Potong", "Segar", 12, 3, "DNR04"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG010", "Mie Instan", "Sembako", 40, 150, "DNR09"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG011", "Buah Pisang", "Segar", 14, 3, "DNR02"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG012", "Tepung Terigu", "Sembako", 22, 100, "DNR07"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG013", "Lauk Rendang Pack", "SiapSaji", 9, 2, "DNR06"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG014", "Wortel & Kentang", "Segar", 16, 6, "DNR03"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG015", "Sarden Kaleng", "Sembako", 20, 200, "DNR09"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG016", "Kue Basah", "SiapSaji", 6, 1, "DNR01"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG017", "Tahu & Tempe", "Segar", 11, 2, "DNR04"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG018", "Beras Premium", "Sembako", 35, 90, "DNR06"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG019", "Kacang Hijau", "Sembako", 12, 110, "DNR08"));
        daftarBarang.insertBelakang(new BarangDonasi("BRG020", "Sup Sayur Pack", "SiapSaji", 10, 1, "DNR08"));

        daftarRelawan.insert(new Relawan("RLW01", "Andi", "Motor"));
        daftarRelawan.insert(new Relawan("RLW02", "Budi", "Pickup"));
        daftarRelawan.insert(new Relawan("RLW03", "Citra", "Mobil Box"));
        daftarRelawan.insert(new Relawan("RLW04", "Dina", "Motor"));

        antreanPenerima.enqueue(new Penerima("PNR001", "Dapur Umum Al-Ikhlas", "Masjid_AlIkhlas", 20));
        antreanPenerima.enqueue(new Penerima("PNR002", "Panti Asuhan Harapan", "Panti_Harapan", 35));
        antreanPenerima.enqueue(new Penerima("PNR003", "Posko Warga Utara", "Posko_Utara", 25));
        antreanPenerima.enqueue(new Penerima("PNR004", "Komunitas Lansia", "Balai_RW05", 15));

        String[] simpul = {
            "Gudang_Pusat", "Masjid_AlIkhlas", "Pasar_Sentra", "Panti_Harapan",
            "Posko_Utara", "Balai_RW05", "Dapur_Selatan", "Kecamatan_Timur"
        };
        petaDistribusi = new DistributionGraph(simpul);
        petaDistribusi.addEdge("Gudang_Pusat", "Masjid_AlIkhlas", 4);
        petaDistribusi.addEdge("Gudang_Pusat", "Pasar_Sentra", 3);
        petaDistribusi.addEdge("Gudang_Pusat", "Balai_RW05", 6);
        petaDistribusi.addEdge("Masjid_AlIkhlas", "Posko_Utara", 5);
        petaDistribusi.addEdge("Masjid_AlIkhlas", "Panti_Harapan", 7);
        petaDistribusi.addEdge("Pasar_Sentra", "Panti_Harapan", 4);
        petaDistribusi.addEdge("Pasar_Sentra", "Dapur_Selatan", 5);
        petaDistribusi.addEdge("Balai_RW05", "Dapur_Selatan", 3);
        petaDistribusi.addEdge("Balai_RW05", "Kecamatan_Timur", 8);
        petaDistribusi.addEdge("Posko_Utara", "Panti_Harapan", 2);
        petaDistribusi.addEdge("Posko_Utara", "Kecamatan_Timur", 6);
        petaDistribusi.addEdge("Panti_Harapan", "Kecamatan_Timur", 4);
        petaDistribusi.addEdge("Dapur_Selatan", "Kecamatan_Timur", 5);
    }
}

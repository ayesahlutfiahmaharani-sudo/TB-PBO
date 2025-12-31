import java.util.*;
import java.time.LocalDate;

class Produk {
    private int id;
    private String nama;
    private int stok;
    private int harga;

    public Produk(int id, String nama, int stok, int harga) {
        this.id = id;
        this.nama = nama;
        this.stok = stok;
        this.harga = harga;
    }
    public int getId() { return id; }
    public String getNama() { return nama; }
    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }
    public int getHarga() { return harga; }
}

class ItemTransaksi {
    public Produk produk;
    public int jumlah;
    public ItemTransaksi(Produk produk, int jumlah) {
        this.produk = produk;
        this.jumlah = jumlah;
    }
    public int subtotal() {
        return produk.getHarga() * jumlah;
    }
}
class MaharaniFashionApp {
    static Scanner input = new Scanner(System.in);
    static List<Produk> daftarProduk = new ArrayList<>();
    static List<List<ItemTransaksi>> riwayatTransaksi = new ArrayList<>();
    static List<LocalDate> tanggalTransaksi = new ArrayList<>();

    public static void main(String[] args) {
        initProduk();
        menuUtama();
    }
    static void initProduk() {
        daftarProduk.add(new Produk(1, "Kemeja Pria", 20, 150000));
        daftarProduk.add(new Produk(2, "Celana Pria", 15, 175000));
        daftarProduk.add(new Produk(3, "Atasan Pria", 25, 120000));
        daftarProduk.add(new Produk(4, "Kemeja Wanita", 30, 160000));
        daftarProduk.add(new Produk(5, "Celana Wanita", 18, 170000));
        daftarProduk.add(new Produk(6, "Rok Wanita", 22, 140000));
        daftarProduk.add(new Produk(7, "Dress", 12, 220000));
        daftarProduk.add(new Produk(8, "Kardigan Wanita", 10, 200000));
        daftarProduk.add(new Produk(9, "Atasan Wanita", 28, 130000));
    }
    static void menuUtama() {
        while (true) {
            System.out.println("\n===  MAHARANI FASHION ===");
            System.out.println("1. Tambah Transaksi");
            System.out.println("2. Lihat Transaksi");
            System.out.println("3. Hapus Transaksi");
            System.out.println("4. Lihat Stok");
            System.out.println("5. Laporan Penjualan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            int pilih = input.nextInt();

            switch (pilih) {
                case 1 -> tambahTransaksi();
                case 2 -> lihatTransaksi();
                case 3 -> hapusTransaksi();
                case 4 -> lihatStok();
                case 5 -> laporanPenjualan();
                case 0 -> {
                    System.out.println("Terima kasih.");
                    System.exit(0);
                }
                default -> System.out.println("Menu tidak valid!");
            }
        }
    }
    static void lihatStok() {
        System.out.println("\n=== DAFTAR STOK PRODUK ===");
        System.out.printf("%-3s %-20s %-6s %-10s%n", "ID", "Nama", "Stok", "Harga");
        System.out.println("-------------------------------------------");

        for (Produk p : daftarProduk) {
            System.out.printf("%-3d %-20s %-6d Rp%,d%n",
                    p.getId(), p.getNama(), p.getStok(), p.getHarga());
        }
    }
    static void tambahTransaksi() {
        List<ItemTransaksi> keranjang = new ArrayList<>();
        LocalDate tanggal = LocalDate.now();

        while (true) {
            lihatStok();
            System.out.print("\nMasukkan ID produk (0 selesai): ");
            int id = input.nextInt();
            if (id == 0) break;

            Produk produkDipilih = null;
            for (Produk p : daftarProduk) {
                if (p.getId() == id) produkDipilih = p;
            }

            if (produkDipilih == null) {
                System.out.println("Produk tidak ditemukan!");
                continue;
            }

            System.out.print("Jumlah beli: ");
            int jumlah = input.nextInt();

            if (jumlah <= 0 || jumlah > produkDipilih.getStok()) {
                System.out.println("Jumlah tidak valid!");
                continue;
            }

            produkDipilih.setStok(produkDipilih.getStok() - jumlah);
            keranjang.add(new ItemTransaksi(produkDipilih, jumlah));
            System.out.println("Produk ditambahkan.");
        }

        if (keranjang.isEmpty()) {
            System.out.println("Transaksi dibatalkan.");
            return;
        }

        riwayatTransaksi.add(keranjang);
        tanggalTransaksi.add(tanggal);

        int total = 0;
        for (ItemTransaksi it : keranjang) {
            total += it.subtotal();
        }

        System.out.println("\n=== TRANSAKSI BERHASIL ===");
        System.out.println("Tanggal : " + tanggal);
        System.out.println("Total   : Rp" + String.format("%,d", total));
    }
    static void lihatTransaksi() {
        if (riwayatTransaksi.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        for (int i = 0; i < riwayatTransaksi.size(); i++) {
            System.out.println("\\n===Riwayat Transaksi===");
            System.out.println("\nTransaksi #" + (i + 1));
            System.out.println("Tanggal: " + tanggalTransaksi.get(i));
            System.out.printf("%-20s %-6s %-10s%n", "Produk", "Qty", "Subtotal");
            System.out.println("-------------------------------------------");


            int total = 0;
            for (ItemTransaksi it : riwayatTransaksi.get(i)) {
                int sub = it.subtotal();
                total += sub;
                System.out.printf("%-20s %-6d Rp%,d%n",
                        it.produk.getNama(), it.jumlah, sub);
            }
            System.out.println("Total: Rp" + String.format("%,d", total));
        }
    }

    
    static void hapusTransaksi() {
        lihatTransaksi();
        if (riwayatTransaksi.isEmpty()) return;
        System.out.println("\n===Hapus Transaksi===");
        System.out.print("Pilih nomor transaksi: ");
        int idx = input.nextInt() - 1;

        if (idx >= 0 && idx < riwayatTransaksi.size()) {
            riwayatTransaksi.remove(idx);
            tanggalTransaksi.remove(idx);
            System.out.println("Transaksi dihapus.");
        } else {
            System.out.println("Nomor tidak valid.");
        }
    }
    static void laporanPenjualan() {
        int grandTotal = 0;
        for (List<ItemTransaksi> t : riwayatTransaksi) {
            for (ItemTransaksi it : t) {
                grandTotal += it.subtotal();
            }
        }

        System.out.println("\n=== LAPORAN PENJUALAN ===");
        System.out.println("Total transaksi : " + riwayatTransaksi.size());
        System.out.println("Total pendapatan: Rp" + String.format("%,d", grandTotal));
    }
}

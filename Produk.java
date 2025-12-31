public class Produk {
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
    public int getHarga() { return harga; }
    public void kurangiStok(int jumlah) {
        stok -= jumlah;
    }
}


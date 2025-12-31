import java.time.LocalDate;
public class Transaksi {
    private int id;
    private String namaProduk;
    private int jumlah;
    private int totalHarga;
    private LocalDate tanggal;
    public Transaksi(int id, String namaProduk, int jumlah, int totalHarga, LocalDate tanggal) {
        this.id = id;
        this.namaProduk = namaProduk;
        this.jumlah = jumlah;
        this.totalHarga = totalHarga;
        this.tanggal = tanggal;
    }
    public String toString() {
        return String.format(
            "%-5d %-20s %-8d Rp %-10d %s",
            id, namaProduk, jumlah, totalHarga, tanggal
        );
    }
}

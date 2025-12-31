public class Kasir {
    private int idKasir;
    private String namaKasir;
    public Kasir(int idKasir, String namaKasir) {
        this.idKasir = idKasir;
        this.namaKasir = namaKasir;
    }
    public int getIdKasir() {
        return idKasir;
    }
    public String getNamaKasir() {
        return namaKasir;
    }
    public void setNamaKasir(String namaKasir) {
        this.namaKasir = namaKasir;
    }
    public void tampilkanInfo() {
        System.out.println("Kasir Aktif : " + namaKasir + " (ID: " + idKasir + ")");
    }
}

public class Barang {
    private String namaBarang;
    private double harga;
    private int stok;

    public Barang( String namaBarang, double harga, int stok) {
  
        this.namaBarang = namaBarang;
        this.harga = harga;
        this.stok = stok;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public double getHarga() {
        return harga;
    }

    public boolean kurangiStok(int jumlah) {
        if (stok >= jumlah) {
            stok -= jumlah;
            return true;
        }
        System.out.println("Stok tidak mencukupi untuk barang: " + namaBarang);
        return false;
    }
}
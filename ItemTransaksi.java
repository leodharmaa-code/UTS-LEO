public class ItemTransaksi {
    private Barang barang;
    private int kuantitas;

    public ItemTransaksi(Barang barang, int kuantitas) {
        this.barang = barang;
        this.kuantitas = kuantitas;
    }

    public double getSubTotal() {
        return barang.getHarga() * kuantitas;
    }

    public Barang getBarang() {
        return barang;
    }

    public int getKuantitas() {
        return kuantitas;
    }
}
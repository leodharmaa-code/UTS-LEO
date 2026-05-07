import java.util.ArrayList;
import java.util.List;

public class Transaksi {
    private String idTransaksi;
    private Kasir kasir;
    private List<ItemTransaksi> daftarItem; // Keranjang belanja

    public Transaksi(String idTransaksi, Kasir kasir) {
        this.idTransaksi = idTransaksi;
        this.kasir = kasir;
        this.daftarItem = new ArrayList<>();
    }

    public void tambahItem(Barang barang, int kuantitas) {
    
        if (barang.kurangiStok(kuantitas)) {
            ItemTransaksi item = new ItemTransaksi(barang, kuantitas);
            daftarItem.add(item);
        }
    }

    public double hitungTotal() {
        double total = 0;
        for (ItemTransaksi item : daftarItem) {
            total += item.getSubTotal();
        }
        return total;
    }

    public void cetakStruk() {
        System.out.println("STRUK BELANJA");
        System.out.println("ID Transaksi : " + idTransaksi);
        System.out.println("Kasir        : " + kasir.getNama());
        System.out.println("------------------------------------");
        
        for (ItemTransaksi item : daftarItem) {
            System.out.printf("%-15s %dx @ Rp%,.2f\n", 
                item.getBarang().getNamaBarang(), 
                item.getKuantitas(), 
                item.getBarang().getHarga());
            System.out.printf("%25s Rp%,.2f\n", "Subtotal:", item.getSubTotal());
        }
        
        System.out.println("------------------------------------");
        System.out.printf("TOTAL BAYAR  : Rp%,.2f\n", hitungTotal());
        System.out.println("====================================");
    }
}

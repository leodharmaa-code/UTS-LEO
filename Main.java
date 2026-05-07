//Nama:Made LeoDharmaJaya
//Nim:2515101009


public class Main {
    public static void main(String[] args) {
        
        Kasir kasir1 = new Kasir("K-001", "Leo Dharma");

        
        Barang b1 = new Barang( "Buku", 7000, 50);
        Barang b2 = new Barang("Pulpen", 3000, 30);
        Barang b3 = new Barang( "Pensil", 2000, 10);

        
        Transaksi transaksi1 = new Transaksi("TRX-001", kasir1);

       
        transaksi1.tambahItem(b1, 2); 
        transaksi1.tambahItem(b2, 1); 
        transaksi1.tambahItem(b3, 2); 

        
        transaksi1.cetakStruk();
    }
}
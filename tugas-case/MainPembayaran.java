public class MainPembayaran {
    public static void main(String[] args) {

        // Membuat objek pembayaran transfer
        PembayaranTransfer transfer =
                new PembayaranTransfer("TRX001");

        // Membuat objek pembayaran e-wallet
        PembayaranEWallet ewallet =
                new PembayaranEWallet("TRX002");

        // Pengujian method overloading
        System.out.println("=== PERHITUNGAN PEMBAYARAN ===");

        double total1 = transfer.hitungTotal(100000);
        System.out.println("Total 1 barang : Rp" + total1);

        double total2 = transfer.hitungTotal(100000, 2);
        System.out.println("Total 2 barang : Rp" + total2);

        double total3 = transfer.hitungTotal(100000, 2, 10);
        System.out.println("Total dengan diskon 10% : Rp" + total3);

        // Pengujian pembayaran transfer
        System.out.println("\n=== PEMBAYARAN TRANSFER ===");
        transfer.prosesPembayaran();
        transfer.cetakBukti();

        // Pengujian pembayaran e-wallet
        System.out.println("\n=== PEMBAYARAN E-WALLET ===");
        ewallet.prosesPembayaran();
        ewallet.cetakBukti();
    }
}
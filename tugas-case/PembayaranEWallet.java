public class PembayaranEWallet extends Pembayaran {

    // Constructor class PembayaranEWallet
    public PembayaranEWallet(String kodeTransaksi) {
        super(kodeTransaksi);
    }

    // Overriding method prosesPembayaran()
    public void prosesPembayaran() {
        System.out.println("Pembayaran dilakukan menggunakan e-wallet.");
        System.out.println("Silakan konfirmasi pembayaran melalui aplikasi e-wallet.");
    }
}
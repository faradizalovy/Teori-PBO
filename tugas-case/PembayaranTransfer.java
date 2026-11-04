public class PembayaranTransfer extends Pembayaran {

    // Constructor class PembayaranTransfer
    public PembayaranTransfer(String kodeTransaksi) {
        super(kodeTransaksi);
    }
    // Overriding method prosesPembayaran()
    public void prosesPembayaran() {
        System.out.println("Pembayaran dilakukan melalui transfer bank.");
        System.out.println("Silakan transfer ke rekening tujuan.");
    }
}
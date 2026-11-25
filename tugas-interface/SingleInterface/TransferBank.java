public class TransferBank implements IPembayaran {
    private String nomorRekening;

    public TransferBank(String nomorRekening) {
        this.nomorRekening = nomorRekening;
    }

    @Override
    public void prosesPembayaran(double jumlah) {
        System.out.println("Pembayaran melalui Transfer Bank");
        System.out.println("Nomor Rekening: " + nomorRekening);
        System.out.println("Jumlah Pembayaran: Rp" + jumlah);
        System.out.println("Pembayaran berhasil melalui Transfer Bank.");
    }
}

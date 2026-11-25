public class MainPembayaran {
    public static void main(String[] args) {
        TransferBank transfer = new TransferBank("1234567890");
        EWallet ewallet = new EWallet("081234567890");

        transfer.prosesPembayaran(150000);
        System.out.println();
        ewallet.prosesPembayaran(75000);
    }
}

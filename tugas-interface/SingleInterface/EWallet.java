public class EWallet implements IPembayaran {
    private String nomorHP;

    public EWallet(String nomorHP) {
        this.nomorHP = nomorHP;
    }

    @Override
    public void prosesPembayaran(double jumlah) {
        System.out.println("Pembayaran melalui E-Wallet");
        System.out.println("Nomor HP: " + nomorHP);
        System.out.println("Jumlah Pembayaran: Rp" + jumlah);
        System.out.println("Pembayaran berhasil melalui E-Wallet.");
    }
}

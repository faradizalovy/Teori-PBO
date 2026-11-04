public class Pembayaran {
    String kodeTransaksi;

    // Constructor class Pembayaran
    public Pembayaran(String kodeTransaksi) {
        this.kodeTransaksi = kodeTransaksi;
    }
    // Method overloading dengan satu parameter
    public double hitungTotal(double harga) {
        return harga;
    }
    // Method overloading dengan dua parameter
    public double hitungTotal(double harga, int jumlah) {
        return harga * jumlah;
    }
    // Method overloading dengan tiga parameter
    public double hitungTotal(double harga, int jumlah, double diskon) {

        double total = harga * jumlah;
        double potongan = total * diskon / 100;

        return total - potongan;
    }
    // Method pembayaran umum
    public void prosesPembayaran() {
        System.out.println("Memproses pembayaran secara umum.");
    }
    // Method final untuk mencetak bukti pembayaran
    public final void cetakBukti() {
        System.out.println("Kode Transaksi : " + kodeTransaksi);
        System.out.println("Bukti pembayaran berhasil dicetak.");
    }
}
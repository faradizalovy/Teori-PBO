public class Pegawai5 {
    String nama;
    String nip;

    // Constructor class Pegawai
    public Pegawai5(String nama, String nip) {
        this.nama = nama;
        this.nip = nip;
    }

    // Method pengajuan izin pegawai umum
    public void ajukanIzinAbsen() {
        System.out.println("Pegawai " + nama +
                " mengajukan izin absen.");
    }
}
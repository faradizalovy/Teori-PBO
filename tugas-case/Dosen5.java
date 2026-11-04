public class Dosen5 extends Pegawai5 {
    String nidn;

    // Constructor class Dosen
    public Dosen5(String nama, String nip, String nidn) {
        super(nama, nip);
        this.nidn = nidn;
    }

    // Overriding method ajukanIzinAbsen()
    public void ajukanIzinAbsen() {
        System.out.println("Dosen " + nama +
                " dengan NIDN " + nidn +
                " mengajukan izin absen melalui bagian akademik.");
    }
}
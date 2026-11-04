public class TenagaKependidikan extends Pegawai5 {
    String unitKerja;

    // Constructor class TenagaKependidikan
    public TenagaKependidikan(String nama, String nip,
            String unitKerja) {
        super(nama, nip);
        this.unitKerja = unitKerja;
    }

    // Overriding method ajukanIzinAbsen()
    public void ajukanIzinAbsen() {
        System.out.println("Tenaga kependidikan " + nama +
                " dari unit " + unitKerja +
                " mengajukan izin absen melalui bagian kepegawaian.");
    }
}
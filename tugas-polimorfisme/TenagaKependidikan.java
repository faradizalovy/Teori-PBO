public class TenagaKependidikan extends Pegawai {
    String bagian;

    public TenagaKependidikan(String nama, String nip, String bagian) {
        super(nama, nip);
        this.bagian = bagian;
    }
    public void displayInfo() {
        System.out.println("Nama   : " + nama);
        System.out.println("NIP    : " + nip);
        System.out.println("Bagian : " + bagian);
    }
    public void bekerja() {
        System.out.println("Tenaga kependidikan sedang melayani administrasi kampus.");
    }
    public void melayaniAdministrasi() {
        System.out.println("Tenaga kependidikan sedang melayani administrasi bagian " + bagian + ".");
    }
}

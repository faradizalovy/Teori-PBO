public class Pegawai {
    String nama;
    String nip;

    public Pegawai(String nama, String nip) {
        this.nama = nama;
        this.nip = nip;
    }
    public void displayInfo() {
        System.out.println("Nama : " + nama);
        System.out.println("NIP  : " + nip);
    }
    public void bekerja() {
        System.out.println("Pegawai sedang bekerja.");
    }
}

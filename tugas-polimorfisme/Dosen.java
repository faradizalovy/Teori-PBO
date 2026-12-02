public class Dosen extends Pegawai {
    String mataKuliah;

    public Dosen(String nama, String nip, String mataKuliah) {
        super(nama, nip);
        this.mataKuliah = mataKuliah;
    }
    public void displayInfo() {
        System.out.println("Nama        : " + nama);
        System.out.println("NIP         : " + nip);
        System.out.println("Mata Kuliah : " + mataKuliah);
    }
    public void bekerja() {
        System.out.println("Dosen sedang melaksanakan kegiatan mengajar.");
    }
    public void mengajar() {
        System.out.println("Dosen sedang mengajar mata kuliah " + mataKuliah + ".");
    }
}

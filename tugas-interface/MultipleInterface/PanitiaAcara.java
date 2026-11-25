public class PanitiaAcara implements IBerkomunikasi, IBertugas {
    private String nama;
    private String divisi;

    public PanitiaAcara(String nama, String divisi) {
        this.nama = nama;
        this.divisi = divisi;
    }

    @Override
    public void kirimInformasi(String pesan) {
        System.out.println("Panitia: " + nama);
        System.out.println("Mengirim Informasi: " + pesan);
    }

    @Override
    public void laksanakanTugas() {
        System.out.println("Nama Panitia: " + nama);
        System.out.println("Divisi: " + divisi);
        System.out.println("Sedang melaksanakan tugas sesuai divisi.");
    }
}
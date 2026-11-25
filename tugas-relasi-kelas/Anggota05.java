import java.util.ArrayList;

public class Anggota05 {
    private String idAnggota;
    private String nama;
    private String alamat;
    private String noHp;
    private ArrayList<Buku05> daftarBukuDipinjam;

    public Anggota05(String idAnggota, String nama, String alamat, String noHp) {
        this.idAnggota = idAnggota;
        this.nama = nama;
        this.alamat = alamat;
        this.noHp = noHp;
        this.daftarBukuDipinjam = new ArrayList<Buku05>();
    }

    public void tampilkanData() {
        System.out.println("ID Anggota : " + idAnggota);
        System.out.println("Nama       : " + nama);
        System.out.println("Alamat     : " + alamat);
        System.out.println("No. HP     : " + noHp);
    }

    public void pinjamBuku(Buku05 buku) {
        if (buku.isTersedia()) {
            buku.pinjam();
            daftarBukuDipinjam.add(buku);
        } else {
            System.out.println("Buku tidak tersedia.");
        }
    }

    public void kembalikanBuku(Buku05 buku) {
        if (daftarBukuDipinjam.contains(buku)) {
            buku.kembalikan();
            daftarBukuDipinjam.remove(buku);
        } else {
            System.out.println("Buku tidak ada dalam daftar pinjaman.");
        }
    }

    public void tampilkanBukuDipinjam() {
        System.out.println("Daftar Buku yang Dipinjam:");
        
        if (daftarBukuDipinjam.isEmpty()) {
            System.out.println("Belum ada buku yang dipinjam.");
        } else {
            for (Buku05 buku : daftarBukuDipinjam) {
                System.out.println("- " + buku.getJudul());
            }
        }
    }
}
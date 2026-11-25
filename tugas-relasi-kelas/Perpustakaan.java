import java.util.ArrayList;
public class Perpustakaan {
    private String nama;
    private String alamat;
    private ArrayList<Buku05> daftarBuku;
    private ArrayList<Anggota05> daftarAnggota;
    
    public Perpustakaan(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
        this.daftarBuku = new ArrayList<Buku05>();
        this.daftarAnggota = new ArrayList<Anggota05>();
    }
    public void tambahBuku(Buku05 buku) {
        daftarBuku.add(buku);
    }
    public void tambahAnggota(Anggota05 anggota) {
        daftarAnggota.add(anggota);
    }
    public void tampilkanDaftarBuku() {
        System.out.println("Daftar Buku Perpustakaan:");   
        for (Buku05 buku : daftarBuku) {
            buku.tampilkanInfo();
            System.out.println();
        }
    }
    public void tampilkanDaftarAnggota() {
        System.out.println("Daftar Anggota Perpustakaan:");   
        for (Anggota05 anggota : daftarAnggota) {
            anggota.tampilkanData();
            System.out.println();
        }
    }
    public Buku05 cariBuku(String judul) {
        for (Buku05 buku : daftarBuku) {
            if (buku.getJudul().equalsIgnoreCase(judul)) {
                return buku;
            }
        }
        return null;
    }
}
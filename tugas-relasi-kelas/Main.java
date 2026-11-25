public class Main {
    public static void main(String[] args) {
        Perpustakaan perpustakaan = new Perpustakaan("Perpustakaan Polinema", "Malang");

        Buku05 buku1 = new Buku05("B001", "Pemrograman Java", "Budi Raharjo", 2024);
        Buku05 buku2 = new Buku05("B002", "Basis Data", "Rosa A.S.", 2023);
        Buku05 buku3 = new Buku05("B003", "Sistem Informasi", "Kadir", 2022);

        Anggota05 anggota1 = new Anggota05("A001", "Faradiza", "Malang", "081234567890");
        Anggota05 anggota2 = new Anggota05("A002", "Shelsa", "Malang", "082345678901");

        perpustakaan.tambahBuku(buku1);
        perpustakaan.tambahBuku(buku2);
        perpustakaan.tambahBuku(buku3);
        perpustakaan.tambahAnggota(anggota1);
        perpustakaan.tambahAnggota(anggota2);

        System.out.println("=== DAFTAR BUKU ===");
        perpustakaan.tampilkanDaftarBuku();

        System.out.println("=== DAFTAR ANGGOTA ===");
        perpustakaan.tampilkanDaftarAnggota();

        System.out.println("=== PEMINJAMAN BUKU ===");
        anggota1.pinjamBuku(buku1);
        anggota1.pinjamBuku(buku2);

        System.out.println("\n=== BUKU YANG DIPINJAM ANGGOTA ===");
        anggota1.tampilkanBukuDipinjam();

        System.out.println("\n=== PENCARIAN BUKU ===");
        Buku05 hasil = perpustakaan.cariBuku("Basis Data");

        if (hasil != null) {
            System.out.println("Buku ditemukan:");
            hasil.tampilkanInfo();
        } else {
            System.out.println("Buku tidak ditemukan.");
        }

        System.out.println("\n=== PENGEMBALIAN BUKU ===");
        anggota1.kembalikanBuku(buku1);

        System.out.println("\n=== DAFTAR BUKU SETELAH PENGEMBALIAN ===");
        perpustakaan.tampilkanDaftarBuku();
    }
}
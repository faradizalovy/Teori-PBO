public class MainPegawai {
    public static void main(String[] args) {

        // Membuat objek dari masing-masing jenis pegawai
        Pegawai5 pegawai = new Pegawai5("Andi", "198001");
        Dosen5 dosen = new Dosen5("Budi", "198002", "0123456789");
        TenagaKependidikan tendik = new TenagaKependidikan("Citra", "198003", "Administrasi Akademik");

        // Memanggil method pada objek masing-masing
        System.out.println("=== PENGAJUAN IZIN PEGAWAI ===");
        pegawai.ajukanIzinAbsen();

        System.out.println("\n=== PENGAJUAN IZIN DOSEN ===");
        dosen.ajukanIzinAbsen();

        System.out.println("\n=== PENGAJUAN IZIN TENAGA KEPENDIDIKAN ===");
        tendik.ajukanIzinAbsen();

        // Menggunakan referensi bertipe Pegawai
        System.out.println("\n=== RUNTIME POLYMORPHISM ===");
        Pegawai5 pegawai1 = new Dosen5("Dina", "198004", "0987654321");
        Pegawai5 pegawai2 = new TenagaKependidikan("Eka", "198005", "Keuangan");

        pegawai1.ajukanIzinAbsen();
        pegawai2.ajukanIzinAbsen();
    }
}
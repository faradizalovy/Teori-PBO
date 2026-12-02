public class MainPegawai {

    // Method dengan polymorphic arguments
    public static void prosesPegawai(Pegawai pegawai) {
        pegawai.displayInfo();
        pegawai.bekerja();

        // Memeriksa jenis objek menggunakan instanceof
        if (pegawai instanceof Dosen) {
            Dosen dosen = (Dosen) pegawai;
            dosen.mengajar();
        } else if (pegawai instanceof TenagaKependidikan) {
            TenagaKependidikan tendik = (TenagaKependidikan) pegawai;
            tendik.melayaniAdministrasi();
        }
    }
    public static void main(String[] args) {
        // Membuat objek Dosen dan Tenaga Kependidikan
        Dosen dosen1 = new Dosen("Andi Saputra", "198701012010011001", "Pemrograman Berorientasi Objek");
        TenagaKependidikan tendik1 = new TenagaKependidikan("Budi Santoso", "199002152015011002", "Administrasi Akademik");

        // 1. Melakukan upcasting
        Pegawai pegawai1 = dosen1;
        Pegawai pegawai2 = tendik1;

        System.out.println("=== HASIL UPCASTING ===");

        System.out.println("\nInformasi Dosen:");
        pegawai1.displayInfo();
        pegawai1.bekerja();

        System.out.println("\nInformasi Tenaga Kependidikan:");
        pegawai2.displayInfo();
        pegawai2.bekerja();

        // 2. Menggunakan polymorphic arguments
        System.out.println("\n=== POLYMORPHIC ARGUMENTS ===");

        System.out.println("\nProses Pegawai Dosen:");
        prosesPegawai(pegawai1);

        System.out.println("\nProses Pegawai Tenaga Kependidikan:");
        prosesPegawai(pegawai2);
    }
}

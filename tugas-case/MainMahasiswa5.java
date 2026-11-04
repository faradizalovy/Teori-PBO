public class MainMahasiswa5 {
    public static void main(String[] args) {

        // Pengujian constructor pertama
        System.out.println("=== CONSTRUCTOR 1 ===");
        Mahasiswa5 mhs1 = new Mahasiswa5("Andi", "24001");
        mhs1.tampilBiodata();

        // Pengujian constructor kedua
        System.out.println("\n=== CONSTRUCTOR 2 ===");
        Mahasiswa5 mhs2 = new Mahasiswa5("Budi", "24002", 19);
        mhs2.tampilBiodata();

        // Pengujian method setBiodata dengan satu parameter
        System.out.println("\n=== SET BIODATA 1 PARAMETER ===");
        mhs1.setBiodata("Citra");
        mhs1.tampilBiodata();

        // Pengujian method setBiodata dengan dua parameter
        System.out.println("\n=== SET BIODATA 2 PARAMETER ===");
        mhs1.setBiodata("Dina", "24003");
        mhs1.tampilBiodata();

        // Pengujian method setBiodata dengan tiga parameter
        System.out.println("\n=== SET BIODATA 3 PARAMETER ===");
        mhs1.setBiodata("Eka", "24004", 20);
        mhs1.tampilBiodata();
    }
}
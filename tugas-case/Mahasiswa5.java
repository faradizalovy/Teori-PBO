public class Mahasiswa5 {
    String nama;
    String nim;
    int umur;

    // Constructor dengan parameter nama dan nim
    public Mahasiswa5(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
        this.umur = 0;
    }
    // Constructor dengan parameter nama, nim, dan umur
    public Mahasiswa5(String nama, String nim, int umur) {
        this.nama = nama;
        this.nim = nim;
        this.umur = umur;
    }
    // Method untuk menampilkan biodata mahasiswa
    public void tampilBiodata() {
        System.out.println("Nama : " + nama);
        System.out.println("NIM  : " + nim);

        if (umur == 0) {
            System.out.println("Umur : Belum diisi");
        } else {
            System.out.println("Umur : " + umur + " tahun");
        }
    }
    // Method overloading: parameter nama
    public void setBiodata(String nama) {
        this.nama = nama;
    }
    // Method overloading: parameter nama dan nim
    public void setBiodata(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
    }
    // Method overloading: parameter nama, nim, dan umur
    public void setBiodata(String nama, String nim, int umur) {
        this.nama = nama;
        this.nim = nim;
        this.umur = umur;
    }
}
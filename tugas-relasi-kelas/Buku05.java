public class Buku05 { //digunakan untuk menyimpan data dan perilaku yang berkaitan dengan sebuah buku.
    //Kelima baris tersebut merupakan atribut dari class Buku.
    private String kodeBuku; //menyimpan kode identitas buku.
    private String judul; //menyimpan judul buku.
    private String pengarang; //menyimpan nama pengarang.
    private int tahunTerbit; //menyimpan tahun terbit.
    private boolean tersedia; //menyimpan status apakah buku tersedia atau sedang dipinjam
    //Keyword private digunakan agar atribut hanya dapat diakses secara langsung dari dalam class Buku

    public Buku05 (String kodeBuku, String judul, String pengarang, int tahunTerbit) { //Constructor digunakan untuk memberikan nilai awal 
    // ketika objek Buku dibuat.
         //Setiap baris memasukkan nilai parameter constructor ke atribut objek.
        this.kodeBuku = kodeBuku;// this.kodeBuku berarti atribut kodeBuku milik objek 
        //sedangkan kodeBuku setelah tanda = merupakan parameter.
        this.judul = judul;
        this.pengarang = pengarang;
        this.tahunTerbit = tahunTerbit;
        this.tersedia = true; //Ketika buku pertama kali dibuat, statusnya diatur menjadi true, yang berarti buku tersebut tersedia untuk dipinjam.
    }
    public void tampilkanInfo() {// Method ini digunakan untuk menampilkan informasi buku.
        System.out.println("Kode Buku    : " + kodeBuku);
        System.out.println("Judul        : " + judul);
        System.out.println("Pengarang    : " + pengarang);
        System.out.println("Tahun Terbit : " + tahunTerbit);
        System.out.println("Status       : " + (tersedia ? "Tersedia" : "Dipinjam"));//Menampilkan status buku berdasarkan nilai tersedia.
        //Jika tersedia bernilai true, ditampilkan Tersedia. Jika false, ditampilkan Dipinjam.
    }
    public void pinjam() { //Method ini mengubah status buku menjadi false, yang berarti buku sedang dipinjam.
        tersedia = false;
    }
    public void kembalikan() { //Method ini mengubah status buku menjadi tersedia kembali.
        tersedia = true;
    }
    public String getJudul() { //Method ini digunakan untuk mengambil nilai judul buku.
        return judul;
    }
    public boolean isTersedia() {//Method ini digunakan untuk mengetahui apakah buku masih tersedia untuk dipinjam.
        return tersedia;
    }
}
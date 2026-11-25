public class MainPanitia {
    public static void main(String[] args) {
        PanitiaAcara panitia = new PanitiaAcara("Shelsa", "Humas");

        panitia.kirimInformasi("Acara dimulai pukul 08.00 WIB.");
        System.out.println();
        panitia.laksanakanTugas();
    }
}
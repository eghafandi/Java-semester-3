package QuizSoal1;

public class Buku {

    String judul;
    String penulis;
    int tahunTerbit;

    public Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilkanInfo() {
        System.out.println("=== DATA BUKU ===");
        System.out.println("Judul        : " + judul);
        System.out.println("Penulis      : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
        System.out.println();
    }

    public static void main(String[] args) {
        Buku buku1 = new Buku("Islam Ala Wowo", "Wowo", 2026);
        Buku buku2 = new Buku("Petualangan joko", "Joko", 2023);

        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
    }
}

package TaskPertemuan7;

public class CallFramesReference {
    public static void main(String[] args) {
        // main() membuat objek Mahasiswa
        System.out.println("1. Program dimulai");

        Mahasiswa mhs = new Mahasiswa("Andi", 85);

        // main() memanggil method tampilkanData()
        tampilkanData(mhs);

        System.out.println("4. Program selesai");
    }

    static void tampilkanData(Mahasiswa data) {
        // Parameter data menerima referensi objek dari main()
        System.out.println("2. Menampilkan data mahasiswa");

        System.out.println("Nama  : " + data.nama);
        System.out.println("Nilai : " + data.nilai);

        // Method selesai, call frame akan dihapus
    }
}

class Mahasiswa {
    // Variabel instance milik objek
    String nama;
    int nilai;

    // Constructor untuk ngisi data objek
    Mahasiswa(String nama, int nilai) {
        this.nama = nama;
        this.nilai = nilai;
    }
}

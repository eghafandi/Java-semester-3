package TaskPertemuan7;

public class CallingSequence {
    public static void main(String[] args) {
        // main() method pertama yang dijalanin
        System.out.println("1. Program dimulai");

        // main() memanggil method hitungHarga()
        hitungHarga();

        System.out.println("6. Program selesai");
    }

    static void hitungHarga() {
        // Method dipanggil dari main()
        System.out.println("2. Menghitung total belanja");

        // hitungHarga() manggil method hitungDiskon()
        int diskon = hitungDiskon();

        System.out.println("4. Diskon yang didapat: Rp" + diskon);

        // Method hitungHarga() manggil method tampilkanTotal()
        tampilkanTotal(50000 - diskon);

        System.out.println("5. Perhitungan selesai");
    }

    static int hitungDiskon() {
        // Method menghitung diskon belanja
        System.out.println("3. Menghitung diskon");

        return 5000;
    }

    static void tampilkanTotal(int total) {
        // Menampilkan total belanja setelah diskon
        System.out.println("Total belanja: Rp" + total);
    }
}

package TaskPertemuan7;

public class CallFramesSimple {
    public static void main(String[] args) {
        // main() memiliki variabel panjang dan lebar
        System.out.println("1. Program dimulai");

        int panjang = 10;
        int lebar = 5;

        // main() manggil method hitungLuas()
        int luas = hitungLuas(panjang, lebar);

        System.out.println("3. Luas persegi panjang: " + luas);
        System.out.println("4. Program selesai");
    }

    static int hitungLuas(int p, int l) {
        // Parameter p dan l disimpan dalam call frame method ini
        System.out.println("2. Menghitung luas persegi panjang");

        int hasil = p * l;

        // Mengembalikan hasil perhitungan ke main()
        return hasil;
    }
}
package AbalAbal;

import java.util.Scanner;

public class Main {
 
    // nampilin menu
    static void tampilMenu() {
        System.out.println("=== DATA KOS ===");
        System.out.println("1. Lihat semua kamar");
        System.out.println("2. Sewa kamar");
        System.out.println("3. Checkout");
        System.out.println("0. Keluar");
        System.out.print("Pilih menu : ");
    }
 
    // nyari kamar berdasarkan nomor, kalau ga ketemu return null
    static Kamar cariKamar(Kamar[] data, int nomor) {
        for (int i = 0; i < data.length; i++) {
            if (data[i].getNomorKamar() == nomor) {
                return data[i];
            }
        }
        return null;
    }
 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        // data awal 4 kamar
        Kamar[] daftarKamar = new Kamar[5];
        daftarKamar[0] = new Kamar(1, 600000);
        daftarKamar[1] = new Kamar(2, 600000);
        daftarKamar[2] = new Kamar(3, 600000);
        daftarKamar[3] = new Kamar(4, 600000);
        daftarKamar[4] = new Kamar(5, 600000);
 
        int pilihan;
 
        // ulang terus sampai milih 0
        do {
            tampilMenu();
            pilihan = input.nextInt();
            input.nextLine(); // buang enter sisa nextInt
            System.out.println();
 
            switch (pilihan) {
                case 1:
                    for (int i = 0; i < daftarKamar.length; i++) {
                        daftarKamar[i].tampilkanInfo();
                    }
                    break;
 
                case 2:
                    System.out.print("Nomor kamar : ");
                    int nomorSewa = input.nextInt();
                    input.nextLine();
                    Kamar kSewa = cariKamar(daftarKamar, nomorSewa);
 
                    if (kSewa == null) {
                        System.out.println("Kamar tidak ditemukan!");
                    } else if (kSewa.isTerisi()) {
                        System.out.println("Kamar sudah terisi oleh " + kSewa.getNamaPenghuni());
                    } else {
                        System.out.print("Nama penghuni : ");
                        String nama = input.nextLine();
                        System.out.print("Lama sewa (bulan) : ");
                        int lama = input.nextInt();
                        input.nextLine();
 
                        if (lama <= 0) {
                            System.out.println("Lama sewa harus lebih dari 0!");
                        } else {
                            kSewa.isiKamar(nama, lama);
                            System.out.println("Berhasil disewa.");
                            System.out.printf("Total bayar : Rp %.0f%n", kSewa.hitungTotalBayar());
                        }
                    }
                    break;
 
                case 3:
                    System.out.print("Nomor kamar : ");
                    int nomorOut = input.nextInt();
                    input.nextLine();
                    Kamar kOut = cariKamar(daftarKamar, nomorOut);
 
                    if (kOut == null) {
                        System.out.println("Kamar tidak ditemukan!");
                    } else if (!kOut.isTerisi()) {
                        System.out.println("Kamar ini memang masih kosong.");
                    } else {
                        System.out.println(kOut.getNamaPenghuni() + " sudah checkout.");
                        kOut.kosongkanKamar();
                    }
                    break;
 
                case 0:
                    System.out.println("Program selesai.");
                    break;
 
                default:
                    System.out.println("Menu tidak valid!");
            }
            System.out.println();
 
        } while (pilihan != 0);
 
        input.close();
    }
}
 
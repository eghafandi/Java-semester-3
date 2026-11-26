package Pertemuan3;

import java.util.Scanner;

public class DiskonPembelian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double totalPembelian, diskon, totalBayar;

        System.out.print("Masukkan total pembelian: ");
        totalPembelian = input.nextDouble();

        if (totalPembelian >= 100000) {
            diskon = totalPembelian * 0.10;
        } else {
            diskon = 0;
        }

        totalBayar = totalPembelian - diskon;

        System.out.println("Total Pembelian: Rp " + totalPembelian);
        System.out.println("Diskon: Rp " + diskon);
        System.out.println("Total Bayar: Rp " + totalBayar);

        input.close();
    }
}

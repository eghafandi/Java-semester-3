
package AbalAbal;

class PropertiKos {
    private int nomorKamar;
    private double hargaPerBulan;

    public PropertiKos(int nomorKamar, double hargaPerBulan) {
        this.nomorKamar = nomorKamar;
        this.hargaPerBulan = hargaPerBulan;
    }

    public int getNomorKamar() {
        return nomorKamar;
    }

    public double getHargaPerBulan() {
        return hargaPerBulan;
    }
}

public class Kamar extends PropertiKos {

    private String namaPenghuni;
    private int lamaSewa;

    public Kamar(int nomorKamar, double hargaPerBulan) {
        super(nomorKamar, hargaPerBulan);
        this.namaPenghuni = "-";
        this.lamaSewa = 0;
    }

    public String getNamaPenghuni() {
        return namaPenghuni;
    }

    public boolean isTerisi() {
        return lamaSewa > 0;
    }

    public void isiKamar(String nama, int lama) {
        if (lama > 0) {
            this.namaPenghuni = nama;
            this.lamaSewa = lama;
        }
    }

    public void kosongkanKamar() {
        this.namaPenghuni = "-";
        this.lamaSewa = 0;
    }

    public double hitungTotalBayar() {
        return getHargaPerBulan() * lamaSewa;
    }

    public void tampilkanInfo() {
        System.out.println("Kamar " + getNomorKamar() + " | Rp "
                + (int) getHargaPerBulan() + "/bulan");

        if (isTerisi()) {
            System.out.println("Terisi oleh " + namaPenghuni
                    + " (" + lamaSewa + " bulan)");
        } else {
            System.out.println("Kosong");
        }

        System.out.println("-------------------------");
    }
}

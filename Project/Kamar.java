package Project;

// CLASS INDUK (PARENT CLASS)
// Menyimpan atribut yang dimiliki properti kos secara umum
class PropertiKos {
    private int nomorKamar;
    private double hargaPerBulan;

    // CONSTRUCTOR CLASS INDUK
    public PropertiKos(int nomorKamar, double hargaPerBulan) {
        this.nomorKamar = nomorKamar;
        this.hargaPerBulan = hargaPerBulan;
    }

    // ENCAPSULATION - GETTER
    // Mengambil nilai nomor kamar
    public int getNomorKamar() {
        return nomorKamar;
    }

    // ENCAPSULATION - GETTER
    // Mengambil nilai harga sewa per bulan
    public double getHargaPerBulan() {
        return hargaPerBulan;
    }
}

// CLASS ANAK (CHILD CLASS)
// INHERITANCE - Kamar mewarisi PropertiKos menggunakan extends
public class Kamar extends PropertiKos {

    // ATRIBUT CLASS KAMAR
    // Data khusus yang dimiliki kamar
    private String namaPenghuni;
    private int lamaSewa;

    // CONSTRUCTOR CLASS KAMAR
    // super() memanggil constructor dari class induk
    public Kamar(int nomorKamar, double hargaPerBulan) {
        super(nomorKamar, hargaPerBulan);
        this.namaPenghuni = "-";
        this.lamaSewa = 0;
    }

    // ENCAPSULATION - GETTER
    // Mengambil nama penghuni
    public String getNamaPenghuni() {
        return namaPenghuni;
    }

    // METHOD UNTUK MEMERIKSA STATUS KAMAR
    // Mengembalikan true jika kamar terisi
    public boolean isTerisi() {
        return lamaSewa > 0;
    }

    // METHOD + PARAMETER
    // Mengisi kamar dengan nama penghuni dan lama sewa
    public void isiKamar(String nama, int lama) {
        if (lama > 0) {
            this.namaPenghuni = nama;
            this.lamaSewa = lama;
        }
    }

    // METHOD CHECKOUT
    // Mengembalikan data kamar menjadi kosong
    public void kosongkanKamar() {
        this.namaPenghuni = "-";
        this.lamaSewa = 0;
    }

    // METHOD PERHITUNGAN
    // Menghitung total biaya berdasarkan lama sewa
    public double hitungTotalBayar() {
        return getHargaPerBulan() * lamaSewa;
    }

    // METHOD MENAMPILKAN INFORMASI KAMAR
    public void tampilkanInfo() {
        System.out.println("Kamar " + getNomorKamar() + " | Rp "
                + (int) getHargaPerBulan() + "/bulan");

        // CONTROL STATEMENT - IF ELSE
        // Menentukan tampilan kamar terisi atau kosong
        if (isTerisi()) {
            System.out.println("Terisi oleh " + namaPenghuni
                    + " (" + lamaSewa + " bulan)");
        } else {
            System.out.println("Kosong");
        }

        System.out.println("-------------------------");
    }
}

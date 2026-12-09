
package Tugas8;

public class Kasir {
 
    double harga;
    int jumlah;
    double diskon;

    // Constructor harga barang saja
    public Kasir(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    // Constructor harga dan jumlah barang
    public Kasir(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    // Constructor harga, jumlah, dan diskon
    public Kasir(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    public double hitungTotal() {
        double total = harga * jumlah;
        double potongan = total * diskon / 100;

        return total - potongan;
    }
}


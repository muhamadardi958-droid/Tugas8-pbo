
package Tugas8;

public class BilanganBiner {

    int angka;

    public BilanganBiner(int angka) {
        this.angka = angka;
    }

    public String ubahBiner() {
        if (angka == 0) {
            return "0";
        }

        String hasil = "";
        int bilangan = angka;

        while (bilangan > 0) {
            int sisa = bilangan % 2;
            hasil = sisa + hasil;
            bilangan = bilangan / 2;
        }

        return hasil;
    }
}


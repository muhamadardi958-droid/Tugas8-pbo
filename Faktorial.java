
package Tugas8;

public class Faktorial {
  
    int angka;

    public Faktorial(int angka) {
        this.angka = angka;
    }

    public int hitung() {
        int hasil = 1;

        for (int i = 1; i <= angka; i++) {
            hasil *= i;
        }

        return hasil;
    }
}


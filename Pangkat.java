
package Tugas8;

public class Pangkat {
  
    int angka;
    int pangkat;

    public Pangkat(int angka, int pangkat) {
        this.angka = angka;
        this.pangkat = pangkat;
    }

    public int hitung() {
        int hasil = 1;

        for (int i = 1; i <= pangkat; i++) {
            hasil *= angka;
        }

        return hasil;
    }
}


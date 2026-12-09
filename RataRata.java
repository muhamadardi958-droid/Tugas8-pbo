
package Tugas8;

public class RataRata {
   
    int[] nilai;

    public RataRata(int[] nilai) {
        this.nilai = nilai;
    }

    public double hitungRataRata() {
        int total = 0;

        for (int i = 0; i < nilai.length; i++) {
            total += nilai[i];
        }

        return (double) total / nilai.length;
    }
}


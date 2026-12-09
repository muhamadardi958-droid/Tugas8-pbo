
package Tugas8;


public class Main {

    public static void main(String[] args) {

        System.out.println("No.1 Faktorial");
        Faktorial f = new Faktorial(5);
        System.out.println("Hasil: " + f.hitung());

        System.out.println("\nNo.2 Berpangkat");
        Pangkat b = new Pangkat(2, 3);
        System.out.println("Hasil: " + b.hitung());

        
        System.out.println("\nNo. 3 Bilangan Biner");
        BilanganBiner bin = new BilanganBiner(10);
        System.out.println("Hasil: " + bin.ubahBiner());

        
        System.out.println("\nNo.4 Program Kasir");
        Kasir k1 = new Kasir(10000);
        Kasir k2 = new Kasir(10000, 3);
        Kasir k3 = new Kasir(10000, 3, 10);
        System.out.println("Harga saja: " + k1.hitungTotal());
        System.out.println("Harga dan jumlah: " + k2.hitungTotal());
        System.out.println("Harga, jumlah, diskon: " + k3.hitungTotal());

        
        System.out.println("\nNo.5 Luas Bidang");
        LuasBidang lb = new LuasBidang(8, 4, 10, 3);
        System.out.println("Luas hitam: " + lb.hitungLuas());

        
        System.out.println("\nNo.6 Rata-rata");
        int[] nilai = {80, 90, 70};
        RataRata r = new RataRata(nilai);
        System.out.println("Hasil: " + r.hitungRataRata());

       
        System.out.println("\nNo.7 Deret Angka");
        int[] angka = {6, 12, 24, 48, 96};
        DeretAngka d = new DeretAngka();
        d.tampilkan(angka);
    }
}


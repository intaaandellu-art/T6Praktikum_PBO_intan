/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author intan
 */
import java.util.Arrays;
import java.util.Scanner;

public class array_3 {
    public static void main(String[] args) {
        // SOAL 3: Program lengkap operasi array
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== SOAL 3: Program Operasi Array ===");
        
        // a. Masukkan jumlah elemen array
        System.out.print("Masukkan jumlah elemen array: ");
        int jumlahElemen = scanner.nextInt();
        
        // b. Memasukkan nilai elemen
        int[] array = new int[jumlahElemen];
        System.out.println("Masukkan nilai elemen array:");
        for (int i = 0; i < jumlahElemen; i++) {
            System.out.print("Elemen ke-" + (i + 1) + ": ");
            array[i] = scanner.nextInt();
        }
        
        System.out.println("\nArray yang dimasukkan: " + Arrays.toString(array));
        
        // c. Nilai terbesar dan terkecil beserta indeksnya
        int max = array[0];
        int min = array[0];
        int indeksMax = 0;
        int indeksMin = 0;
        
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
                indeksMax = i;
            }
            if (array[i] < min) {
                min = array[i];
                indeksMin = i;
            }
        }
        
        System.out.println("\n=== HASIL ANALISIS ARRAY ===");
        System.out.println("c. Nilai terbesar: " + max + " (indeks: " + indeksMax + ")");
        System.out.println("   Nilai terkecil: " + min + " (indeks: " + indeksMin + ")");
        
        // d. Jumlah dan rata-rata
        int total = 0;
        for (int nilai : array) {
            total += nilai;
        }
        double rataRata = (double) total / array.length;
        System.out.println("d. Total semua elemen: " + total);
        System.out.println("   Rata-rata: " + rataRata);
        
        // e. Jumlah elemen indeks ganjil (untuk NPM genap)
        int jumlahIndeksGanjil = 0;
        for (int i = 1; i < array.length; i += 2) {
            jumlahIndeksGanjil += array[i];
        }
        System.out.println("e. Jumlah elemen indeks ganjil: " + jumlahIndeksGanjil);
        
        // f. Jumlah elemen indeks genap (untuk NPM ganjil)
        int jumlahIndeksGenap = 0;
        for (int i = 0; i < array.length; i += 2) {
            jumlahIndeksGenap += array[i];
        }
        System.out.println("f. Jumlah elemen indeks genap: " + jumlahIndeksGenap);
        
        // g. Check hasil penjumlahan (menggunakan jumlah indeks ganjil untuk contoh)
        System.out.println("g. Pemeriksaan hasil penjumlahan:");
        System.out.println("   Hasil penjumlahan indeks ganjil: " + jumlahIndeksGanjil);
        if (jumlahIndeksGanjil % 2 == 0) {
            System.out.println("   Nilai tersebut adalah GENAP");
        } else {
            System.out.println("   Nilai tersebut adalah GANJIL");
        }
        
        // h. Mengurutkan array
        int[] arrayTerurut = array.clone();
        Arrays.sort(arrayTerurut);
        System.out.println("h. Array setelah diurutkan: " + Arrays.toString(arrayTerurut));
        
        scanner.close();
    }
}
    


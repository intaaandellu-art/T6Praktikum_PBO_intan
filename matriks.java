/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author intan
 */
import java.util.Scanner;

public class matriks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.println("=== PROGRAM PENJUMLAHAN MATRIKS ===");
        // Input ukuran matriks
        System.out.print("Masukkan jumlah baris: ");
        int baris = scanner.nextInt();
        System.out.print("Masukkan jumlah kolom: ");
        int kolom = scanner.nextInt();
        
        // Deklarasi matriks
        int[][] matriksA = new int[baris][kolom];
        int[][] matriksB = new int[baris][kolom];
        int[][] hasil = new int[baris][kolom];
        
        // Input matriks A
        System.out.println("\nMasukkan elemen matriks A:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.printf("Matriks A[%d][%d]: ", i, j);
                matriksA[i][j] = scanner.nextInt();
            }
        }
        
        // Input matriks B
        System.out.println("\nMasukkan elemen matriks B:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.printf("Matriks B[%d][%d]: ", i, j);
                matriksB[i][j] = scanner.nextInt();
            }
        }
        
        // Penjumlahan matriks
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                hasil[i][j] = matriksA[i][j] + matriksB[i][j];
            }
        }
        
        // Menampilkan hasil
        System.out.println("\n=== HASIL PENJUMLAHAN MATRIKS ===");
        
        System.out.println("Matriks A:");
        tampilkanMatriks(matriksA);
        
        System.out.println("Matriks B:");
        tampilkanMatriks(matriksB);
        
        System.out.println("Hasil A + B:");
        tampilkanMatriks(hasil);
        
        scanner.close();
    }
    
    // Method untuk menampilkan matriks
    public static void tampilkanMatriks(int[][] matriks) {
        for (int i = 0; i < matriks.length; i++) {
            for (int j = 0; j < matriks[i].length; j++) {
                System.out.printf("%4d", matriks[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }
}


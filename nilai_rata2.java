/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author intan
 */
import java.util.InputMismatchException;
import java.util.Scanner;
public class nilai_rata2 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== PROGRAM RATA-RATA ARRAY DENGAN EXCEPTION HANDLING ===");
        
        try {
            // Input jumlah elemen
            System.out.print("Masukkan jumlah bilangan: ");
            int jumlah = scanner.nextInt();
            
            // Validasi jumlah
            if (jumlah <= 0) {
                throw new IllegalArgumentException("Jumlah elemen harus lebih dari 0!");
            }
            
            double[] bilangan = new double[jumlah];
            double total = 0;
            
            // Input bilangan
            System.out.println("Masukkan " + jumlah + " bilangan:");
            for (int i = 0; i < jumlah; i++) {
                System.out.print("Bilangan ke-" + (i + 1) + ": ");
                
                try {
                    bilangan[i] = scanner.nextDouble();
                    total += bilangan[i];
                } catch (InputMismatchException e) {
                    System.out.println("Error: Input harus berupa bilangan!");
                    scanner.nextLine(); // clear buffer
                    i--; // ulangi input untuk indeks yang sama
                }
            }
            
            // Hitung rata-rata
            double rataRata = total / jumlah;
            
            // Tampilkan hasil
            System.out.println("\n=== HASIL PERHITUNGAN ===");
            System.out.print("Bilangan yang dimasukkan: ");
            for (int i = 0; i < jumlah; i++) {
                System.out.print(bilangan[i]);
                if (i < jumlah - 1) System.out.print(", ");
            }
            System.out.println("\nTotal: " + total);
            System.out.println("Rata-rata: " + rataRata);
            
        } catch (InputMismatchException e) {
            System.out.println("Error: Input jumlah harus berupa bilangan bulat!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
        
    }
    
}

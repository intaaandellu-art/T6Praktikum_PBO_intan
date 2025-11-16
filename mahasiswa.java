/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author intan
 */
import java.util.Scanner;

public class mahasiswa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== PROGRAM DATA MAHASISWA ===");
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMahasiswa = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        // Arrays untuk menyimpan data
        String[] nama = new String[jumlahMahasiswa];
        int[] nilai = new int[jumlahMahasiswa];
        String[] status = new String[jumlahMahasiswa];
        
        // Input data mahasiswa
        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.println("\nMahasiswa ke-" + (i + 1));
            System.out.print("Nama: ");
            nama[i] = scanner.nextLine();
            
            System.out.print("Nilai: ");
            nilai[i] = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            // Menentukan status
            if (nilai[i] > 50) {
                status[i] = "Lulus";
            } else {
                status[i] = "Tidak Lulus";
            }
        }
        
        // Menampilkan hasil dalam format tabel
        System.out.println("\n=== HASIL DATA MAHASISWA ===");
        System.out.println("+----+----------------------+-------+--------------+");
        System.out.println("| No | Nama                 | Nilai | Status       |");
        System.out.println("+----+----------------------+-------+--------------+");
        
        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.printf("| %-2d | %-20s | %-5d | %-12s |\n", 
                (i + 1), nama[i], nilai[i], status[i]);
        }
        System.out.println("+----+----------------------+-------+--------------+");
        
        scanner.close();
    }
}

        

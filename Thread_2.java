/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author intan
 */
import java.util.Scanner;


        // Kelas yang mewarisi Thread
class CustomThread extends Thread {
    private String threadName;
    private int threadNumber;
    
    public CustomThread(String name, int number) {
        this.threadName = name;
        this.threadNumber = number;
    }
    
    @Override
    public void run() {
        System.out.println(threadName + " (Thread-" + threadNumber + ") mulai berjalan...");
        
        try {
            // Simulasi pekerjaan yang dilakukan thread
            for (int i = 1; i <= 3; i++) {
                System.out.println(threadName + " - Pesan ke-" + i + " dari Thread-" + threadNumber);
                Thread.sleep(1000); // Delay 1 detik
            }
        } catch (InterruptedException e) {
            System.out.println(threadName + " diinterupsi!");
        }
        
        System.out.println(threadName + " (Thread-" + threadNumber + ") selesai berjalan.");
    }
}

  public class Thread_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== PROGRAM MULTIPLE THREADS ===");
        System.out.print("Masukkan jumlah thread yang ingin dibuat: ");
        int jumlahThread = scanner.nextInt();
        
        System.out.println("\nThread utama mulai berjalan...");
        System.out.println("Membuat " + jumlahThread + " thread...\n");
        
        // Array untuk menyimpan reference thread
        CustomThread[] threads = new CustomThread[jumlahThread];
        
        // Membuat dan memulai thread sesuai jumlah yang diinput
        for (int i = 0; i < jumlahThread; i++) {
            String threadName = "Thread-Anak";
            threads[i] = new CustomThread(threadName, i + 1);
            threads[i].start();
        }
        
        // Menunggu semua thread selesai
        try {
            for (int i = 0; i < jumlahThread; i++) {
                threads[i].join(); // Tunggu sampai thread selesai
            }
        } catch (InterruptedException e) {
            System.out.println("Thread utama diinterupsi!");
        }
        
        System.out.println("\nSemua thread telah selesai berjalan.");
        System.out.println("Thread utama selesai.");
        
        scanner.close();

        }
    }



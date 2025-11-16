/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author intan
 */
// Kelas yang mewarisi Thread
class MyThread extends Thread {
    private String threadName;
    private int counter;
    
    // Constructor
    public MyThread(String name, int count) {
        this.threadName = name;
        this.counter = count;
    }
    
    // Override method run (titik entri untuk thread baru)
    @Override
    public void run() {
        System.out.println(threadName + " mulai berjalan...");
        
        try {
            // Simulasi pekerjaan thread
            for (int i = 1; i <= counter; i++) {
                System.out.println(threadName + " - Iterasi ke: " + i);
                
                // Sleep untuk simulasi delay
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println(threadName + " diinterupsi!");
        }
        
        System.out.println(threadName + " selesai berjalan.");
    }
}

public class thread {
    public static void main(String[] args) {
         System.out.println("=== PROGRAM DEMONSTRASI THREAD ===");
        System.out.println("Thread utama mulai berjalan...");
        
        // Membuat objek dari kelas yang mewarisi Thread
        MyThread thread1 = new MyThread("Thread-1", 5);
        MyThread thread2 = new MyThread("Thread-2", 3);
        
        // Menampilkan informasi thread sebelum start
        System.out.println("Status Thread-1 sebelum start: " + thread1.getState());
        System.out.println("Status Thread-2 sebelum start: " + thread2.getState());
        
        // Memanggil start() untuk memulai eksekusi thread
        System.out.println("\nMemulai thread...");
        thread1.start();
        thread2.start();
        
        // Menunggu thread selesai
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Thread utama diinterupsi!");
        }
        
        System.out.println("\nStatus Thread-1 setelah selesai: " + thread1.getState());
        System.out.println("Status Thread-2 setelah selesai: " + thread2.getState());
        System.out.println("Thread utama selesai.");
        
    }
    
}

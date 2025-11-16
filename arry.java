/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author intan
 */
import java.util.Arrays;
import java.util.Scanner;
public class arry {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        
        // SOAL 1: Tiga variasi syntax untuk membuat array integer
        System.out.println("=== SOAL 1: Tiga Variasi Syntax Array Integer ===");
        
        // Variasi 1: Deklarasi dan inisialisasi langsung
        int[] array1 = {1, 2, 3, 4, 5};
        System.out.println("Variasi 1: " + Arrays.toString(array1));
        
        // Variasi 2: Deklarasi kemudian inisialisasi
        int[] array2 = new int[3];
        array2[0] = 10;
        array2[1] = 20;
        array2[2] = 30;
        System.out.println("Variasi 2: " + Arrays.toString(array2));
        
        // Variasi 3: Deklarasi dengan new keyword
        int[] array3 = new int[]{7, 8, 9, 10};
        System.out.println("Variasi 3: " + Arrays.toString(array3));
        
        System.out.println();
 
    }
}

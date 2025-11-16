/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author intan
 */
import java.util.ArrayList;

public class sintaks {
    public static void main(String[] args) {
        System.out.println("=== PROGRAM MENAMPUNG BERBAGAI TIPE DATA ===");
        
        // DATA: {19, 0.2, 'C', "Java", true}
        
        // CARA 1: Menggunakan Object[] array (bisa menampung berbagai tipe)
        System.out.println("\n1. MENGGUNAKAN Object[] ARRAY:");
        System.out.println("-----------------------------");
        
        Object[] mixedArray = {19, 0.2, 'C', "Java", true};
        
        System.out.println("Isi Object[] array:");
        for (int i = 0; i < mixedArray.length; i++) {
            System.out.println("Index [" + i + "]: " + mixedArray[i] + 
                             " (Tipe: " + mixedArray[i].getClass().getSimpleName() + ")");
        }
      
    }
    
}

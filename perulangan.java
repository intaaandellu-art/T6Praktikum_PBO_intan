/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author intan
 */
public class perulangan {
    public static void main(String[] args) {
 
        System.out.println("=== DUA MACAM PERULANGAN ARRAY ===");
        
        // Array yang diberikan
        int[] age = {12, 4, 5, 2, 6};
        
        System.out.println("Array: {12, 4, 5, 2, 6}");
        System.out.println();
        
        // 1: Perulangan for biasa
        System.out.println("1. PERULANGAN FOR BIASA:");
        System.out.println("------------------------");
        for (int i = 0; i < age.length; i++) {
            System.out.println("Indeks [" + i + "] = " + age[i]);
        }
        
        System.out.println();
        
        // 2: Perulangan for-each (enhanced for loop)
        System.out.println("2. PERULANGAN FOR-EACH:");
        System.out.println("-----------------------");
        int index = 0;
        for (int nilai : age) {
            System.out.println("Elemen ke-" + (index++) + " = " + nilai);
        }
    }
}
    

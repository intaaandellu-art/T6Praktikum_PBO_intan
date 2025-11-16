/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author intan
 */
import java.util.Arrays;
public class array_2 {
    
    public static void main(String[] args) {
        System.out.println("=== Mengubah Nilai Array String ===\n");
        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};
        System.out.println("Array mobil sebelum diubah: \n" + Arrays.toString(mobil));
        
        // Mengubah nilai "Suzuki" menjadi "Toyota"
        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                mobil[i] = "Toyota";
                System.out.println("\nNilai pada indeks " + i + " telah diubah menjadi: " + mobil[i]);
                break;
            }
        }
        System.out.print("\nArray mobil setelah diubah: \n" + Arrays.toString(mobil));
        
        System.out.println();
   
    }
}

    
    


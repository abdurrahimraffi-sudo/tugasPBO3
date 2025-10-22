/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas3_4;

import java.util.Scanner;

/**
 *
 * @author F E Y
 */
public class Tugas3_4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Program Hitung Gaya Sentripetal (Fs = m * v^2 / r)");
            System.out.println("-------------------------------------------------");
            
            // Input Massa (m)
            System.out.print("Masukkan massa benda (m) dalam kg: ");
            double massa = input.nextDouble();
            
            // Input Kecepatan (v)
            System.out.print("Masukkan kecepatan linier (v) dalam m/s: ");
            double kecepatan = input.nextDouble();
            
            // Input Jari-jari (r)
            System.out.print("Masukkan jari-jari lintasan (r) dalam meter: ");
            double jariJari = input.nextDouble();
            
            // Hitung Gaya Sentripetal (Fs)
            double gayaSentripetal = (massa * kecepatan * kecepatan) / jariJari;
            
            // Tampilkan Hasil
            System.out.println("\n--- Hasil Perhitungan ---");
            System.out.printf("Massa (m) = %.2f kg\n", massa);
            System.out.printf("Kecepatan (v) = %.2f m/s\n", kecepatan);
            System.out.printf("Jari-jari (r) = %.2f meter\n", jariJari);
            System.out.printf("Gaya Sentripetal (Fs) = %.2f Newton\n", gayaSentripetal);
        }
    }
    
}

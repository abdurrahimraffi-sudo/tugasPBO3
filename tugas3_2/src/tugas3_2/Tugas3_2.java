/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas3_2;

import java.util.Scanner;

/**
 *
 * @author F E Y
 */
public class Tugas3_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Program Hitung Pembelanjaan");
            System.out.println("----------------------------");
            
            // Input
            System.out.print("Masukkan Total Belanja (Rp): ");
            double totalBelanja = input.nextDouble();
            
            System.out.print("Masukkan Diskon (%)       : ");
            double diskonPersen = input.nextDouble();
            
            System.out.print("Masukkan Jumlah Bayar (Rp)  : ");
            double bayar = input.nextDouble();
            
            // Perhitungan
            double diskonRp = totalBelanja * (diskonPersen / 100.0);
            double totalDibayar = totalBelanja - diskonRp;
            double kembalian = bayar - totalDibayar;
            
            // Output Hasil
            System.out.println("\n--- Rincian Pembayaran ---");
            System.out.printf("Total Belanja          : Rp %,.2f\n", totalBelanja);
            System.out.printf("Diskon (%.0f%%)          : Rp %,.2f\n", diskonPersen, diskonRp);
            System.out.println("--------------------------------");
            System.out.printf("Total yang harus dibayar : *Rp %,.2f*\n", totalDibayar);
            System.out.printf("Bayar                  : Rp %,.2f\n", bayar);
            System.out.printf("Kembalian              : *Rp %,.2f*\n", kembalian);
        }
    }
    
}

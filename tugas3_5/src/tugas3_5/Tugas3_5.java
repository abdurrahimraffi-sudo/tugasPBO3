/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas3_5;

import java.util.Scanner;

/**
 *
 * @author F E Y
 */
public class Tugas3_5 {
 // Metode untuk mengkonversi Jam, Menit, Detik ke total Detik
    public static long waktuKeDetik(int jam, int menit, int detik) {
        return (long)jam * 3600 + (long)menit * 60 + detik;
    }

    // Metode untuk mengkonversi total Detik kembali ke format Jam, Menit, Detik
    public static String detikKeWaktu(long totalDetik) {
        long jam = totalDetik / 3600;
        long sisaDetik = totalDetik % 3600;
        long menit = sisaDetik / 60;
        long detik = sisaDetik % 60;
        return jam + " jam, " + menit + " menit, " + detik + " detik";
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     // Metode untuk mengkonversi Jam, Menit, Detik ke total Detik
 
  
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Program Hitung Selisih Waktu");
            System.out.println("----------------------------");
            
            // Input Waktu Pertama
            System.out.println("Masukkan Waktu Pertama (Waktu A):");
            System.out.print("Jam A: ");
            int jamA = input.nextInt();
            System.out.print("Menit A: ");
            int menitA = input.nextInt();
            System.out.print("Detik A: ");
            int detikA = input.nextInt();
            long totalDetikA = waktuKeDetik(jamA, menitA, detikA);
            
            // Input Waktu Kedua
            System.out.println("\nMasukkan Waktu Kedua (Waktu B):");
            System.out.print("Jam B: ");
            int jamB = input.nextInt();
            System.out.print("Menit B: ");
            int menitB = input.nextInt();
            System.out.print("Detik B: ");
            int detikB = input.nextInt();
            long totalDetikB = waktuKeDetik(jamB, menitB, detikB);
            
            // Hitung Selisih
            long selisihTotalDetik = Math.abs(totalDetikA - totalDetikB); // Menggunakan nilai absolut
            String selisihWaktu = detikKeWaktu(selisihTotalDetik);
            
            // Tampilkan Hasil
            System.out.println("\n--- Hasil Selisih Waktu ---");
            System.out.println("Waktu A: " + jamA + " jam, " + menitA + " menit, " + detikA + " detik");
            System.out.println("Waktu B: " + jamB + " jam, " + menitB + " menit, " + detikB + " detik");
            System.out.println("Selisih Waktu adalah: " + selisihWaktu);
        }
    }
    
}

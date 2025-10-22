/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas3_6;

import java.util.Scanner;

/**
 *
 * @author F E Y
 */
public class Tugas3_6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            final int KECEPATAN_CETAK = 1; // 1 lembar per detik
            
            System.out.println("Program Hitung Waktu Cetak Novel");
            System.out.println("Kecepatan Cetak: " + KECEPATAN_CETAK + " lembar/detik");
            System.out.println("------------------------------------");
            
            // Input
            System.out.print("Masukkan jumlah novel yang akan dicetak: ");
            long jumlahNovel = input.nextLong();
            
            System.out.print("Masukkan tebal per novel (lembar): ");
            long tebalPerNovel = input.nextLong();
            
            // Perhitungan Total Lembar
            long totalLembar = jumlahNovel * tebalPerNovel;
            
            // Perhitungan Total Waktu (detik)
            long totalWaktuDetik = totalLembar / KECEPATAN_CETAK;
            
            // Konversi Detik ke Jam, Menit, Detik
            long detikHari = 86400;
            long detikJam = 3600;
            long detikMenit = 60;
            
            // Jika diminta hanya Jam, Menit, Detik (tidak perlu Hari)
            // long hari = totalWaktuDetik / detikHari; // Jika ingin menghitung Hari
            long sisaWaktu = totalWaktuDetik;
            
            long jam = sisaWaktu / detikJam;
            sisaWaktu = sisaWaktu % detikJam;
            
            long menit = sisaWaktu / detikMenit;
            long detik = sisaWaktu % detikMenit;
            
            // Tampilkan Hasil
            System.out.println("\n--- Hasil Perhitungan ---");
            System.out.println("Total Lembar yang dicetak: " + totalLembar + " lembar");
            System.out.println("Total Waktu yang dibutuhkan (detik): " + totalWaktuDetik + " detik");
            System.out.println("Total Waktu dalam format Jam, Menit, Detik:");
            System.out.println("*" + jam + " jam, " + menit + " menit, " + detik + " detik*");
        } // 1 lembar per detik
    }
    
}

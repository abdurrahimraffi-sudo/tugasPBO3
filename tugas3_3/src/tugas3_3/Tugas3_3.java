/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas3_3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

/**
 *
 * @author F E Y
 */
public class Tugas3_3 {

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
    public static void main(String[] args) throws IOException {
      
        // --- Menggunakan Scanner ---
        System.out.println("--- Menggunakan Scanner ---");
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan Nama (Scanner): ");
        String namaScanner = sc.nextLine();
        System.out.print("Masukkan Usia (Scanner): ");
        int usiaScanner = sc.nextInt(); // Langsung membaca integer
        System.out.println("Halo, " + namaScanner + ". Usia Anda: " + usiaScanner);
        
        // Catatan: Setelah nextInt(), Scanner dapat meninggalkan karakter newline (\n) yang dapat 
        // mengganggu nextLine() berikutnya. Namun di contoh ini tidak ada nextLine() lagi.

        // --- Menggunakan BufferedReader ---
        System.out.println("\n--- Menggunakan BufferedReader ---");
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        System.out.print("Masukkan Pekerjaan (BufferedReader): ");
        String pekerjaanBR = br.readLine();
        
        System.out.print("Masukkan Gaji (BufferedReader): ");
        String gajiStr = br.readLine();
        double gajiBR = Double.parseDouble(gajiStr); // Membutuhkan konversi

        System.out.println("Pekerjaan Anda: " + pekerjaanBR + ". Gaji: " + gajiBR);

        // sc.close(); // Sebaiknya tutup Scanner setelah selesai digunakan
        // br.close(); // Sebaiknya tutup BufferedReader setelah selesai digunakan
    }
    
}

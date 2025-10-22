/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas3_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author F E Y
 */
public class Tugas3_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Inisialisasi BufferedReader dan InputStreamReader
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        System.out.println("Program Hitung Total Buah yang Dibeli");
        System.out.println("-------------------------------------");

        try {
            // Input Mangga yang Dibeli
            System.out.print("Masukkan jumlah Mangga yang dibeli (pcs): ");
            String manggaStr = br.readLine();
            int manggaDibeli = Integer.parseInt(manggaStr);

            // Input Jambu (melalui perantara jumlah tetangga dan per pcs)
            System.out.print("Masukkan jumlah tetangga yang diberi Jambu: ");
            String tetanggaStr = br.readLine();
            int jumlahTetangga = Integer.parseInt(tetanggaStr);

            System.out.print("Masukkan pcs Jambu per tetangga: ");
            String jambuPerTetanggaStr = br.readLine();
            int jambuPerTetangga = Integer.parseInt(jambuPerTetanggaStr);
            
            // Input Mangga Busuk (tidak digunakan untuk menghitung total buah yang dibeli, hanya untuk informasi)
            System.out.print("Masukkan pcs Mangga yang busuk (informasi): ");
            String busukStr = br.readLine();
            int manggaBusuk = Integer.parseInt(busukStr);
            
            // Perhitungan Total Buah yang Dibeli
            int jambuDibeli = jumlahTetangga * jambuPerTetangga;
            int totalBuahDibeli = manggaDibeli + jambuDibeli;

            // Output Hasil
            System.out.println("\n--- Hasil Perhitungan ---");
            System.out.println("Mangga yang Dibeli : " + manggaDibeli + " pcs");
            System.out.println("Jambu yang Dibeli  : " + jumlahTetangga + " x " + jambuPerTetangga + " = " + jambuDibeli + " pcs");
            System.out.println("Total Mangga tersedia : " + (manggaDibeli - manggaBusuk) + " pcs");
            System.out.println("Total Buah yang Dibeli (Mangga + Jambu): *" + totalBuahDibeli + " pcs*");

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan I/O: " + e.getMessage());
        } catch (NumberFormatException e) {
             System.out.println("Input yang dimasukkan harus berupa angka.");
        }
        // Jangan lupa menangani IOException yang wajib ada saat menggunakan BufferedReader.
    }
    
}

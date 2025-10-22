/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas3_7;

import java.io.IOException;
import java.util.Scanner;



/**
 *
 * @author F E Y
 */
public class Tugas3_7 {

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
    public static void main(String[] args) throws IOException {
         
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Program Hitung Gaji Bersih Pegawai");
            System.out.println("----------------------------------");
            
            // Input Data Karyawan (dianggap input dari user, meskipun data contoh sudah ada)
            // Kita hanya akan fokus pada input yang berbentuk numerik untuk perhitungan.
            System.out.print("Masukkan Gaji Pokok (P1): ");
            double gajiPokok = input.nextDouble();
            
            System.out.print("Masukkan Tunjangan Jabatan (P2): ");
            double tunjanganJabatan = input.nextDouble();
            
            System.out.print("Masukkan Tunjangan Istri (P3): ");
            double tunjanganIstri = input.nextDouble();
            
            System.out.print("Masukkan Tunjangan Anak (P4): ");
            double tunjanganAnak = input.nextDouble();
            
            // 1. Hitung Total Gaji
            double totalGaji = gajiPokok + tunjanganJabatan + tunjanganIstri + tunjanganAnak;
            
            // 2. Hitung Pajak Penghasilan (10%)
            final double TARIF_PAJAK = 0.10; // 10%
            double pajakPenghasilan = TARIF_PAJAK * totalGaji;
            
            // 3. Hitung Gaji Bersih
            double gajiBersih = totalGaji - pajakPenghasilan;
            
            // Output Hasil
            System.out.println("\n--- Rincian Gaji ---");
            System.out.printf("Total Gaji (P1+P2+P3+P4) : Rp %,.2f\n", totalGaji);
            System.out.printf("Pajak Penghasilan (10%%) : Rp %,.2f\n", pajakPenghasilan);
            System.out.println("----------------------------------");
            System.out.printf("Gaji Bersih               : *Rp %,.2f*\n", gajiBersih);
        }
    }
    
}

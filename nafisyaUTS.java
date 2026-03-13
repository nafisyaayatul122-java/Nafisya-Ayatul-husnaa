/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.nafis;

/**
 *
 * @author asus
 */
import java.util.Scanner;

public class nafisyaUTS {
    
    public static void main(String[] args){
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah mata kuliah: ");
        int jumlah = input.nextInt();
        input.nextLine();
        
        String[] namaMatkul =  new String[jumlah];
        int[] sksMatkul = new int[jumlah];
        String[] nilaiHuruf = new String[jumlah];
        
        for (int i = 0; i < jumlah; i++) {
            
            System.out.println("\nData Mata Kuliah Ke-" + (i+1));
            
            System.out.print("Nama Mata Kulah: ");
            namaMatkul[i] = input.nextLine();
            
            System.out.print("Jumlah SKS: ");
            sksMatkul[i] = input.nextInt();
            input.nextLine();
            
            System.out.print("Nilai Huruf: ");
            nilaiHuruf[i] = input.nextLine();  
        }
        
        double totalMutu = 0;
        int totalSKS = 0;
        
        for (int i = 0; i < jumlah; i++) {
            
            double bobot = 0;
            if (nilaiHuruf[i].equalsIgnoreCase("A"))
                bobot = 4.0;
            else if (nilaiHuruf[i].equalsIgnoreCase("A-"))
                bobot = 3.7;
            else if (nilaiHuruf[i].equalsIgnoreCase("B+"))
                bobot = 3.3;
            else if (nilaiHuruf[i].equalsIgnoreCase("B"))
                bobot = 3.0;
            else if (nilaiHuruf[i].equalsIgnoreCase("B-"))
                bobot = 2.7;
            else if (nilaiHuruf[i].equalsIgnoreCase("C+"))
                bobot = 2.3;
            else if (nilaiHuruf[i].equalsIgnoreCase("C"))
                bobot = 2.0;
            else if (nilaiHuruf[i].equalsIgnoreCase("D"))
                bobot = 1.0;
            else
                bobot = 0.0;
            
            double mutu = bobot * sksMatkul[i];
            
            totalMutu += mutu;
            totalSKS += sksMatkul[i];
        }
        
        double ips = totalMutu / totalSKS;
        
        System.out.println("\nIPS Semester: " + ips);
    }
}
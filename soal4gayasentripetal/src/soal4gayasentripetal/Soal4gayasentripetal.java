/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package soal4gayasentripetal;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Soal4gayasentripetal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan massa (kg): ");
        double m = sc.nextDouble();

        System.out.print("Masukkan kecepatan (m/s): ");
        double v = sc.nextDouble();

        System.out.print("Masukkan jari-jari (m): ");
        double r = sc.nextDouble();

        double fc = (m * v * v) / r;

        System.out.println("Gaya Sentripetal (Fc) = " + fc + " N");
    

        // TODO code application logic here
    }
    
}

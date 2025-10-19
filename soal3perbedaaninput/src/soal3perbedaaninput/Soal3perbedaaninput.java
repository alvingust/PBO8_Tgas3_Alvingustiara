/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package soal3perbedaaninput;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Soal3perbedaaninput {

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) throws IOException {
        // Menggunakan Scanner
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nama (Scanner): ");
        String nama1 = sc.nextLine();

        // Menggunakan BufferedReader
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Masukkan nama (BufferedReader): ");
        String nama2 = br.readLine();

        System.out.println("Nama dari Scanner       : " + nama1);
        System.out.println("Nama dari BufferedReader: " + nama2);
    }
}

   
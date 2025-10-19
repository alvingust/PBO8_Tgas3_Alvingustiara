/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package soal5buahsiska;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author ASUS
 */
public class Soal5BuahSiska {

    /**
     * @param args the command line arguments
     */
        
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int mangga = 70;
        int jambuPerTetangga = 30;
        int jumlahTetangga = 4;
        int manggaBusuk = 15;

        int totalJambu = jambuPerTetangga * jumlahTetangga;
        int totalBuah = (mangga - manggaBusuk) + totalJambu;

        System.out.println("Total buah mangga bagus : " + (mangga - manggaBusuk));
        System.out.println("Total buah jambu        : " + totalJambu);
        System.out.println("Total seluruh buah      : " + totalBuah);
    }
}

        
   
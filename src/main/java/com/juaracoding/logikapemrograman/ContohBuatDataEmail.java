package com.juaracoding.logikapemrograman;

import java.util.Random;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 12/02/2026 21:22
@Last Modified 12/02/2026 21:22
Version 1.0
*/
public class ContohBuatDataEmail {

    /**
     * huruf kecil 8-16 karakter
     * angka 1-3 digit
     * @
     * provider - gmail dll
     * .
     * domain - com,co.id dll
     * @param args
     */
    public static void main(String[] args) {
        Random random = new Random();
        String strHurufKecil = "abcdefghijklmnopqrstuvwxyz";
        char chArr [] = strHurufKecil.toCharArray();
        String [] strProvider = {"gmail","ymail","yahoo","rocketmail"};
        String [] strDomain = {"com","co.id","id","edu","gov"};
        StringBuilder sBuild = new StringBuilder();
        for (int m = 0; m < 1000; m++) {
            sBuild.setLength(0);
            int intNamaEmail = random.nextInt(8,17);
            for (int i = 0; i < intNamaEmail; i++) {
                sBuild.append(chArr[random.nextInt(chArr.length)]);
            }
            sBuild.append(random.nextInt(1,1000)).append("@").
                    append(strProvider[random.nextInt(strProvider.length)]).append(".").append(strDomain[random.nextInt(strDomain.length)]);
            System.out.println("Email : "+sBuild);
        }
    }
}
package com.juaracoding.logikapemrograman;

import java.util.Scanner;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 12/02/2026 21:00
@Last Modified 12/02/2026 21:00
Version 1.0
*/
public class ContohPalindrom {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input Teks : ");
        String strInput = scanner.next();

        /**
         * k o d o k - k o d o k
         * buah - haub
         * malam - malam
         */
        String strTampung = "";
        char chArr [] = strInput.toCharArray();
        for (int i = (chArr.length-1); i >= 0; i--) {
            strTampung = strTampung+chArr[i];
        }
        if(strTampung.equalsIgnoreCase(strInput)){
            System.out.println("Palindrom");
        }else{
            System.out.println("Bukan Palindrom");
        }

    }
}

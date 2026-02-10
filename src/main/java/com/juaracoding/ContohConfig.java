package com.juaracoding;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 09/02/2026 21:20
@Last Modified 09/02/2026 21:20
Version 1.0
*/
public class ContohConfig {

    public static void main(String[] args) {
//        System.out.println("Apakah Saya?");
        for (String s:
             args) {
            System.out.println(s);
        }
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

package com.juaracoding.exceptionhandle;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 11/02/2026 21:28
@Last Modified 11/02/2026 21:28
Version 1.0
*/
public class CobaHandle {

    public static void main(String[] args) {
        CobaValidasiThrow cobaValidasiThrow = new CobaValidasiThrow();
        try {
            cobaValidasiThrow.printThread();
        } catch (InterruptedException e) {
            System.out.println("KIRIM SMS !!");
        }
    }
}

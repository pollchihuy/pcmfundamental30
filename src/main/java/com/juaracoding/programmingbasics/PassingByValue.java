package com.juaracoding.programmingbasics;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 10/02/2026 20:11
@Last Modified 10/02/2026 20:11
Version 1.0
*/
public class PassingByValue {

    public static void main(String[] args) {
        int intX = 12;// rt1rw13
        int intY = intX;//rt11rw14
        intY = 13;
        System.out.println("Nilai IntX adalah : "+intX);
    }
}

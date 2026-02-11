package com.juaracoding.stringobject;

import java.util.Scanner;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 11/02/2026 19:37
@Last Modified 11/02/2026 19:37
Version 1.0
*/
public class PenjelasanIO {

    public static void main(String[] args) {
//        int intCoba = 20;//hardcode
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan Bilangan Bulat : ");
        int intCoba = scanner.nextInt();//hardcode
        System.out.println("Nilai yang dimasukkan adalah "+intCoba);
        System.out.print("Masukkan Bilangan Desimal : ");
        double douCoba = scanner.nextDouble();
        System.out.println("Nilai yang dimasukkan adalah "+douCoba);
        scanner.close();

    }
}

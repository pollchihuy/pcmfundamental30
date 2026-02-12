package com.juaracoding.perulangan;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 12/02/2026 19:24
@Last Modified 12/02/2026 19:24
Version 1.0
*/
public class ContohBreak {

    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            System.out.println("Belum ketemu");
            if(i==4){
                System.out.println("Sudah Ketemu");
                break;
            }
        }
//        System.out.println();
//        System.out.println();
//        for (int i = 0; i < 11; i++) {
//            if(i%2==0){
//                continue;
//            }
//            System.out.println(i);
//        }

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 5; j++) {
                if(j==3){
                    break;
                }
            }
        }
    }
}

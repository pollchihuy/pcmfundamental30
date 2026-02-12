package com.juaracoding.array;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 12/02/2026 20:19
@Last Modified 12/02/2026 20:19
Version 1.0
*/
public class ContohLinearSearch {

    public static void main(String[] args) {
        /**
         * Linear Search
         * 1 s.d 1.000.000 (500.001) (500.001)
         *
         * Binary Search
         * 1 s.d 1.000.000 (500.001) (2)
         */

        int intArr [] = {71,41,22,34,88};
        int intData = 22;
        boolean isFound = false;
        for (int i = 0; i < intArr.length; i++) {
            if(intArr[i]==intData){
                isFound = true;
                System.out.println("Data Ditemukan pada indeks ke "+i);
                break;
            }
        }
        if(!isFound){
            System.out.println("Data tidak ditemukan");
        }

    }
}

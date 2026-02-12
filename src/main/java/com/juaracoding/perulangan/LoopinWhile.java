package com.juaracoding.perulangan;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 12/02/2026 19:13
@Last Modified 12/02/2026 19:13
Version 1.0
*/
public class LoopinWhile {

    public static void main(String[] args) {
        int intX=10;

        while(intX!=0 && intX>0){
            //infinite loop - looping tiada akhir
            System.out.println("Nilai int X : "+intX);
            intX--;
        }
    }
}

package com.juaracoding.perulangan;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 12/02/2026 19:20
@Last Modified 12/02/2026 19:20
Version 1.0
*/
public class LoopingDoWhile {

    public static void main(String[] args) {
        boolean isValid = false;
        int intX = 0;
        do{
            System.out.println("Pengecekan username Password");
            if(intX<4){
                intX++;
            }
            if(intX==3){
                isValid=true;
            }
        }while(!isValid);
    }
}

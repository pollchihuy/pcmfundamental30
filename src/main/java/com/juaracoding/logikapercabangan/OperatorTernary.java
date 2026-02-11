package com.juaracoding.logikapercabangan;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 11/02/2026 20:27
@Last Modified 11/02/2026 20:27
Version 1.0
*/
public class OperatorTernary {

    public static void main(String[] args) {
        int intX = 10;
        if(intX==10){
            System.out.println("nilanya 10");
        }else {
            System.out.println("bukan 10");
        }
        String strPrint = "";
        strPrint = ((intX==10) && (5<6))?"nilainya 10":"bukan 10";
        System.out.println(strPrint);

        Integer intY =null;

        intY = intY==null?0:intY;
        System.out.println("Nilai intY adalah "+intY);
    }
}

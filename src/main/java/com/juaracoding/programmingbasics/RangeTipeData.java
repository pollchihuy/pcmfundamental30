package com.juaracoding.programmingbasics;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 10/02/2026 19:19
@Last Modified 10/02/2026 19:19
Version 1.0
*/
public class RangeTipeData {

    public static void main(String[] args) {
        System.out.println("Nilai Maks Tipe Data Byte "+Byte.MAX_VALUE);
        System.out.println("Nilai Min Tipe Data Byte "+Byte.MIN_VALUE);
        System.out.println("Nilai Maks Tipe Data Integer "+Integer.MAX_VALUE);
        System.out.println("Nilai Maks Tipe Data Long "+Long.MAX_VALUE);

        byte byteX = 2;
        short shoX = 32767;
        int intX = 2147483647;
        long loX = 9223372036854775807L;
        long loY = 1L;
        float floX = 2.0F;
        double douX = 2.0;

        char chX = 'a';//ASCII
        String strX = "Ada Ape ?";//char array
        System.out.println(strX);
        //kalau input : Kamu _sudah mengambil @100 /pcs
        //kalau output : 446
        // kalau input : apa gitu dech!
        // berapa output nya ?
        //buatkan programnya
        System.out.println("\\");// \
        boolean isValid = true;
//        if(isValid==true)
//        if(isValid)//sintatical
//        if(isValid==false)
//        if(!isValid)
        byte byteM = 2;
        int intM = byteM;//passing by value / casting
        short shoM = byteM;//passing by value / casting
        String strM = "2";
        int intY = Integer.parseInt(strM);

        short shoZ = 4217;
        byte byteZ = (byte) shoZ;
        System.out.println("Casting short ke byte "+byteZ);
    }
}

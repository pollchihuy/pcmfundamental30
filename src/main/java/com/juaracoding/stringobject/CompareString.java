package com.juaracoding.stringobject;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 11/02/2026 19:23
@Last Modified 11/02/2026 19:23
Version 1.0
*/
public class CompareString {

    public static void main(String[] args) {
        String str1 = new String("dono");
        String str2 = new String("Dono");
        System.out.println(str1.equalsIgnoreCase(str2));// 5 == 5
//        System.out.println(str1==str2);// 5 == 5
        String strToken = "Bearer 90u0in1oinonerthi0ph14-===";
//        strToken = strToken.substring(7);
        strToken = strToken.substring(7,11);
        System.out.println("Token : "+strToken);

        if(true){
            return;
        }
        System.out.println("Token".contains("oK"));
        System.out.println("kecil".toUpperCase());
        System.out.println("BESAR".toLowerCase());

    }
}

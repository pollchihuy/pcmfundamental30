package com.juaracoding.stringobject;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 10/02/2026 21:38
@Last Modified 10/02/2026 21:38
Version 1.0
*/
public class ContohString {

    public static void main(String[] args) {
        String strX = "Ada Apa Hari ini ?";//String pool Memory
        System.out.println(strX.length());//Built In Function

        System.out.println("INI ".concat(" Sama Yaa"));
        System.out.println("INI "+" Sama Yaa"+3.0+" 27 itu adalah "+false+" huehahahah");
        System.out.println("INI "+2);

        StringBuilder sBuild = new StringBuilder();
        sBuild.setLength(0);
        String strTampung = sBuild.append("INI ").append(" Sama Yaa").append(3.0).
                append(" 27 itu adalah ").append(false).append(" huehahahah").append(" Sama Yaa").
                append(3.0).append(" 27 itu adalah ").append(false).append(" huehahahah").
                append(" Sama Yaa").append(3.0).append(" 27 itu adalah ").append(false).
                append(" huehahahah").append(" Sama Yaa").append(3.0).append(" 27 itu adalah ").
                append(false).append(" huehahahah").append(" Sama Yaa").append(3.0).
                append(" 27 itu adalah ").append(false).append(" huehahahah").
                append(" Sama Yaa").append(3.0).append(" 27 itu adalah ").
                append(false).append(" huehahahah").append(" Sama Yaa").append(3.0).
                append(" 27 itu adalah ").append(false).append(" huehahahah").append(" Sama Yaa").
                append(3.0).append(" 27 itu adalah ").append(false).append(" huehahahah").append(" Sama Yaa").
                append(3.0).append(" 27 itu adalah ").append(false).append(" huehahahah").toString();
        System.out.println("Nilai StrTampung Adalah "+strTampung);

        sBuild.setLength(0);
        strTampung = sBuild.toString();
        sBuild.setLength(0);
        System.out.println(sBuild.append("Nilai StrTampung Adalah ").append(strTampung).toString());
//        int intX = 12;
    }
}

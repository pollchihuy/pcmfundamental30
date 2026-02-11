package com.juaracoding.logikapercabangan;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 11/02/2026 20:20
@Last Modified 11/02/2026 20:20
Version 1.0
*/
public class VokalKonsonan {

    public static void main(String[] args) {
        String strInput = "e";
        if(strInput.equals("a") ||
                strInput.equals("i")||
                strInput.equals("u")||
                strInput.equals("e")||
                strInput.equals("o")
        ){
            System.out.println("adalah huruf vokal");
        }else{
            System.out.println("adalah huruf konsonan");
        }

        if(strInput.equals("b")||
                strInput.equals("c")||
                strInput.equals("d")||
                strInput.equals("f")||
                strInput.equals("g")||
                strInput.equals("h")||
                strInput.equals("j")||
                strInput.equals("k")||
                strInput.equals("l")
        ){
            System.out.println("adalah huruf konsonan");
        }else{
            System.out.println("adalah huruf vokal");
        }
    }
}

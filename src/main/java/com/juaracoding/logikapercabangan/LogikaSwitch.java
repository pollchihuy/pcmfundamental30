package com.juaracoding.logikapercabangan;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 11/02/2026 20:13
@Last Modified 11/02/2026 20:13
Version 1.0
*/
public class LogikaSwitch {

    public static void main(String[] args) {
        int intInput = 2;

        if(intInput==0){
            System.out.println("ini adalah 0");
        }else if(intInput==1){
            System.out.println("ini adalah 1");
        }else if(intInput==2){
            System.out.println("ini adalah 2");
        }else {
            System.out.println("ini adalah else");
        }

        switch (intInput){
            case 0 :
                System.out.println("ini adalah 0");break;
            case 1:
                System.out.println("ini adalah 1");break;
            case 2:
                System.out.println("ini adalah 2");break;
            default:
                System.out.println("ini adalah default ");break;
        }
    }
}

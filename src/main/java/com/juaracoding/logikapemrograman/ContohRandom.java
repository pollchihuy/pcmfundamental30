package com.juaracoding.logikapemrograman;

import java.util.Random;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 12/02/2026 21:13
@Last Modified 12/02/2026 21:13
Version 1.0
*/
public class ContohRandom {

    public static void main(String[] args) {
        Random random = new Random();
        for (int i = 0; i < 10; i++) {
//            System.out.println(random.nextInt(11));
            System.out.println(random.nextInt(11,21));
        }
        String strUndian [] = {"9408059835",
                "7845792835",
                "1890209182",
                "1209109281",
                "1271291729",
                "1287192791",
                "9834897341",
                "3987498374",
                "8475002981",
                "8394789384"
        };
        System.out.println("Pemenang nya adalah : "+strUndian[random.nextInt(strUndian.length)]);
    }
}

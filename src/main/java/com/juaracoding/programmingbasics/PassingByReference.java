package com.juaracoding.programmingbasics;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 10/02/2026 20:15
@Last Modified 10/02/2026 20:15
Version 1.0
*/
public class PassingByReference {

    public static void main(String[] args) {
        CobaClass2 cobaClass2 = new CobaClass2();
        Random r = new Random();
        //passing by reference
        CobaClass cobaClass = new CobaClass();//70177ecd
        System.out.println(cobaClass);
        System.out.println("Nilai intZ di cobaClass : "+cobaClass.intZ);
        CobaClass cobaClass1 = cobaClass;//70177ecd
        System.out.println(cobaClass1);
        System.out.println("Nilai intZ di cobaClass1 : "+cobaClass1.intZ);
        //rubah intZ di cobaClass1
        cobaClass2.ambilData(cobaClass1);
        System.out.println("Nilai intZ di cobaClass : "+cobaClass.intZ);
        List<CobaClass> l  = new ArrayList();
        l.add(new CobaClass());
        l.add(new CobaClass());
        l.add(new CobaClass());
        System.out.println(l);
        System.out.println(l.get(0).intZ);
        l.get(1).intZ = 14;
        System.out.println(l.get(1).intZ);
    }
}

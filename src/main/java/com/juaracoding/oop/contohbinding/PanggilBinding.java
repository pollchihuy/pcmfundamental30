package com.juaracoding.oop.contohbinding;

import com.juaracoding.oop.Manager;

import java.util.ArrayList;
import java.util.List;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 16/02/2026 20:17
@Last Modified 16/02/2026 20:17
Version 1.0
*/
public class PanggilBinding {
    public static void main(String[] args) {
        ClassB b = new ClassB();
        b.fungsi1();

        ClassA a = new ClassB();

        List l = new ArrayList();//11 -> 6 MB
        ArrayList aL = new ArrayList();//50 35 -> 25MB

        Manager manager = new Manager();

    }
}

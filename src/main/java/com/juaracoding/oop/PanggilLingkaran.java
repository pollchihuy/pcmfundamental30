package com.juaracoding.oop;

import com.juaracoding.oop.listobject.Lingkaran;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 13/02/2026 21:17
@Last Modified 13/02/2026 21:17
Version 1.0
*/
public class PanggilLingkaran {


    public static void main(String[] args) {
        /**
         * Read Only
         */
        Lingkaran lingkaran = new Lingkaran(2.0,3.0);
        System.out.println("Diameter : "+lingkaran.getDiameter());
        System.out.println("Jari-Jari : "+lingkaran.getJariJari());
    }
}

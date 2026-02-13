package com.juaracoding.oop.listobject;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 13/02/2026 20:57
@Last Modified 13/02/2026 20:57
Version 1.0
*/
public class Lingkaran {

    private static final double phi = 3.14;
    private double jariJari = 0.0;
    private double diameter = 0.0;

    public Lingkaran(double jariJari, double diameter) {
        this.jariJari = jariJari;
        this.diameter = diameter;
    }

    public double getJariJari() {
        return jariJari;
    }

    public double getDiameter() {
        return diameter;
    }
}
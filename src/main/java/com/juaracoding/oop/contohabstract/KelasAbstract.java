package com.juaracoding.oop.contohabstract;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 16/02/2026 21:00
@Last Modified 16/02/2026 21:00
Version 1.0
*/
public abstract class KelasAbstract {

    public void panggil(){
        System.out.println(calling());
    }

    public abstract String calling();
}

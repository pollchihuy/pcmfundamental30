package com.juaracoding.method.aksesmodif;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 13/02/2026 19:58
@Last Modified 13/02/2026 19:58
Version 1.0
*/
public class ClassModif1 {

    /**
     * public
     * protected
     * no modifier
     * private
     */
    void panggilIni(){
        ImplementMethod.notifOK();
        System.out.println("Ini dipanggil!");
    }
    public void panggilItu(){
        ImplementMethod.notifOK();
        panggilIni();
        System.out.println("Itu dipanggil !!");
    }
}

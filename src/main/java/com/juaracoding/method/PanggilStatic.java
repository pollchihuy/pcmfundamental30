package com.juaracoding.method;

import com.juaracoding.method.aksesmodif.ImplementMethod;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 13/02/2026 20:17
@Last Modified 13/02/2026 20:17
Version 1.0
*/
public class PanggilStatic {

    /**
     * konfigurasi
     * pasti isi username password url database
     * pasti isi username password host stmp
     * pasti isi username password url whatsapp gateway
     * pasti isi api key secret key cloud_name cloudinary
     */
    public static void main(String[] args) {
        ContohStatic c1 = new ContohStatic();
        System.out.println("Ref C1 : "+c1);
        c1.getCount("C1");
        ContohStatic c2 = new ContohStatic();
        System.out.println("Ref C2 : "+c2);
        c2.getCount("C2");
        ContohStatic c3 = new ContohStatic();
        System.out.println("Ref C3 : "+c3);
        c3.getCount("C3");
        ImplementMethod.notifOK();
    }
}

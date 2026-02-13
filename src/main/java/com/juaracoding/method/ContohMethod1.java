package com.juaracoding.method;

import com.juaracoding.method.aksesmodif.ImplementMethod;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 13/02/2026 19:29
@Last Modified 13/02/2026 19:29
Version 1.0
*/
public class ContohMethod1 {

    public int intX = 0;
    public static void main(String[] args) {
        try {
            cekSaldo("8728739182",null);
            ImplementMethod.notifOK();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * method
     * function
     * prosedur
     *
     * panggilFloat(floY,intF)
     */
    public static float panggilFloat(float floY,int intF) throws InterruptedException {
        Thread.sleep(1000);
        return floY*intF;
    }

    /**
     * panggilFloat(intF,floY)
     *
     */
    public static float panggilFloat(int intF,float floY) throws InterruptedException {
        Thread.sleep(1000);
        return floY*intF;
    }

    /**
     *v1
     */
    @Deprecated
    public static void cekSaldo(String noRek){
        System.out.println("Masuk ke 1 parameter");
    }

    //v2
    public static boolean cekSaldo(String noRek, String strNull) throws InterruptedException {
        System.out.println("Masuk ke 2 parameter");
        Thread.sleep(1000);
        return true;
    }

    public static void panggilProses(){
        System.out.println("Proses Dipanggil");
    }
}

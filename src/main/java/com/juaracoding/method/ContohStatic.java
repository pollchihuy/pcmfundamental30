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
public class ContohStatic {
    public int intCount=0;//masuk ke memory static 778jik

    public ContohStatic() {
        ImplementMethod.notifOK();
        intCount++;
    }

    public void getCount(String strParam){
        ImplementMethod.notifOK();
        System.out.println("Print Count + "+strParam+" - "+intCount);
    }
}

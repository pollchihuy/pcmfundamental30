package com.juaracoding.exceptionhandle;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 11/02/2026 21:22
@Last Modified 11/02/2026 21:22
Version 1.0
*/
public class CobaValidasiThrow {

    public static void main(String[] args) {
        int intY = 15;
        try{
            if(intY>10){
                throw new NullPointerException("Proses Ilegal nih bos ");
            }else {
                System.out.println("Logika sudah benar ");
            }
            System.out.println("Berhenti Disini saja !!");
        }catch (IllegalArgumentException e){
            System.out.println("Error ilegal : "+e.getMessage());
        }catch (NullPointerException e){
            System.out.println("Error Null : "+e.getMessage());
        }
    }

    public void printThread() throws InterruptedException {
        Thread.sleep(2000);
    }
}

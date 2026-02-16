package com.juaracoding.oop.contohabstract;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 16/02/2026 21:01
@Last Modified 16/02/2026 21:01
Version 1.0
*/
public class PanggilAbstract {

    public static void main(String[] args) {
        KelasAbstract ka = new KelasAbstract() {
            @Override
            public String calling() {
                return "Gue Dipanggil Bruh2 !!";
            }
        };
        ka.panggil();
//        for (int i = 0; i < 3; i++) {
//            try {
//                Thread.sleep(1000);
//                System.out.println("Detik ke : "+(i+1));
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }
        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Nama Thread Async: "+Thread.currentThread().getName());
                for (int i = 0; i < 3; i++) {
                    try {
                        Thread.sleep(1000);
                        System.out.println("Detik ke : "+(i+1));
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
        t.start();
        System.out.println("Selesai !! "+Thread.currentThread().getName());
    }
}
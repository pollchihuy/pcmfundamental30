package com.juaracoding.exceptionhandle;

import java.util.Scanner;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 11/02/2026 20:57
@Last Modified 11/02/2026 20:57
Version 1.0
*/
public class ContohTryCatchFinally {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try{
            System.out.print("Masukkan Bilangan Bulat : ");
            int intInput = scanner.nextInt();
            System.out.println("Bilangan Bulat Yang Dimasukkan adalah : "+intInput );
        }catch (Exception e){
            System.out.println("Masuk ke Catch : "+e.getMessage());
            //kirim email smtp
            //kirim pesan whatsapp
            //masukin ke database log error
        }finally {
            scanner.close();
            System.out.println("Masuk Ke Finally");
        }
    }
}

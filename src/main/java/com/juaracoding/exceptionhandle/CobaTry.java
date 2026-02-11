package com.juaracoding.exceptionhandle;

import java.util.InputMismatchException;
import java.util.Scanner;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 11/02/2026 21:07
@Last Modified 11/02/2026 21:07
Version 1.0
*/
public class CobaTry {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try{
            System.out.print("Masukkan Bilangan Bulat : ");
            int intY = scanner.nextInt();
            System.out.println("Bilangan bulat : "+intY);
        }catch (NullPointerException e){
            System.out.println(" Error Null : "+e.getMessage());
        }catch (ArithmeticException e){
            System.out.println(" Error Aritmatika : "+e.getMessage());
        }catch (IllegalArgumentException e){
            System.out.println(" Error Argument : "+e.getMessage());
        }catch (IndexOutOfBoundsException e){
            System.out.println(" Error Array : "+e.getMessage());
        }catch (Exception e){
            System.out.println(" Error Eksepsi : "+e.getMessage());
        }finally {
            scanner.close();
        }
    }
}

package com.juaracoding.collection;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 18/02/2026 20:07
@Last Modified 18/02/2026 20:07
Version 1.0
*/
public class StudentImpl {

    public static void main(String[] args) {
        Student s = new Student("Paul","IT");
        Student studArr [] = new Student[2];
        System.out.println("Alamat studArr : "+studArr);
        studArr[0]=s;

        s = new Student("Bintang","SI");
        studArr[1]=s;
        for (int i = 0; i < studArr.length; i++) {
            System.out.println("Nama idx ke "+i+" : "+studArr[i].getNama());
            System.out.println("Jurusan idx ke "+i+" : "+studArr[i].getJurusan());
        }
//        Student studArr2 [] = new Student[4];
        studArr = new Student[4];
        studArr=null;

        System.out.println("Alamat studArr : "+studArr);

    }
}

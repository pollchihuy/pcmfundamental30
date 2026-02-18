package com.juaracoding.collection;

import java.util.ArrayList;
import java.util.List;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 18/02/2026 20:23
@Last Modified 18/02/2026 20:23
Version 1.0
*/
public class StudentArraylistImpl {

    public static void main(String[] args) {
        List<Student> l = new ArrayList();//450KB
        Student s = new Student("Paul","IT");
        l.add(s);
        s = new Student("Henry","SI");
        l.add(s);
        System.out.println("Isi ArrayList : "+l);
        System.out.println("Nama Idx Ke 0 "+l.get(0).getNama());
        System.out.println("Nama Idx Ke 1 "+l.get(1).getNama());
        l.clear();
        System.out.println("Isi l setelah di clear : "+l);
        s = new Student("Andika","IT");
        l.add(s);
        s = new Student("Bintang","SI");
        l.add(s);
        s = new Student("Ritchie","Finance");
        l.add(s);
        System.out.println("Isi ArrayList : "+l);
        System.out.println("Nama Idx Ke 0 "+l.get(0).getNama());
        System.out.println("Nama Idx Ke 1 "+l.get(1).getNama());
        System.out.println("Nama Idx Ke 2 "+l.get(2).getNama());

        int intSize = l.size();
        for (int i = 0; i < intSize; i++) {
            System.out.println("Nama Idx Ke "+i+" : "+l.get(i).getNama());
            System.out.println("Jurusan Idx Ke "+i+" : "+l.get(i).getJurusan());
            System.out.println("--------------------------------");
        }

        l.remove(1);
        System.out.println("Isi l "+l);
        String strX = "Cumi";
        System.out.println("Isi String : "+strX);

        char chX = 'a';
        System.out.println((int)chX);

    }
}

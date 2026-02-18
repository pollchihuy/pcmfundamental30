package com.juaracoding.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 18/02/2026 20:57
@Last Modified 18/02/2026 20:57
Version 1.0
*/
public class CollectionSort {

    public static void main(String[] args) {
        List<String> l = new ArrayList<>();
        l.add("Volvo");
        l.add("Mazda");
        l.add("BMW");
        l.add("VW");
        l.add("Toyota");
        for (int i = 0; i < l.size(); i++) {
            System.out.println(l.get(i));
        }
        System.out.println("----------- setelah di sorting ---------------");
        Collections.sort(l);
        for (String s: l) {
            System.out.println(s);
        }
    }
}

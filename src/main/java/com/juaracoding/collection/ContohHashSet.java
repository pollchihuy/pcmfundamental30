package com.juaracoding.collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 18/02/2026 21:25
@Last Modified 18/02/2026 21:25
Version 1.0
*/
public class ContohHashSet {

    public static void main(String[] args) {
        Set s = new LinkedHashSet();
//        HashSet s = new HashSet();
        s.add(new Student("Paul","IT"));
        s.add(12);
        s.add('a');
        s.add("Sapi");
        s.add(2L);
        s.add(4.0);
        s.add(2L);
        System.out.println(s);
        Iterator iter = s.iterator();
        while (iter.hasNext()){
            System.out.println(iter.next());
        }
    }
}

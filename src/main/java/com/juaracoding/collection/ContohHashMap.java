package com.juaracoding.collection;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 18/02/2026 21:35
@Last Modified 18/02/2026 21:35
Version 1.0
*/
public class ContohHashMap {
    public static void main(String[] args) {
        //anonymous class
        //Java Reflection
        Map<String,Object> person = new LinkedHashMap<>();//50 KB
        person.put("nama","Paul");
        person.put("alamat","Bogor");
        person.put("umur",25);
        person.put("noHp","082787238491");

        for (Map.Entry<String,Object> m:
             person.entrySet()) {
            System.out.println("Key : "+m.getKey()+" ---- Value : "+m.getValue());
        }
//        person.get("nama");
//        person.get("alamat");
//        person.get("umur");
//        person.get("noHp");

        Person p = new Person();
        p.setNama("Paul");
        p.setAlamat("Bogor");
        p.setUmur(25);
        p.setNoHp("082787238491");
        System.out.println(p.getNama());
        System.out.println(p.getAlamat());
        System.out.println(p.getUmur());
        System.out.println(p.getNoHp());


//        HashMap<Integer,String> map = new HashMap<>();//5 MB

        /**
         * {
         * "nama":"Paul",
         * "alamat":"Bogor"
         * }
         */
    }
}

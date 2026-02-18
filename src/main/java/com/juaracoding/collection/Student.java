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
public class Student {

    private String nama;
    private String jurusan;

    public Student(String nama, String jurusan) {
        this.nama = nama;
        this.jurusan = jurusan;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }
}

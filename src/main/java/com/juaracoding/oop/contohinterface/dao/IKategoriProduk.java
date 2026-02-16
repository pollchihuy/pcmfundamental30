package com.juaracoding.oop.contohinterface.dao;

import com.juaracoding.oop.contohinterface.model.KategoriProduk;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 16/02/2026 21:21
@Last Modified 16/02/2026 21:21
Version 1.0
*/
public interface IKategoriProduk {
    public void insert(KategoriProduk kategoriProduk);
    public void update(Long id, KategoriProduk kategoriProduk);
    public void delete(Long id);
    public void findById(Long id);
    public void findAll();
    public void findByParam(String column,String value);
}

package com.juaracoding.oop.contohinterface.dao.impl;

import com.juaracoding.oop.contohinterface.model.Produk;
import com.juaracoding.oop.contohinterface.dao.IProduk;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ProdukImpl implements IProduk {

    @Override
    public void insert(Produk produk) {

    }

    @Override
    public void update(Long id, Produk produk) {

    }

    @Override
    public void delete(Long id) {

    }

    @Override
    public void findById(Long id) {

        List l = new ArrayList();
        List l2 = new LinkedList();
    }

    @Override
    public void findAll() {

    }

    @Override
    public void findByParam(String column, String value) {

    }
}

package com.juaracoding.oop.contohinterface.service;

import com.juaracoding.oop.contohinterface.core.IFile;
import com.juaracoding.oop.contohinterface.core.IService;
import com.juaracoding.oop.contohinterface.model.KategoriProduk;


/**
 * Kode Platform - POS / 001
 * Kode Modul - 02
 * FV
 * FE
 * --> 00102
 */
public class KategoriProdukService implements IService<KategoriProduk>, IFile<KategoriProduk> {
    @Override
    public void insert(KategoriProduk kategoriProduk) {
        if(kategoriProduk==null){
            System.out.println("message : 00102FV");
        }
        try{

        }catch (Exception e){
            System.out.println("message : 00102FE");
        }
    }

    @Override
    public void update(Long id, KategoriProduk kategoriProduk) {

    }

    @Override
    public void delete(Long id) {

    }

    @Override
    public void findById(Long id) {

    }

    @Override
    public void findAll() {

    }

    @Override
    public void uploadFile(String multipart, KategoriProduk kategoriProduk) {

    }

    @Override
    public void downloadPDF(String multipart, KategoriProduk kategoriProduk) {

    }

    @Override
    public void downloadExcel(String multipart, KategoriProduk kategoriProduk) {

    }
}
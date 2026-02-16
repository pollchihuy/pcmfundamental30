package com.juaracoding.oop.contohinterface.core;

public interface IFile<T> {

    public void uploadFile(String multipart, T t);//151-160
    public void downloadPDF(String multipart, T t);//161-170
    public void downloadExcel(String multipart, T t);//171-180
}
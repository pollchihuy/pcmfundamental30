package com.juaracoding.oop.contohinterface.dao;

import com.juaracoding.oop.contohinterface.model.Customer;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 16/02/2026 21:21
@Last Modified 16/02/2026 21:21
Version 1.0
*/
public interface ICustomer {
    public void insert(Customer customer);
    public void update(Long id, Customer customer);
    public void delete(Long id);
    public void findById(Long id);
    public void findAll();

    public void findByParam(String column,String value);
}

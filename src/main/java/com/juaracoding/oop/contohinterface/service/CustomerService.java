package com.juaracoding.oop.contohinterface.service;

import com.juaracoding.oop.contohinterface.core.IFile;
import com.juaracoding.oop.contohinterface.core.IService;
import com.juaracoding.oop.contohinterface.model.Customer;

/**
 * Kode Platform - POS / 001
 * Kode Modul - 01
 * FV
 * FE
 * --> 00101
 */
public class CustomerService implements IService<Customer>, IFile<Customer> {

    //001-010
    @Override
    public void insert(Customer customer) {
        if(customer==null){
            System.out.println("message : 00101FV001");
            return;
        }
        if(customer.getNama().equals("")){
            System.out.println("message : 00101FV002");
            return;
        }
        if(customer.getNama().length()<10){
            System.out.println("message : 00101FV003");
            return;
        }
        try{
            Thread.sleep(1000);

        }catch (IllegalArgumentException e){
            System.out.println("message : 00101FE001");
        }catch (IndexOutOfBoundsException e){
            System.out.println("message : 00101FE002");
        }catch (InterruptedException e){
            System.out.println("message : 00101FE003");
        }catch (ArithmeticException e){
            System.out.println("message : 00101FE004");
        }catch (Exception e){
            System.out.println("message : 00101FE010");
        }
    }

    //011-020
    @Override
    public void update(Long id, Customer customer) {
        if(customer==null){
            System.out.println("message : 00101FV011");
            return;
        }
        if(customer.getNama().equals("")){
            System.out.println("message : 00101FV012");
            return;
        }
        if(customer.getNama().length()<10){
            System.out.println("message : 00101FV013");
            return;
        }
        try{
            Thread.sleep(1000);

        }catch (IllegalArgumentException e){
            System.out.println("message : 00101FE011");
        }catch (IndexOutOfBoundsException e){
            System.out.println("message : 00101FE012");
        }catch (InterruptedException e){
            System.out.println("message : 00101FE013");
        }catch (ArithmeticException e){
            System.out.println("message : 00101FE014");
        }catch (Exception e){
            System.out.println("message : 00101FE020");
        }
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
    public void uploadFile(String multipart, Customer customer) {

    }

    @Override
    public void downloadPDF(String multipart, Customer customer) {

    }

    @Override
    public void downloadExcel(String multipart, Customer customer) {

    }
}

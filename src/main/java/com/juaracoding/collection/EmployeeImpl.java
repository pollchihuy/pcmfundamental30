package com.juaracoding.collection;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 18/02/2026 19:49
@Last Modified 18/02/2026 19:49
Version 1.0
*/
public class EmployeeImpl {

    public static void main(String[] args) {
        Employee e1 = new Employee();// referensi - alamat
        System.out.println("Alamat e1 idx ke 0 "+e1);
        Employee [] emArr = new Employee[2];//collections

        e1.setJobTitle("Programmer");
        e1.setBusinesEntityID("001");
        e1.setNationIDNumber("01");
        e1.setLoginID("10001");
        e1.setOrganizationNode("IT");
        emArr[0]=e1;

        e1 = new Employee();// referensi - alamat
        System.out.println("Alamat e1 idx ke 1 "+e1);
        e1.setJobTitle("Account Manager");
        e1.setBusinesEntityID("002");
        e1.setNationIDNumber("01");
        e1.setLoginID("10002");
        e1.setOrganizationNode("Finance");
        emArr[1]=e1;

//        System.out.println("Jobtitle idx ke 0 : "+emArr[0].getJobTitle());
//        System.out.println("Jobtitle idx ke 1 : "+emArr[1].getJobTitle());
        System.out.println("emArr : "+emArr);
        for (int i = 0; i < emArr.length; i++) {
            System.out.println("BusEntityID idx ke "+i+" : "+emArr[i].getBusinesEntityID());
            System.out.println("LoginID idx ke "+i+" : "+emArr[i].getLoginID());
            System.out.println("NationIDNumber idx ke "+i+" : "+emArr[i].getNationIDNumber());
            System.out.println("Jobtitle idx ke "+i+" : "+emArr[i].getJobTitle());
            System.out.println("OrgNode idx ke "+i+" : "+emArr[i].getOrganizationNode());
            System.out.println("===================");
        }
        int intArr [] = {1,2,3};
    }
}
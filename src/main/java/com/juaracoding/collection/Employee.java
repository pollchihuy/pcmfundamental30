package com.juaracoding.collection;

import com.juaracoding.logikapercabangan.BaruBikin;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 18/02/2026 19:47
@Last Modified 18/02/2026 19:47
Version 1.0
*/
public class Employee {
    private String businesEntityID;
    private String nationIDNumber;
    private String loginID;
    private String organizationNode;
    private String jobTitle;

    public String getBusinesEntityID() {
        return businesEntityID;
    }

    public void setBusinesEntityID(String businesEntityID) {
        this.businesEntityID = businesEntityID;
    }

    public String getNationIDNumber() {
        return nationIDNumber;
    }

    public void setNationIDNumber(String nationIDNumber) {
        this.nationIDNumber = nationIDNumber;
    }

    public String getLoginID() {
        return loginID;
    }

    public void setLoginID(String loginID) {
        this.loginID = loginID;
    }

    public String getOrganizationNode() {
        return organizationNode;
    }

    public void setOrganizationNode(String organizationNode) {
        this.organizationNode = organizationNode;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }
}

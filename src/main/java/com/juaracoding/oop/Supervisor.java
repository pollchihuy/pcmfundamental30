package com.juaracoding.oop;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 16/02/2026 19:49
@Last Modified 16/02/2026 19:49
Version 1.0
*/
public class Supervisor extends Karyawan{
    private String bawahan;
    private String atasan;
    private String tunjanganDasar;
    private Double bpjs;

    public Supervisor() {
        /**
         * Logic Spv
         */
    }

    public String getBawahan() {
        return bawahan;
    }

    public void setBawahan(String bawahan) {
        this.bawahan = bawahan;
    }

    public String getAtasan() {
        return atasan;
    }

    public void setAtasan(String atasan) {
        this.atasan = atasan;
    }

    public String getTunjanganDasar() {
        return tunjanganDasar;
    }

    public void setTunjanganDasar(String tunjanganDasar) {
        this.tunjanganDasar = tunjanganDasar;
    }

    public Double getBpjs() {
        return bpjs;
    }

    public void setBpjs(Double bpjs) {
        this.bpjs = bpjs;
    }
}

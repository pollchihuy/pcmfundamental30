package com.juaracoding.oop;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 16/02/2026 19:50
@Last Modified 16/02/2026 19:50
Version 1.0
*/
public class Manager extends Supervisor{

    private Double tunjanganJabatan;
    private Double tunjanganAnak;
    private Double tunjanganIstri;


    public Manager() {
        super();
        /**
         * logic disini
         */
    }

    @Override
    public Double getGaji() {
        return super.getGaji();
    }


    public Double getTunjanganJabatan() {
        return tunjanganJabatan;
    }

    public void setTunjanganJabatan(Double tunjanganJabatan) {
        this.tunjanganJabatan = tunjanganJabatan;
    }

    public Double getTunjanganAnak() {
        return tunjanganAnak;
    }

    public void setTunjanganAnak(Double tunjanganAnak) {
        this.tunjanganAnak = tunjanganAnak;
    }

    public Double getTunjanganIstri() {
        return tunjanganIstri;
    }

    public void setTunjanganIstri(Double tunjanganIstri) {
        this.tunjanganIstri = tunjanganIstri;
    }
}

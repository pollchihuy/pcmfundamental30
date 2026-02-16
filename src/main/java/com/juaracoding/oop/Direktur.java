package com.juaracoding.oop;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 16/02/2026 19:51
@Last Modified 16/02/2026 19:51
Version 1.0
*/
public class Direktur extends Manager{
    private Double tunjanganIstriKe2;
    private Double tunjanganKendaraan;

    @Override
    public void setGaji(Double gaji) {
        System.out.println("Udah gue Rubah !!");
    }

    public Double getTunjanganIstriKe2() {
        return tunjanganIstriKe2;
    }

    public void setTunjanganIstriKe2(Double tunjanganIstriKe2) {
        this.tunjanganIstriKe2 = tunjanganIstriKe2;
    }


    public Double getTunjanganKendaraan() {
        return tunjanganKendaraan;
    }

    public void setTunjanganKendaraan(Double tunjanganKendaraan) {
        this.tunjanganKendaraan = tunjanganKendaraan;
    }
}

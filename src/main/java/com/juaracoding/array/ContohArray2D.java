package com.juaracoding.array;

/*
IntelliJ IDEA 2024.1.4 (Ultimate Edition)
Build #IU-241.18034.62, built on June 21, 2024
@Author pollc a.k.a. Paul Christian
Java Developer
Created on 12/02/2026 19:58
@Last Modified 12/02/2026 19:58
Version 1.0
*/
public class ContohArray2D {

    public static void main(String[] args) {
        int intArr [][] = {{1,2,3},{4,5,6,7}};
        int intArr2 [][] = new int[2][3];
        intArr2[0][0]=0;
        intArr2[0][1]=1;
        intArr2[0][2]=2;
        intArr2[1][0]=3;
        intArr2[1][1]=4;
        intArr2[1][2]=5;
        for (int i = 0; i < intArr.length; i++) {
            for (int j = 0; j < intArr[i].length; j++) {
                System.out.print(intArr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
        for (int i = 0; i < intArr2.length; i++) {
            for (int j = 0; j < intArr2[i].length; j++) {
                System.out.print(intArr2[i][j]+" ");
            }
            System.out.println();
        }
        /**
         * _ _ _
         * _ _ _
         */
    }
}

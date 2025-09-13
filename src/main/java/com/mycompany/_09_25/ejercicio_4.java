
package com.mycompany._09_25;

import java.util.Scanner;

/**
 *
 * @author Jonatan y Gabriel
 */
public class ejercicio_4 {
     public static void main(String[] args) {
        int [][]a=new int [3][4];
        int [][]b=new int [3][4];
        int [][]c=new int [3][4];
        int i, j;
        Scanner lector=new Scanner(System.in);
        System.out.println("Ingrese valores de la matriz A");
        for(i=0;i<3;i++){
            for(j=0;j<4;j++){
                a[i][j]=lector.nextInt();
                 
             }
         }
        System.out.println("Ingrese valores de la matriz B");
        for(i=0;i<3;i++){
            for(j=0;j<4;j++){
                b[i][j]=lector.nextInt();
                 
             }
         }
         System.out.println("++++++++++++++++++++++++++++++++++++");
         for(i=0;i<3;i++){
            for(j=0;j<4;j++){
                System.out.println("|"+a[i][j]+"|");
                 
             }
             System.out.println("");
         }
         System.out.println("++++++++++++++++++++++++++++++++++++");
         for(i=0;i<3;i++){
            for(j=0;j<4;j++){
                System.out.println("|"+b[i][j]+"|");
                 
             }
             System.out.println("");
         }
     }
    
}

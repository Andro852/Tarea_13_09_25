
package com.mycompany._09_25;

import java.util.Scanner;

/**
 *
 * @author Jonatan y Gabriel
 */
public class ejercicio_3 {
    public static void main(String[] args) {
        int []a=new int [3];
        int []b=new int [3];
        int []c=new int [3];
        int i, acum=0;
        Scanner lector=new Scanner(System.in);
        System.out.println("Ingrese los valores del vector a");
        for(i=0;i<3;i++){
            a[i]=lector.nextInt();
            
        }
        System.out.println("Ingrese los valores del vector b");
        for(i=0;i<3;i++){
            b[i]=lector.nextInt();
            
        }
        System.out.println("Ingrese los valores del vector b");
        for(i=0;i<3;i++){
            c[i]=a[i]*b[i];
            acum=acum+c[i];
            System.out.println("|"+c[i]+"|");
            
        }
        System.out.println("La multiplicaciones: "+acum);
    }
    
}

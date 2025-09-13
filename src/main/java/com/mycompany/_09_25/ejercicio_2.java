
package com.mycompany._09_25;

import java.util.Scanner;

/**
 *
 * @author Jonatan y Gabriel
 */
public class ejercicio_2 {
    public static void main(String[] args) {
        int []a=new int [4];
        int []b=new int [4];
        int []c=new int [4];
        int []d=new int [4];
        int []e=new int [4];
        int i;
        Scanner lector=new Scanner(System.in);
        System.out.println("Ingrese los valores del vector a");
        for(i=0;i<4;i++){
            a[i]=lector.nextInt();      
        }
        System.out.println("Ingrese los valores del vector b");
        for(i=0;i<4;i++){
            b[i]=lector.nextInt();      
        }
        for(i=0;i<4;i++){
            c[i]=2*a[i];
            System.out.println("|"+c[i]+"|");
        }
        for(i=0;i<4;i++){ 
            d[i]=3*a[i];
            System.out.println("|"+d[i]+"|");
        }
        for(i=0;i<4;i++){ 
            e[i]=c[i]-d[i];
            System.out.println("|"+e[i]+"|");
        }       
        
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana14;

/**
 *
 * @author kimso
 */
import java.util.Scanner;
public class Semana14 {
public static double calcularPromedio (double nota1, double nota2,double nota3){
double promedio=(nota1+nota2+nota3)/3;
return promedio;
}

    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.print("Ingrese la nota 1:");
        double n1= sc.nextDouble();
        
                System.out.print("Ingrese la nota 2:");
        double n2= sc.nextDouble();
        
                System.out.print("Ingrese la nota 3:");
        double n3= sc.nextDouble();
        
        double resultado= calcularPromedio(n1,n2,n3);
        
        System.out.println("El promedio es:  " + resultado);
    }
}
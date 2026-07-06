/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.practica_l;

/**
 *
 * @author PROFESIONAL
 */
import java.util.Scanner;

public class PRACTICA_L {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Seleccione: 1. Rectangulo | 2. Cuadrado");
        int opcion = sc.nextInt();
        
        // Sustitución: La variable 'figura' es tipo Rectangulo (padre)
        Rectangulo figura = (opcion == 1) ? new Rectangulo() : new Cuadrado();

        System.out.print("Ingrese ancho: ");
        double a = sc.nextDouble();
        System.out.print("Ingrese alto: ");
        double h = sc.nextDouble();

        figura.setDimensiones(a, h);
        System.out.println("Area calculada: " + figura.calcularArea());
        
        sc.close();
    }
}
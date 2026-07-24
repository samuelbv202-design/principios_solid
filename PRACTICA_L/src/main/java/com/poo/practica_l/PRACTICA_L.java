/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.practica_l;

/**
 *
 * @author PROFESIONAL
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class PRACTICA_L {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Seleccione: 1. Rectangulo | 2. Cuadrado");
        int opcion = leerEntero(sc);
        
        // Sustitución: La variable 'figura' es tipo Rectangulo (padre)
        Rectangulo figura = (opcion == 1) ? new Rectangulo() : new Cuadrado();

        System.out.print("Ingrese ancho: ");
        double a = leerDecimal(sc);
        System.out.print("Ingrese alto: ");
        double h = leerDecimal(sc);

        try {
            figura.setDimensiones(a, h);
            System.out.println("Area calculada: " + figura.calcularArea());
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo calcular el area: " + e.getMessage());
        }

        sc.close();
    }

    private static int leerEntero(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.print("Entrada invalida. Ingrese un numero entero: ");
                sc.next();
            }
        }
    }

    private static double leerDecimal(Scanner sc) {
        while (true) {
            try {
                return sc.nextDouble();
            } catch (InputMismatchException e) {
                System.out.print("Entrada invalida. Ingrese un numero: ");
                sc.next();
            }
        }
    }
}
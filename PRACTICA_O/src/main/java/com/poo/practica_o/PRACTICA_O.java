/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.practica_o;

/**
 *
 * @author PROFESIONAL
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class PRACTICA_O {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CuentaBancaria cuenta;

        System.out.println("--- CREACION DE CUENTA ---");
        System.out.println("Seleccione tipo: 1. Ahorro | 2. Corriente");
        int tipo = leerEntero(sc);

        System.out.print("Ingrese el saldo inicial: ");
        double saldoInicial = leerDecimal(sc);

        // LSP: Creamos el objeto específico, pero se trata como la clase base 'CuentaBancaria'
        try {
            cuenta = (tipo == 1) ? new CuentaAhorro(saldoInicial) : new CuentaCorriente(saldoInicial);
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo crear la cuenta: " + e.getMessage());
            sc.close();
            return;
        }

        int opcion;
        do {
            System.out.println("\n--- MENU LSP ---");
            System.out.println("1. Ver Saldo\n2. Retirar\n3. Salir");
            System.out.print("Opcion: ");
            opcion = leerEntero(sc);

            switch (opcion) {
                case 1 : System.out.println("Saldo actual: $" + cuenta.getSaldo());break;
                case 2 :
                    System.out.print("Monto a retirar: ");
                    double monto = leerDecimal(sc);
                    try {
                        cuenta.retirar(monto);
                        System.out.println("Retiro exitoso. Saldo actual: $" + cuenta.getSaldo());
                    } catch (SaldoInsuficienteException | IllegalArgumentException e) {
                        System.out.println("No se pudo retirar: " + e.getMessage());
                    }
                    break;
            }
        } while (opcion != 3);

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
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.practica_o;

/**
 *
 * @author PROFESIONAL
 */
import java.util.Scanner;

public class PRACTICA_O {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CuentaBancaria cuenta = null;

        System.out.println("--- CREACION DE CUENTA ---");
        System.out.println("Seleccione tipo: 1. Ahorro | 2. Corriente");
        int tipo = sc.nextInt();
        
        System.out.print("Ingrese el saldo inicial: ");
        double saldoInicial = sc.nextDouble();

        // LSP: Creamos el objeto específico, pero se trata como la clase base 'CuentaBancaria'
        if (tipo == 1) {
            cuenta = new CuentaAhorro(saldoInicial);
        } else {
            cuenta = new CuentaCorriente(saldoInicial);
        }

        int opcion;
        do {
            System.out.println("\n--- MENU LSP ---");
            System.out.println("1. Ver Saldo\n2. Retirar\n3. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 : System.out.println("Saldo actual: $" + cuenta.getSaldo());break;
                case 2 :
                    System.out.print("Monto a retirar: ");
                    double monto = sc.nextDouble();
                    cuenta.retirar(monto);break;
                
            }
        } while (opcion != 3);
        
        sc.close();
    }
}
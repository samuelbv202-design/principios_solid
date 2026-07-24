/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica_d;

/**
 *
 * @author PROFESIONAL
 */

import java.util.InputMismatchException;
import java.util.Scanner;

public class PRACTICA_D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Seleccione medio: 1. Email | 2. SMS (simulado)");
        int opcion = leerEntero(sc);
        sc.nextLine();

        // DIP en acción: decidimos la implementación aquí, no dentro de la clase Notificador
        ServicioMensajeria servicio = (opcion == 1) ? new EmailService() : m -> System.out.println("Enviando SMS: " + m);
        
        Notificador notificador = new Notificador(servicio);
        
        System.out.print("Escriba su mensaje: ");
        try {
            notificador.ejecutarNotificacion(sc.nextLine());
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo enviar la notificacion: " + e.getMessage());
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
}
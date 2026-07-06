/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica_i;

/**
 *
 * @author PROFESIONAL
 */
import java.util.Scanner;

public class PRACTICA_I {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Instanciamos la clase que cumple con las interfaces necesarias
        ImpresoraMultifuncional dispositivo = new ImpresoraMultifuncional();
        
        int opcion;
        do {
            System.out.println("\n--- MENU ISP ---");
            System.out.println("1. Imprimir\n2. Escanear\n3. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre del documento: ");
                    dispositivo.imprimir(sc.nextLine());
                }
                case 2 -> {
                    System.out.print("Nombre del documento: ");
                    dispositivo.escanear(sc.nextLine());
                }
            }
        } while (opcion != 3);
        sc.close();
    }
}
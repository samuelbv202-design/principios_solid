/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica_s;
import java.util.Scanner;
/**
 *
 * @author PROFESIONAL
 */

public class PRACTICA_S {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FacturaRepository repositorio = new FacturaRepository();
        Factura factura = null;
        int opcion;

        do {
            System.out.println("\n--- GESTION DE FACTURAS ---");
            System.out.println("1. Ingresar datos de factura");
            System.out.println("2. Registrar factura en BD");
            System.out.println("3. Mostrar total calculado");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1: 
                    System.out.print("Ingrese monto: ");
                    double monto = sc.nextDouble();
                    System.out.print("Ingrese impuesto (ej. 0.12): ");
                    double impuesto = sc.nextDouble();
                    factura = new Factura(monto, impuesto);
                    System.out.println("Factura creada.");break;
                
                case 2:
                    if (factura != null) {
                        repositorio.guardarEnBaseDeDatos(factura);
                    } else {
                        System.out.println("Primero debe ingresar los datos (Opcion 1).");
                    }break;
                
                case 3:
                    if (factura != null) {
                        System.out.println("Total: " + factura.calcularTotal());
                    } else {
                        System.out.println("No hay factura registrada.");
                    }break;
            }
        } while (opcion != 4);
        
        sc.close();
    }
}

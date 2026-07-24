/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica_s;

/**
 *
 * @author PROFESIONAL
 */
public class FacturaRepository {
    public void guardarEnBaseDeDatos(Factura factura) {
        if (factura == null) {
            throw new IllegalArgumentException("No se puede guardar una factura nula.");
        }
        // Simulación de conexión a MongoDB o SQL
        System.out.println("Guardando factura con total: " + factura.calcularTotal());
    }
}
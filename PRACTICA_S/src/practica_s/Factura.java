/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica_s;

/**
 *
 * @author PROFESIONAL
 */
public class Factura {
    private double monto;
    private double impuesto;

    public Factura(double monto, double impuesto) {
        if (monto < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo: " + monto);
        }
        if (impuesto < 0) {
            throw new IllegalArgumentException("El impuesto no puede ser negativo: " + impuesto);
        }
        this.monto = monto;
        this.impuesto = impuesto;
    }

    public double calcularTotal() {
        return monto + (monto * impuesto);
    }
}
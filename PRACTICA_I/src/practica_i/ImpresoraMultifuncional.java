/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica_i;

/**
 *
 * @author PROFESIONAL
 */

public class ImpresoraMultifuncional implements Impresora, Escaner {
    @Override
    public void imprimir(String documento) {
        System.out.println("Imprimiendo: " + documento);
    }
    
    @Override
    public void escanear(String documento) {
        System.out.println("Escaneando: " + documento);
    }
}
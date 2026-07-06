/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica_d;

/**
 *
 * @author PROFESIONAL
 */
public class EmailService implements ServicioMensajeria {
    public void enviar(String mensaje) {
        System.out.println("Enviando Email: " + mensaje);
    }
}
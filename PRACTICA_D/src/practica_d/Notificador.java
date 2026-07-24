/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica_d;

/**
 *
 * @author PROFESIONAL
 */
public class Notificador {
    private ServicioMensajeria servicio;

    // DIP: Inyectamos la abstracción a través del constructor
    public Notificador(ServicioMensajeria servicio) {
        if (servicio == null) {
            throw new IllegalArgumentException("El servicio de mensajeria no puede ser nulo.");
        }
        this.servicio = servicio;
    }

    public void ejecutarNotificacion(String msg) {
        if (msg == null || msg.isBlank()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacio.");
        }
        servicio.enviar(msg);
    }
}
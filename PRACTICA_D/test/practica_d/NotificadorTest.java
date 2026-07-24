package practica_d;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NotificadorTest {

    @Test
    void delegaElMensajeAlServicioInyectado() {
        StringBuilder registro = new StringBuilder();
        ServicioMensajeria servicioFalso = registro::append;

        Notificador notificador = new Notificador(servicioFalso);
        notificador.ejecutarNotificacion("hola");

        assertEquals("hola", registro.toString());
    }

    @Test
    void reenviaCadaMensajeExactamente() {
        StringBuilder registro = new StringBuilder();
        Notificador notificador = new Notificador(m -> registro.append(m).append(";"));

        notificador.ejecutarNotificacion("a");
        notificador.ejecutarNotificacion("b");

        assertEquals("a;b;", registro.toString());
    }
}

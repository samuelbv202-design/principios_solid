package practica_d;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

class EmailServiceTest {

    @Test
    void enviarImprimeElMensajeComoEmail() {
        PrintStream original = System.out;
        ByteArrayOutputStream capturado = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(capturado));
            new EmailService().enviar("prueba");
        } finally {
            System.setOut(original);
        }
        String salida = capturado.toString();
        assertTrue(salida.contains("Email"), "Deberia indicar el canal Email");
        assertTrue(salida.contains("prueba"), "Deberia incluir el mensaje");
    }
}

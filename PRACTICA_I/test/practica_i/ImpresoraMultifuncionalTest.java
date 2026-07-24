package practica_i;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

class ImpresoraMultifuncionalTest {

    private String capturarSalida(Runnable accion) {
        PrintStream original = System.out;
        ByteArrayOutputStream capturado = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(capturado));
            accion.run();
        } finally {
            System.setOut(original);
        }
        return capturado.toString();
    }

    @Test
    void imprimirMuestraElDocumento() {
        ImpresoraMultifuncional d = new ImpresoraMultifuncional();
        String salida = capturarSalida(() -> d.imprimir("informe.pdf"));
        assertTrue(salida.contains("Imprimiendo"));
        assertTrue(salida.contains("informe.pdf"));
    }

    @Test
    void escanearMuestraElDocumento() {
        ImpresoraMultifuncional d = new ImpresoraMultifuncional();
        String salida = capturarSalida(() -> d.escanear("foto.jpg"));
        assertTrue(salida.contains("Escaneando"));
        assertTrue(salida.contains("foto.jpg"));
    }

    @Test
    void implementaAmbasInterfaces() {
        ImpresoraMultifuncional d = new ImpresoraMultifuncional();
        assertTrue(d instanceof Impresora);
        assertTrue(d instanceof Escaner);
    }
}

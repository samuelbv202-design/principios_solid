package practica_s;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

class FacturaRepositoryTest {

    @Test
    void guardarImprimeTotalDeLaFactura() {
        PrintStream original = System.out;
        ByteArrayOutputStream capturado = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(capturado));
            new FacturaRepository().guardarEnBaseDeDatos(new Factura(100.0, 0.10));
        } finally {
            System.setOut(original);
        }
        assertTrue(capturado.toString().contains("110.0"),
                "La salida deberia incluir el total calculado");
    }
}

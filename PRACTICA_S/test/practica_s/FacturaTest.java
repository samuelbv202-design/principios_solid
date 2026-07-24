package practica_s;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FacturaTest {

    @Test
    void calcularTotalAplicaImpuesto() {
        Factura f = new Factura(100.0, 0.12);
        assertEquals(112.0, f.calcularTotal(), 1e-9);
    }

    @Test
    void calcularTotalSinImpuesto() {
        Factura f = new Factura(200.0, 0.0);
        assertEquals(200.0, f.calcularTotal(), 1e-9);
    }

    @Test
    void calcularTotalConMontoCero() {
        Factura f = new Factura(0.0, 0.21);
        assertEquals(0.0, f.calcularTotal(), 1e-9);
    }
}

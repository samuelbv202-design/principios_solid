package com.poo.practica_l;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RectanguloTest {

    @Test
    void areaDeRectangulo() {
        Rectangulo r = new Rectangulo();
        r.setDimensiones(4, 3);
        assertEquals(12.0, r.calcularArea(), 1e-9);
    }

    @Test
    void areaConLadoCero() {
        Rectangulo r = new Rectangulo();
        r.setDimensiones(0, 5);
        assertEquals(0.0, r.calcularArea(), 1e-9);
    }

    @Test
    void areaAntesDeAsignarDimensiones() {
        Rectangulo r = new Rectangulo();
        assertEquals(0.0, r.calcularArea(), 1e-9);
    }

    @Test
    void setDimensionesReasignaValores() {
        Rectangulo r = new Rectangulo();
        r.setDimensiones(4, 3);
        r.setDimensiones(2, 6);
        assertEquals(12.0, r.calcularArea(), 1e-9);
    }
}

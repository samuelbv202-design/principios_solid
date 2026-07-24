package com.poo.practica_l;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CuadradoTest {

    @Test
    void ambosLadosSonIgualesAlAncho() {
        Cuadrado c = new Cuadrado();
        c.setDimensiones(5, 5);
        assertEquals(25.0, c.calcularArea(), 1e-9);
    }

    @Test
    void ignoraElAltoYUsaSoloElAncho() {
        Cuadrado c = new Cuadrado();
        c.setDimensiones(5, 999);
        assertEquals(25.0, c.calcularArea(), 1e-9);
    }

    @Test
    void esSustituiblePorRectangulo() {
        Rectangulo figura = new Cuadrado();
        figura.setDimensiones(3, 7);
        assertTrue(figura instanceof Rectangulo);
        assertEquals(9.0, figura.calcularArea(), 1e-9);
    }
}

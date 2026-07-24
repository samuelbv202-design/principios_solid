package com.poo.practica_o;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CuentaAhorroTest {

    @Test
    void saldoInicialDisponible() {
        CuentaAhorro c = new CuentaAhorro(100.0);
        assertEquals(100.0, c.getSaldo(), 1e-9);
    }

    @Test
    void retiroValidoDescuentaSaldo() {
        CuentaAhorro c = new CuentaAhorro(100.0);
        c.retirar(40.0);
        assertEquals(60.0, c.getSaldo(), 1e-9);
    }

    @Test
    void retiroIgualAlSaldoDejaSaldoEnCero() {
        CuentaAhorro c = new CuentaAhorro(100.0);
        c.retirar(100.0);
        assertEquals(0.0, c.getSaldo(), 1e-9);
    }

    @Test
    void noPermiteSobregiro() {
        CuentaAhorro c = new CuentaAhorro(100.0);
        c.retirar(150.0);
        assertEquals(100.0, c.getSaldo(), 1e-9);
    }
}

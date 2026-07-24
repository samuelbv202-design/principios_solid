package com.poo.practica_o;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CuentaCorrienteTest {

    @Test
    void retiroNormalDescuentaSaldo() {
        CuentaCorriente c = new CuentaCorriente(100.0);
        c.retirar(30.0);
        assertEquals(70.0, c.getSaldo(), 1e-9);
    }

    @Test
    void permiteSobregiroDejandoSaldoNegativo() {
        CuentaCorriente c = new CuentaCorriente(100.0);
        c.retirar(150.0);
        assertEquals(-50.0, c.getSaldo(), 1e-9);
    }

    @Test
    void esSustituiblePorCuentaBancaria() {
        CuentaBancaria cuenta = new CuentaCorriente(50.0);
        cuenta.retirar(80.0);
        assertEquals(-30.0, cuenta.getSaldo(), 1e-9);
    }
}

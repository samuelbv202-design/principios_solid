package com.poo.practica_o;

/**
 * Se lanza cuando una operacion de retiro no puede completarse porque el
 * saldo disponible es insuficiente. Permite que el error se propague al
 * llamador en lugar de ignorarlo silenciosamente.
 */
public class SaldoInsuficienteException extends RuntimeException {
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}

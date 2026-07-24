/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.practica_o;

/**
 *
 * @author PROFESIONAL
 */
public abstract class CuentaBancaria {
    protected double saldo;

    public CuentaBancaria(double saldo) {
        if (saldo < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo: " + saldo);
        }
        this.saldo = saldo;
    }

    public abstract void retirar(double monto);

    /**
     * Valida que el monto a retirar sea positivo. Lanza una excepcion en lugar
     * de aceptar valores invalidos silenciosamente.
     */
    protected void validarMonto(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a retirar debe ser positivo: " + monto);
        }
    }

    public double getSaldo() { return saldo; }
}
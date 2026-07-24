/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.practica_o;

/**
 *
 * @author PROFESIONAL
 */
public class CuentaAhorro extends CuentaBancaria {
    public CuentaAhorro(double saldo) { super(saldo); }
    @Override
    public void retirar(double monto) {
        validarMonto(monto);
        if (monto > saldo) {
            throw new SaldoInsuficienteException(
                "Saldo insuficiente. Disponible: " + saldo + ", solicitado: " + monto);
        }
        saldo -= monto;
    }
}
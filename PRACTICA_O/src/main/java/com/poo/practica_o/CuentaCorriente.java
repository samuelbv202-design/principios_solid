/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.practica_o;

/**
 *
 * @author PROFESIONAL
 */
public class CuentaCorriente extends CuentaBancaria {
    public CuentaCorriente(double saldo) { super(saldo); }
    @Override
    public void retirar(double monto) {
        // La corriente permite sobregiro, pero el monto debe ser valido
        validarMonto(monto);
        saldo -= monto;
    }
}
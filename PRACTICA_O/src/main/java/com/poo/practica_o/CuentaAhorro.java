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
        if (monto <= saldo) saldo -= monto;
    }
}
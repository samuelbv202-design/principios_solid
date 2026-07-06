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
    public CuentaBancaria(double saldo) { this.saldo = saldo; }
    
    public abstract void retirar(double monto);
    public double getSaldo() { return saldo; }
}
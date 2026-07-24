/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.practica_l;

/**
 *
 * @author PROFESIONAL
 */
public class Rectangulo {
    protected double ancho;
    protected double alto;

    public void setDimensiones(double ancho, double alto) {
        if (ancho <= 0 || alto <= 0) {
            throw new IllegalArgumentException(
                "Las dimensiones deben ser positivas: ancho=" + ancho + ", alto=" + alto);
        }
        this.ancho = ancho;
        this.alto = alto;
    }

    public double calcularArea() {
        return ancho * alto;
    }
}
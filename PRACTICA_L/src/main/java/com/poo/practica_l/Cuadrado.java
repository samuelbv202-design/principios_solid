/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.practica_l;

/**
 *
 * @author PROFESIONAL
 */

public class Cuadrado extends Rectangulo {
    @Override
    public void setDimensiones(double ancho, double alto) {
        // En un cuadrado, ambos lados deben ser iguales
        super.setDimensiones(ancho, ancho);
    }
}
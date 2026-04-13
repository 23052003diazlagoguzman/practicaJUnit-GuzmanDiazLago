package com.dam.practicajunit;

public class Circulo {

    private double radio;

    public Circulo() {
    }

    public Circulo(double radio) {
        this.radio = radio;
    }

    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2);
    }

    public double calcularPerimetro() {
        return Math.PI * radio * 2;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    public void mostrarNombre() {
        System.out.println("Datos del " + this.getClass().getSimpleName());
        System.out.println("------------------");
    }

    public static double mostrarRadio(Circulo circulito) {
        return circulito.radio;
    }

    public static Circulo mayorCirculo(Circulo circulo1, Circulo circulo2) {
        if (circulo1.radio >= circulo2.radio) {
            return circulo1;
        } else {
            return circulo2;
        }
    }
}

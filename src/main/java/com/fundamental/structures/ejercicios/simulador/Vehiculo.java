package com.fundamental.structures.ejercicios.simulador;

public class Vehiculo {
    private int velocidad = 0;

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public void acelerar() {
        velocidad++;
    }
}

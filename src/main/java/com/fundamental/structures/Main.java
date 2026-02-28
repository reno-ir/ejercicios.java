package com.fundamental.structures;

import com.fundamental.structures.ejercicios.simulador.Coche;
import com.fundamental.structures.ejercicios.simulador.Vehiculo;

public class Main {
    public static void main(String[] args) {
        Coche coche = new Coche();

        coche.acelerar();
        coche.acelerar();
        coche.acelerar();
        coche.acelerar();

        System.out.println(coche.getVelocidad());
    }
} 
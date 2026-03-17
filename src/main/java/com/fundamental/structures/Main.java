package com.fundamental.structures;
import com.fundamental.structures.ejercicios.cronometro.Cronometro;

public class Main {
    public static void main(String[] args) {
        Cronometro tarea = new Cronometro();

        Thread hilo1 = new Thread(tarea);
        Thread hilo2 = new Thread(tarea);

        hilo1.start();
        hilo2.start();
    }
} 
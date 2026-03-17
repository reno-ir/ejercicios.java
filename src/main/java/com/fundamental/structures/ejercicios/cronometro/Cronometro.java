package com.fundamental.structures.ejercicios.cronometro;

public class Cronometro implements Runnable{
    public void run(){
        for (int i = 1; i <= 5; i++){
            System.out.println(i);
                try {
                    Thread.sleep(1000); // Pausa el hilo durante 1 segundo
                } catch (InterruptedException e) {
                    System.out.println("Error en el hilo");
                }
        }
    }
}

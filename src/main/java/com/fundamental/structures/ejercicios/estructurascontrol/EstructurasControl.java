package com.fundamental.structures.ejercicios.estructurascontrol;

public class EstructurasControl {
    public void control(int numero){
        int contador = 0;
        int numeroOriginal = numero;

        while(numero > 0){
            numero = numero / 10;
            contador++;
        }
        System.out.println("El numero es = " + numeroOriginal +
                " y tiene = " + contador + " digitos");
    }
}

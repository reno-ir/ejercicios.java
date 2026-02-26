package com.fundamental.structures.ejercicios;
import java.util.Scanner;

public class CalculadoraDescuento {

    public void rene() {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese el precio del producto:");
        int precio = entrada.nextInt();

        System.out.println("Ingresa tu edad");
        int edad = entrada.nextInt();

        if (edad >= 60){
            precio = precio - (precio * 15 / 100);
            System.out.println("El precio con descuento es: " + precio +
                    "\n precio sin descuento: " + precio +
                    "\n descuento aplicado: " + (precio * 15 / 100));
        } else {
            precio = precio - (precio * 5 / 100);
            System.out.println("El precio con descuento es: " + precio +
                    "\n precio sin descuento: " + precio +
                    "\n descuento aplicado: " + (precio * 5 / 100));
        }
    }
}

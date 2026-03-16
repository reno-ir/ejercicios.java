package com.fundamental.structures.ejercicios.diccionario;

import java.util.HashMap;

public class InventarioManager {
    public void ejecutar() {

        HashMap<String, Integer> inventario = new HashMap<>();

        inventario.put("Manzana", 150);
        inventario.put("Libro", 500);
        inventario.put("Botella", 300);

        System.out.println(inventario);

        Contenedor<String> contenedorTexto = new Contenedor<>("Hola");
        Contenedor<Integer> contenedorNumero = new Contenedor<>(123);

        contenedorTexto.mostrarTipo();
        contenedorNumero.mostrarTipo();
    }
}

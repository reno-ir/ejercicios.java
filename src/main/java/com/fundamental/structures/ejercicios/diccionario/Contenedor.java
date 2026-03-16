package com.fundamental.structures.ejercicios.diccionario;

public class Contenedor<T> {
    private T item;

    public Contenedor(T item){
        this.item = item;
    }

    public void mostrarTipo(){
        System.out.println("El tipo es: " + item.getClass().getSimpleName());
    }
}

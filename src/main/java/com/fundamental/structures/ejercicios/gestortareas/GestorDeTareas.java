package com.fundamental.structures.ejercicios.gestortareas;

import java.util.ArrayList;

public class GestorDeTareas {
    private ArrayList<String> listaDetareas = new ArrayList<>();

    public GestorDeTareas(){
        listaDetareas.add("Estudiar Java");
        listaDetareas.add("Entrenar temprano");
        listaDetareas.add("Mercar");
    }

    public void eliminar(int indice){
        try {
            listaDetareas.remove(indice);
            System.out.println("Tarea eliminada correctamente.");
        } catch (IndexOutOfBoundsException e){
            System.out.println("Error: Tarea no encontrada.");
        }
    }
}

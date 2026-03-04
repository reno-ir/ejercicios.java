package com.fundamental.structures.ejercicios.filtro;

import java.util.Arrays;
import java.util.List;

public class FiltroNumeros {
    public void mostrarNumerosPositivos() {

        List<Integer> numeros = Arrays.asList(
                -5, 3, -2, 10, 0, 7, -1, 4, -8, 6
        );

        numeros.stream()
                .filter(n -> n > 0)
                .forEach(n -> System.out.println(n));
    }
}

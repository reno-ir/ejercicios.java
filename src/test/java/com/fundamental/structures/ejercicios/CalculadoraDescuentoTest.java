package com.fundamental.structures.ejercicios;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CalculadoraDescuentoTest {

    @Test
    void descuentoParaMayorIgual60() {
        String input = "100\n65\n"; // precio 100, edad 65 -> 15% descuento -> 85
        InputStream sysIn = System.in;
        PrintStream sysOut = System.out;
        try {
            ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream ps = new PrintStream(baos);
            System.setIn(in);
            System.setOut(ps);

            CalculadoraDescuento calc = new CalculadoraDescuento();
            calc.rene();

            System.out.flush();
            String output = baos.toString();
            assertTrue(output.contains("El precio con descuento es: 85"), "Salida esperada con 85: " + output);
        } finally {
            System.setIn(sysIn);
            System.setOut(sysOut);
        }
    }

    @Test
    void descuentoParaMenor60() {
        String input = "200\n30\n"; // precio 200, edad 30 -> 5% descuento -> 190
        InputStream sysIn = System.in;
        PrintStream sysOut = System.out;
        try {
            ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream ps = new PrintStream(baos);
            System.setIn(in);
            System.setOut(ps);

            CalculadoraDescuento calc = new CalculadoraDescuento();
            calc.rene();

            System.out.flush();
            String output = baos.toString();
            assertTrue(output.contains("El precio con descuento es: 190"), "Salida esperada con 190: " + output);
        } finally {
            System.setIn(sysIn);
            System.setOut(sysOut);
        }
    }
}


package com.fundamental.structures.ejercicios.sistemanotificacion;

public class NotificacionEmail implements Notificable {
    public void enviar(String mensaje) {
        System.out.println("Enviando email: " + mensaje);
    }
}

package com.fundamental.structures.ejercicios.sistemanotificacion;

public class NotificacionSMS implements Notificable{
    public void enviar(String mensaje) {
        System.out.println("Enviando SMS: " + mensaje);
    }
}

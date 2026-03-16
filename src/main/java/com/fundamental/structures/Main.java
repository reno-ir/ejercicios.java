package com.fundamental.structures;
import com.fundamental.structures.ejercicios.sistemanotificacion.Notificable;
import com.fundamental.structures.ejercicios.sistemanotificacion.NotificacionEmail;
import com.fundamental.structures.ejercicios.sistemanotificacion.NotificacionSMS;


public class Main {
    public static void main(String[] args) {

        Notificable[] notificaciones = new Notificable[2];

        notificaciones[0] = new NotificacionEmail();
        notificaciones[1] = new NotificacionSMS();

        for (Notificable n : notificaciones) {
            n.enviar("Hola usuario");
        }

    }
} 
package com.campus.universidad.model;

import com.campus.universidad.interfaces.Aprobador;
import com.campus.universidad.interfaces.Notificable;

public class Administrativo extends Persona implements Aprobador, Notificable {

    private String area;

    public Administrativo(String nombre, String correo, String area) {
        super(nombre, correo);
        this.area = area;
    }

    @Override
    public void aprobarSolicitud(String codigoSolicitud) {
        System.out.println("Solicitud aprobada: " + codigoSolicitud);
    }

    @Override
    public void enviarNotificacion(String mensaje) {
        System.out.println("Notificación a Administrativo: " + mensaje);
    }
}
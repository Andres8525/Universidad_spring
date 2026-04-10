package com.campus.universidad.model;

import com.campus.universidad.interfaces.Autenticable;
import com.campus.universidad.interfaces.Notificable;

public class Estudiante extends Persona implements Notificable, Autenticable {

    private String codigo;

    public Estudiante(String nombre, String correo, String codigo) {
        super(nombre, correo);
        this.codigo = codigo;
    }

    @Override
    public void enviarNotificacion(String mensaje) {
        System.out.println("Notificación a Estudiante: " + mensaje);
    }

    @Override
    public boolean login(String usuario, String password) {
        return usuario.equals("estudiante") && password.equals("123");
    }
}

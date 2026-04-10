package com.campus.universidad.model;

import com.campus.universidad.interfaces.*;

public class Profesor extends Persona implements Notificable, Autenticable, Evaluador {

    private String especialidad;

    public Profesor(String nombre, String correo, String especialidad) {
        super(nombre, correo);
        this.especialidad = especialidad;
    }

    @Override
    public void enviarNotificacion(String mensaje) {
        System.out.println("Notificación a Profesor: " + mensaje);
    }

    @Override
    public boolean login(String usuario, String password) {
        return usuario.equals("profesor") && password.equals("123");
    }

    @Override
    public void evaluar(Estudiante estudiante, double nota) {
        System.out.println("Evaluando estudiante con nota: " + nota);
    }
}
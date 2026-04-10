package com.campus.universidad.service;

import com.campus.universidad.interfaces.*;
import com.campus.universidad.model.Estudiante;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UniversidadService {

    private List<Aprobador> aprobadores = new ArrayList<>();
    private List<Notificable> notificables = new ArrayList<>();
    private List<Autenticable> autenticables = new ArrayList<>();
    private List<Evaluador> evaluadores = new ArrayList<>();

    public void aprobarSolicitud(String codigo) {
        for (Aprobador a : aprobadores) {
            a.aprobarSolicitud(codigo);
        }
    }

    public void notificar(String mensaje, Notificable destino) {
        destino.enviarNotificacion(mensaje);
    }

    public boolean autenticar(String usuario, String pass) {
        for (Autenticable a : autenticables) {
            if (a.login(usuario, pass)) return true;
        }
        return false;
    }

    public double evaluarEstudiante(Estudiante est) {
        double nota = 0;
        for (Evaluador e : evaluadores) {
            e.evaluar(est, 5.0);
            nota += 5.0;
        }
        return nota;
    }

    public void agregarAprobador(Aprobador a) {
        aprobadores.add(a);
    }

    public void agregarNotificable(Notificable n) {
        notificables.add(n);
    }

    public void agregarAutenticable(Autenticable a) {
        autenticables.add(a);
    }

    public void agregarEvaluador(Evaluador e) {
        evaluadores.add(e);
    }
}
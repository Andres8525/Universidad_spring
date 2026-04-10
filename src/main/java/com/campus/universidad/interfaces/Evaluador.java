package com.campus.universidad.interfaces;

import com.campus.universidad.model.Estudiante;

public interface Evaluador {
    void evaluar(Estudiante estudiante, double nota);
}
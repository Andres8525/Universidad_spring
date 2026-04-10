package com.campus.universidad.service;

import com.campus.universidad.model.Persona;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GestorPersonasService {

    private List<Persona> personas = new ArrayList<>();

    public void registrarPersona(Persona p) {
        personas.add(p);
    }

    public Persona buscarPorCorreo(String correo) {
        return personas.stream()
                .filter(p -> p.getCorreo().equals(correo))
                .findFirst()
                .orElse(null);
    }

    public List<Persona> listarPorTipo(Class<?> tipo) {
        List<Persona> resultado = new ArrayList<>();
        for (Persona p : personas) {
            if (tipo.isInstance(p)) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}
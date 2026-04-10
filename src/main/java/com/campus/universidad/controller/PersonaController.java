package com.campus.universidad.controller;

import com.campus.universidad.model.Persona;
import com.campus.universidad.service.GestorPersonasService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/personas")
public class PersonaController {

    private final GestorPersonasService service;

    public PersonaController(GestorPersonasService service) {
        this.service = service;
    }

    @PostMapping
    public void registrar(@RequestBody Persona persona) {
        service.registrarPersona(persona);
    }

    @GetMapping
    public List<Persona> listar(@RequestParam Class<?> tipo) {
        return service.listarPorTipo(tipo);
    }
}

package com.campus.universidad.controller;

import com.campus.universidad.model.Estudiante;
import com.campus.universidad.service.UniversidadService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/universidad")
public class UniversidadController {

    private final UniversidadService service;

    public UniversidadController(UniversidadService service) {
        this.service = service;
    }

    @PostMapping("/aprobar")
    public void aprobar(@RequestParam String codigo) {
        service.aprobarSolicitud(codigo);
    }

    @GetMapping("/login")
    public boolean login(@RequestParam String user, @RequestParam String pass) {
        return service.autenticar(user, pass);
    }

    @PostMapping("/evaluar")
    public double evaluar(@RequestBody Estudiante est) {
        return service.evaluarEstudiante(est);
    }
}
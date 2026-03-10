package com.cine.controller;

import com.cine.model.Funcion;
import com.cine.model.Pelicula;
import com.cine.repository.FuncionRepository;
import com.cine.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PeliculaController {

    private final PeliculaRepository peliculaRepository;
    private final FuncionRepository funcionRepository;

    @Autowired
    public PeliculaController(PeliculaRepository peliculaRepository, FuncionRepository funcionRepository) {
        this.peliculaRepository = peliculaRepository;
        this.funcionRepository = funcionRepository;
    }

    /**
     * Listar películas
     * GET /Peliculas
     */
    @GetMapping("/pelicula")
    public ResponseEntity<List<Pelicula>> listarPeliculas() {
        List<Pelicula> peliculas = peliculaRepository.findAll();
        return ResponseEntity.ok(peliculas); // Retorna HTTP 200 OK
    }

    /**
     * Ver horarios por película
     * GET /horario/{peliculaId}
     */
    @GetMapping("/horario/{peliculaId}")
    public ResponseEntity<List<Funcion>> verHorarios(@PathVariable Integer peliculaId) {
        List<Funcion> funciones = funcionRepository.findByIdPelicula(peliculaId);
        
        if (funciones.isEmpty()) {
            return ResponseEntity.notFound().build(); // Retorna HTTP 404 si no hay funciones
        }
        
        return ResponseEntity.ok(funciones); // Retorna HTTP 200 OK
    }
}

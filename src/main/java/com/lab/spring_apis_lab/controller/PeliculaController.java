package com.lab.spring_apis_lab.controller;

import com.lab.spring_apis_lab.model.Pelicula;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    private List<Pelicula> peliculas = new ArrayList<>();

    // Datos iniciales
    public PeliculaController() {

        peliculas.add(new Pelicula(
                1L,
                "Interestelar",
                "Christopher Nolan",
                "Ciencia ficción",
                2014
        ));

        peliculas.add(new Pelicula(
                2L,
                "Titanic",
                "James Cameron",
                "Romance",
                1997
        ));

        peliculas.add(new Pelicula(
                3L,
                "Avengers: Endgame",
                "Anthony Russo y Joe Russo",
                "Acción",
                2019
        ));

        peliculas.add(new Pelicula(
                4L,
                "El Rey León",
                "Roger Allers y Rob Minkoff",
                "Animación",
                1994
        ));

        peliculas.add(new Pelicula(
                5L,
                "Jurassic Park",
                "Steven Spielberg",
                "Aventura",
                1993
        ));
    }

    // GET - Obtener todas las películas
    @GetMapping
    public List<Pelicula> obtenerTodas() {
        return peliculas;
    }

    // GET - Obtener película por ID
    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> obtenerPorId(@PathVariable Long id) {

        for (Pelicula pelicula : peliculas) {

            if (pelicula.getId().equals(id)) {
                return ResponseEntity.ok(pelicula);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // POST - Crear película
    @PostMapping
    public ResponseEntity<Pelicula> crearPelicula(
            @RequestBody Pelicula nuevaPelicula) {

        Long nuevoId = 1L;

        for (Pelicula pelicula : peliculas) {

            if (pelicula.getId() >= nuevoId) {
                nuevoId = pelicula.getId() + 1;
            }
        }

        nuevaPelicula.setId(nuevoId);

        peliculas.add(nuevaPelicula);

        return ResponseEntity.ok(nuevaPelicula);
    }

    // PUT - Actualizar película completa
    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> actualizarPelicula(
            @PathVariable Long id,
            @RequestBody Pelicula peliculaActualizada) {

        for (int i = 0; i < peliculas.size(); i++) {

            if (peliculas.get(i).getId().equals(id)) {

                peliculaActualizada.setId(id);

                peliculas.set(i, peliculaActualizada);

                return ResponseEntity.ok(peliculaActualizada);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // PATCH - Actualizar parcialmente
    @PatchMapping("/{id}")
    public ResponseEntity<Pelicula> actualizarParcial(
            @PathVariable Long id,
            @RequestBody Pelicula cambios) {

        for (Pelicula pelicula : peliculas) {

            if (pelicula.getId().equals(id)) {

                if (cambios.getTitulo() != null) {
                    pelicula.setTitulo(cambios.getTitulo());
                }

                if (cambios.getDirector() != null) {
                    pelicula.setDirector(cambios.getDirector());
                }

                if (cambios.getGenero() != null) {
                    pelicula.setGenero(cambios.getGenero());
                }

                if (cambios.getAnio() != 0) {
                    pelicula.setAnio(cambios.getAnio());
                }

                return ResponseEntity.ok(pelicula);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE - Eliminar película
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPelicula(
            @PathVariable Long id) {

        for (int i = 0; i < peliculas.size(); i++) {

            if (peliculas.get(i).getId().equals(id)) {

                peliculas.remove(i);

                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}

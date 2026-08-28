package com.lab.spring_apis_lab.controller;

import com.lab.spring_apis_lab.model.Libro;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private List<Libro> libros = new ArrayList<>();

    // Datos iniciales
    public LibroController() {

        libros.add(new Libro(
                1L,
                "Cien años de soledad",
                "Gabriel García Márquez",
                "Novela",
                150.00
        ));

        libros.add(new Libro(
                2L,
                "El principito",
                "Antoine de Saint-Exupéry",
                "Fantasía",
                100.00
        ));

        libros.add(new Libro(
                3L,
                "Don Quijote de la Mancha",
                "Miguel de Cervantes",
                "Novela",
                200.00
        ));

        libros.add(new Libro(
                4L,
                "Harry Potter y la piedra filosofal",
                "J.K. Rowling",
                "Fantasía",
                180.00
        ));

        libros.add(new Libro(
                5L,
                "1984",
                "George Orwell",
                "Ciencia ficción",
                175.00
        ));
    }

    // GET - Obtener todos los libros
    @GetMapping
    public List<Libro> obtenerTodos() {
        return libros;
    }

    // GET - Obtener libro por ID
    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id) {

        for (Libro libro : libros) {

            if (libro.getId().equals(id)) {
                return ResponseEntity.ok(libro);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // POST - Crear libro
    @PostMapping
    public ResponseEntity<Libro> crearLibro(
            @RequestBody Libro nuevoLibro) {

        Long nuevoId = 1L;

        for (Libro libro : libros) {

            if (libro.getId() >= nuevoId) {
                nuevoId = libro.getId() + 1;
            }
        }

        nuevoLibro.setId(nuevoId);

        libros.add(nuevoLibro);

        return ResponseEntity.ok(nuevoLibro);
    }

    // PUT - Actualizar libro completo
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizarLibro(
            @PathVariable Long id,
            @RequestBody Libro libroActualizado) {

        for (int i = 0; i < libros.size(); i++) {

            if (libros.get(i).getId().equals(id)) {

                libroActualizado.setId(id);

                libros.set(i, libroActualizado);

                return ResponseEntity.ok(libroActualizado);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // PATCH - Actualizar parcialmente
    @PatchMapping("/{id}")
    public ResponseEntity<Libro> actualizarParcial(
            @PathVariable Long id,
            @RequestBody Libro cambios) {

        for (Libro libro : libros) {

            if (libro.getId().equals(id)) {

                if (cambios.getTitulo() != null) {
                    libro.setTitulo(cambios.getTitulo());
                }

                if (cambios.getAutor() != null) {
                    libro.setAutor(cambios.getAutor());
                }

                if (cambios.getGenero() != null) {
                    libro.setGenero(cambios.getGenero());
                }

                if (cambios.getPrecio() != 0) {
                    libro.setPrecio(cambios.getPrecio());
                }

                return ResponseEntity.ok(libro);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE - Eliminar libro
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(
            @PathVariable Long id) {

        for (int i = 0; i < libros.size(); i++) {

            if (libros.get(i).getId().equals(id)) {

                libros.remove(i);

                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}
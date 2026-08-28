package com.lab.spring_apis_lab.controller;

import com.lab.spring_apis_lab.model.Estudiante;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class Estudiantecontroller {

    private List<Estudiante> estudiantes = new ArrayList<>();

    // Datos iniciales
    public Estudiantecontroller() {

        estudiantes.add(new Estudiante(
                1L,
                "Carlos",
                "López",
                "Ingeniería en Sistemas",
                20
        ));

        estudiantes.add(new Estudiante(
                2L,
                "María",
                "García",
                "Administración",
                22
        ));

        estudiantes.add(new Estudiante(
                3L,
                "Juan",
                "Pérez",
                "Contaduría",
                21
        ));

        estudiantes.add(new Estudiante(
                4L,
                "Ana",
                "Martínez",
                "Ingeniería Industrial",
                19
        ));

        estudiantes.add(new Estudiante(
                5L,
                "Pedro",
                "Ramírez",
                "Derecho",
                23
        ));
    }

    // GET - Obtener todos los estudiantes
    @GetMapping
    public List<Estudiante> obtenerTodos() {
        return estudiantes;
    }

    // GET - Obtener estudiante por ID
    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtenerPorId(@PathVariable Long id) {

        for (Estudiante estudiante : estudiantes) {

            if (estudiante.getId().equals(id)) {
                return ResponseEntity.ok(estudiante);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // POST - Crear estudiante
    @PostMapping
    public ResponseEntity<Estudiante> crearEstudiante(
            @RequestBody Estudiante nuevoEstudiante) {

        Long nuevoId = 1L;

        for (Estudiante estudiante : estudiantes) {

            if (estudiante.getId() >= nuevoId) {
                nuevoId = estudiante.getId() + 1;
            }
        }

        nuevoEstudiante.setId(nuevoId);

        estudiantes.add(nuevoEstudiante);

        return ResponseEntity.ok(nuevoEstudiante);
    }

    // PUT - Actualizar estudiante completo
    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizarEstudiante(
            @PathVariable Long id,
            @RequestBody Estudiante estudianteActualizado) {

        for (int i = 0; i < estudiantes.size(); i++) {

            if (estudiantes.get(i).getId().equals(id)) {

                estudianteActualizado.setId(id);

                estudiantes.set(i, estudianteActualizado);

                return ResponseEntity.ok(estudianteActualizado);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // PATCH - Actualizar parcialmente
    @PatchMapping("/{id}")
    public ResponseEntity<Estudiante> actualizarParcial(
            @PathVariable Long id,
            @RequestBody Estudiante cambios) {

        for (Estudiante estudiante : estudiantes) {

            if (estudiante.getId().equals(id)) {

                if (cambios.getNombre() != null) {
                    estudiante.setNombre(cambios.getNombre());
                }

                if (cambios.getApellido() != null) {
                    estudiante.setApellido(cambios.getApellido());
                }

                if (cambios.getCarrera() != null) {
                    estudiante.setCarrera(cambios.getCarrera());
                }

                if (cambios.getEdad() != 0) {
                    estudiante.setEdad(cambios.getEdad());
                }

                return ResponseEntity.ok(estudiante);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE - Eliminar estudiante
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEstudiante(
            @PathVariable Long id) {

        for (int i = 0; i < estudiantes.size(); i++) {

            if (estudiantes.get(i).getId().equals(id)) {

                estudiantes.remove(i);

                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}
package com.lab.spring_apis_lab.controller;

import com.lab.spring_apis_lab.model.Curso;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private List<Curso> cursos = new ArrayList<>();

    // Datos iniciales
    public CursoController() {

        cursos.add(new Curso(
                1L,
                "Programación I",
                "Fundamentos de programación y algoritmos",
                4,
                "Presencial"
        ));

        cursos.add(new Curso(
                2L,
                "Base de Datos",
                "Diseño y administración de bases de datos",
                4,
                "Presencial"
        ));

        cursos.add(new Curso(
                3L,
                "Matemática I",
                "Fundamentos de álgebra y cálculo",
                5,
                "Virtual"
        ));

        cursos.add(new Curso(
                4L,
                "Redes de Computadoras",
                "Fundamentos de redes y comunicaciones",
                4,
                "Presencial"
        ));

        cursos.add(new Curso(
                5L,
                "Programación Orientada a Objetos",
                "Conceptos de programación orientada a objetos con Java",
                5,
                "Híbrida"
        ));
    }

    // GET - Obtener todos los cursos
    @GetMapping
    public List<Curso> obtenerTodos() {
        return cursos;
    }

    // GET - Obtener curso por ID
    @GetMapping("/{id}")
    public ResponseEntity<Curso> obtenerPorId(@PathVariable Long id) {

        for (Curso curso : cursos) {

            if (curso.getId().equals(id)) {
                return ResponseEntity.ok(curso);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // POST - Crear curso
    @PostMapping
    public ResponseEntity<Curso> crearCurso(
            @RequestBody Curso nuevoCurso) {

        Long nuevoId = 1L;

        for (Curso curso : cursos) {

            if (curso.getId() >= nuevoId) {
                nuevoId = curso.getId() + 1;
            }
        }

        nuevoCurso.setId(nuevoId);

        cursos.add(nuevoCurso);

        return ResponseEntity.ok(nuevoCurso);
    }

    // PUT - Actualizar curso completo
    @PutMapping("/{id}")
    public ResponseEntity<Curso> actualizarCurso(
            @PathVariable Long id,
            @RequestBody Curso cursoActualizado) {

        for (int i = 0; i < cursos.size(); i++) {

            if (cursos.get(i).getId().equals(id)) {

                cursoActualizado.setId(id);

                cursos.set(i, cursoActualizado);

                return ResponseEntity.ok(cursoActualizado);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // PATCH - Actualizar parcialmente
    @PatchMapping("/{id}")
    public ResponseEntity<Curso> actualizarParcial(
            @PathVariable Long id,
            @RequestBody Curso cambios) {

        for (Curso curso : cursos) {

            if (curso.getId().equals(id)) {

                if (cambios.getNombre() != null) {
                    curso.setNombre(cambios.getNombre());
                }

                if (cambios.getDescripcion() != null) {
                    curso.setDescripcion(cambios.getDescripcion());
                }

                if (cambios.getCreditos() != 0) {
                    curso.setCreditos(cambios.getCreditos());
                }

                if (cambios.getModalidad() != null) {
                    curso.setModalidad(cambios.getModalidad());
                }

                return ResponseEntity.ok(curso);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE - Eliminar curso
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCurso(
            @PathVariable Long id) {

        for (int i = 0; i < cursos.size(); i++) {

            if (cursos.get(i).getId().equals(id)) {

                cursos.remove(i);

                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}

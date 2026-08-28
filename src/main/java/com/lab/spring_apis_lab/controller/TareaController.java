package com.lab.spring_apis_lab.controller;

import com.lab.spring_apis_lab.model.Tarea;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private List<Tarea> tareas = new ArrayList<>();

    // Datos iniciales
    public TareaController() {

        tareas.add(new Tarea(
                1L,
                "Realizar laboratorio",
                "Completar las APIs REST del laboratorio",
                "Alta",
                false
        ));

        tareas.add(new Tarea(
                2L,
                "Estudiar Java",
                "Repasar programación orientada a objetos",
                "Media",
                false
        ));

        tareas.add(new Tarea(
                3L,
                "Hacer ejercicio",
                "Realizar actividad física durante 30 minutos",
                "Baja",
                true
        ));

        tareas.add(new Tarea(
                4L,
                "Entregar proyecto",
                "Subir el proyecto a GitHub",
                "Alta",
                false
        ));

        tareas.add(new Tarea(
                5L,
                "Preparar exposición",
                "Preparar presentación para la clase",
                "Media",
                false
        ));
    }

    // GET - Obtener todas las tareas
    @GetMapping
    public List<Tarea> obtenerTodas() {
        return tareas;
    }

    // GET - Obtener tarea por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarea> obtenerPorId(@PathVariable Long id) {

        for (Tarea tarea : tareas) {

            if (tarea.getId().equals(id)) {
                return ResponseEntity.ok(tarea);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // POST - Crear tarea
    @PostMapping
    public ResponseEntity<Tarea> crearTarea(
            @RequestBody Tarea nuevaTarea) {

        Long nuevoId = 1L;

        for (Tarea tarea : tareas) {

            if (tarea.getId() >= nuevoId) {
                nuevoId = tarea.getId() + 1;
            }
        }

        nuevaTarea.setId(nuevoId);

        tareas.add(nuevaTarea);

        return ResponseEntity.ok(nuevaTarea);
    }

    // PUT - Actualizar tarea completa
    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizarTarea(
            @PathVariable Long id,
            @RequestBody Tarea tareaActualizada) {

        for (int i = 0; i < tareas.size(); i++) {

            if (tareas.get(i).getId().equals(id)) {

                tareaActualizada.setId(id);

                tareas.set(i, tareaActualizada);

                return ResponseEntity.ok(tareaActualizada);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // PATCH - Actualizar parcialmente
    @PatchMapping("/{id}")
    public ResponseEntity<Tarea> actualizarParcial(
            @PathVariable Long id,
            @RequestBody Tarea cambios) {

        for (Tarea tarea : tareas) {

            if (tarea.getId().equals(id)) {

                if (cambios.getTitulo() != null) {
                    tarea.setTitulo(cambios.getTitulo());
                }

                if (cambios.getDescripcion() != null) {
                    tarea.setDescripcion(cambios.getDescripcion());
                }

                if (cambios.getPrioridad() != null) {
                    tarea.setPrioridad(cambios.getPrioridad());
                }

                tarea.setCompletada(cambios.isCompletada());

                return ResponseEntity.ok(tarea);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE - Eliminar tarea
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(
            @PathVariable Long id) {

        for (int i = 0; i < tareas.size(); i++) {

            if (tareas.get(i).getId().equals(id)) {

                tareas.remove(i);

                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}
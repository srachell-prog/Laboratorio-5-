package com.lab.spring_apis_lab.controller;

import com.lab.spring_apis_lab.model.Empleado;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private List<Empleado> empleados = new ArrayList<>();

    // Datos iniciales
    public EmpleadoController() {

        empleados.add(new Empleado(
                1L,
                "Carlos López",
                "Programador",
                6500.00,
                "Tecnología"
        ));

        empleados.add(new Empleado(
                2L,
                "María García",
                "Contadora",
                5800.00,
                "Contabilidad"
        ));

        empleados.add(new Empleado(
                3L,
                "Juan Pérez",
                "Gerente",
                9000.00,
                "Administración"
        ));

        empleados.add(new Empleado(
                4L,
                "Ana Martínez",
                "Diseñadora",
                5500.00,
                "Diseño"
        ));

        empleados.add(new Empleado(
                5L,
                "Pedro Ramírez",
                "Soporte Técnico",
                5000.00,
                "Tecnología"
        ));
    }

    // GET - Obtener todos los empleados
    @GetMapping
    public List<Empleado> obtenerTodos() {
        return empleados;
    }

    // GET - Obtener empleado por ID
    @GetMapping("/{id}")
    public ResponseEntity<Empleado> obtenerPorId(@PathVariable Long id) {

        for (Empleado empleado : empleados) {

            if (empleado.getId().equals(id)) {
                return ResponseEntity.ok(empleado);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // POST - Crear empleado
    @PostMapping
    public ResponseEntity<Empleado> crearEmpleado(
            @RequestBody Empleado nuevoEmpleado) {

        Long nuevoId = 1L;

        for (Empleado empleado : empleados) {

            if (empleado.getId() >= nuevoId) {
                nuevoId = empleado.getId() + 1;
            }
        }

        nuevoEmpleado.setId(nuevoId);

        empleados.add(nuevoEmpleado);

        return ResponseEntity.ok(nuevoEmpleado);
    }

    // PUT - Actualizar empleado completo
    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizarEmpleado(
            @PathVariable Long id,
            @RequestBody Empleado empleadoActualizado) {

        for (int i = 0; i < empleados.size(); i++) {

            if (empleados.get(i).getId().equals(id)) {

                empleadoActualizado.setId(id);

                empleados.set(i, empleadoActualizado);

                return ResponseEntity.ok(empleadoActualizado);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // PATCH - Actualizar parcialmente
    @PatchMapping("/{id}")
    public ResponseEntity<Empleado> actualizarParcial(
            @PathVariable Long id,
            @RequestBody Empleado cambios) {

        for (Empleado empleado : empleados) {

            if (empleado.getId().equals(id)) {

                if (cambios.getNombre() != null) {
                    empleado.setNombre(cambios.getNombre());
                }

                if (cambios.getPuesto() != null) {
                    empleado.setPuesto(cambios.getPuesto());
                }

                if (cambios.getSalario() != 0) {
                    empleado.setSalario(cambios.getSalario());
                }

                if (cambios.getDepartamento() != null) {
                    empleado.setDepartamento(cambios.getDepartamento());
                }

                return ResponseEntity.ok(empleado);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE - Eliminar empleado
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEmpleado(
            @PathVariable Long id) {

        for (int i = 0; i < empleados.size(); i++) {

            if (empleados.get(i).getId().equals(id)) {

                empleados.remove(i);

                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}
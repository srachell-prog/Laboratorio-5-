package com.lab.spring_apis_lab.controller;

import com.lab.spring_apis_lab.model.Vehiculo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {

    private List<Vehiculo> vehiculos = new ArrayList<>();

    // Datos iniciales
    public VehiculoController() {

        vehiculos.add(new Vehiculo(
                1L,
                "Toyota",
                "Corolla",
                2022,
                185000.00
        ));

        vehiculos.add(new Vehiculo(
                2L,
                "Honda",
                "Civic",
                2023,
                210000.00
        ));

        vehiculos.add(new Vehiculo(
                3L,
                "Mazda",
                "CX-5",
                2021,
                245000.00
        ));

        vehiculos.add(new Vehiculo(
                4L,
                "Nissan",
                "Sentra",
                2022,
                175000.00
        ));

        vehiculos.add(new Vehiculo(
                5L,
                "Hyundai",
                "Tucson",
                2024,
                280000.00
        ));
    }

    // GET - Obtener todos los vehículos
    @GetMapping
    public List<Vehiculo> obtenerTodos() {
        return vehiculos;
    }

    // GET - Obtener vehículo por ID
    @GetMapping("/{id}")
    public ResponseEntity<Vehiculo> obtenerPorId(@PathVariable Long id) {

        for (Vehiculo vehiculo : vehiculos) {

            if (vehiculo.getId().equals(id)) {
                return ResponseEntity.ok(vehiculo);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // POST - Crear vehículo
    @PostMapping
    public ResponseEntity<Vehiculo> crearVehiculo(
            @RequestBody Vehiculo nuevoVehiculo) {

        Long nuevoId = 1L;

        for (Vehiculo vehiculo : vehiculos) {

            if (vehiculo.getId() >= nuevoId) {
                nuevoId = vehiculo.getId() + 1;
            }
        }

        nuevoVehiculo.setId(nuevoId);

        vehiculos.add(nuevoVehiculo);

        return ResponseEntity.ok(nuevoVehiculo);
    }

    // PUT - Actualizar vehículo completo
    @PutMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizarVehiculo(
            @PathVariable Long id,
            @RequestBody Vehiculo vehiculoActualizado) {

        for (int i = 0; i < vehiculos.size(); i++) {

            if (vehiculos.get(i).getId().equals(id)) {

                vehiculoActualizado.setId(id);

                vehiculos.set(i, vehiculoActualizado);

                return ResponseEntity.ok(vehiculoActualizado);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // PATCH - Actualizar parcialmente
    @PatchMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizarParcial(
            @PathVariable Long id,
            @RequestBody Vehiculo cambios) {

        for (Vehiculo vehiculo : vehiculos) {

            if (vehiculo.getId().equals(id)) {

                if (cambios.getMarca() != null) {
                    vehiculo.setMarca(cambios.getMarca());
                }

                if (cambios.getModelo() != null) {
                    vehiculo.setModelo(cambios.getModelo());
                }

                if (cambios.getAnio() != 0) {
                    vehiculo.setAnio(cambios.getAnio());
                }

                if (cambios.getPrecio() != 0) {
                    vehiculo.setPrecio(cambios.getPrecio());
                }

                return ResponseEntity.ok(vehiculo);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE - Eliminar vehículo
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarVehiculo(
            @PathVariable Long id) {

        for (int i = 0; i < vehiculos.size(); i++) {

            if (vehiculos.get(i).getId().equals(id)) {

                vehiculos.remove(i);

                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}
package com.lab.spring_apis_lab.controller;

import com.lab.spring_apis_lab.model.Cliente;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private List<Cliente> clientes = new ArrayList<>();

    // Datos iniciales
    public ClienteController() {

        clientes.add(new Cliente(
                1L,
                "Carlos",
                "López",
                "carlos@gmail.com",
                "5555-1111"
        ));

        clientes.add(new Cliente(
                2L,
                "María",
                "García",
                "maria@gmail.com",
                "5555-2222"
        ));

        clientes.add(new Cliente(
                3L,
                "Juan",
                "Pérez",
                "juan@gmail.com",
                "5555-3333"
        ));

        clientes.add(new Cliente(
                4L,
                "Ana",
                "Martínez",
                "ana@gmail.com",
                "5555-4444"
        ));

        clientes.add(new Cliente(
                5L,
                "Pedro",
                "Ramírez",
                "pedro@gmail.com",
                "5555-5555"
        ));
    }

    // GET - Obtener todos los clientes
    @GetMapping
    public List<Cliente> obtenerTodos() {
        return clientes;
    }

    // GET - Obtener cliente por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerPorId(@PathVariable Long id) {

        for (Cliente cliente : clientes) {

            if (cliente.getId().equals(id)) {
                return ResponseEntity.ok(cliente);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // POST - Crear cliente
    @PostMapping
    public ResponseEntity<Cliente> crearCliente(
            @RequestBody Cliente nuevoCliente) {

        Long nuevoId = 1L;

        for (Cliente cliente : clientes) {

            if (cliente.getId() >= nuevoId) {
                nuevoId = cliente.getId() + 1;
            }
        }

        nuevoCliente.setId(nuevoId);

        clientes.add(nuevoCliente);

        return ResponseEntity.ok(nuevoCliente);
    }

    // PUT - Actualizar cliente completo
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizarCliente(
            @PathVariable Long id,
            @RequestBody Cliente clienteActualizado) {

        for (int i = 0; i < clientes.size(); i++) {

            if (clientes.get(i).getId().equals(id)) {

                clienteActualizado.setId(id);

                clientes.set(i, clienteActualizado);

                return ResponseEntity.ok(clienteActualizado);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // PATCH - Actualizar parcialmente
    @PatchMapping("/{id}")
    public ResponseEntity<Cliente> actualizarParcial(
            @PathVariable Long id,
            @RequestBody Cliente cambios) {

        for (Cliente cliente : clientes) {

            if (cliente.getId().equals(id)) {

                if (cambios.getNombre() != null) {
                    cliente.setNombre(cambios.getNombre());
                }

                if (cambios.getApellido() != null) {
                    cliente.setApellido(cambios.getApellido());
                }

                if (cambios.getCorreo() != null) {
                    cliente.setCorreo(cambios.getCorreo());
                }

                if (cambios.getTelefono() != null) {
                    cliente.setTelefono(cambios.getTelefono());
                }

                return ResponseEntity.ok(cliente);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE - Eliminar cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(
            @PathVariable Long id) {

        for (int i = 0; i < clientes.size(); i++) {

            if (clientes.get(i).getId().equals(id)) {

                clientes.remove(i);

                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}

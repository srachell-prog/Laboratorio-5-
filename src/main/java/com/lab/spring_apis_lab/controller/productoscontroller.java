package com.lab.spring_apis_lab.controller;

import com.lab.spring_apis_lab.model.productos;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class productoscontroller {

    private List<productos> productos = new ArrayList<>();

    // Constructor con datos iniciales
    public productoscontroller() {

        productos.add(new productos(
                1L,
                "Laptop HP",
                4500.00,
                "Computadoras"
        ));

        productos.add(new productos(
                2L,
                "Mouse Logitech",
                150.00,
                "Accesorios"
        ));

        productos.add(new productos(
                3L,
                "Teclado Gamer",
                350.00,
                "Accesorios"
        ));

        productos.add(new productos(
                4L,
                "Monitor Samsung",
                1800.00,
                "Monitores"
        ));

        productos.add(new productos(
                5L,
                "Impresora HP",
                1200.00,
                "Impresoras"
        ));
    }

    // ============================
    // GET - Obtener todos
    // ============================
    @GetMapping
    public List<productos> obtenerTodos() {
        return productos;
    }

    // ============================
    // GET - Obtener por ID
    // ============================
    @GetMapping("/{id}")
    public ResponseEntity<productos> obtenerPorId(@PathVariable Long id) {

        for (productos producto : productos) {

            if (producto.getId().equals(id)) {
                return ResponseEntity.ok(producto);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // ============================
    // POST - Crear producto
    // ============================
    @PostMapping
    public ResponseEntity<productos> crearProducto(
            @RequestBody productos nuevoProducto) {

        Long nuevoId = 1L;

        for (productos producto : productos) {

            if (producto.getId() >= nuevoId) {
                nuevoId = producto.getId() + 1;
            }
        }

        nuevoProducto.setId(nuevoId);

        productos.add(nuevoProducto);

        return ResponseEntity.ok(nuevoProducto);
    }

    // ============================
    // PUT - Actualizar producto completo
    // ============================
    @PutMapping("/{id}")
    public ResponseEntity<productos> actualizarProducto(
            @PathVariable Long id,
            @RequestBody productos productoActualizado) {

        for (int i = 0; i < productos.size(); i++) {

            if (productos.get(i).getId().equals(id)) {

                productoActualizado.setId(id);

                productos.set(i, productoActualizado);

                return ResponseEntity.ok(productoActualizado);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // ============================
    // PATCH - Actualizar parcialmente
    // ============================
    @PatchMapping("/{id}")
    public ResponseEntity<productos> actualizarParcial(
            @PathVariable Long id,
            @RequestBody productos cambios) {

        for (productos producto : productos) {

            if (producto.getId().equals(id)) {

                if (cambios.getNombre() != null) {
                    producto.setNombre(cambios.getNombre());
                }

                if (cambios.getPrecio() != 0) {
                    producto.setPrecio(cambios.getPrecio());
                }

                if (cambios.getCategoria() != null) {
                    producto.setCategoria(cambios.getCategoria());
                }

                return ResponseEntity.ok(producto);
            }
        }

        return ResponseEntity.notFound().build();
    }

    
    // DELETE - Eliminar producto
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(
            @PathVariable Long id) {

        for (int i = 0; i < productos.size(); i++) {

            if (productos.get(i).getId().equals(id)) {

                productos.remove(i);

                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}
```java
package com.lab.spring_apis_lab.controller;

import com.lab.spring_apis_lab.model.Pedido;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private List<Pedido> pedidos = new ArrayList<>();

    // Datos iniciales
    public PedidoController() {

        pedidos.add(new Pedido(
                1L,
                "Carlos López",
                "Laptop HP",
                1,
                4500.00,
                "PENDIENTE"
        ));

        pedidos.add(new Pedido(
                2L,
                "María García",
                "Mouse Logitech",
                2,
                300.00,
                "ENVIADO"
        ));

        pedidos.add(new Pedido(
                3L,
                "Juan Pérez",
                "Teclado Mecánico",
                1,
                650.00,
                "ENTREGADO"
        ));

        pedidos.add(new Pedido(
                4L,
                "Ana Martínez",
                "Monitor Samsung",
                1,
                1800.00,
                "PENDIENTE"
        ));

        pedidos.add(new Pedido(
                5L,
                "Pedro Ramírez",
                "Impresora Epson",
                1,
                1200.00,
                "ENVIADO"
        ));
    }

    // GET - Obtener todos los pedidos
    @GetMapping
    public List<Pedido> obtenerTodos() {
        return pedidos;
    }

    // GET - Obtener pedido por ID
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtenerPorId(@PathVariable Long id) {

        for (Pedido pedido : pedidos) {

            if (pedido.getId().equals(id)) {
                return ResponseEntity.ok(pedido);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // POST - Crear pedido
    @PostMapping
    public ResponseEntity<Pedido> crearPedido(
            @RequestBody Pedido nuevoPedido) {

        Long nuevoId = 1L;

        for (Pedido pedido : pedidos) {

            if (pedido.getId() >= nuevoId) {
                nuevoId = pedido.getId() + 1;
            }
        }

        nuevoPedido.setId(nuevoId);

        pedidos.add(nuevoPedido);

        return ResponseEntity.ok(nuevoPedido);
    }

    // PUT - Actualizar pedido completo
    @PutMapping("/{id}")
    public ResponseEntity<Pedido> actualizarPedido(
            @PathVariable Long id,
            @RequestBody Pedido pedidoActualizado) {

        for (int i = 0; i < pedidos.size(); i++) {

            if (pedidos.get(i).getId().equals(id)) {

                pedidoActualizado.setId(id);

                pedidos.set(i, pedidoActualizado);

                return ResponseEntity.ok(pedidoActualizado);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // PATCH - Actualizar parcialmente
    @PatchMapping("/{id}")
    public ResponseEntity<Pedido> actualizarParcial(
            @PathVariable Long id,
            @RequestBody Pedido cambios) {

        for (Pedido pedido : pedidos) {

            if (pedido.getId().equals(id)) {

                if (cambios.getCliente() != null) {
                    pedido.setCliente(cambios.getCliente());
                }

                if (cambios.getProducto() != null) {
                    pedido.setProducto(cambios.getProducto());
                }

                if (cambios.getCantidad() != 0) {
                    pedido.setCantidad(cambios.getCantidad());
                }

                if (cambios.getTotal() != 0) {
                    pedido.setTotal(cambios.getTotal());
                }

                if (cambios.getEstado() != null) {
                    pedido.setEstado(cambios.getEstado());
                }

                return ResponseEntity.ok(pedido);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE - Eliminar pedido
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPedido(
            @PathVariable Long id) {

        for (int i = 0; i < pedidos.size(); i++) {

            if (pedidos.get(i).getId().equals(id)) {

                pedidos.remove(i);

                return ResponseEntity.noContent().build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}
```

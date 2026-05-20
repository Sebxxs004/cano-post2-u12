package com.ejemplo.miapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @GetMapping
    public List<Producto> obtenerProductos() {
        return List.of(
            new Producto(1L, "Laptop", 1200.0),
            new Producto(2L, "Smartphone", 800.0)
        );
    }

    static class Producto {
        private Long id;
        private String nombre;
        private Double precio;

        public Producto(Long id, String nombre, Double precio) {
            this.id = id;
            this.nombre = nombre;
            this.precio = precio;
        }

        public Long getId() { return id; }
        public String getNombre() { return nombre; }
        public Double getPrecio() { return precio; }
    }
}

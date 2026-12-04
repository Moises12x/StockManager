
package com.stockmanager.controller;

import com.stockmanager.model.Producto;
import com.stockmanager.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Producto> listar() {
        return service.listar();
    }

    @GetMapping("/inventario")
    public List<Producto> consultarInventario() {
        return service.listar();
    }

    @GetMapping("/{codigo}")
    public Producto buscar(@PathVariable String codigo) {
        return service.buscar(codigo);
    }

    @PostMapping
    public Producto guardar(@Valid @RequestBody Producto producto) {
        return service.guardar(producto);
    }

    @PutMapping("/{codigo}")
    public Producto actualizar(
            @PathVariable String codigo,
            @Valid @RequestBody Producto datos) {

        Producto producto = service.buscar(codigo);
        producto.setNombre(datos.getNombre());
        producto.setDescripcion(datos.getDescripcion());
        producto.setPrecio(datos.getPrecio());
        producto.setExistenciasActuales(datos.getExistenciasActuales());
        producto.setCategoria(datos.getCategoria());
        producto.setProveedores(datos.getProveedores());

        return service.guardar(producto);
    }

    @DeleteMapping("/{codigo}")
    public void eliminar(@PathVariable String codigo) {
        service.eliminar(codigo);
    }
}

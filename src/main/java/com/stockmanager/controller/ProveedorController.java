
package com.stockmanager.controller;

import com.stockmanager.model.Proveedor;
import com.stockmanager.service.ProveedorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {

    private final ProveedorService service;

    public ProveedorController(ProveedorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Proveedor> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Proveedor buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public Proveedor guardar(@Valid @RequestBody Proveedor proveedor) {
        return service.guardar(proveedor);
    }

    @PutMapping("/{id}")
    public Proveedor actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Proveedor datos) {

        Proveedor proveedor = service.buscar(id);
        proveedor.setNombre(datos.getNombre());
        proveedor.setTelefono(datos.getTelefono());
        proveedor.setCorreoElectronico(datos.getCorreoElectronico());
        proveedor.setDireccion(datos.getDireccion());

        return service.guardar(proveedor);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}

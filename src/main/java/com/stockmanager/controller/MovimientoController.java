
package com.stockmanager.controller;

import com.stockmanager.model.Movimiento;
import com.stockmanager.service.MovimientoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
public class MovimientoController {

    private final MovimientoService service;

    public MovimientoController(MovimientoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Movimiento> listar() {
        return service.listar();
    }

    @PostMapping
    public Movimiento registrar(@Valid @RequestBody Movimiento movimiento) {
        return service.registrar(movimiento);
    }
}

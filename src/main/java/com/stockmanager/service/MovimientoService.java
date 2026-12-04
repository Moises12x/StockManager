
package com.stockmanager.service;

import com.stockmanager.model.Movimiento;
import com.stockmanager.model.Producto;
import com.stockmanager.model.TipoMovimiento;
import com.stockmanager.repository.MovimientoRepository;
import com.stockmanager.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.stockmanager.exception.ReglaNegocioException;
import java.util.List;

@Service
public class MovimientoService {

    private final MovimientoRepository movimientoRepository;
    private final ProductoRepository productoRepository;

    public MovimientoService(
            MovimientoRepository movimientoRepository,
            ProductoRepository productoRepository) {
        this.movimientoRepository = movimientoRepository;
        this.productoRepository = productoRepository;
    }

    public List<Movimiento> listar() {
        return movimientoRepository.findAll();
    }

    @Transactional
    public Movimiento registrar(Movimiento movimiento) {

        if (movimiento.getCantidad() == null ||
                movimiento.getCantidad() <= 0) {
            throw new RuntimeException("La cantidad debe ser mayor que cero");
        }

        String codigo = movimiento.getProducto().getCodigo();

        Producto producto = productoRepository.findById(codigo)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        int stockActual = producto.getExistenciasActuales();
        int cantidad = movimiento.getCantidad();

        if (movimiento.getTipoMovimiento() == TipoMovimiento.ENTRADA) {
            producto.setExistenciasActuales(stockActual + cantidad);

        } else if (movimiento.getTipoMovimiento() == TipoMovimiento.SALIDA) {

            if (cantidad > stockActual) {
                throw new ReglaNegocioException("No hay existencias suficientes");
            }

            producto.setExistenciasActuales(stockActual - cantidad);

        } else {
            throw new RuntimeException("Tipo de movimiento inválido");
        }

        productoRepository.save(producto);

        movimiento.setProducto(producto);

        return movimientoRepository.save(movimiento);
    }
}


package com.stockmanager.service;

import com.stockmanager.exception.ReglaNegocioException;
import com.stockmanager.model.Movimiento;
import com.stockmanager.model.Producto;
import com.stockmanager.model.TipoMovimiento;
import com.stockmanager.repository.MovimientoRepository;
import com.stockmanager.repository.ProductoRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MovimientoServiceTest {

    @Mock
    private MovimientoRepository movimientoRepository;

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private MovimientoService movimientoService;

    @Test
    void registrarEntradaDebeAumentarExistencias() {

        Producto producto = new Producto();
        producto.setCodigo("PROD001");
        producto.setExistenciasActuales(20);

        Movimiento movimiento = new Movimiento();
        movimiento.setTipoMovimiento(TipoMovimiento.ENTRADA);
        movimiento.setCantidad(10);
        movimiento.setProducto(producto);

        when(productoRepository.findById("PROD001"))
                .thenReturn(Optional.of(producto));

        when(movimientoRepository.save(movimiento))
                .thenReturn(movimiento);

        movimientoService.registrar(movimiento);

        assertEquals(30, producto.getExistenciasActuales());

        verify(productoRepository).save(producto);
        verify(movimientoRepository).save(movimiento);
    }

    @Test
    void registrarSalidaDebeDisminuirExistencias() {

        Producto producto = new Producto();
        producto.setCodigo("PROD001");
        producto.setExistenciasActuales(25);

        Movimiento movimiento = new Movimiento();
        movimiento.setTipoMovimiento(TipoMovimiento.SALIDA);
        movimiento.setCantidad(5);
        movimiento.setProducto(producto);

        when(productoRepository.findById("PROD001"))
                .thenReturn(Optional.of(producto));

        when(movimientoRepository.save(movimiento))
                .thenReturn(movimiento);

        movimientoService.registrar(movimiento);

        assertEquals(20, producto.getExistenciasActuales());

        verify(productoRepository).save(producto);
        verify(movimientoRepository).save(movimiento);
    }

    @Test
    void registrarSalidaSuperiorAlStockDebeGenerarExcepcion() {

        Producto producto = new Producto();
        producto.setCodigo("PROD001");
        producto.setExistenciasActuales(25);

        Movimiento movimiento = new Movimiento();
        movimiento.setTipoMovimiento(TipoMovimiento.SALIDA);
        movimiento.setCantidad(30);
        movimiento.setProducto(producto);

        when(productoRepository.findById("PROD001"))
                .thenReturn(Optional.of(producto));

        assertThrows(
                ReglaNegocioException.class,
                () -> movimientoService.registrar(movimiento)
        );

        assertEquals(25, producto.getExistenciasActuales());

        verify(productoRepository, never()).save(any(Producto.class));
        verify(movimientoRepository, never()).save(any(Movimiento.class));
    }
}

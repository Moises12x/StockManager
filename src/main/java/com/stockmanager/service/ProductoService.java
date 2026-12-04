
package com.stockmanager.service;

import com.stockmanager.model.Producto;
import com.stockmanager.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listar() {
        return repository.findAll();
    }

    public Producto buscar(String codigo) {
        return repository.findById(codigo)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public Producto guardar(Producto producto) {
        return repository.save(producto);
    }

    public void eliminar(String codigo) {
        repository.deleteById(codigo);
    }
}

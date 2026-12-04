
package com.stockmanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @NotBlank(message = "El código es obligatorio")
    @Column(nullable = false, unique = true)
    private String codigo;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false)
    private String nombre;

    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor que cero")
    @Column(nullable = false)
    private BigDecimal precio;

    @NotNull
    @Min(value = 0, message = "Las existencias no pueden ser negativas")
    @Column(nullable = false)
    private Integer existenciasActuales;

    @ManyToOne
    @JoinColumn(name = "id_categoria", nullable = false)
    private Categoria categoria;

    @ManyToMany
    @JoinTable(
            name = "producto_proveedor",
            joinColumns = @JoinColumn(name = "codigo_producto"),
            inverseJoinColumns = @JoinColumn(name = "id_proveedor")
    )
    private java.util.Set<Proveedor> proveedores = new java.util.HashSet<>();

    public Producto() {
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getExistenciasActuales() {
        return existenciasActuales;
    }

    public void setExistenciasActuales(Integer existenciasActuales) {
        this.existenciasActuales = existenciasActuales;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    public java.util.Set<Proveedor> getProveedores() {
        return proveedores;
    }

    public void setProveedores(java.util.Set<Proveedor> proveedores) {
        this.proveedores = proveedores;
    }
}

package com.techlab.ecommerce.producto;

import com.techlab.ecommerce.categoria.CategoriaRepository;
import com.techlab.ecommerce.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public List<Producto> listarActivos() {
        return productoRepository.findByActivoTrue();
    }

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public void alternarEstado(Integer id) {
        Producto prod = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

        prod.setActivo(!prod.isActivo()); // Invierte el booleano
        productoRepository.save(prod);
    }

    public Producto buscarPorId(Integer id){
        return productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Producto no encontrado con ID: " + id
                ));
    }

    public List<Producto> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public Producto crear(Producto producto) {
        validarCategoria(producto.getCategoria().getId());
        validarPrecioYStock(producto.getPrecio(), producto.getStock());
        return productoRepository.save(producto);
    }

    public Producto actualizar(Integer id, Producto productoActualizado){
        Producto producto = buscarPorId(id);
        validarPrecioYStock(productoActualizado.getPrecio(), productoActualizado.getStock());

        producto.setPrecio(productoActualizado.getPrecio());
        producto.setStock(productoActualizado.getStock());
        producto.setDescripcion(productoActualizado.getDescripcion());
        producto.setImagenUrl(productoActualizado.getImagenUrl());

        if (productoActualizado.getCategoria() != null) {
            validarCategoria(productoActualizado.getCategoria().getId());
            producto.setCategoria(productoActualizado.getCategoria());
        }

        return productoRepository.save(producto);
    }

    public void eliminar(Integer id) {
        buscarPorId(id);
        productoRepository.deleteById(id);
    }

    public boolean tieneStockSuficiente(Producto producto, Integer cantidad) {
        return producto.getStock() >= cantidad;
    }

    public void descontarStock(Producto producto, Integer cantidad) {
        producto.setStock(producto.getStock() - cantidad);
        productoRepository.save(producto);
    }

    // Métodos privados de validación
    private void validarCategoria(Integer categoriaId) {
        categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Categoría no encontrada con ID: " + categoriaId));
    }

    private void validarPrecioYStock(Double precio, Integer stock) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
    }

}

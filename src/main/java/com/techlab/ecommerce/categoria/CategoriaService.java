package com.techlab.ecommerce.categoria;

import com.techlab.ecommerce.exception.ResourceNotFoundException;
import com.techlab.ecommerce.producto.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;

    //Funcion: listar
    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    // Funcion: buscarPorId
    public Categoria buscarPorId(Integer id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Categoría no encontrada con ID: " + id));
    }

    // Función: crear
    public Categoria crear(Categoria categoria) {
        // Aquí podríamos validar que el nombre no exista ya, si tuvieras más tiempo.
        return categoriaRepository.save(categoria);
    }

    // Función: actualizar
    public Categoria actualizar(Integer id, Categoria categoriaActualizada) {
        Categoria categoriaExistente = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con ID: " + id));

        categoriaExistente.setNombre(categoriaActualizada.getNombre());
        return categoriaRepository.save(categoriaExistente);
    }

    // Función: eliminar (Con Programación Defensiva)
    public void eliminar(Integer id) {
        // 1. Verificamos que la categoría exista
        categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con ID: " + id));

        // 2. Verificamos si hay productos usando esta categoría (Usando el método que tú creaste)
        if (productoRepository.existsByCategoriaId(id)) {
            // Lanzamos una excepción manual (podrías agregar IllegalArgumentException a tu GlobalExceptionHandler)
            throw new IllegalArgumentException("No se puede eliminar la categoría porque tiene productos asociados.");
        }

        // 3. Si todo está limpio, eliminamos
        categoriaRepository.deleteById(id);
    }

}

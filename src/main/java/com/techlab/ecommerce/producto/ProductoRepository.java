package com.techlab.ecommerce.producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer>{
    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    boolean existsByCategoriaId(Integer categoriaId);

    List<Producto> findByActivoTrue();

}

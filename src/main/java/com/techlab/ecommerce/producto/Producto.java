package com.techlab.ecommerce.producto;

import com.techlab.ecommerce.categoria.Categoria;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name="productos")
@Getter
@Setter
@NoArgsConstructor
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @Column(nullable = false)
    private double precio;

    @Column(nullable = false)
    private Integer stock;

    @Column(nullable = false)
    private boolean activo = true; // Agrega esto junto a tus otros campos

    @Column(name = "imagen_url")
    private String imagenUrl;

    @ManyToOne //Muchos productos pueden tener una misma categoria
    @JoinColumn(name="categoria_id", nullable = false)
    //En la tabla productos, crea una columna categoria_id
    //Que es foreign key hacia tabla categorias
    private Categoria categoria;
    // El tipo es Categoria
    //JPA se encarga de resolver el objeto completo
}

package com.techlab.ecommerce.pedido;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import com.techlab.ecommerce.producto.Producto;
import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@Table(name = "linea_pedido")
@Getter
@Setter
public class LineaPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "pedido_id", nullable = false)
    @JsonIgnore // Evita que al pedir un pedido, traiga sus líneas, y las líneas traigan el pedido al infinito
    private Pedido pedido;

    @ManyToOne
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(nullable = false)
    private Double subtotal;
}

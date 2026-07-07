package com.techlab.ecommerce.pedido.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LineaPedidoDTO {
    private Integer productoId; // Qué producto es
    private Integer cantidad; // Cuántos quiere
}
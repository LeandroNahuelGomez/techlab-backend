package com.techlab.ecommerce.pedido.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class PedidoRequestDTO {
    private Integer usuarioId;
    private List<LineaPedidoDTO> lineas;
}

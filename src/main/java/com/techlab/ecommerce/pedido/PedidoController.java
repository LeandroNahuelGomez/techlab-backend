package com.techlab.ecommerce.pedido;

import com.techlab.ecommerce.pedido.dto.PedidoRequestDTO; // Importamos el DTO
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PedidoController {

    private final PedidoService pedidoService;

    @GetMapping
    public ResponseEntity<List<Pedido>> listar() {
        return ResponseEntity.ok(pedidoService.listar());
    }

    // CORREGIDO: Usamos el DTO que creamos y que espera el Servicio
    @PostMapping
    public ResponseEntity<Pedido> crear(@RequestBody PedidoRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(pedidoService.crear(request));
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<?> cambiarEstado(@PathVariable Integer id, @RequestParam EstadoPedido estado) {
        try {
            Pedido pedidoActualizado = pedidoService.actualizarEstado(id, estado);
            return ResponseEntity.ok(pedidoActualizado);
        } catch (IllegalStateException e) {
            // Atrapamos la regla de negocio y devolvemos un 400 Bad Request amigable
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
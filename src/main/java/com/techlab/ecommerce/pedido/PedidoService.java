package com.techlab.ecommerce.pedido;

import com.techlab.ecommerce.exception.ResourceNotFoundException;
import com.techlab.ecommerce.exception.StockInsuficienteException; // Asumo que creaste esta excepción
import com.techlab.ecommerce.pedido.dto.LineaPedidoDTO;
import com.techlab.ecommerce.pedido.dto.PedidoRequestDTO;
import com.techlab.ecommerce.producto.Producto;
import com.techlab.ecommerce.producto.ProductoRepository;
import com.techlab.ecommerce.usuario.Usuario;
import com.techlab.ecommerce.usuario.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Importante

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;

    @Transactional // Si algo falla, se deshacen todos los cambios en la DB
    public Pedido crear(PedidoRequestDTO request) {

        // 1. Buscamos al usuario real en la Base de Datos
        Usuario usuario = usuarioRepository.findById(request.getUsuarioId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        // 2. Preparamos el esqueleto del Pedido
        Pedido nuevoPedido = new Pedido();
        nuevoPedido.setUsuario(usuario);
        nuevoPedido.setFecha(LocalDate.now());
        nuevoPedido.setEstado(EstadoPedido.PENDIENTE); // Lo seteamos a confirmado por defecto
        nuevoPedido.setListaLineas(new ArrayList<>());

        double totalPedido = 0.0;

        // 3. Procesamos cada producto que viene del carrito (DTO)
        for (LineaPedidoDTO lineaDTO : request.getLineas()) {

            // Buscamos el producto real para obtener SU PRECIO REAL (Como tú decidiste)
            Producto producto = productoRepository.findById(lineaDTO.getProductoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

            // Aplicamos Regla de Negocio: cantidadSolicitada <= stockDisponible
            if (lineaDTO.getCantidad() > producto.getStock()) {
                // Lanzar excepción: StockInsuficienteException [cite: 107, 108]
                throw new StockInsuficienteException("Stock insuficiente para el producto: " + producto.getNombre());
            }

            // Aplicamos Regla de Negocio: stock = stock - cantidadComprada
            producto.setStock(producto.getStock() - lineaDTO.getCantidad());
            productoRepository.save(producto); // Actualizamos el stock en BD

            // Aplicamos Regla de Negocio: total = precio * cantidad
            double subtotal = producto.getPrecio() * lineaDTO.getCantidad();
            totalPedido += subtotal;

            // Creamos la línea de detalle
            LineaPedido linea = new LineaPedido();
            linea.setProducto(producto);
            linea.setCantidad(lineaDTO.getCantidad());
            linea.setSubtotal(subtotal);
            linea.setPedido(nuevoPedido);

            // Agregamos la línea al pedido
            nuevoPedido.getListaLineas().add(linea);
        }

        nuevoPedido.setTotal(totalPedido);

        // 4. Guardamos el pedido (gracias al CascadeType.ALL, guardará las líneas automáticamente)
        return pedidoRepository.save(nuevoPedido);
    }

    // Listar todos los pedidos (ideal para un panel de Administrador)
    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    // Obtener el historial de un usuario específico
    public List<Pedido> historialUsuario(Integer usuarioId) {
        return pedidoRepository.findByUsuarioId(usuarioId);
    }

    public Pedido buscarPorId(Integer id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + id));
    }

    public Pedido cambiarEstado(Integer id, EstadoPedido nuevoEstado) {
        Pedido pedido = buscarPorId(id);
        pedido.setEstado(nuevoEstado);
        return pedidoRepository.save(pedido);
    }

    // 2. AGREGA ESTE NUEVO MÉTODO AL FINAL DEL SERVICIO:
    @Transactional
    public Pedido actualizarEstado(Integer id, EstadoPedido nuevoEstado) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado"));

        // Lógica exclusiva si se intenta CANCELAR el pedido
        if (nuevoEstado == EstadoPedido.CANCELADO) {

            // Validamos que no esté ya enviado o entregado
            if (pedido.getEstado() == EstadoPedido.ENVIADO || pedido.getEstado() == EstadoPedido.ENTREGADO) {
                // Lanzamos una excepción de estado ilegal
                throw new IllegalStateException("No se puede cancelar un pedido que ya está " + pedido.getEstado());
            }

            // Si se puede cancelar, debemos DEVOLVER el stock a los productos
            for (LineaPedido linea : pedido.getListaLineas()) { // Adaptar si usas la Entidad LineaPedido directamente
                Producto producto = productoRepository.findById(linea.getProducto().getId()) // Asegúrate de traer la entidad real
                        .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

                producto.setStock(producto.getStock() + linea.getCantidad());
                productoRepository.save(producto);
            }
        }

        // Si pasó las validaciones, actualizamos el estado
        pedido.setEstado(nuevoEstado);
        return pedidoRepository.save(pedido);
    }


}
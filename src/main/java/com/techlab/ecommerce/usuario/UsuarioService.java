package com.techlab.ecommerce.usuario;

import com.techlab.ecommerce.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Integer id) { // Corregido a Integer
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado con ID: " + id
                ));
    }

    public Usuario crear(Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    public Usuario actualizar(Integer id, Usuario usuarioActualizado){ // Corregido a Integer
        Usuario usuario = buscarPorId(id);
        usuario.setNombre(usuarioActualizado.getNombre());
        return usuarioRepository.save(usuario);
    }

    public void eliminar(Integer id) { // Corregido a Integer
        buscarPorId(id);
        usuarioRepository.deleteById(id);
    }
}
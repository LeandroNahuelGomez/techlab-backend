package com.techlab.ecommerce.auth;
import com.techlab.ecommerce.usuario.UsuarioRepository;
import com.techlab.ecommerce.auth.dto.LoginDTO;
import com.techlab.ecommerce.usuario.Usuario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;


@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {
        Optional<Usuario> usuario = usuarioRepository.findByEmailAndPassword(
                loginDTO.getEmail(),
                loginDTO.getPassword()
        );

        if (usuario.isPresent()) {
            return ResponseEntity.ok(usuario.get()); // Credenciales OK
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales incorrectas");
        }
    }
}

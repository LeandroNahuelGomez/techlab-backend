package com.techlab.ecommerce;

import com.techlab.ecommerce.usuario.Rol;
import com.techlab.ecommerce.usuario.Usuario;
import com.techlab.ecommerce.usuario.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DatabaseSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;

    @Override
    public void run(String... args) {

        if (!usuarioRepository.existsByEmail("admin@techlab.com")) {
            Usuario admin = new Usuario();
            admin.setNombre("Super");
            admin.setApellido("Admin");
            admin.setEmail("admin@techlab.com");
            admin.setPassword("admin123");
            admin.setRol(Rol.ADMIN);

            usuarioRepository.save(admin);
        }

        if (!usuarioRepository.existsByEmail("cliente@techlab.com")) {
            Usuario cliente = new Usuario();
            cliente.setNombre("Juan");
            cliente.setApellido("Pérez");
            cliente.setEmail("cliente@techlab.com");
            cliente.setPassword("cliente123");
            cliente.setRol(Rol.CLIENTE);

            usuarioRepository.save(cliente);
        }

        System.out.println("✅ Usuarios de prueba verificados.");
    }
}
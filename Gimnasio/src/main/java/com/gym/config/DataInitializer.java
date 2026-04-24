package com.gym.config;

import com.gym.model.Usuario;
import com.gym.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner bootstrapAdmin(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            BootstrapAdminConfig bootstrapAdminConfig
    ) {
        return args -> {
            if (usuarioRepository.existsByEmail(bootstrapAdminConfig.getBootstrapAdminEmail())) {
                return;
            }

            Usuario admin = new Usuario();
            admin.setNombre("Administrador");
            admin.setEmail(bootstrapAdminConfig.getBootstrapAdminEmail());
            admin.setPassword(passwordEncoder.encode(bootstrapAdminConfig.getBootstrapAdminPassword()));
            admin.setRol(Usuario.Rol.ADMIN);

            usuarioRepository.save(admin);
        };
    }
}

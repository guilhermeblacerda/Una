package com.una.mvp.config;

import com.una.mvp.model.Usuario;
import com.una.mvp.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner criarUsuarioTeste(UsuarioRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findByEmailIgnoreCase("paciente@una.recife.gov.br").isEmpty()) {
                var u = new Usuario();
                u.setNome("Paciente Teste");
                u.setEmail("paciente@una.recife.gov.br");
                u.setSenhaHash(encoder.encode("123456"));
                repo.save(u);
            }
        };
    }
}
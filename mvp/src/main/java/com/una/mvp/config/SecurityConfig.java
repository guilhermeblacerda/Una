package com.una.mvp.config;

import com.una.mvp.repository.UsuarioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import java.time.Instant;

@Configuration
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationSuccessHandler successHandler(UsuarioRepository repo) {
        return (request, response, auth) -> {
            if (request.getParameter("consentimento") != null) {
                repo.findByEmailIgnoreCase(auth.getName()).ifPresent(u -> {
                    if (u.getConsentimentoEm() == null) {
                        u.setConsentimentoEm(Instant.now());
                        repo.save(u);
                    }
                });
            }
            response.sendRedirect(request.getContextPath() + "/");
        };
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, AuthenticationSuccessHandler successHandler)
            throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
            		.requestMatchers("/","/index.html","/login","/dev","/error","/images/**","/css/**","/favicon.svg","/favicon.ico").permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .usernameParameter("email")
                .passwordParameter("senha")
                .successHandler(successHandler)
                .failureUrl("/login?erro")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?saiu")
            );
        return http.build();
    }
}

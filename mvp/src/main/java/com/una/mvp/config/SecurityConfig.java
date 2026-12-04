package com.una.mvp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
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
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
    	UserDetails patient = User.withUsername("paciente@una.recife.gov.br")
    	.password(encoder.encode("123456"))
    	.roles("PACIENTE")
    	.build();
    	return new InMemoryUserDetailsManager(patient);
    }
    
    @Bean
    public AuthenticationSuccessHandler successHandler() {
        return (request, response, auth) -> {
            	if(request.getParameter("consentimento") != null) {
            		request.getSession().setAttribute("consentimentoEm", Instant.now());
            	}
            	response.sendRedirect(request.getContextPath() + "/");
        };
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, AuthenticationSuccessHandler successHandler)
            throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
            		.requestMatchers("/","/index.html","/login","/dev","/error","/images/**","/css/**","/js/**","/favicon.svg","/favicon.ico").permitAll()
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

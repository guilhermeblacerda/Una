package com.una.mvp.controller;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Map;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login(Authentication auth) {
        if (estaLogado(auth)) {
            return "redirect:/";
        }
        return "login";
    }

    @GetMapping("/api/me")
    @ResponseBody
    public Map<String, Object> me(Authentication auth, CsrfToken csrf) {
        if (!estaLogado(auth)) {
            return Map.of("autenticado", false);
        }
        return Map.of(
            "autenticado", true,
            "email", auth.getName(),
            "csrfParam", csrf.getParameterName(),
            "csrf", csrf.getToken()
        );
    }

    private boolean estaLogado(Authentication auth) {
        return auth != null && auth.isAuthenticated() && !(auth instanceof AnonymousAuthenticationToken);
    }
}
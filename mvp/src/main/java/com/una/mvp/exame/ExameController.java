package com.una.mvp.exame;

import com.una.mvp.session.UserSession;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class ExameController {

    private final ExameService service;
    private final UserSession session;

    public ExameController(ExameService service, UserSession session) {
        this.service = service;
        this.session = session;
    }

    @GetMapping("/exames/{id}")
    public String resultado(@PathVariable String id, Model model) {
        model.addAttribute("exame", buscar(id));
        model.addAttribute("user", session);
        return "exame-resultado";
    }

    @GetMapping("/api/exames/{id}")
    @ResponseBody
    public Exame api(@PathVariable String id) {
        return buscar(id);
    }

    private Exame buscar(String id) {
        return service.buscarPorId(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Exame não encontrado"));
    }
}
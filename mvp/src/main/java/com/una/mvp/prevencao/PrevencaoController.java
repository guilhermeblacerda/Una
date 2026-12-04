package com.una.mvp.prevencao;

import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.una.mvp.prevencao.PrevencaoService.Lembrete;

@Controller
public class PrevencaoController {

    private static final Set<String> ANTECEDENCIAS = Set.of("1-dia", "3-dias", "1-semana");

    private final PrevencaoService service;

    public PrevencaoController(PrevencaoService service) {
        this.service = service;
    }

    @GetMapping("/prevencao")
    public String prevencao(Model model) {
        model.addAttribute("paginaAtiva", "prevencao"); // para destacar o item no header
        model.addAttribute("campanhas", service.campanhasAtivas());
        model.addAttribute("cuidados", service.cuidados());
        model.addAttribute("vacinas", service.vacinas());
        return "prevencao";
    }

    @PostMapping("/prevencao/lembretes")
    @ResponseBody
    public ResponseEntity<?> salvarLembrete(@RequestBody Lembrete lembrete) {
        if (lembrete.vacina() == null || lembrete.vacina().isBlank()
                || lembrete.data() == null || lembrete.data().isBlank()
                || !ANTECEDENCIAS.contains(lembrete.antecedencia())) {
            return ResponseEntity.badRequest().body("Preencha a vacina, a data e quando avisar.");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(lembrete));
    }
}
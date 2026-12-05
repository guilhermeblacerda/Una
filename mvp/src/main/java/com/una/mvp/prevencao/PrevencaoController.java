package com.una.mvp.prevencao;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.una.mvp.notice.Notice;
import com.una.mvp.notice.NoticeSession;
import com.una.mvp.notice.NoticeType;
import com.una.mvp.prevencao.PrevencaoService.Lembrete;

@Controller
public class PrevencaoController {

    private static final Map<String, String> ANTECEDENCIAS = Map.of(
            "1-dia", "1 dia antes",
            "3-dias", "3 dias antes",
            "1-semana", "1 semana antes");

    private static final DateTimeFormatter BR = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final PrevencaoService service;
    private final NoticeSession noticeSession;

    public PrevencaoController(PrevencaoService service, NoticeSession noticeSession) {
        this.service = service;
        this.noticeSession = noticeSession;
    }

    @GetMapping("/prevencao")
    public String prevencao(Model model) {
        model.addAttribute("paginaAtiva", "prevencao");
        model.addAttribute("campanhas", service.campanhasAtivas());
        model.addAttribute("cuidados", service.cuidados());
        model.addAttribute("vacinas", service.vacinas());
        return "prevencao";
    }

    @PostMapping("/prevencao/lembretes")
    @ResponseBody
    public ResponseEntity<?> salvarLembrete(@RequestBody Lembrete lembrete) {
        if (lembrete.vacina() == null || lembrete.vacina().isBlank()
                || !ANTECEDENCIAS.containsKey(lembrete.antecedencia())) {
            return ResponseEntity.badRequest().body("Preencha a vacina e quando avisar.");
        }

        LocalDate data;
        try {
            data = LocalDate.parse(lembrete.data());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Escolha uma data válida.");
        }
        if (data.isBefore(LocalDate.now())) {
            return ResponseEntity.badRequest().body("Escolha uma data a partir de hoje.");
        }

        service.salvar(lembrete);

        noticeSession.add(new Notice(
                NoticeType.PREVENTION,
                "Lembrete de vacina",
                "Sua vacinação está planejada para " + data.format(BR)
                        + ". Você será avisado " + ANTECEDENCIAS.get(lembrete.antecedencia()) + ".",
                LocalDateTime.now(),
                "/prevencao"));

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
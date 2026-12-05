package com.una.mvp.prevencao;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Service;

@Service
public class PrevencaoService {

    public enum Situacao {
        NA_HORA("Está na hora", "calendar__status--warning"),
        EM_DIA("Em dia", "calendar__status--ok");

        private final String rotulo;
        private final String css;

        Situacao(String rotulo, String css) { this.rotulo = rotulo; this.css = css; }
        public String getRotulo() { return rotulo; }
        public String getCss() { return css; }
    }

    public record Campanha(String titulo, String icone, String periodo, String paraQuem, String onde) {}

    public record Cuidado(String nome, String descricao, String quando, Situacao situacao) {}

    public record Lembrete(String vacina, String data, String antecedencia) {}

    private final List<Lembrete> lembretes = new CopyOnWriteArrayList<>();

    // TODO: trocar por repositório/JPA quando houver banco
    public List<Campanha> campanhasAtivas() {
        return List.of(
            new Campanha("Vacinação contra a gripe", "clipboard.svg",
                "De 1 a 18 de dezembro de 2026",
                "Pessoas idosas",
                "Todas as UBS · Leve seu cartão de vacinação"),
            new Campanha("Saúde do coração", "calendar.svg",
                "De 1 a 23 de dezembro de 2026",
                "Pessoas adultas, a partir de 18 anos",
                "UBS Boa Vista · Das 8h às 16h"));
    }

    public List<Cuidado> cuidados() {
        return List.of(
            new Cuidado("Vacinação", "Revisar sua carteira de vacinação", "Dezembro de 2026", Situacao.NA_HORA),
            new Cuidado("Consulta de rotina", "Acompanhamento com sua equipe", "Realizada em 20/11/2026", Situacao.EM_DIA),
            new Cuidado("Saúde bucal", "Agendar avaliação odontológica", "Dezembro de 2026", Situacao.NA_HORA),
            new Cuidado("Pressão arterial", "Última aferição registrada", "Verificada em 20/11/2026", Situacao.EM_DIA));
    }

    public List<String> vacinas() {
        return List.of("Vacina contra a gripe", "Vacina contra a covid-19", "Reforço de tétano", "Hepatite B");
    }

    public Lembrete salvar(Lembrete lembrete) {
        lembretes.add(lembrete);
        return lembrete;
    }
}
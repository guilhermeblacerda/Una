package com.una.mvp.jornada;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import com.una.mvp.appointment.Appointment;
import com.una.mvp.appointment.AppointmentSession;
import com.una.mvp.appointment.AppointmentStatus;
import com.una.mvp.appointment.AppointmentType;
import com.una.mvp.exame.Exame;
import com.una.mvp.exame.ExameService;
import com.una.mvp.exame.Situacao;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class JornadaController {

    private static final ZoneId RECIFE = ZoneId.of("America/Recife");
    private static final Locale BR = Locale.of("pt", "BR");
    private static final DateTimeFormatter DATA =
            DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM", BR);
    private static final DateTimeFormatter HORA =
            DateTimeFormatter.ofPattern("H'h'mm", BR);

    private final AppointmentSession appointments;
    private final ExameService exames;

    public JornadaController(AppointmentSession appointments, ExameService exames) {
        this.appointments = appointments;
        this.exames = exames;
    }

    // Leva à aba onde a consulta está (Marcadas ou Anteriores), já rolando até o cartão
    private static String linkConsulta(Appointment a) {
        String aba = a.status().isUpcoming() ? "/consultas" : "/consultas/anteriores";
        return aba + "#consulta-" + a.id();
    }

    private JornadaItem consulta(Appointment a, LocalDateTime agora) {
        boolean ativa = a.status() == AppointmentStatus.SCHEDULED
                || a.status() == AppointmentStatus.CONFIRMED;

        boolean futuro = ativa && !a.dateTime().isBefore(agora);

        String status = switch (a.status()) {
            case SCHEDULED -> futuro ? "Confirme sua presença" : "Não confirmada";
            case CONFIRMED -> "Presença confirmada";
            case COMPLETED -> "Atendimento feito";
            case CANCELED -> "Cancelada por você";
        };

        String cor = switch (a.status()) {
            case SCHEDULED -> futuro ? "amarelo" : "cinza";
            case CONFIRMED -> "verde";
            case COMPLETED -> "cinza";
            case CANCELED -> "vermelho";
        };

        boolean ehExame = a.type() == AppointmentType.EXAM;

        return item(null, ehExame ? "exames" : "consultas", futuro, a.dateTime(), a.specialty(),
                HORA.format(a.dateTime()) + " · " + a.healthUnit().name(),
                status, cor, ehExame ? "droplet.svg" : "heart-pulse.svg",
                linkConsulta(a));
    }

    private JornadaItem exame(Exame exame, LocalDateTime agora) {
        LocalDateTime quando = exame.liberacao();
        boolean futuro = quando.isAfter(agora);

        long foraDaFaixa = exame.analises().stream()
                .filter(a -> a.situacao() != Situacao.NA_FAIXA)
                .count();

        String status;
        String cor;
        if (futuro) {
            status = "Em processamento";
            cor = "amarelo";
        } else if (foraDaFaixa == 0) {
            status = "✓ Tudo normal";
            cor = "verde";
        } else {
            status = foraDaFaixa == 1
                    ? "⚠ 1 item para conversar"
                    : "⚠ " + foraDaFaixa + " itens para conversar";
            cor = "amarelo";
        }

        return item(
                exame.id(),
                "exames",
                futuro,
                quando,
                "Resultado: " + exame.titulo(),
                futuro ? "Resultado em processamento" : "Resultado disponível",
                status,
                cor,
                "document.svg",
                "/exames/" + exame.id()
        );
    }

    // Encaminhamentos: exemplo do protótipo 
    private List<JornadaItem> exemplos(LocalDateTime agora) {
        LocalDateTime pedido = LocalDateTime.of(2026, 10, 9, 0, 0);

        return List.of(
                item(null, "encaminhamentos", false, pedido,
                        "Encaminhamento: Cardiologista", "Fila de espera",
                        "Etapa 2 de 4", "amarelo", "list.svg",
                        "/consultas/fila#encaminhamento-cardiologista")
        );
    }

    private static JornadaItem item(
            String id,
            String tipo,
            boolean futuro,
            LocalDateTime quando,
            String titulo,
            String detalhe,
            String status,
            String cor,
            String icone,
            String link) {

        return new JornadaItem(
                id, tipo, futuro, quando, DATA.format(quando),
                titulo, detalhe, status, cor, icone, link
        );
    }

    @GetMapping("/jornada")
    public String jornada(
            @RequestParam(defaultValue = "tudo") String filtro,
            Model model) {

        LocalDateTime agora = LocalDateTime.now(RECIFE);

        List<JornadaItem> itens = new ArrayList<>(exemplos(agora));

        appointments.getAll().forEach(a -> itens.add(consulta(a, agora)));

        exames.buscarTodos().forEach(e -> itens.add(exame(e, agora)));

        itens.sort(Comparator.comparing(JornadaItem::quando).reversed());

        List<JornadaItem> visiveis = itens.stream()
                .filter(i -> filtro.equals("tudo") || i.tipo().equals(filtro))
                .toList();

        model.addAttribute("filtro", filtro);

        model.addAttribute("futuros", visiveis.stream()
                .filter(JornadaItem::futuro)
                .sorted(Comparator.comparing(JornadaItem::quando))
                .toList());

        model.addAttribute("passados", visiveis.stream()
                .filter(i -> !i.futuro())
                .toList());

        model.addAttribute("total", itens.size());
        model.addAttribute("totalConsultas", contar(itens, "consultas"));
        model.addAttribute("totalEncaminhamentos", contar(itens, "encaminhamentos"));
        model.addAttribute("totalExames", contar(itens, "exames"));

        return "jornada";
    }

    private long contar(List<JornadaItem> itens, String tipo) {
        return itens.stream()
                .filter(i -> i.tipo().equals(tipo))
                .count();
    }
}
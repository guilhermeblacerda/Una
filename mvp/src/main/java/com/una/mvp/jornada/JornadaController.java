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
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class JornadaController {
    private static final ZoneId RECIFE = ZoneId.of("America/Recife");
    private static final Locale BR = Locale.of("pt", "BR");
    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM", BR);
    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("H'h'mm", BR);

    private final AppointmentSession appointments;

    public JornadaController(AppointmentSession appointments) {
        this.appointments = appointments;
    }

    private JornadaItem consulta(Appointment a, LocalDateTime agora) {
        boolean ativa = a.status() == AppointmentStatus.SCHEDULED || a.status() == AppointmentStatus.CONFIRMED;
        boolean futuro = ativa && !a.dateTime().isBefore(agora);
        String status = switch (a.status()) {
            case SCHEDULED -> futuro ? "Confirme sua presença" : "Não confirmada";
            case CONFIRMED -> "resença confirmada";
            case COMPLETED -> "Atendimento feito";
            case CANCELED -> "Cancelada por você";
        };
        String cor = switch (a.status()) {
            case SCHEDULED -> futuro ? "amarelo" : "cinza";
            case CONFIRMED -> "verde";
            case COMPLETED -> "cinza";
            case CANCELED -> "vermelho";
        };
        return item("consultas", futuro, a.dateTime(), a.specialty(),
                HORA.format(a.dateTime()) + " · " + a.healthUnit().name(), status, cor, "calendar.svg");
    }

    private List<JornadaItem> exemplos(LocalDateTime agora) {
        LocalDateTime coleta = LocalDateTime.of(2026, 12, 2, 7, 0);
        LocalDateTime resultado = LocalDateTime.of(2026, 10, 16, 0, 0);
        LocalDateTime pedido = LocalDateTime.of(2026, 10, 9, 0, 0);
        return List.of(
                item("exames", !coleta.isBefore(agora), coleta, "Coleta de sangue", "7h00 · Policlínica Centro", "✓ Presença confirmada", "verde", "document.svg"),
                item("exames", false, resultado, "Resultado: Exame de sangue", "Resultado disponível", "⚠ 1 item para conversar", "amarelo", "document.svg"),
                item("exames", false, resultado, "Resultado: Exame de urina", "Resultado disponível", "✓ Tudo normal", "verde", "document.svg"),
                item("encaminhamentos", false, pedido, "Encaminhamento: Oftalmologista", "Consulta marcada", "✓ Consulta marcada", "verde", "list.svg"),
                item("encaminhamentos", false, pedido, "Encaminhamento: Cardiologista", "Fila de espera", "Etapa 2 de 4", "amarelo", "list.svg"));
    }

    private static JornadaItem item(String tipo, boolean futuro, LocalDateTime quando, String titulo,
                                    String detalhe, String status, String cor, String icone) {
        return new JornadaItem(tipo, futuro, quando, DATA.format(quando), titulo, detalhe, status, cor, icone);
    }

    @GetMapping("/jornada")
    public String jornada(@RequestParam(defaultValue = "tudo") String filtro, Model model) {
        LocalDateTime agora = LocalDateTime.now(RECIFE);
        List<JornadaItem> itens = new ArrayList<>(exemplos(agora));
        appointments.getAll().forEach(a -> itens.add(consulta(a, agora)));
        itens.sort(Comparator.comparing(JornadaItem::quando).reversed());
        List<JornadaItem> visiveis = itens.stream()
                .filter(i -> filtro.equals("tudo") || i.tipo().equals(filtro))
                .toList();
        model.addAttribute("filtro", filtro);
        model.addAttribute("futuros", visiveis.stream().filter(JornadaItem::futuro)
                .sorted(Comparator.comparing(JornadaItem::quando)).toList());
        model.addAttribute("passados", visiveis.stream().filter(i -> !i.futuro()).toList());
        model.addAttribute("total", itens.size());
        model.addAttribute("totalConsultas", contar(itens, "consultas"));
        model.addAttribute("totalEncaminhamentos", contar(itens, "encaminhamentos"));
        model.addAttribute("totalExames", contar(itens, "exames"));
        return "jornada";
    }

    private long contar(List<JornadaItem> itens, String tipo) {
        return itens.stream().filter(i -> i.tipo().equals(tipo)).count();
    }
}

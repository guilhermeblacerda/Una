package com.una.mvp.unidades;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UnidadesController {

    private static final List<String> SERVICOS = List.of(
            "Clínico geral", "Vacinação", "Odontologia", "Exames", "Farmácia");

    private static final Unit REFERENCIA = new Unit(
            "casa-amarela", "USF Casa Amarela", "Unidade de Saúde da Família",
            "Rua das Mangueiras, 120 · Casa Amarela · Recife, PE",
            "Segunda a sexta · 7h às 17h", "(81) 3000-1200", SERVICOS);

    private static final List<Unit> OUTRAS = List.of(
            new Unit("tamarineira", "USF Tamarineira", "Unidade de Saúde da Família",
                    "Rua do Cuidado, 85 · Tamarineira · Recife, PE",
                    "Segunda a sexta · 7h às 17h", "(81) 3000-1201",
                    List.of("Clínico geral", "Vacinação", "Odontologia")),
            new Unit("parnamirim", "Centro de Saúde Parnamirim", "Centro de Saúde",
                    "Rua da Saúde, 240 · Parnamirim · Recife, PE",
                    "Segunda a sexta · 7h às 18h", "(81) 3000-1202",
                    List.of("Clínico geral", "Exames", "Farmácia")));

    @GetMapping("/unidades")
    public String unidades(@RequestParam(name = "q", defaultValue = "") String q,
            @RequestParam(name = "servico", defaultValue = "") String servico, Model model) {
        String consulta = q.strip();
        String[] termos = normalizar(consulta).split("\\s+");
        String filtro = normalizar(servico.strip());
        String selecionado = SERVICOS.stream()
                .filter(item -> normalizar(item).equals(filtro))
                .findFirst().orElse("");

        model.addAttribute("q", consulta);
        model.addAttribute("servico", selecionado);
        model.addAttribute("servicos", SERVICOS);
        model.addAttribute("filtrando", !consulta.isEmpty() || !selecionado.isEmpty());
        model.addAttribute("referencia", REFERENCIA.corresponde(termos, selecionado) ? REFERENCIA : null);
        model.addAttribute("outras", OUTRAS.stream()
                .filter(unidade -> unidade.corresponde(termos, selecionado)).toList());
        return "unidades";
    }

    private static String normalizar(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "").toLowerCase(Locale.ROOT);
    }

    public record Unit(String id, String nome, String tipo, String endereco, String horario,
            String telefone, List<String> servicos) {

        private boolean corresponde(String[] termos, String selecionado) {
            String texto = normalizar(nome + " " + tipo + " " + endereco + " " + String.join(" ", servicos));
            return (selecionado.isEmpty() || servicos.contains(selecionado))
                    && Arrays.stream(termos).allMatch(texto::contains);
        }

        public String telefoneUri() {
            return "tel:+55" + telefone.replaceAll("\\D", "");
        }

        public String mapaUrl() {
            String destino = endereco.replace(" · ", ", ") + ", Brasil";
            return "https://www.google.com/maps/dir/?api=1&destination="
                    + URLEncoder.encode(destino, StandardCharsets.UTF_8);
        }
    }
}

package com.una.mvp.exame;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public record Exame(String id, String titulo, String paciente, String tipo, String unidadeSaude,
                    LocalDateTime coleta, LocalDateTime liberacao, String protocolo,
                    List<Analise> analises) {

    private static final DateTimeFormatter DATA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy", Locale.forLanguageTag("pt-BR"));

    public String getId()              { return id; }
    public String getTitulo()          { return titulo; }
    public String getPaciente()        { return paciente; }
    public String getTipo()            { return tipo; }
    public String getUnidadeSaude()    { return unidadeSaude; }
    public String getProtocolo()       { return protocolo; }
    public List<Analise> getAnalises() { return analises; }

    public String getColetaFormatada()    { return data(coleta); }
    public String getLiberacaoFormatada() { return data(liberacao); }

    private String data(LocalDateTime d) {
        String hora = d.getMinute() == 0 ? d.getHour() + "h"
                : d.getHour() + "h" + String.format("%02d", d.getMinute());
        return d.format(DATA) + ", às " + hora;
    }

    public String getTextoParaLeitura() {
        StringBuilder sb = new StringBuilder("Resultado de exame. " + titulo + ". ");
        for (Analise a : analises) {
            sb.append(a.nome()).append(": ").append(a.getResultado())
              .append(", ").append(a.situacao().getRotulo().toLowerCase()).append(". ");
        }
        sb.append("O resultado não é um diagnóstico. Converse com seu médico para entender o que ele significa.");
        return sb.toString();
    }
}
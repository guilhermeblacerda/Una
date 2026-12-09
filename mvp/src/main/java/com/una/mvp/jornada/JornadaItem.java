package com.una.mvp.jornada;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record JornadaItem(
        String id,
        String tipo,
        boolean futuro,
        LocalDateTime quando,
        String data,
        String titulo,
        String detalhe,
        String status,
        String cor,
        String icone,
        String link
) {
    public String dataIso() {
        return quando.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }
}
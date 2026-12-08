package com.una.mvp.jornada;

import java.time.LocalDateTime;

public record JornadaItem(String tipo, boolean futuro, LocalDateTime quando, String data, String titulo,
                          String detalhe, String status, String cor, String icone) {}

package com.una.mvp.exame;

public enum Situacao {
    NA_FAIXA("Na faixa", "ok"),
    ABAIXO("Abaixo da faixa", "alerta"),
    ACIMA("Acima da faixa", "alerta");

    private final String rotulo;
    private final String css;

    Situacao(String rotulo, String css) {
        this.rotulo = rotulo;
        this.css = css;
    }

    public String getRotulo() { return rotulo; }
    public String getCss() { return css; }
}
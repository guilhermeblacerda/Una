package com.una.mvp.exame;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public record Analise(String nome, BigDecimal valor, BigDecimal minimo, BigDecimal maximo,
                      String unidade, int casasDecimais) {

    public Situacao situacao() {
        if (valor.compareTo(minimo) < 0) return Situacao.ABAIXO;
        if (valor.compareTo(maximo) > 0) return Situacao.ACIMA;
        return Situacao.NA_FAIXA;
    }

    public String valorFormatado()      { return formatar(valor) + " " + unidade; }
    public String referenciaFormatada() { return formatar(minimo) + " a " + formatar(maximo) + " " + unidade; }

    private String formatar(BigDecimal n) {
        DecimalFormat df = new DecimalFormat(
                casasDecimais > 0 ? "#,##0." + "0".repeat(casasDecimais) : "#,##0",
                DecimalFormatSymbols.getInstance(Locale.forLanguageTag("pt-BR")));
        return df.format(n);
    }

    public String getNome()       { return nome; }
    public String getResultado()  { return valorFormatado(); }
    public String getReferencia() { return referenciaFormatada(); }
    public Situacao getSituacao() { return situacao(); }
}
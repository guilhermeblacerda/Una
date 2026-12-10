package com.una.mvp.exame;

import java.time.LocalDateTime;
import java.util.List;

import com.una.mvp.timeline.TimelineEvent;

public record ExamResult(
		String id,
		String titulo,
		String tipo,
		LocalDateTime liberacao,
		String protocolo,
		List<Analise> analises
	) implements TimelineEvent {

	public ExamResult {
		analises = List.copyOf(analises);
	}

	@Override
	public LocalDateTime when() {
		return liberacao;
	}

	public long quantidadeForaDaFaixa() {
		return analises.stream()
				.filter(a -> a.situacao() != Situacao.NA_FAIXA)
				.count();
	}

	public String textoParaLeitura() {
		StringBuilder texto = new StringBuilder("Resultado de exame. " + titulo + ". ");
		for (Analise a : analises) {
			texto.append(a.nome()).append(": ").append(a.valorFormatado())
					.append(", ").append(a.situacao().getRotulo().toLowerCase()).append(". ");
		}
		texto.append("O resultado não é um diagnóstico. Converse com seu médico para entender o que ele significa.");
		return texto.toString();
	}
}

package com.una.mvp.appointment;

public enum ReferralStage {
	REQUESTED("Pedido do médico", "A médica pediu a consulta com o especialista."),
	WAITING("Fila de espera", "A Secretaria de Saúde está procurando uma vaga."),
	SLOT_FOUND("Vaga encontrada", "A vaga existe. Falta marcar dia e hora."),
	SCHEDULED("Consulta marcada", "Dia, hora e local definidos.");

	private final String title;
	private final String text;

	private ReferralStage(String title, String text) {
		this.title = title;
		this.text = text;
	}

	public String getTitle() {
		return this.title;
	}

	public String getText() {
		return this.text;
	}

	public int getNumber() {
		return ordinal() + 1;
	}
}

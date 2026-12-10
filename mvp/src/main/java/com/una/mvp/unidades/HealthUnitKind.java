package com.una.mvp.unidades;

public enum HealthUnitKind {
	USF("Unidade de Saúde da Família", true),
	UBS("Centro de Saúde", true),
	POLICLINICA("Policlínica", false),
	MATERNIDADE("Maternidade", false),
	ESPECIALIZADA("Atendimento especializado", false),
	ODONTOLOGIA("Centro de Especialidades Odontológicas", false),
	FARMACIA("Farmácia da Família", false),
	LABORATORIO("Laboratório", false);

	private final String label;
	private final boolean primaryCare;

	private HealthUnitKind(String label, boolean primaryCare) {
		this.label = label;
		this.primaryCare = primaryCare;
	}

	public String getLabel() {
		return label;
	}

	public boolean isPrimaryCare() {
		return primaryCare;
	}
}

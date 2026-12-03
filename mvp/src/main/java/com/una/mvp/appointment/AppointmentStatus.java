package com.una.mvp.appointment;

public enum AppointmentStatus {
	SCHEDULED("Agendada"),
	COMPLETED("Atendimento concluído"),
	CANCELED("Cancelada");
	
	private final String label;

	private AppointmentStatus(String label) {
		this.label = label;
	}

	public String getLabel() {
		return this.label;
	}	
}

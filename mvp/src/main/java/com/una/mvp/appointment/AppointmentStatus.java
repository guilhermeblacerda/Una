package com.una.mvp.appointment;

public enum AppointmentStatus {
	SCHEDULED("Confirme sua presença"),
	CONFIRMED("Presença confirmada"),
	COMPLETED("Atendimento feito"),
	CANCELED("Cancelada por você");

	private final String label;

	private AppointmentStatus(String label) {
		this.label = label;
	}

	public String getLabel() {
		return this.label;
	}

	public boolean isUpcoming() {
		return this == SCHEDULED || this == CONFIRMED;
	}
}

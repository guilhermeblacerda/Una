package com.una.mvp.appointment;

public enum AppointmentStatus {
	SCHEDULED("Confirme sua presença", "clock.svg"),
	CONFIRMED("Presença confirmada", "check.svg"),
	COMPLETED("Atendimento feito", "check.svg"),
	CANCELED("Cancelada por você", "x.svg");

	private final String label;
	private final String icon;

	private AppointmentStatus(String label, String icon) {
		this.label = label;
		this.icon = icon;
	}

	public String getLabel() {
		return this.label;
	}

	public String getIcon() {
		return this.icon;
	}

	public boolean isUpcoming() {
		return this == SCHEDULED || this == CONFIRMED;
	}
}

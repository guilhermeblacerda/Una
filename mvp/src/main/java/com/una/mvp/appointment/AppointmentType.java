package com.una.mvp.appointment;

public enum AppointmentType {
	CONSULTATION("Consulta", "heart-pulse.svg"),
	EXAM("Exame", "droplet.svg");

	private final String label;
	private final String icon;

	private AppointmentType(String label, String icon) {
		this.label = label;
		this.icon = icon;
	}

	public String getLabel() {
		return this.label;
	}

	public String getIcon() {
		return this.icon;
	}
}

package com.una.mvp.unidades;

import java.util.Locale;

public record NearbyUnit(HealthUnit unit, double meters) {
	private static final Locale PT_BR = Locale.of("pt", "BR");

	public String distance() {
		if (meters < 1000) {
			return Math.max(100, Math.round(meters / 100) * 100) + " m";
		}
		return String.format(PT_BR, "%.1f km", meters / 1000);
	}
}

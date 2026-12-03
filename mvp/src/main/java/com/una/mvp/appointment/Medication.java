package com.una.mvp.appointment;

public record Medication(
		String name,
		String dosage,
		String form,
		String instructions,
		String duration,
		String quantity,
		String route
	) {}

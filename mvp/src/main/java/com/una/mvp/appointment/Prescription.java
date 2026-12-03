package com.una.mvp.appointment;

import java.time.LocalDate;
import java.util.List;

public record Prescription(
		LocalDate issuedAt,
		List<Medication> medications
	) {
	public Prescription {
		medications = List.copyOf(medications);
	}
}

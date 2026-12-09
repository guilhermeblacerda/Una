package com.una.mvp.appointment;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public record Appointment(
		long id,
		AppointmentType type,
		String specialty,
		String professional,
		LocalDateTime dateTime,
		HealthUnit healthUnit,
		AppointmentStatus status,
		List<String> preparation,
		boolean fromReferral,
		Prescription prescription
	){
		private static final AtomicLong SEQUENCE = new AtomicLong(1);

		public Appointment {
			preparation = List.copyOf(preparation);
		}

		public Appointment(
				AppointmentType type,
				String specialty,
				String professional,
				LocalDateTime dateTime,
				HealthUnit healthUnit,
				AppointmentStatus status,
				List<String> preparation,
				boolean fromReferral,
				Prescription prescription) {
			this(SEQUENCE.getAndIncrement(), type, specialty, professional, dateTime, healthUnit, status, preparation, fromReferral, prescription);
		}

		Appointment withDateTime(LocalDateTime newDateTime) {
			return new Appointment(id, type, specialty, professional, newDateTime, healthUnit, status, preparation, fromReferral, prescription);
		}

		Appointment withStatus(AppointmentStatus newStatus) {
			return new Appointment(id, type, specialty, professional, dateTime, healthUnit, newStatus, preparation, fromReferral, prescription);
		}
}

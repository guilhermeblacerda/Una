package com.una.mvp.appointment;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;

public record Appointment(
		long id,
		String specialty,
		String professional,
		LocalDateTime dateTime,
		String healthUnit,
		AppointmentStatus status,
		Prescription prescription
	){
		private static final AtomicLong SEQUENCE = new AtomicLong(1);
		public Appointment(
				String specialty,
				String professional,
				LocalDateTime dateTime,
				String healthUnit,
				AppointmentStatus status,
				Prescription prescription) {
			this(SEQUENCE.getAndIncrement(), specialty,professional,dateTime,healthUnit,status,prescription);
		}
		Appointment withDateTime(LocalDateTime newDateTime) {
			return new Appointment(this.id,this.specialty,this.professional,newDateTime,this.healthUnit,this.status,this.prescription);
		}
	Appointment withStatus(AppointmentStatus newStatus) {
		return new Appointment(id, specialty, professional, dateTime, healthUnit, newStatus, prescription);
	}
}

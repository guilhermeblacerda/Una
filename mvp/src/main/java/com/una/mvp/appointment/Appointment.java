package com.una.mvp.appointment;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import com.una.mvp.exame.ExamResult;
import com.una.mvp.timeline.TimelineEvent;
import com.una.mvp.unidades.HealthUnit;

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
		Prescription prescription,
		List<ExamResult> examResults
	) implements TimelineEvent {
		private static final AtomicLong SEQUENCE = new AtomicLong(1);

		public Appointment {
			preparation = List.copyOf(preparation);
			examResults = List.copyOf(examResults);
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
				Prescription prescription,
				List<ExamResult> examResults) {
			this(SEQUENCE.getAndIncrement(), type, specialty, professional, dateTime, healthUnit, status, preparation, fromReferral, prescription, examResults);
		}

		@Override
		public LocalDateTime when() {
			return dateTime;
		}

		@Override
		public boolean isAhead(LocalDateTime now) {
			return status.isUpcoming() && !dateTime.isBefore(now);
		}

		public boolean isMissed(LocalDateTime now) {
			return status == AppointmentStatus.SCHEDULED && dateTime.isBefore(now);
		}

		public Optional<ExamResult> findExamResult(String resultId) {
			return examResults.stream()
					.filter(r -> r.id().equals(resultId))
					.findFirst();
		}

		Appointment withDateTime(LocalDateTime newDateTime) {
			return new Appointment(id, type, specialty, professional, newDateTime, healthUnit, status, preparation, fromReferral, prescription, examResults);
		}

		Appointment withStatus(AppointmentStatus newStatus) {
			return new Appointment(id, type, specialty, professional, dateTime, healthUnit, newStatus, preparation, fromReferral, prescription, examResults);
		}
}

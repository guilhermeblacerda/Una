package com.una.mvp.appointment;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.una.mvp.exame.ExamResult;
import com.una.mvp.session.UserSession;
import com.una.mvp.unidades.HealthUnit;
import com.una.mvp.unidades.HealthUnitDirectory;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class AppointmentSession {
	private final Map<Long,Appointment> appointments = Collections.synchronizedMap(new LinkedHashMap<>());
	
	public AppointmentSession(HealthUnitDirectory units, UserSession user) {
		AppointmentSeed.initial(units.referenceFor(user.getHome()), units.get("policlinica-centro"))
				.forEach(a -> appointments.put(a.id(),a));
	}
	
	public Collection<Appointment> getAll(){
		synchronized (appointments) {
			return List.copyOf(appointments.values());
		}
	}
	public Optional<Appointment> findById(long id){
		return Optional.ofNullable(appointments.get(id));
	}
	public Appointment schedule(AppointmentType type, String specialty, String professional, LocalDateTime dateTime, HealthUnit healthUnit) {
		Appointment created = new Appointment(type, specialty, professional, dateTime, healthUnit, AppointmentStatus.SCHEDULED, List.of(), false, null, List.of());
		appointments.put(created.id(),created);
		return created;
	}
	public void cancel(long id) {
		appointments.computeIfPresent(id, (key, appointment) -> {
			if (appointment.status().isUpcoming()) {
				return appointment.withStatus(AppointmentStatus.CANCELED);
			}
			return appointment;
		});
	}
	
	public void reschedule(long id, LocalDateTime newDateTime) {
		appointments.computeIfPresent(id,(key,a) -> a.withDateTime(newDateTime));
	}
	public Optional<Appointment> findByExamResult(String resultId) {
		return getAll().stream()
				.filter(a -> a.findExamResult(resultId).isPresent())
				.findFirst();
	}

	public List<Appointment> withExamResults() {
		return getAll().stream()
				.filter(a -> !a.examResults().isEmpty())
				.toList();
	}

	public List<ExamResult> examResults() {
		return getAll().stream()
				.flatMap(a -> a.examResults().stream())
				.toList();
	}

	public Optional<Appointment> findWithPrescription(long id) {
		return findById(id).filter(a -> a.prescription() != null);
	}

	public List<Appointment> upcoming() {
		return getAll().stream()
				.filter(a -> a.status().isUpcoming())
				.sorted(Comparator.comparing(Appointment::dateTime))
				.toList();
	}

	public List<Appointment> past() {
		return getAll().stream()
				.filter(a -> !a.status().isUpcoming())
				.sorted(Comparator.comparing(Appointment::dateTime).reversed())
				.toList();
	}

	public Optional<Appointment> findNext(LocalDateTime now) {
		return getAll().stream()
				.filter(a -> a.status().isUpcoming())
				.filter(a -> !a.dateTime().isBefore(now))
				.min(Comparator.comparing(Appointment::dateTime).thenComparingLong(Appointment::id));
	}

	public void confirm(long id, LocalDateTime now) {
		appointments.computeIfPresent(id, (key, appointment) -> {
			if (appointment.status() == AppointmentStatus.SCHEDULED && !appointment.dateTime().isBefore(now)) {
				return appointment.withStatus(AppointmentStatus.CONFIRMED);
			}
			return appointment;
		});
	}
}

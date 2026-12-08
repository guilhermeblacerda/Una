package com.una.mvp.appointment;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class AppointmentSession {
	private final Map<Long,Appointment> appointments = Collections.synchronizedMap(new LinkedHashMap<>());
	
	public AppointmentSession() {
		AppointmentSeed.initial().forEach(a -> appointments.put(a.id(),a));
	}
	
	public Collection<Appointment> getAll(){
		synchronized (appointments) {
			return List.copyOf(appointments.values());
		}
	}
	public Optional<Appointment> findById(long id){
		return Optional.ofNullable(appointments.get(id));
	}
	public Appointment schedule(String specialty, String professional, LocalDateTime dateTime, String healthUnit) {
		Appointment created = new Appointment(specialty, professional, dateTime, healthUnit, AppointmentStatus.SCHEDULED, null);
		appointments.put(created.id(),created);
		return created;
	}
	public void cancel(long id) {
		appointments.remove(id);
	}
	
	public void reschedule(long id, LocalDateTime newDateTime) {
		appointments.computeIfPresent(id,(key,a) -> a.withDateTime(newDateTime));
	}
	public Optional<Appointment> findLatestWithPrescription() {
		return getAll().stream()
				.filter(a -> a.status() == AppointmentStatus.COMPLETED)
				.filter(a -> a.prescription() != null)
				.max(Comparator.comparing(Appointment::dateTime));
	}

	public Optional<Appointment> findNext(LocalDateTime now) {
		return getAll().stream()
				.filter(a -> a.status() == AppointmentStatus.SCHEDULED || a.status() == AppointmentStatus.CONFIRMED)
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

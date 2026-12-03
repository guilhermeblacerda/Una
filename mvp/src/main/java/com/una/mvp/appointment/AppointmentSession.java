package com.una.mvp.appointment;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class AppointmentSession {
	private final Map<Long,Appointment> appointments = new LinkedHashMap<>();
	
	public AppointmentSession() {
		AppointmentSeed.initial().forEach(a -> appointments.put(a.id(),a));
	}
	
	public Collection<Appointment> getAll(){
		return Collections.unmodifiableCollection(appointments.values());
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
		return appointments.values().stream()
				.filter(a -> a.status() == AppointmentStatus.COMPLETED)
				.filter(a -> a.prescription() != null)
				.max(Comparator.comparing(Appointment::dateTime));
	}
}

package com.una.mvp.controller;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

import com.una.mvp.appointment.AppointmentSession;
import com.una.mvp.appointment.AppointmentStatus;
import com.una.mvp.notice.Notice;
import com.una.mvp.notice.NoticeSession;
import com.una.mvp.notice.NoticeType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class InicioController {
	private static final ZoneId RECIFE = ZoneId.of("America/Recife");
	private static final DateTimeFormatter APPOINTMENT_DATE =
			DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM, 'às' H'h'mm", Locale.of("pt", "BR"));

	private final AppointmentSession appointments;
	private final NoticeSession notices;

	public InicioController(AppointmentSession appointments, NoticeSession notices) {
		this.appointments = appointments;
		this.notices = notices;
	}

	@GetMapping("/")
	public String show(Model model) {
		model.addAttribute("inicioAtivo", true);
		appointments.findNext(LocalDateTime.now(RECIFE)).ifPresent(appointment -> {
			model.addAttribute("nextAppointment", appointment);
			model.addAttribute("appointmentDate", APPOINTMENT_DATE.format(appointment.dateTime()));
			model.addAttribute("appointmentConfirmed", appointment.status() == AppointmentStatus.CONFIRMED);
		});

		List<Notice> allNotices = notices.getAll();
		allNotices.stream().filter(notice -> notice.type() == NoticeType.REFERRAL)
				.findFirst().ifPresent(notice -> model.addAttribute("referral", notice));
		allNotices.stream().filter(notice -> notice.type() == NoticeType.EXAM_RESULT)
				.findFirst().ifPresent(notice -> model.addAttribute("examResult", notice));
		return "inicio";
	}

	@PostMapping("/inicio/consultas/{id}/confirmar")
	public String confirm(@PathVariable long id) {
		appointments.confirm(id, LocalDateTime.now(RECIFE));
		return "redirect:/#proxima-consulta";
	}
}

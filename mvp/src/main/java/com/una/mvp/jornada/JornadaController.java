package com.una.mvp.jornada;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.una.mvp.appointment.Appointment;
import com.una.mvp.appointment.AppointmentSession;
import com.una.mvp.appointment.AppointmentType;
import com.una.mvp.appointment.Referral;
import com.una.mvp.appointment.ReferralSession;
import com.una.mvp.exame.ExamResult;
import com.una.mvp.timeline.TimelineEvent;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class JornadaController {

	private static final ZoneId RECIFE = ZoneId.of("America/Recife");
	private static final String ALL = "tudo";
	private static final String APPOINTMENTS = "consultas";
	private static final String REFERRALS = "encaminhamentos";
	private static final String EXAMS = "exames";

	private final AppointmentSession appointments;
	private final ReferralSession referrals;

	public JornadaController(AppointmentSession appointments, ReferralSession referrals) {
		this.appointments = appointments;
		this.referrals = referrals;
	}

	@GetMapping("/jornada")
	public String jornada(@RequestParam(defaultValue = ALL) String filtro, Model model) {
		LocalDateTime now = LocalDateTime.now(RECIFE);

		List<TimelineEvent> events = new ArrayList<>();
		events.addAll(appointments.getAll());
		events.addAll(referrals.getAll());
		events.addAll(appointments.examResults());

		List<TimelineEvent> visible = events.stream()
				.filter(e -> filtro.equals(ALL) || category(e).equals(filtro))
				.toList();

		model.addAttribute("filtro", filtro);
		model.addAttribute("now", now);
		model.addAttribute("futuros", visible.stream()
				.filter(e -> e.isAhead(now))
				.sorted(Comparator.comparing(TimelineEvent::when))
				.toList());
		model.addAttribute("passados", visible.stream()
				.filter(e -> !e.isAhead(now))
				.sorted(Comparator.comparing(TimelineEvent::when).reversed())
				.toList());

		model.addAttribute("total", events.size());
		model.addAttribute("totalConsultas", count(events, APPOINTMENTS));
		model.addAttribute("totalEncaminhamentos", count(events, REFERRALS));
		model.addAttribute("totalExames", count(events, EXAMS));

		return "jornada";
	}

	private static String category(TimelineEvent event) {
		return switch (event) {
			case Appointment a -> a.type() == AppointmentType.EXAM ? EXAMS : APPOINTMENTS;
			case Referral r -> REFERRALS;
			case ExamResult r -> EXAMS;
			default -> throw new IllegalArgumentException("Evento sem categoria: " + event);
		};
	}

	private static long count(List<TimelineEvent> events, String category) {
		return events.stream()
				.filter(e -> category(e).equals(category))
				.count();
	}
}

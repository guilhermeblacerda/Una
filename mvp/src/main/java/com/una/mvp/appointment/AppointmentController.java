package com.una.mvp.appointment;

import java.time.LocalDateTime;
import java.time.ZoneId;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/consultas")
public class AppointmentController {
	private static final ZoneId RECIFE = ZoneId.of("America/Recife");

	private final AppointmentSession appointments;

	public AppointmentController(AppointmentSession appointments) {
		this.appointments = appointments;
	}

	@GetMapping({"", "/{tab:fila|anteriores}"})
	public String list(@PathVariable(required = false) String tab, Model model) {
		model.addAttribute("tab", tab == null ? "marcadas" : tab);
		model.addAttribute("upcoming", appointments.upcoming());
		model.addAttribute("past", appointments.past());
		return "consultas";
	}

	@GetMapping("/{id}/receita")
	public String prescription(@PathVariable long id, Model model) {
		Appointment appointment = appointments.findWithPrescription(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		model.addAttribute("appointment", appointment);
		return "receita";
	}

	@PostMapping("/{id}/confirmar")
	public String confirm(@PathVariable long id) {
		appointments.confirm(id, LocalDateTime.now(RECIFE));
		return "redirect:/consultas";
	}

	@PostMapping("/{id}/cancelar")
	public String cancel(@PathVariable long id) {
		appointments.cancel(id);
		return "redirect:/consultas";
	}

}

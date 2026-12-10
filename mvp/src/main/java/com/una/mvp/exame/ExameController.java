package com.una.mvp.exame;

import com.una.mvp.appointment.Appointment;
import com.una.mvp.appointment.AppointmentSession;
import com.una.mvp.session.UserSession;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class ExameController {

	private final AppointmentSession appointments;
	private final UserSession session;

	public ExameController(AppointmentSession appointments, UserSession session) {
		this.appointments = appointments;
		this.session = session;
	}

	@GetMapping("/exames/{id}")
	public String resultado(@PathVariable String id, Model model) {
		Appointment collection = appointments.findByExamResult(id).orElseThrow(ExameController::notFound);
		ExamResult exame = collection.findExamResult(id).orElseThrow(ExameController::notFound);
		model.addAttribute("exame", exame);
		model.addAttribute("collection", collection);
		model.addAttribute("user", session);
		return "exame-resultado";
	}

	@GetMapping("/api/exames/{id}")
	@ResponseBody
	public ExamResult api(@PathVariable String id) {
		return appointments.findByExamResult(id)
				.flatMap(a -> a.findExamResult(id))
				.orElseThrow(ExameController::notFound);
	}

	private static ResponseStatusException notFound() {
		return new ResponseStatusException(HttpStatus.NOT_FOUND, "Exame não encontrado");
	}
}

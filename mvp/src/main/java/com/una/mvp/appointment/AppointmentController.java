package com.una.mvp.appointment;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.una.mvp.session.UserSession;

@Controller
public class AppointmentController {
	private final AppointmentSession appointments;
	
	public AppointmentController(AppointmentSession appointments) {
		this.appointments = appointments;
	}

	@GetMapping("/consultas")
	public String list(Model model) {
		appointments.findLatestWithPrescription().ifPresent(a -> model.addAttribute("appointment", a));
		return "receita";
	}
	
}

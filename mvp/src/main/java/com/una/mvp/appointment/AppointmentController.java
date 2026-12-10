package com.una.mvp.appointment;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import com.una.mvp.session.UserSession;

@Controller
@RequestMapping("/consultas")
public class AppointmentController {
	private static final ZoneId RECIFE = ZoneId.of("America/Recife");

	private final AppointmentSession appointments;
	private final ReferralSession referrals;
	private final PrescriptionPdf prescriptionPdf;
	private final UserSession user;

	public AppointmentController(AppointmentSession appointments, ReferralSession referrals,
			PrescriptionPdf prescriptionPdf, UserSession user) {
		this.appointments = appointments;
		this.referrals = referrals;
		this.prescriptionPdf = prescriptionPdf;
		this.user = user;
	}

	@GetMapping({"", "/{tab:fila|anteriores}"})
	public String list(@PathVariable(required = false) String tab, Model model) {
		model.addAttribute("tab", tab == null ? "marcadas" : tab);
		model.addAttribute("upcoming", appointments.upcoming());
		model.addAttribute("past", appointments.past());
		model.addAttribute("referrals", referrals.getAll());
		model.addAttribute("stages", ReferralStage.values());
		return "consultas";
	}

	@GetMapping("/{id}/receita")
	public String prescription(@PathVariable long id, Model model) {
		Appointment appointment = appointments.findWithPrescription(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		model.addAttribute("appointment", appointment);
		return "receita";
	}

	@GetMapping("/{id}/receita/pdf")
	public ResponseEntity<byte[]> prescriptionPdf(@PathVariable long id,
			@RequestParam(defaultValue = "false") boolean baixar) throws IOException {
		Appointment appointment = appointments.findWithPrescription(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		byte[] pdf = prescriptionPdf.render(appointment, user.getName());
		ContentDisposition disposition = (baixar ? ContentDisposition.attachment() : ContentDisposition.inline())
				.filename("receita-" + appointment.prescription().issuedAt() + ".pdf")
				.build();
		return ResponseEntity.ok()
				.contentType(MediaType.APPLICATION_PDF)
				.header(HttpHeaders.CONTENT_DISPOSITION, disposition.toString())
				.body(pdf);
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

	@PostMapping("/encaminhamentos/{id}/notificacao")
	public String setNotification(@PathVariable long id, @RequestParam boolean on) {
		referrals.setNotification(id, on);
		return "redirect:/consultas/fila";
	}

	@PostMapping(value = "/encaminhamentos/{id}/notificacao", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Void> setNotificationJson(@PathVariable long id, @RequestParam boolean on) {
		referrals.setNotification(id, on);
		return ResponseEntity.noContent().build();
	}

}

package com.una.mvp.controller;

import com.una.mvp.session.UserSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/perfil")
public class PerfilController {

	private final UserSession session;

	public PerfilController(UserSession session) {
		this.session = session;
	}

	@GetMapping
	public String perfil(Model model) {
		model.addAttribute("user", session);       // usado por fragments/header
		model.addAttribute("perfil", session);
		model.addAttribute("dependenteNome", "Pedro da Silva");
		model.addAttribute("dependenteDescricao", "Filho · 10 anos");
		return "perfil";
	}

	@PostMapping("/dados")
	public String salvarDados(@RequestParam String nome,
			@RequestParam String nascimento,
			@RequestParam String celular,
			@RequestParam String email) {
		if (nome.isBlank()) {
			return "redirect:/perfil?erro=nome";
		}
		session.setName(nome.trim());
		session.setBirthDate(nascimento.trim());
		session.setPhone(celular.trim());
		session.setEmail(email.trim());
		return "redirect:/perfil?salvo=dados";
	}

	@PostMapping("/consentimentos")
	public String salvarConsentimentos(
			@RequestParam(required = false) String whatsapp,
			@RequestParam(required = false) String prevencao,
			@RequestParam(required = false) String pesquisas,
			@RequestParam(required = false) String conteudo) {
		// Checkbox desmarcado não é enviado: presença do parâmetro = ligado
		session.setWhatsappReminders(whatsapp != null);
		session.setPreventionCampaigns(prevencao != null);
		session.setSatisfactionSurveys(pesquisas != null);
		session.setPersonalizedContent(conteudo != null);
		return "redirect:/perfil?salvo=consentimentos";
	}

	@PostMapping("/alternar")
	public String alternar() {
		session.setViewingDependent(!session.isViewingDependent());
		return "redirect:/perfil?salvo=perfil";
	}
}

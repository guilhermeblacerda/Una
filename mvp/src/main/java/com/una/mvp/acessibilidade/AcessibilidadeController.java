package com.una.mvp.acessibilidade;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/acessibilidade")
public class AcessibilidadeController {

	private final AcessibilidadeSession preferencias;

	public AcessibilidadeController(AcessibilidadeSession preferencias) {
		this.preferencias = preferencias;
	}

	@GetMapping
	public String mostrar(Model model) {
		model.addAttribute("prefs", preferencias);
		return "acessibilidade";
	}

	@PostMapping
	public String salvar(@RequestParam(defaultValue = "padrao") String texto,
			@RequestParam(required = false) String contraste,
			@RequestParam(defaultValue = "padrao") String daltonismo) {
		preferencias.setTexto(texto);
		// Checkbox desmarcado não é enviado: presença do parâmetro = ligado
		preferencias.setAltoContraste(contraste != null);
		preferencias.setDaltonismo(daltonismo);
		return "redirect:/acessibilidade?salvo";
	}
}
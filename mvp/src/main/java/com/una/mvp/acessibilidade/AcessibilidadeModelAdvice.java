package com.una.mvp.acessibilidade;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/** Disponibiliza as classes de acessibilidade para o fragments/head de todas as páginas. */
@ControllerAdvice
public class AcessibilidadeModelAdvice {

	private final AcessibilidadeSession preferencias;

	public AcessibilidadeModelAdvice(AcessibilidadeSession preferencias) {
		this.preferencias = preferencias;
	}

	@ModelAttribute("a11yClasses")
	public String a11yClasses() {
		return preferencias.getClassesCss();
	}
}
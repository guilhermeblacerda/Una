package com.una.mvp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SoonController {

	@GetMapping("/em-breve")
	public String show(@RequestParam(required = false) String secao, Model model) {
		model.addAttribute("secao", secao);
		return "em-breve";
	}
}

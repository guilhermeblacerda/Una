package com.una.mvp.notice;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class NoticeController {
	
	private final NoticeSession notices;
	
	public NoticeController(NoticeSession notices) {
		this.notices = notices;
	}
	
	@GetMapping("/avisos")
	public String list(Model model){ 
		model.addAttribute("notices", notices.getAll());
		model.addAttribute("prefs", notices);
		return "avisos";
	}
	
	@GetMapping("/avisos/{id}")
	public String open(@PathVariable long id) {
		return notices.open(id).map(n -> "redirect:" + n.link()).orElse("redirect:/avisos");
	}
	
	@PostMapping("/avisos/preferencias/{key}")
	public String toggle(@PathVariable String key) {
		notices.togglePreference(key);
		return "redirect:/avisos";
	}

}

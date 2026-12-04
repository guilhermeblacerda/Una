package com.una.mvp.notice;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
	public String set(@PathVariable String key, @RequestParam boolean on) {
		notices.setPreference(key,on);
		return "redirect:/avisos";
	}
	
	@PostMapping(value = "/avisos/preferencias/{key}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Void> setJson(@PathVariable String key, @RequestParam boolean on) {
		notices.setPreference(key, on);
		return ResponseEntity.noContent().build();
	}

}

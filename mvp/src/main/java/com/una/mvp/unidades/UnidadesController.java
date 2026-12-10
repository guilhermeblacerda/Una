package com.una.mvp.unidades;

import java.util.List;
import java.util.Optional;

import com.una.mvp.session.UserSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UnidadesController {
	private static final List<String> SERVICES = List.of(
			"Clínico geral", "Vacinação", "Odontologia", "Exames", "Farmácia", "Pronto atendimento");
	private static final int PAGE_SIZE = 6;

	private final HealthUnitDirectory units;
	private final UserSession user;

	public UnidadesController(HealthUnitDirectory units, UserSession user) {
		this.units = units;
		this.user = user;
	}

	@GetMapping("/unidades")
	public String show(@RequestParam(name = "q", defaultValue = "") String q,
			@RequestParam(name = "servico", defaultValue = "") String servico,
			@RequestParam(required = false) Double lat,
			@RequestParam(required = false) Double lng,
			@RequestParam(name = "quantidade", defaultValue = "" + PAGE_SIZE) int quantidade,
			Model model) {
		String query = q.strip();
		String service = findService(servico);
		Optional<Coordinates> here = lat == null || lng == null
				? Optional.empty()
				: Optional.of(new Coordinates(lat, lng));
		Coordinates origin = here.orElse(user.getHome());
		HealthUnit reference = units.referenceFor(user.getHome());

		List<NearbyUnit> found = units.search(query, service, origin);
		Optional<NearbyUnit> referenceFound = found.stream()
				.filter(n -> n.unit().equals(reference))
				.findFirst();
		List<NearbyUnit> others = found.stream()
				.filter(n -> !n.unit().equals(reference))
				.toList();
		int shown = Math.clamp(quantidade, PAGE_SIZE, Math.max(PAGE_SIZE, others.size()));

		model.addAttribute("q", query);
		model.addAttribute("servico", service);
		model.addAttribute("servicos", SERVICES);
		model.addAttribute("lat", lat);
		model.addAttribute("lng", lng);
		model.addAttribute("pertoDeVoce", here.isPresent());
		model.addAttribute("filtrando", !query.isEmpty() || !service.isEmpty());
		model.addAttribute("referencia", referenceFound
				.map(n -> new NearbyUnit(n.unit(), n.unit().location().metersTo(user.getHome())))
				.orElse(null));
		model.addAttribute("outras", others.subList(0, Math.min(shown, others.size())));
		model.addAttribute("total", others.size());
		model.addAttribute("proxima", shown < others.size() ? others.get(shown).unit() : null);
		model.addAttribute("quantidade", shown + PAGE_SIZE);
		return "unidades";
	}

	private static String findService(String value) {
		String wanted = HealthUnitDirectory.normalize(value.strip());
		return SERVICES.stream()
				.filter(service -> HealthUnitDirectory.normalize(service).equals(wanted))
				.findFirst()
				.orElse("");
	}
}

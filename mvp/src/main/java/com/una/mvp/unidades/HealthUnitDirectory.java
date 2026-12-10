package com.una.mvp.unidades;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

@Component
public class HealthUnitDirectory {
	private static final String SOURCE = "data/unidades-de-saude.csv";

	private final List<HealthUnit> units;
	private final Map<String, HealthUnit> byId;

	public HealthUnitDirectory() {
		this.units = load();
		this.byId = units.stream().collect(Collectors.toMap(HealthUnit::id, Function.identity()));
	}

	public Optional<HealthUnit> findById(String id) {
		return Optional.ofNullable(byId.get(id));
	}

	public HealthUnit get(String id) {
		return findById(id).orElseThrow(() -> new IllegalArgumentException("Unidade não encontrada: " + id));
	}

	public HealthUnit referenceFor(Coordinates home) {
		return units.stream()
				.filter(unit -> unit.kind().isPrimaryCare())
				.min(Comparator.comparingDouble(unit -> unit.location().metersTo(home)))
				.orElseThrow();
	}

	public List<NearbyUnit> search(String query, String service, Coordinates origin) {
		String[] terms = normalize(query.strip()).split("\\s+");
		return units.stream()
				.filter(unit -> service.isEmpty() || unit.offers(service))
				.filter(unit -> matches(unit, terms))
				.map(unit -> new NearbyUnit(unit, unit.location().metersTo(origin)))
				.sorted(Comparator.comparingDouble(NearbyUnit::meters))
				.toList();
	}

	static String normalize(String text) {
		return Normalizer.normalize(text, Normalizer.Form.NFD)
				.replaceAll("\\p{M}+", "")
				.toLowerCase(Locale.ROOT);
	}

	private static boolean matches(HealthUnit unit, String[] terms) {
		String text = normalize(unit.searchableText());
		return Arrays.stream(terms).allMatch(text::contains);
	}

	private static List<HealthUnit> load() {
		try (BufferedReader reader = new BufferedReader(new InputStreamReader(
				new ClassPathResource(SOURCE).getInputStream(), StandardCharsets.UTF_8))) {
			return reader.lines()
					.skip(1)
					.filter(line -> !line.isBlank())
					.map(HealthUnitDirectory::parse)
					.toList();
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}

	private static HealthUnit parse(String line) {
		String[] field = line.split(";", -1);
		return new HealthUnit(
				field[0],
				field[1],
				HealthUnitKind.valueOf(field[2]),
				field[3],
				field[4],
				field[5],
				field[6],
				split(field[7]),
				split(field[8]),
				field[9],
				new Coordinates(Double.parseDouble(field[10]), Double.parseDouble(field[11])));
	}

	private static List<String> split(String value) {
		return value.isEmpty() ? List.of() : List.of(value.split("\\|"));
	}
}

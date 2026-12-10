package com.una.mvp.unidades;

import java.util.List;

public record HealthUnit(
		String id,
		String name,
		HealthUnitKind kind,
		String address,
		String neighborhood,
		String phone,
		String hours,
		List<String> services,
		List<String> specialties,
		String access,
		Coordinates location
	) {

		public HealthUnit {
			services = List.copyOf(services);
			specialties = List.copyOf(specialties);
		}

		public String addressLine() {
			return address + " · " + neighborhood;
		}

		public String fullAddress() {
			return addressLine() + " · Recife, PE";
		}

		public boolean hasPhone() {
			return !phone.isBlank();
		}

		public String phoneUri() {
			return "tel:+55" + phone.replaceAll("\\D", "");
		}

		public String directionsUrl() {
			return "https://www.google.com/maps/dir/?api=1&destination="
					+ location.latitude() + "," + location.longitude();
		}

		public String specialtiesText() {
			String text = String.join(", ", specialties);
			return text.isEmpty() ? text : Character.toUpperCase(text.charAt(0)) + text.substring(1) + ".";
		}

		public boolean offers(String service) {
			return services.contains(service);
		}

		String searchableText() {
			return String.join(" ", name, kind.getLabel(), address, neighborhood,
					String.join(" ", services), String.join(" ", specialties));
		}
}

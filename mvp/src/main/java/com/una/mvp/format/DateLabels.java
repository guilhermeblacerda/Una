package com.una.mvp.format;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.springframework.stereotype.Component;

@Component
public class DateLabels {
	private static final Locale PT_BR = Locale.of("pt", "BR");
	private static final DateTimeFormatter FULL_DATE = DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM", PT_BR);
	private static final DateTimeFormatter SHORT_DATE = DateTimeFormatter.ofPattern("d 'de' MMMM", PT_BR);
	private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("H'h'mm");

	public String full(LocalDateTime dateTime) {
		String date = dateTime.format(FULL_DATE);
		return Character.toUpperCase(date.charAt(0)) + date.substring(1);
	}

	public String shortDate(LocalDateTime dateTime) {
		return dateTime.format(SHORT_DATE);
	}

	public String time(LocalDateTime dateTime) {
		return dateTime.format(TIME);
	}
}

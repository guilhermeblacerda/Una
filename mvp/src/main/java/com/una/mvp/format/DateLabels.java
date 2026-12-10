package com.una.mvp.format;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.springframework.stereotype.Component;

@Component
public class DateLabels {
	private static final Locale PT_BR = Locale.of("pt", "BR");
	private static final DateTimeFormatter FULL_DATE = DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM", PT_BR);
	private static final DateTimeFormatter SHORT_DATE = DateTimeFormatter.ofPattern("d 'de' MMMM", PT_BR);
	private static final DateTimeFormatter DATE_WITH_YEAR = DateTimeFormatter.ofPattern("d 'de' MMMM 'de' yyyy", PT_BR);
	private static final DateTimeFormatter NUMERIC_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("H'h'mm");
	private static final DateTimeFormatter WEEKDAY_AND_DAY = DateTimeFormatter.ofPattern("EEEE '('dd/MM')'", PT_BR);

	public String full(LocalDateTime dateTime) {
		String date = dateTime.format(FULL_DATE);
		return Character.toUpperCase(date.charAt(0)) + date.substring(1);
	}

	public String shortDate(LocalDateTime dateTime) {
		return dateTime.format(SHORT_DATE);
	}

	public String shortDate(LocalDate date) {
		return date.format(SHORT_DATE);
	}

	public String dateWithYear(LocalDateTime dateTime) {
		return dateTime.format(DATE_WITH_YEAR);
	}

	public String numeric(LocalDate date) {
		return date.format(NUMERIC_DATE);
	}

	public String time(LocalDateTime dateTime) {
		return dateTime.format(TIME);
	}

	public String numericWithTime(LocalDateTime dateTime) {
		return numeric(dateTime.toLocalDate()) + ", às " + time(dateTime);
	}

	public String weekdayAndDay(LocalDateTime dateTime) {
		return dateTime.format(WEEKDAY_AND_DAY);
	}
}

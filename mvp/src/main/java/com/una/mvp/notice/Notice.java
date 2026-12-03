package com.una.mvp.notice;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

public record Notice(
			long id,
			NoticeType type,
			String title,
			String description,
			LocalDateTime createdAt,
			String link,
			boolean read
		){
	private static final AtomicLong SEQUENCE = new AtomicLong(1);
	
	public Notice(NoticeType type, String title, String description,LocalDateTime createdAt,String link) {
		this(SEQUENCE.getAndIncrement(),type,title,description,createdAt,link,false);
	}
	
	Notice markRead() {
		return new Notice(this.id,this.type,this.title,this.description,this.createdAt,this.link,true);
	}
	
	public String whenLabel() {
		LocalDate day = createdAt.toLocalDate();
		LocalDate today = LocalDate.now();
		String time = createdAt.format(DateTimeFormatter.ofPattern("H'h'mm"));
		if (day.equals(today)) return "Hoje, " + time;
		if (day.equals(today.minusDays(1))) return "Ontem, " + time;
		return createdAt.format(DateTimeFormatter.ofPattern("d 'de' MMMM", Locale.of("pt","BR")));
	}
}

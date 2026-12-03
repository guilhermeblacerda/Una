package com.una.mvp.notice;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class NoticeSession {
	private final Map<Long, Notice> notices = new LinkedHashMap<>();
	
	private boolean remindDayBefore = true;
	private boolean remindSameDay = true;
	private boolean notifyReferralStage = true;
	
	public NoticeSession() {
		NoticeSeed.initial().forEach(n -> notices.put(n.id(), n));
	}
	
	public List<Notice> getAll(){
			return notices.values().stream()
					.sorted(Comparator.comparing(Notice::createdAt).reversed())
					.toList();
	}
	public long countUnread() {
		return notices.values().stream().filter(n -> !n.read()).count();
	}
	
	public Optional<Notice> open(long id){
		return Optional.ofNullable(notices.computeIfPresent(id,(key,n) -> n.markRead()));
	}
	public void togglePreference(String key) {
		switch (key) {
		case "dia-antes": {
			remindDayBefore = !remindDayBefore;
			break;
		}
		case "no-dia":{
			remindSameDay = !remindSameDay;
			break;
		}
		case "encaminhamento":{
			notifyReferralStage = !notifyReferralStage;
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + key);
		}
	}
	
	public boolean isRemindDayBefore() {
		return this.remindDayBefore;
	}
	public boolean isRemindSameDay() {
		return this.remindSameDay;
	}
	public boolean isNotifyReferralStage() {
		return this.notifyReferralStage;
	}
}

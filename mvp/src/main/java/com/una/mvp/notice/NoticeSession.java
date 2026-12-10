package com.una.mvp.notice;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import com.una.mvp.appointment.AppointmentSession;
import com.una.mvp.appointment.ReferralSession;
import com.una.mvp.format.DateLabels;

@Component
@SessionScope
public class NoticeSession {
	private final Map<Long, Notice> notices = new LinkedHashMap<>();
	
	private boolean remindDayBefore = true;
	private boolean remindSameDay = true;
	private boolean notifyReferralStage = true;
	
	public NoticeSession(AppointmentSession appointments, ReferralSession referrals, DateLabels dateLabels) {
		NoticeSeed.initial(appointments.findNext(LocalDateTime.now(ZoneId.of("America/Recife"))),
				referrals.getAll(), appointments.withExamResults(), dateLabels)
				.forEach(n -> notices.put(n.id(), n));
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
	public void setPreference(String key,boolean preference) {
		switch (key) {
		case "dia-antes": {
			this.setRemindDayBefore(preference);
			break;
		}
		case "no-dia":{
			this.setRemindSameDay(preference);
			break;
		}
		case "encaminhamento":{
			this.setNotifyReferralStage(preference);
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + key);	
		}
	}
	
	public void setRemindDayBefore(boolean remindDayBefore) {
		this.remindDayBefore = remindDayBefore;
	}
	public void setRemindSameDay(boolean remindSameDay) {
		this.remindSameDay = remindSameDay;
	}
	public void setNotifyReferralStage(boolean notifyReferralStage) {
		this.notifyReferralStage = notifyReferralStage;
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
	public void add(Notice notice) {
	    notices.put(notice.id(), notice);
	}
}

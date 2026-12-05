package com.una.mvp.notice;

public enum NoticeType {
	APPOINTMENT("calendar.svg"),
	REFERRAL("list.svg"),
	EXAM_RESULT("document.svg"),
	CAMPAIGN("clipboard.svg"),
	PREVENTION("clipboard.svg");
	
	private final String icon;
	private NoticeType(String icon) {
		this.icon = icon;
	}
	public String getIcon() {
		return this.icon;
	}

}

package com.una.mvp.notice;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class NoticeModelAdvice {
	private final NoticeSession notices;
	
	public NoticeModelAdvice(NoticeSession notices) {
		this.notices = notices;
	}
	@ModelAttribute("unreadNotices")
	public Long unreadNotices(Authentication auth) {
		if(auth == null || auth instanceof AnonymousAuthenticationToken) return null;
		return notices.countUnread();
	}
}

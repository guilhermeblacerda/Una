package com.una.mvp.session;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class UserModelAdvice {
	
	private final UserSession user;
	
	public UserModelAdvice(UserSession user) {
		this.user = user;
	}
	
	@ModelAttribute("user")
	public UserSession user(Authentication auth) {
		if(auth == null || auth instanceof AnonymousAuthenticationToken) {
			return null;
		}
		return user;
	}

}

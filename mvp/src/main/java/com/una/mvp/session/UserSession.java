package com.una.mvp.session;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;


@Component
@SessionScope
public class UserSession {
	private String name = "Maria";
	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}
}

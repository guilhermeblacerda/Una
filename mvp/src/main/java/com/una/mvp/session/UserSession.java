package com.una.mvp.session;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;


@Component
@SessionScope
public class UserSession {
	private String name = "Maria José da Silva";
	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getFirstName() {
		return name.split(" ")[0];
	}
	public String getInitials() {
		String[] parts = name.split(" ");
		String first = parts[0].substring(0,1);
		String last = parts.length > 1 ? parts[1].substring(0,1) : "";
		return (first + last).toUpperCase();
	}
}

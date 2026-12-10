package com.una.mvp.session;

import com.una.mvp.unidades.Coordinates;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class UserSession {
	private String name = "Maria José da Silva";
	private String birthDate = "12/05/1968";
	private String phone = "(81) 99999-1234";
	private String email = "maria.jose@email.com";
	private Coordinates home = new Coordinates(-8.0286, -34.9183);

	// Consentimentos LGPD (opcionais)
	private boolean whatsappReminders = true;
	private boolean preventionCampaigns = true;
	private boolean satisfactionSurveys = false;
	private boolean personalizedContent = false;

	// Perfil em uso: titular (false) ou dependente (true)
	private boolean viewingDependent = false;

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getFirstName() { return name.split(" ")[0]; }
	public String getInitials() {
		String[] parts = name.split(" ");
		String first = parts[0].substring(0, 1);
		String last = parts.length > 1 ? parts[1].substring(0, 1) : "";
		return (first + last).toUpperCase();
	}

	public String getBirthDate() { return birthDate; }
	public void setBirthDate(String birthDate) { this.birthDate = birthDate; }
	public String getPhone() { return phone; }
	public void setPhone(String phone) { this.phone = phone; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public Coordinates getHome() { return home; }

	public boolean isWhatsappReminders() { return whatsappReminders; }
	public void setWhatsappReminders(boolean v) { this.whatsappReminders = v; }
	public boolean isPreventionCampaigns() { return preventionCampaigns; }
	public void setPreventionCampaigns(boolean v) { this.preventionCampaigns = v; }
	public boolean isSatisfactionSurveys() { return satisfactionSurveys; }
	public void setSatisfactionSurveys(boolean v) { this.satisfactionSurveys = v; }
	public boolean isPersonalizedContent() { return personalizedContent; }
	public void setPersonalizedContent(boolean v) { this.personalizedContent = v; }

	public boolean isViewingDependent() { return viewingDependent; }
	public void setViewingDependent(boolean v) { this.viewingDependent = v; }
}

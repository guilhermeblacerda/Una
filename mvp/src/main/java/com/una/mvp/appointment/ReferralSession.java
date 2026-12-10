package com.una.mvp.appointment;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class ReferralSession {
	private final Map<Long, Referral> referrals = Collections.synchronizedMap(new LinkedHashMap<>());

	public ReferralSession() {
		ReferralSeed.initial().forEach(r -> referrals.put(r.id(), r));
	}

	public List<Referral> getAll() {
		synchronized (referrals) {
			return List.copyOf(referrals.values());
		}
	}

	public void setNotification(long id, boolean on) {
		referrals.computeIfPresent(id, (key, referral) -> referral.withNotification(on));
	}
}

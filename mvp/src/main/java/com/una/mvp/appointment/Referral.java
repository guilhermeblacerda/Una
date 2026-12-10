package com.una.mvp.appointment;

import java.time.LocalDate;

public record Referral(
		long id,
		String slug,
		String specialty,
		String reason,
		String requestedBy,
		LocalDate requestedAt,
		ReferralStage stage,
		String estimatedWait,
		boolean notification
	){
		public boolean isDone(ReferralStage other) {
			return other.ordinal() < stage.ordinal();
		}

		public boolean isCurrent(ReferralStage other) {
			return other == stage;
		}

		Referral withNotification(boolean newNotification) {
			return new Referral(id, slug, specialty, reason, requestedBy, requestedAt, stage, estimatedWait, newNotification);
		}
}

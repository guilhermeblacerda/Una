package com.una.mvp.appointment;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.una.mvp.timeline.TimelineEvent;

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
	) implements TimelineEvent {
		@Override
		public LocalDateTime when() {
			return requestedAt.atStartOfDay();
		}

		public List<ReferralStage> allStages() {
			return List.of(ReferralStage.values());
		}

		public int totalStages() {
			return allStages().size();
		}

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

package com.una.mvp.timeline;

import java.time.LocalDateTime;

public interface TimelineEvent {

	LocalDateTime when();

	default boolean isAhead(LocalDateTime now) {
		return when().isAfter(now);
	}
}

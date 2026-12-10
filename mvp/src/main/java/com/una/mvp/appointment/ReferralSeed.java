package com.una.mvp.appointment;

import java.time.LocalDate;
import java.util.List;

public final class ReferralSeed {

	private ReferralSeed() {}

	public static List<Referral> initial() {
		LocalDate lastVisit = LocalDate.now().minusDays(45);

		return List.of(
				new Referral(1, "cardiologista", "Cardiologista", "Avaliar o coração", "Dra. Ana Lúcia",
						lastVisit, ReferralStage.WAITING, "cerca de 45 dias", true)
		);
	}
}

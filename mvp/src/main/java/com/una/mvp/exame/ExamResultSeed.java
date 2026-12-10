package com.una.mvp.exame;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public final class ExamResultSeed {

	private ExamResultSeed() {}

	public static List<ExamResult> collectedOn(LocalDate collection) {
		LocalDate release = collection.plusDays(2);

		return List.of(
			new ExamResult(
				"hemograma-1",
				"Hemograma completo",
				"Exame de sangue",
				release.atTime(9, 0),
				"UNA-2026-10482",
				List.of(
					new Analise("Hemácias", bd("4.50"), bd("3.80"), bd("5.20"), "milhões/µL", 2),
					new Analise("Hemoglobina", bd("13.2"), bd("12.0"), bd("16.0"), "g/dL", 1),
					new Analise("Hematócrito", bd("39.8"), bd("36.0"), bd("46.0"), "%", 1),
					new Analise("VCM", bd("88.4"), bd("80.0"), bd("100.0"), "fL", 1),
					new Analise("Leucócitos", bd("6200"), bd("4000"), bd("11000"), "/µL", 0),
					new Analise("Plaquetas", bd("250000"), bd("150000"), bd("450000"), "/µL", 0)
				)
			),
			new ExamResult(
				"urina-1",
				"Exame de urina",
				"Exame de urina",
				release.atTime(10, 0),
				"UNA-2026-10483",
				List.of(
					new Analise("Densidade", bd("1.020"), bd("1.005"), bd("1.030"), "", 0),
					new Analise("pH", bd("6.0"), bd("5.0"), bd("7.0"), "", 0)
				)
			)
		);
	}

	private static BigDecimal bd(String valor) {
		return new BigDecimal(valor);
	}
}

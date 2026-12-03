package com.una.mvp.notice;

import java.time.LocalDate;
import java.util.List;

public class NoticeSeed {
	public NoticeSeed() {}
	
	public static List<Notice> initial(){
		LocalDate today = LocalDate.now();
		return List.of(
				new Notice(NoticeType.APPOINTMENT, "Sua consulta é amanhã",
						"Clínico geral, sexta-feira (20/11), às 8h30. Toque para confirmar.",
						today.atTime(9, 0), "/consultas"
				),
				new Notice(NoticeType.REFERRAL, "Seu pedido de cardiologista avançou",
						"Agora ele está na etapa 2 de 4: fila de espera",
						today.minusDays(1).atTime(14, 20), "/jornada"
				),
				new Notice(NoticeType.EXAM_RESULT, "Resultado de exame pronto",
						"O resultado do seu exame de sangue já pode ser visto",
						today.minusDays(48).atTime(10, 0), "/jornada"
				),
				new Notice(NoticeType.CAMPAIGN, "Campanha de vacina contra a gripe",
						"Vai até 30 de novembro, em todos os postos",
						today.minusDays(30).atTime(8, 0), "/prevencao"
				)
        );
	}
}

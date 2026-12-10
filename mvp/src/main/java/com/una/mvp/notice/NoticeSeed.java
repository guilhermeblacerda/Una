package com.una.mvp.notice;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.una.mvp.appointment.Appointment;
import com.una.mvp.appointment.AppointmentStatus;
import com.una.mvp.format.DateLabels;

public class NoticeSeed {
	public NoticeSeed() {}
	
	public static List<Notice> initial(Optional<Appointment> nextAppointment, DateLabels dateLabels){
		LocalDate today = LocalDate.now();
		List<Notice> notices = new ArrayList<>();
		nextAppointment.ifPresent(a -> notices.add(appointmentNotice(a, today, dateLabels)));
		notices.addAll(List.of(
				new Notice(NoticeType.REFERRAL, "Seu pedido de cardiologista avançou",
						"Agora ele está na etapa 2 de 4: fila de espera",
						today.minusDays(1).atTime(14, 20), "/consultas/fila#encaminhamento-cardiologista"
				),
				new Notice(NoticeType.EXAM_RESULT, "Resultado de exame pronto",
						"O resultado do seu exame de sangue já pode ser visto",
						today.minusDays(48).atTime(10, 0), "/jornada"
				),
				new Notice(NoticeType.CAMPAIGN, "Campanha de vacina contra a gripe",
						"Vai até 30 de novembro, em todos os postos",
						today.minusDays(30).atTime(8, 0), "/prevencao"
				)
		));
		return notices;
	}

	private static Notice appointmentNotice(Appointment a, LocalDate today, DateLabels dateLabels) {
		LocalDate day = a.dateTime().toLocalDate();
		String title = day.equals(today) ? "Sua consulta é hoje"
				: day.equals(today.plusDays(1)) ? "Sua consulta é amanhã"
				: "Sua consulta está chegando";
		String description = a.specialty() + ", " + dateLabels.weekdayAndDay(a.dateTime())
				+ ", às " + dateLabels.time(a.dateTime()) + "."
				+ (a.status() == AppointmentStatus.SCHEDULED ? " Toque para confirmar." : "");
		return new Notice(NoticeType.APPOINTMENT, title, description,
				today.atTime(9, 0), "/consultas#consulta-" + a.id());
	}
}

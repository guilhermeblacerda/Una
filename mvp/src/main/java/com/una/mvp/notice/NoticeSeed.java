package com.una.mvp.notice;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.una.mvp.appointment.Appointment;
import com.una.mvp.appointment.AppointmentStatus;
import com.una.mvp.appointment.Referral;
import com.una.mvp.exame.ExamResult;
import com.una.mvp.format.DateLabels;

public class NoticeSeed {
	public NoticeSeed() {}
	
	public static List<Notice> initial(Optional<Appointment> nextAppointment, List<Referral> referrals,
			List<Appointment> collections, DateLabels dateLabels){
		LocalDate today = LocalDate.now();
		List<Notice> notices = new ArrayList<>();
		nextAppointment.ifPresent(a -> notices.add(appointmentNotice(a, today, dateLabels)));
		referrals.forEach(r -> notices.add(referralNotice(r, today)));
		collections.forEach(c -> notices.add(examResultNotice(c.examResults())));
		notices.add(new Notice(NoticeType.CAMPAIGN, "Campanha de vacina contra a gripe",
				"Vai até 30 de novembro, em todos os postos",
				today.minusDays(30).atTime(8, 0), "/prevencao"));
		return notices;
	}

	private static Notice referralNotice(Referral r, LocalDate today) {
		String title = "Seu pedido de " + r.specialty().toLowerCase() + " avançou";
		String description = "Agora ele está na etapa " + r.stage().getNumber() + " de " + r.totalStages()
				+ ": " + r.stage().getTitle().toLowerCase();
		return new Notice(NoticeType.REFERRAL, title, description,
				today.minusDays(1).atTime(14, 20), "/consultas/fila#encaminhamento-" + r.slug());
	}

	private static Notice examResultNotice(List<ExamResult> results) {
		LocalDateTime releasedAt = results.stream()
				.map(ExamResult::liberacao)
				.max(LocalDateTime::compareTo)
				.orElseThrow();

		if (results.size() == 1) {
			ExamResult result = results.getFirst();
			return new Notice(NoticeType.EXAM_RESULT, "Resultado de exame pronto",
					"O resultado do seu " + result.titulo().toLowerCase() + " já pode ser visto",
					releasedAt, "/exames/" + result.id());
		}

		List<String> titles = results.stream().map(ExamResult::titulo).toList();
		String names = String.join(", ", titles.subList(0, titles.size() - 1)) + " e " + titles.getLast();
		return new Notice(NoticeType.EXAM_RESULT, "Resultados de exame prontos",
				names + " já podem ser vistos",
				releasedAt, "/jornada?filtro=exames");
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

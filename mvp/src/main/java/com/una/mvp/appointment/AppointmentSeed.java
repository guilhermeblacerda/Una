package com.una.mvp.appointment;

import java.time.LocalDate;
import java.util.List;

public final class AppointmentSeed {

    private AppointmentSeed() {}

    private static final HealthUnit USF_CASA_AMARELA =
    		new HealthUnit("USF Casa Amarela", "Rua das Mangueiras, 120 · Casa Amarela");
    private static final HealthUnit POLICLINICA_CENTRO =
    		new HealthUnit("Policlínica Centro", "Rua do Sol, 45 · Boa Vista");

    public static List<Appointment> initial() {
    	LocalDate today = LocalDate.now();
    	LocalDate lastVisit = today.minusDays(45);

    	return List.of(
    			new Appointment(AppointmentType.CONSULTATION, "Clínico geral", "Dra. Ana Lúcia",
    					today.plusDays(3).atTime(8, 30), USF_CASA_AMARELA,
    					AppointmentStatus.SCHEDULED,
    					List.of("Leve documento com foto e o cartão do SUS.",
    							"Leve a lista ou as caixas dos remédios que você toma.",
    							"Leve o resultado do seu exame de sangue."),
    					false, null),
    			new Appointment(AppointmentType.EXAM, "Coleta de sangue", "Laboratório",
    					today.plusDays(8).atTime(7, 0), POLICLINICA_CENTRO,
    					AppointmentStatus.CONFIRMED,
    					List.of("Fique 8 horas sem comer antes do exame.",
    							"Pode beber água normalmente.",
    							"Leve o pedido do exame."),
    					false, null),
    			new Appointment(AppointmentType.CONSULTATION, "Oftalmologista", "Dr. Paulo Mendes",
    					today.plusDays(18).atTime(10, 0), POLICLINICA_CENTRO,
    					AppointmentStatus.SCHEDULED,
    					List.of("Vá com um acompanhante: o colírio do exame deixa a vista embaçada por algumas horas.",
    							"Leve seus óculos, se usar."),
    					true, null),
    			new Appointment(AppointmentType.CONSULTATION, "Clínico geral", "Dra. Ana Lúcia",
    					lastVisit.atTime(8, 30), USF_CASA_AMARELA,
    					AppointmentStatus.COMPLETED, List.of(), false,
    					new Prescription(lastVisit,
    							List.of(
    									new Medication("Losartana potássica", "50 mg", "Comprimido",
    											"Tomar 1 comprimido ao dia, no mesmo horário.",
    											"Uso contínuo", "30 comprimidos", "Oral"),
    									new Medication("Colecalciferol (vitamina D)", "1.000 UI", "Cápsula",
    											"Tomar 1 cápsula ao dia, conforme a orientação médica.",
    											"90 dias", "90 cápsulas", "Oral")
    									)
    					)
    			),
    			new Appointment(AppointmentType.CONSULTATION, "Dentista", "Dr. Rafael Costa",
    					today.minusDays(80).atTime(14, 0), USF_CASA_AMARELA,
    					AppointmentStatus.CANCELED, List.of(), false, null)
    			);
    }
}

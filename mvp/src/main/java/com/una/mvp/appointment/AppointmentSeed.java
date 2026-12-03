package com.una.mvp.appointment;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public final class AppointmentSeed {

    private AppointmentSeed() {}
    
    private static final List<Appointment> INITIAL = 
    	List.of(
    			new Appointment("Clínico geral", "Dra. Ana Costa",
    					LocalDateTime.of(2026, 11, 20, 8, 30), "UBS Boa Vista",
    					AppointmentStatus.COMPLETED,
    					new Prescription(LocalDate.of(2026, 11, 20),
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
    			new Appointment("Odontologia", "Dra. Ana Lima",
    					LocalDateTime.of(2026, 12, 15, 14, 30), "Policlínica Lessa de Andrade",
    					AppointmentStatus.SCHEDULED, null)
    			);
    
    public static List<Appointment> initial(){
    	return INITIAL;
    }
}

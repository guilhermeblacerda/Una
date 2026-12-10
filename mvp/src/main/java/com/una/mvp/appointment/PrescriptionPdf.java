package com.una.mvp.appointment;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Locale;

import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import com.una.mvp.format.DateLabels;

@Component
public class PrescriptionPdf {
	private final TemplateEngine templates;
	private final DateLabels dateLabels;

	public PrescriptionPdf(TemplateEngine templates, DateLabels dateLabels) {
		this.templates = templates;
		this.dateLabels = dateLabels;
	}

	public byte[] render(Appointment appointment, String patientName) throws IOException {
		Context context = new Context(Locale.of("pt", "BR"));
		context.setVariable("appointment", appointment);
		context.setVariable("patientName", patientName);
		context.setVariable("dates", dateLabels);
		String html = templates.process("receita-pdf", context);

		ByteArrayOutputStream out = new ByteArrayOutputStream();
		PdfRendererBuilder builder = new PdfRendererBuilder();
		builder.useFastMode();
		builder.withHtmlContent(html, null);
		builder.toStream(out);
		builder.run();
		return out.toByteArray();
	}
}

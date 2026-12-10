package com.una.mvp.acessibilidade;

import java.util.Set;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

/**
 * Preferências de leitura e cores do usuário (tamanho do texto, alto contraste
 * e perfil de daltonismo). Ficam guardadas na sessão, como os dados do perfil.
 */
@Component
@SessionScope
public class AcessibilidadeSession {

	public static final Set<String> TEXTOS = Set.of("padrao", "grande", "extra");
	public static final Set<String> PALETAS = Set.of("padrao", "protanopia", "deuteranopia", "tritanopia");

	private String texto = "padrao";
	private boolean altoContraste = false;
	private String daltonismo = "padrao";

	public String getTexto() { return texto; }
	public void setTexto(String texto) {
		this.texto = TEXTOS.contains(texto) ? texto : "padrao";
	}

	public boolean isAltoContraste() { return altoContraste; }
	public void setAltoContraste(boolean altoContraste) { this.altoContraste = altoContraste; }

	public String getDaltonismo() { return daltonismo; }
	public void setDaltonismo(String daltonismo) {
		this.daltonismo = PALETAS.contains(daltonismo) ? daltonismo : "padrao";
	}

	/** Classes aplicadas no &lt;html&gt; de todas as páginas (ver fragments/head.html). */
	public String getClassesCss() {
		StringBuilder css = new StringBuilder();
		if (!"padrao".equals(texto)) css.append("texto-").append(texto).append(' ');
		if (altoContraste) css.append("alto-contraste ");
		if (!"padrao".equals(daltonismo)) css.append("paleta-").append(daltonismo);
		return css.toString().trim();
	}
}
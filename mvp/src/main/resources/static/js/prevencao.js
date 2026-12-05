(() => {
  "use strict";

  const form = document.getElementById("form-lembrete");
  const aviso = document.getElementById("aviso-form");
  const csrfInput = form?.querySelector('input[name="_csrf"]');
  const csrf = {
    token: document.querySelector('meta[name="_csrf"]')?.content ?? csrfInput?.value,
    header: document.querySelector('meta[name="_csrf_header"]')?.content ?? "X-CSRF-TOKEN",
  };

  const mostrar = (msg, tipo, linkUrl) => {
    aviso.className = `reminder__status reminder__status--${tipo}`;
    aviso.textContent = msg;
    if (linkUrl) {
      const a = document.createElement("a");
      a.href = linkUrl;
      a.textContent = "Ver em Avisos";
      aviso.append(" ", a);
    }
  };

  const incrementarContador = () => {
    const link = document.querySelector('.header__action[href$="/avisos"]');
    if (!link) return;
    let badge = link.querySelector(".header__badge");
    if (!badge) {
      badge = document.createElement("span");
      badge.className = "header__badge";
      badge.append(document.createElement("strong"));
      link.append(badge);
    }
    const strong = badge.querySelector("strong");
    strong.textContent = (parseInt(strong.textContent, 10) || 0) + 1;
  };

  form?.addEventListener("submit", async (e) => {
    e.preventDefault();

    const dados = new FormData(form);
    const payload = {
      vacina: dados.get("vacina"),
      data: dados.get("data"),
      antecedencia: dados.get("antecedencia"),
    };

    if (!payload.data) {
      mostrar("Escolha a data planejada da vacinação.", "error");
      return;
    }

    const botao = form.querySelector('button[type="submit"]');
    botao.disabled = true;

    try {
      const headers = { "Content-Type": "application/json" };
      if (csrf.token && csrf.header) headers[csrf.header] = csrf.token; // Spring Security

      const resp = await fetch(form.dataset.url, {
        method: "POST",
        headers,
        body: JSON.stringify(payload),
      });

      if (!resp.ok) throw new Error(await resp.text());

      incrementarContador();
      mostrar("Lembrete salvo nos seus avisos.", "ok", form.dataset.avisosUrl);
    } catch (err) {
      mostrar(err.message || "Não foi possível salvar o lembrete. Tente de novo.", "error");
    } finally {
      botao.disabled = false;
    }
  });
})();
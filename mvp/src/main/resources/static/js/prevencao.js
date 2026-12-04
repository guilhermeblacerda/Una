(() => {
  "use strict";

  // ---- Diálogo de dúvidas ----
  const dialogo = document.getElementById("dialogo-duvidas");
  document.getElementById("btn-duvidas")?.addEventListener("click", () => dialogo.showModal());

  // ---- Lembrete de vacina ----
  const form = document.getElementById("form-lembrete");
  const aviso = document.getElementById("aviso-form");
  const csrf = {
    token: document.querySelector('meta[name="_csrf"]')?.content,
    header: document.querySelector('meta[name="_csrf_header"]')?.content,
  };

  const mostrar = (msg, tipo) => {
    aviso.textContent = msg;
    aviso.className = `prevention__status prevention__status--${tipo}`;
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

      const resp = await fetch("/prevencao/lembretes", {
        method: "POST",
        headers,
        body: JSON.stringify(payload),
      });

      if (!resp.ok) throw new Error(await resp.text());
      mostrar("Lembrete salvo. Você receberá o aviso no UNA.", "ok");
    } catch (err) {
      mostrar(err.message || "Não foi possível salvar o lembrete. Tente de novo.", "error");
    } finally {
      botao.disabled = false;
    }
  });
})();
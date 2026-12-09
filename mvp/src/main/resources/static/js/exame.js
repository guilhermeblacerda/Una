(function () {
  'use strict';

  const toast = document.getElementById('toast');
  let toastTimer;

  function avisar(mensagem) {
    toast.textContent = mensagem;
    toast.hidden = false;
    clearTimeout(toastTimer);
    toastTimer = setTimeout(() => (toast.hidden = true), 3000);
  }

  /* ---------- Ouvir: leitura do resultado em voz alta ---------- */
  const btnOuvir = document.getElementById('btnOuvir');
  const rotuloOuvir = btnOuvir.querySelector('span');

  function parar() {
    window.speechSynthesis.cancel();
    btnOuvir.setAttribute('aria-pressed', 'false');
    rotuloOuvir.textContent = 'Ouvir';
  }

  btnOuvir.addEventListener('click', () => {
    if (!('speechSynthesis' in window)) {
      avisar('Seu navegador não oferece leitura em voz alta.');
      return;
    }
    if (btnOuvir.getAttribute('aria-pressed') === 'true') {
      parar();
      return;
    }
    const fala = new SpeechSynthesisUtterance(btnOuvir.dataset.texto);
    fala.lang = 'pt-BR';
    fala.rate = 0.95;
    fala.onend = fala.onerror = parar;
    window.speechSynthesis.speak(fala);
    btnOuvir.setAttribute('aria-pressed', 'true');
    rotuloOuvir.textContent = 'Parar';
  });

  window.addEventListener('beforeunload', () => window.speechSynthesis && window.speechSynthesis.cancel());

  /* ---------- Baixar laudo em PDF (usa a impressão do navegador) ---------- */
  document.getElementById('btnPdf').addEventListener('click', () => {
    avisar('Na janela de impressão, escolha "Salvar como PDF".');
    setTimeout(() => window.print(), 600);
  });

  /* ---------- Letras e cores: alterna tamanho da fonte e contraste ---------- */
  const estados = ['', 'fonte-grande', 'fonte-grande alto-contraste'];
  let indice = 0;
  try { indice = Number(localStorage.getItem('una-acessibilidade')) || 0; } catch (e) {}

  function aplicar() {
    document.body.classList.remove('fonte-grande', 'alto-contraste');
    estados[indice].split(' ').filter(Boolean).forEach(c => document.body.classList.add(c));
  }
  aplicar();

  document.getElementById('btnFonte').addEventListener('click', () => {
    indice = (indice + 1) % estados.length;
    aplicar();
    try { localStorage.setItem('una-acessibilidade', indice); } catch (e) {}
    avisar(['Letras padrão', 'Letras maiores', 'Letras maiores e alto contraste'][indice]);
  });
})();
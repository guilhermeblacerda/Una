(() => {
  const form = document.getElementById('formLogin');
  const email = document.getElementById('email');
  const senha = document.getElementById('senha');
  const consent = document.getElementById('consentimento');
  const erro = document.getElementById('erro');
  const btnEntrar = document.getElementById('btnEntrar');

  /* Aumentar letra (lembra a escolha) */
  const btnFonte = document.getElementById('btnFonte');
  const aplicarFonte = (grande) => {
    document.body.classList.toggle('fonte-grande', grande);
    btnFonte.setAttribute('aria-pressed', grande);
    btnFonte.querySelector('strong').textContent = grande ? 'Diminuir letra' : 'Aumentar letra';
  };
  aplicarFonte(localStorage.getItem('una-fonte') === '1');
  btnFonte.addEventListener('click', () => {
    const grande = !document.body.classList.contains('fonte-grande');
    localStorage.setItem('una-fonte', grande ? '1' : '0');
    aplicarFonte(grande);
  });

  /* Mostrar / ocultar senha */
  const btnMostrar = document.getElementById('btnMostrar');
  const txtMostrar = document.getElementById('txtMostrar');
  btnMostrar.addEventListener('click', () => {
    const visivel = senha.type === 'text';
    senha.type = visivel ? 'password' : 'text';
    txtMostrar.textContent = visivel ? 'mostrar' : 'ocultar';
    btnMostrar.setAttribute('aria-label', visivel ? 'Mostrar senha' : 'Ocultar senha');
  });

  /* "O que isso quer dizer?" */
  const btnAjuda = document.getElementById('btnAjuda');
  const ajuda = document.getElementById('ajuda');
  btnAjuda.addEventListener('click', () => {
    ajuda.hidden = !ajuda.hidden;
    btnAjuda.setAttribute('aria-expanded', String(!ajuda.hidden));
  });

  /* Validação antes de enviar. Se estiver tudo certo, o formulário
     segue o envio normal para o Spring Security (POST /login). */
  form.addEventListener('submit', (e) => {
    erro.hidden = true;
    document.querySelectorAll('.invalido').forEach(el => el.classList.remove('invalido'));

    let msg = null, alvo = null, caixa = null;
    if (!email.value.trim())   { msg = 'Digite seu e-mail.'; alvo = email;   caixa = email.closest('.campo'); }
    else if (!senha.value)     { msg = 'Digite sua senha.';  alvo = senha;   caixa = senha.closest('.campo'); }
    else if (!consent.checked) { msg = 'Marque a caixa de concordância para continuar.'; alvo = consent; caixa = consent.closest('.consentimento'); }

    if (msg) {
      e.preventDefault();
      caixa.classList.add('invalido');
      alvo.focus();
      erro.textContent = msg;
      erro.hidden = false;
      return;
    }
    btnEntrar.textContent = 'Entrando...';
  });
})();
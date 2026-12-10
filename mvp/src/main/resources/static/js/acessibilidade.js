(() => {
  const form = document.getElementById('formAcessibilidade');
  if (!form) return;

  const preview = document.getElementById('preview');
  const resumoLeitura = document.getElementById('resumoLeitura');
  const resumoCores = document.getElementById('resumoCores');
  const contraste = document.getElementById('contraste');

  const NOMES_TEXTO = { padrao: 'Texto padrão', grande: 'Texto grande', extra: 'Texto extra grande' };
  const NOMES_PALETA = { padrao: 'Padrão', protanopia: 'Protanopia', deuteranopia: 'Deuteranopia', tritanopia: 'Tritanopia' };
  const PALETAS = Object.keys(NOMES_PALETA).map(p => 'paleta-' + p);

  const valor = (nome) => form.querySelector(`input[name="${nome}"]:checked`)?.value || 'padrao';

  // Atualiza só a prévia; a página inteira muda depois de salvar.
  const atualizarPrevia = () => {
    const texto = valor('texto');
    const paleta = valor('daltonismo');
    const alto = contraste.checked;

    preview.classList.remove('preview--grande', 'preview--extra', 'preview--contraste', ...PALETAS);
    if (texto !== 'padrao') preview.classList.add('preview--' + texto);
    if (alto) preview.classList.add('preview--contraste');
    preview.classList.add('paleta-' + paleta);

    resumoLeitura.textContent = `${NOMES_TEXTO[texto]} · Contraste ${alto ? 'alto' : 'padrão'}`;
    resumoCores.textContent = `Perfil de cores: ${NOMES_PALETA[paleta]}`;
  };

  form.addEventListener('change', atualizarPrevia);

  // Restaurar padrão: volta o formulário ao padrão (aplica ao salvar)
  document.getElementById('btnRestaurar').addEventListener('click', () => {
    form.querySelector('input[name="texto"][value="padrao"]').checked = true;
    form.querySelector('input[name="daltonismo"][value="padrao"]').checked = true;
    contraste.checked = false;
    atualizarPrevia();
  });

  atualizarPrevia();
})();
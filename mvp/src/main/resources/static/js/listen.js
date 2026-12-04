document.querySelectorAll('[data-listen-button]').forEach(button => {
	const label = button.querySelector('strong');

	if (!('speechSynthesis' in window)) {
		button.hidden = true;
		return;
	}

	const setSpeaking = (speaking) => {
		button.setAttribute('aria-pressed', speaking);
		label.textContent = speaking ? 'Parar' : 'Ouvir';
	};

	const toText = (el) => el.innerText
		.split('\n')
		.map(line => line.trim())
		.filter(Boolean)
		.join('. ') + '.';

	button.addEventListener('click', () => {
		if (speechSynthesis.speaking) {
			speechSynthesis.cancel();
			setSpeaking(false);
			return;
		}

		const parts = [...document.querySelectorAll('[data-listen]')].map(toText);
		if (parts.length === 0) return;

		parts.forEach((text, i) => {
			const utterance = new SpeechSynthesisUtterance(text);
			utterance.lang = 'pt-BR';
			utterance.rate = 0.95;
			if (i === parts.length - 1) utterance.onend = () => setSpeaking(false);
			speechSynthesis.speak(utterance);
		});
		setSpeaking(true);
	});

	window.addEventListener('pagehide', () => speechSynthesis.cancel());
});

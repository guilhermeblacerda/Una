document.querySelectorAll('.appointment__notify form').forEach(form => {
	form.addEventListener('submit', async (event) => {
		event.preventDefault();

		const button = form.querySelector('.switch');
		const label = button.querySelector('.switch__label');
		const input = form.querySelector('input[name="on"]');

		const render = (on) => {
			button.classList.toggle('switch--on', on);
			button.setAttribute('aria-checked', on);
			label.textContent = on ? 'Ligado' : 'Desligado';
		};

		const wanted = !button.classList.contains('switch--on');
		input.value = wanted;
		render(wanted);
		button.disabled = true;

		try{
			const response = await fetch(form.action, {
				method: 'POST',
				body: new FormData(form),
				headers: {'Accept': 'application/json'}
			});
			if(!response.ok || response.redirected) throw new Error(response.status);
		}catch (error){
			form.submit();
		}finally{
			button.disabled = false;
		}
	});
});

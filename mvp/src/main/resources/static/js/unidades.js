document.querySelectorAll('.unit-card [aria-haspopup="dialog"]').forEach(button => {
	const dialog = document.getElementById(button.getAttribute('aria-controls'));
	button.addEventListener('click', () => dialog.showModal());
});

const locateButton = document.querySelector('[data-locate]');

if (locateButton && 'geolocation' in navigator) {
	const form = locateButton.closest('form');
	const status = form.querySelector('[data-locate-status]');
	const latitude = form.querySelector('[data-location-lat]');
	const longitude = form.querySelector('[data-location-lng]');
	const search = form.querySelector('.unit-search__row [type="submit"]');

	locateButton.hidden = false;
	locateButton.addEventListener('click', () => {
		locateButton.disabled = true;
		status.textContent = 'Procurando sua localização…';

		navigator.geolocation.getCurrentPosition(position => {
			latitude.value = position.coords.latitude.toFixed(5);
			longitude.value = position.coords.longitude.toFixed(5);
			latitude.disabled = false;
			longitude.disabled = false;
			status.textContent = 'Pronto. Mostrando as unidades perto de onde você está.';
			form.requestSubmit(search);
		}, () => {
			locateButton.disabled = false;
			status.textContent = 'Não foi possível usar sua localização. Busque pelo bairro.';
		}, { enableHighAccuracy: false, timeout: 10000, maximumAge: 300000 });
	});
}

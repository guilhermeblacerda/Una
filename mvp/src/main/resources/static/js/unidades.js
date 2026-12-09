document.querySelectorAll('.unit-card [aria-haspopup="dialog"]').forEach(button => {
	const dialog = document.getElementById(button.getAttribute('aria-controls'));
	button.addEventListener('click', () => dialog.showModal());
});

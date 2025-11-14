
function applyTheme(theme) {
  document.body.classList.remove('theme-light', 'theme-dark', 'theme-pastel');
  document.body.classList.add(`theme-${theme}`);

  switch (theme) {
    case 'light':
      document.body.style.background =
        'linear-gradient(to bottom right, #f9fafb, #e5e7eb)';
      break;
    case 'dark':
      document.body.style.background =
        'linear-gradient(to bottom right, #1f2937, #111827)';
      break;
    default:
      document.body.style.background =
        'linear-gradient(to bottom right, #ede9fe, #f5d0fe, #ffe4e6)';
  }
}


document.addEventListener('DOMContentLoaded', () => {
  const savedTheme = localStorage.getItem('journalTheme') || 'pastel';
  applyTheme(savedTheme);
});

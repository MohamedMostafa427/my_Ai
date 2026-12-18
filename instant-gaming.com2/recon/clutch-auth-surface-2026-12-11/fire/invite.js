(() => {
  const root = document.getElementById('invite');
  if (!root) return;
  const input = document.getElementById('code');
  const status = document.getElementById('invite-status');
  const download = document.getElementById('download');
  const fromHash = decodeURIComponent((location.hash || '').slice(1)).trim();
  if (fromHash) {
    input.value = fromHash;
    history.replaceState(null, '', location.pathname);
  }
  const call = (path, body) => fetch(path, { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(body), credentials: 'omit', referrerPolicy: 'no-referrer' });
  const show = (msg, cls) => { status.textContent = msg; status.className = 'status ' + cls; };
  document.getElementById('invite-form').addEventListener('submit', async (e) => {
    e.preventDefault();
    download.classList.add('hidden');
    try {
      const res = await call('/v1/invitations/check', { code: input.value });
      if (!res.ok) return show(root.dataset.error, 'error');
      const data = await res.json();
      if (!data.valid) return show(root.dataset.invalid, 'error');
      show(data.email_bound ? `${root.dataset.valid} ${root.dataset.bound}` : root.dataset.valid, 'ok');
      download.classList.remove('hidden');
    } catch {
      show(root.dataset.error, 'error');
    }
  });
  download.addEventListener('click', async () => {
    download.disabled = true;
    try {
      const res = await call('/v1/invitations/download', { code: input.value });
      if (!res.ok) return show(root.dataset.error, 'error');
      const data = await res.json();
      if (typeof data.url === 'string' && /^https:\/\//.test(data.url)) location.assign(data.url);
      else show(root.dataset.error, 'error');
    } catch {
      show(root.dataset.error, 'error');
    } finally {
      download.disabled = false;
    }
  });
})();

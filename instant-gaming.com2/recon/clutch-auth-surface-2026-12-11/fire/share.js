(() => {
  const root = document.getElementById('share');
  if (!root) return;
  const token = root.dataset.token;
  const base = `/v1/shares/${encodeURIComponent(token)}`;
  const post = (path, body) => fetch(base + path, { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(body), credentials: 'omit' });
  const player = document.getElementById('player');
  let viewed = false;
  let watched = 0;
  let last = 0;
  player.addEventListener('timeupdate', () => {
    const t = player.currentTime;
    if (t > last && t - last < 1.5) watched += t - last;
    last = t;
    if (!viewed && (watched >= 3 || (player.duration && watched >= player.duration * 0.5))) {
      viewed = true;
      post('/events', { type: 'view' }).catch(() => {});
    }
  });
  const codes = { 1: 'aborted', 2: 'network', 3: 'decode', 4: 'src_not_supported' };
  player.addEventListener('error', () => {
    const code = codes[player.error && player.error.code] || 'unknown';
    post('/events', { type: 'error', code }).catch(() => {});
  });
  const form = document.getElementById('report');
  const status = document.getElementById('report-status');
  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    const button = form.querySelector('button');
    button.disabled = true;
    try {
      const reason = form.reason.value.trim();
      const res = await post('/reports', reason ? { category: form.category.value, reason } : { category: form.category.value });
      status.textContent = res.ok ? root.dataset.sent : root.dataset.failed;
      status.className = res.ok ? 'status ok' : 'status error';
    } catch {
      status.textContent = root.dataset.failed;
      status.className = 'status error';
    } finally {
      button.disabled = false;
    }
  });
})();

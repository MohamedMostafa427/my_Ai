# Runsheet — support reply attachment: server-side type/content enforcement

**Lead:** customer support reply `sendReply` (ticket thread) uploads `attachment` via multipart with **no client-side type
check** (only a 10 MB size gate). Server is the sole type/content gate — **never tested** (see upload-surface-map memory;
prior disk note "server-side attachment type/content enforcement was never tested"). accept attr on the input = `image/jpeg,image/png`
(advisory only). Source: `ig-igv2-js-en-supportThread.js` `sendReply()` (~L1743).

**STATUS 2026-12-16 — FIRED → BLOCKED at staff boundary, NO finding.** SVG+script upload = CF edge-WAF 403; server validates images (dropped 1×1 PNG, accepted 64×64, preserved filename); customer view shows only "+1 added file" (no URL); 6 self-serve paths all 404 → attachment consumed only in the staff ACP (401-gated, out of reach). Markdown link scheme https/#-only (javascript:/data: refuted). See `evidence/support-attachment-2026-12-16/RESULTS.md`. Original staging below.

**Reachable now:** authed session (uid 33307873) with open ticket **13913309**.
**Ceiling IF it lands:** stored file served inline same-origin & executable (SVG/HTML) → a **support agent** viewing the
attachment in the staff ACP executes it = **customer→staff stored XSS** (High). Honest prior: likely hardened
(avatars re-encode to JPG; static assets serve `content-disposition:attachment` + CSP `default-src 'none'`), so expect
download-only / re-encoded → Low/Info. Cheap to settle.

## Exact client contract (from source)
`POST /en/support/13913309/` multipart: `attachment=<file>`, `process=supportThread`, `action2=sendReply`,
`post=<text>`, `type=<supportThread.type>`, `thread_id=<supportThread.thread_id>`, `usid=<getUsid()>`.
Response `{success, message:{...rendered...}}` — the rendered message carries the stored attachment URL.

## Floor
- Benign marker ONLY (`console.log` canary / DOM text marker). NEVER `alert`/`confirm`/`prompt`, no exfil, no cred theft.
- Own ticket, minimal volume (1–2 replies max). Keep post text neutral.
- Operator-fires each rung. Stop at the oracle.

## Rung 1 — SVG type-enforcement + serving probe (operator fires)
Upload an SVG with a benign canary as the `attachment` (filename `igtest.svg`, type `image/svg+xml`), neutral post text.
```js
// fire in the ticket page console, D-session, operator-approved
(async () => {
  const st = window.supportThread;
  const svg = '<svg xmlns="http://www.w3.org/2000/svg" width="10" height="10"><text x="0" y="8">igc</text>'
            + '<script>console.log("IG-SVG-CANARY-"+document.domain)<\/script></svg>';
  const file = new File([svg], 'igtest.svg', {type:'image/svg+xml'});
  const fd = new FormData();
  fd.append('attachment', file, file.name);
  fd.append('process','supportThread'); fd.append('action2','sendReply');
  fd.append('post','Attachment handling test.'); fd.append('type', st.type);
  fd.append('thread_id', st.thread_id);
  fd.append('usid', (document.querySelector('input[name=usid]')||{}).value || '');
  const r = await fetch(location.pathname, {method:'POST', credentials:'include', body:fd});
  const j = await r.json().catch(()=>null);
  window.__att = {status:r.status, success:j&&j.success, err:j&&j.error, msg:j&&j.message};
  return 'done '+r.status;
})()
```
Then read `window.__att` (safe) + the network log; extract the stored attachment URL from the rendered `message`.

### Oracle (rung 1)
- `success:false` / rejected for non-image → **type enforced** (SVG-XSS refuted). → rung 1b (polyglot).
- Accepted → fetch the stored attachment URL and read response headers:
  - `Content-Type: image/jpeg` (re-encoded, our SVG gone) → **refuted** (sanitized).
  - `Content-Disposition: attachment` and/or CSP `default-src 'none'` and/or served off gaming-cdn as a download → **download-only, XSS dead → Low/Info.**
  - Served **inline**, `Content-Type: image/svg+xml`, **same-origin**, no CSP, no `X-Content-Type-Options:nosniff` → **STORED XSS PRIMITIVE** → rung 2.

## Rung 1b — content-sniffing polyglot (only if rung 1 rejected on type)
PNG-magic + appended SVG/HTML, filename `igtest.png`, type `image/png`. Tests server trusting ext/content-type over real
bytes + whether served sniffable. Same oracle.

## Rung 2 — confirm execution (only if served inline executable)
Open the stored attachment URL same-origin (own session) → confirm the canary fires (`console.log`), proving the stored
primitive. Impact argument (staff-view) documented, NOT fired at staff. Then STOP and validate.

## Write-back
Disposition + evidence → `evidence/support-attachment-2026-12-16/`, hunt-memory, MEMORY.md, and
[[upload-surface-map-2026-12-16]] (flip `#ig-attachment` from HELD to its result).

# Runsheet — gaming-cdn.com surface hunt (NET-NEW asset)

**Date:** 2026-12-16  ·  **Host:** gaming-cdn.com (IN SCOPE — IG-operated CDN, live.json confirmed; VENDOR host → archive support ticket id before any submission, extra-strict no-DoS).
**Source:** desk workflow `wf_b4a11360-686` (5 class-hunters + adversarial Floor-gate; ZERO target traffic).
**Fire model:** OPERATOR-FIRES. Real browser or low-vol curl, single request at a time, pace ≥2.6s, STOP on 429/CF-403. Benign markers only (random 8+ char, never dictionary words); one record proves access; NO enumeration/fan-out/DoS.

## Fingerprint (established, do not re-derive)
Cloudflare-fronted image store; immutable `cache-control: public, max-age=31536000` + HSTS; `vary: Accept-Encoding` only; no `x-powered-by`. STATIC paths = `cf-cache HIT`; the DYNAMIC `/images/marketing/banners/<id>/…` + `/images/news/articles/<id>/cover/…` handlers = `cf-cache BYPASS` + `Set-Cookie ig_pid=<16hex>` (server-side logic per request).

## Coverage note (honest)
> Honest net-new estimate: LOW. gaming-cdn.com is a Cloudflare-fronted static image store, and the structural priors here are harsh — most leads should refute. Realistic expectation is 0-1 genuine finding, and if one lands it almost certainly comes from one of exactly three coin-flip gates, not from the bulk of the battery: P1 (does <WxH> actually resize on the fly? -> if yes, opens the only Critical lane), P2->P3 (is /igr/ a real redirector that reflects an attacker URL? -> the only genuine persistent-HIGH path, given the 1-year immutable TTL), and P6 (is the localized-search path a real reflecting surface ON this host rather than a 301 to www?). Secondary coin-flips with capped ceilings: P7 (sequential banner IDOR -> Medium draft-creative leak), P8 (credentialed CORS -> Low/Med only if a dynamic body varies per ig_pid), P9 (cache-deception BYPASS->HIT).
> 
> Most likely to REFUTE and why: (1) P5 forwarding-header cache-poison — a pure CF image handler normalizes/strips X-Forwarded-* and JPEG/PNG bodies carry no reflection surface; (2) P12 source-maps/T-0009 — the sibling www CF WAF already hit the %2e kill-switch (decodes before matching, 2026-10-18) and an image store ships no sourceMappingURL; (3) P15/P16 autoindex+traversal — gated on P4, and an object-store origin (GCS/S3/R2) has no filesystem to escape and does not autoindex (so P4 is the pivotal recon that likely closes this whole class in one GET); (4) P19 CRLF — CF edge normalizes CR/LF in path segments pre-origin and there is no evidenced header-reflection sink yet (itself gated on P11, which also usually refutes); (5) P13/P14 staging + s1.local — the observed '200 / 0-lines' both ways points to a CF wildcard edge default, not a distinct looser origin; (6) P10 ig_pid — most likely server-authoritative analytics. P17 (SSO avatar SSRF) is the highest ceiling but refutes at the DESK step unless an attacker-influenceable avatar source URL exists, and needs authed + OOB (T3). Ordering runs the cheap safe recon gates (P1/P2/P4) first precisely because each can close an entire downstream lane before any marker probe is fired.

## Ranked probe battery

### [1] P1-img-keystone — KEYSTONE: is dynamic <WxH> an on-the-fly resize processor or a pre-rendered allowlist?
- **tier:** T1-unauth-benign  ·  **class:** image-processor  ·  **expected yield:** coin-flip. 123x45 (~5.5k px) vs smallest observed 400x250 (100k px) = trivial work, zero DoS; single GET at >=2.6s. This is the gate for the whole image-RCE/SSRF lane.
- **impact ceiling:** If dynamic: feeds engine-fingerprint (P18) -> ImageMagick/libvips/GD/thumbor CVE class (ImageTragick RCE / SSRF-via-image / format-read file disclosure), Critical IF an exploitable engine+version is present. If allowlist: lane is nil.
- **probe:**
```
Operator first lifts ONE currently-live banner id B from the rendered www homepage network log (dynamic paths set ig_pid and are cf-cache BYPASS, so the id must be real). Baseline: GET https://gaming-cdn.com/images/marketing/banners/<B>/homepage/en/400x250/homepage-en.jpg (known-allowlisted dim). Then the single confirm probe, ONE never-seen SMALL dim: GET https://gaming-cdn.com/images/marketing/banners/<B>/homepage/en/123x45/homepage-en.jpg  Headers: User-Agent generic, Accept: image/*; no body. Save raw bytes + full headers, then run `identify`/`file` on the saved body.
```
- **oracle:** CONFIRM (dynamic processor present): 200, content-type image/jpeg, cf-cache-status BYPASS/DYNAMIC, and the returned image actually measures 123x45. REFUTE (allowlist, lane closed): 404/400/403 on the non-allowlisted dim, OR 200 whose body is a standard size (silent fallback), OR 200 byte-identical to an existing allowlisted asset (alias, not resize).
- **floor:** SAFE confirm rung: one tiny-dim GET of a live asset, no marker, no mutation. The escalation rungs (engine-fingerprint params, ImageTragick MVG/MSL, format-read, negative/huge/pixel-flood dims) are DoS/RCE and are OPERATOR-APPROVAL-ONLY — explicitly NOT staged here. Stop on 429/CF-403.

### [2] P2-nonimage-recon — Characterize the unprobed non-image endpoints /igr/ /app /affgames/ /axlr/ (headers-only)
- **tier:** T1-unauth-benign  ·  **class:** host-path-recon  ·  **expected yield:** likely-refute (most probable: all 404 / CF default), but it is the sole gate to the only genuine-HIGH path on this host, so it runs early and cheap.
- **impact ceiling:** Recon-only itself; unlocks P3 (cached open-redirect, HIGH) and the SSRF-param rung.
- **probe:**
```
Four GETs, headers-only, ONE at a time (>=2.6s): `curl -s -D - -o /dev/null 'https://gaming-cdn.com/igr/' -H 'User-Agent: Mozilla/5.0'` ; then /app ; /affgames/ ; /axlr/ . Record status, content-type, Location, Content-Length, cf-cache-status for each.
```
- **oracle:** Classify by response: 3xx + Location == redirector (open-redirect candidate -> feeds P3); 200 text/html '<title>Index of' == directory listing (Info); 200 application/json or /app manifest == config surface; 404 / CF default == dead. This is the gate that tells the operator which of /igr//app/affgames/axlr even exist before any param fire.
- **floor:** Pure read-only root GETs, no params, no fan-out across wordlists. Stop on 429/CF-403. Consolidates the recon halves of src-class-1C, src-class-2D, src-class-4B and src-class-5D.

### [3] P3-open-redirect — Open-redirect param reflection on /igr/ (and the ig_pid banner handler), with cached-redirect as escalation
- **tier:** T2-needs-care  ·  **class:** open-redirect-cache  ·  **expected yield:** likely-refute (/igr/ reality unknown and probably not a redirector), BUT if it reflects this is the top-ceiling finding here.
- **impact ceiling:** Reflected open-redirect = Low-Med alone; chains into OAuth redirect_uri abuse / credible *.instant-gaming.com phishing (Med). If the 30x ALSO caches under the 1-year immutable TTL = persistent cached open-redirect served to all users (HIGH).
- **probe:**
```
Only if P2 showed /igr/ is a 3xx/redirector. ONE param per fire, >=2.6s apart, benign external marker: GET https://gaming-cdn.com/igr/?url=https://b4h8c1x5.example.org ; then swap url= for one of redirect / r / to / dest / next / u / target / link (one at a time, NOT a burst). Separately, on the live banner handler: GET https://gaming-cdn.com/images/marketing/banners/<LIVE_ID>/homepage/en/1920x620/homepage-en.jpg?redirect=https://example.com/zzcanary (then ?url= / ?to= one-per-fire). Baseline = same request, no param.
```
- **oracle:** CONFIRM open-redirect: 30x whose Location (or meta-refresh) reflects the attacker host/marker. PARTIAL: reflected redirect but cf-cache-status BYPASS = ordinary (uncached) open-redirect. REFUTE: 200 image/jpeg or baseline-identical body (param ignored), or 30x with a fixed server-chosen instant-gaming.com Location. ESCALATION oracle (rung 2, T3): re-request the winning redirect cookieless and read cf-cache-status: HIT = persistent cached open-redirect.
- **floor:** Benign marker domain (example.org, not attacker infra), strictly one param per fire, no fan-out. Stop and report at PARTIAL if it is a plain uncached redirect. Seeding a cached poison on a LIVE shared key is OPERATOR-APPROVAL-ONLY. Merges src-class 1C + 2D(redirect) + 4B + 5D(redirect). Stop on 429/CF-403.

### [4] P4-storage-fingerprint — Storage-backend fingerprint from origin headers on a known public static object
- **tier:** T1-unauth-benign  ·  **class:** info-exposure-recon  ·  **expected yield:** promising (headers usually leak something). Recon, not a finding on its own.
- **impact ceiling:** Decides whether P15 (autoindex) and P16 (traversal) are even coherent — object store => no FS traversal, no autoindex; nginx => both go live. Report-worthy only if a header leaks the real origin bucket name or an internal path.
- **probe:**
```
GET an already-public product key-art URL from the captured HAR: GET https://gaming-cdn.com/images/products/<id>/<keyart>.jpg  Host: gaming-cdn.com . Inspect ALL response headers, not the body.
```
- **oracle:** CONFIRMS backend: x-goog-generation / x-guploader-uploadid / server: UploadServer => GCS ; x-amz-* / server: AmazonS3 => S3 ; cf-bgj / x-r2-* or R2-shaped ETag => Cloudflare R2 ; accept-ranges: bytes + quoted-hex nginx etag + last-modified only => plain nginx static origin. REFUTE/unobservable: CF strips every origin header and normalises ETag (only cf-cache-status / age / cf-ray / generic etag remain).
- **floor:** One GET of a public asset, headers-only, no fan-out. Stop on 429/CF-403.

### [5] P5-fwd-header-cachepoison — Unkeyed forwarding-header reflected into a cacheable response (dynamic handler on a bogus id, and a static immutable asset)
- **tier:** T2-needs-care  ·  **class:** web-cache-poisoning  ·  **expected yield:** likely-refute. Pure CF image handler: JPG/PNG bodies carry no reflection surface and CF strips/normalises these headers.
- **impact ceiling:** IF a forwarding header is reflected into a Location or a cached body AND the variant caches (1-year immutable TTL): persistent poisoned redirect / content-spoof served to all users for up to a year (HIGH). Realistically nil here.
- **probe:**
```
Random non-dictionary marker q7w2x9k4 (MUST be absent from baseline). Two requests >=2.6s apart. BASELINE: GET https://gaming-cdn.com/images/marketing/banners/99999999/homepage/en/400x250/homepage-en.jpg (bogus id = throwaway cache key). TEST (repeat for ONE header at a time, single-variable): same URL + exactly one of  X-Forwarded-Host: q7w2x9k4.example.org | X-Forwarded-Scheme: q7w2x9k4 | X-Forwarded-Proto: q7w2x9k4 | X-Forwarded-Port: 9q7w2x9k4 | X-Host: q7w2x9k4.example.org | X-Original-URL: /q7w2x9k4 | X-Forwarded-For: 10.0.0.1, q7w2x9k4 . Also run the same 7-header sweep against a static cf-cache-status HIT asset, e.g. /themes/igv2/images/<known-asset>.png.
```
- **oracle:** CONFIRM: literal q7w2x9k4 appears in any TEST response header (above all a Location on a 30x) or in the body bytes, AND is absent from baseline. Cacheability sub-oracle (rung 2): re-request the winning TEST cookieless -> cf-cache-status: HIT with the marker still present = persistent poison. REFUTE: marker absent across all 7 variants on both targets (CF normalises Host / strips X-Forwarded-*), or the dynamic handler stays BYPASS (nothing cacheable).
- **floor:** Reflection-detection runs on bogus id 99999999 so any cached artifact lands on a DEAD key, never a live asset; one header per request. Rung 2 proving storage on a LIVE asset is OPERATOR-APPROVAL-ONLY — prove the primitive on the bogus key first. Merges src-class 1A + 2E. Stop on 429/CF-403.

### [6] P6-localized-search — Localized search paths are a real reflected-search endpoint ON gaming-cdn (not archive misattribution)
- **tier:** T2-needs-care  ·  **class:** host-path-recon  ·  **expected yield:** likely-refute (most probable: 301 to www = known main-site search, not a CDN finding).
- **impact ceiling:** IF it reflects on the CDN host: a whole dynamic/injection surface (reflected-marker -> HTML-injection/XSS on a *.gaming-cdn.com origin, content-type permitting) -> potentially High.
- **probe:**
```
Inert alphanumeric marker only. (1) `curl -s -D - 'https://gaming-cdn.com/en/search/?q=zqxmarker9137' -H 'User-Agent: Mozilla/5.0'` ; (2) one locale twin: `.../fr/rechercher/?q=zqxmarker9137` . Inspect status, content-type, Location, and whether the body contains the literal zqxmarker9137.
```
- **oracle:** CONFIRM dynamic search surface (big escalation): 200 + text/html or application/json AND zqxmarker9137 reflected in the body. REFUTE / misattribution: 404, OR 301/302 Location to www.instant-gaming.com/... (path belongs to the MAIN site; Wayback hit was cross-host noise), OR content-type image/*, OR CF default template with marker absent.
- **floor:** Confirm rung uses an inert marker (no <>, never alert/confirm/prompt). Any HTML/JS-injection escalation is OPERATOR-APPROVAL-ONLY and benign-marker (DOM marker / console.log) even then. drop_if 301 to instant-gaming.com or 404 both locales -> reclassify as a www lead, stop on this host. Stop on 429/CF-403.

### [7] P7-banner-idor — IDOR / single-adjacent-id probe of banner <id> for unpublished/draft campaign creatives
- **tier:** T1-unauth-benign  ·  **class:** access-control  ·  **expected yield:** coin-flip (depends on whether id space is sequential vs opaque hash).
- **impact ceiling:** Pre-disclosure of unannounced campaigns / promos / giveaway creatives (competitive/market-sensitive), Medium at most; rises only if a leaked creative embeds a working unlaunched discount code or partner id. No PII, no code-exec.
- **probe:**
```
Step 1 (no fire): from the homepage network log capture one LIVE banner id B + its 200 (image/jpeg, Content-Length L0, cf-cache BYPASS). Step 2 (the single probe): GET https://gaming-cdn.com/images/marketing/banners/<B+1>/homepage/en/1920x620/homepage-en.jpg  no cookies, no extra headers. Fire exactly ONE adjacent id.
```
- **oracle:** CONFIRM: 200 image/jpeg, cf-cache BYPASS, a REAL distinct creative (Content-Length != the 404/placeholder body, visually a campaign banner) for an id on NO public page/sitemap => pre-launch creative disclosure. REFUTE: 404, generic placeholder equal to the known-missing response, or an id already live/public.
- **floor:** HARD FLOOR: ONE adjacent id proves the pattern — a 200 draft hit means STOP immediately (one record, no enumeration, no fan-out — that is the dump line). News-cover twin is NOT enumerable (unknowable <slug>-cover<hex>). drop_if B+1 is 404/placeholder or id space is a long hash. Stop on 429/CF-403.

### [8] P8-cors-acao — gaming-cdn reflects Origin into ACAO (+ ACAC:true) on a credentialed dynamic response
- **tier:** T2-needs-care  ·  **class:** cors  ·  **expected yield:** coin-flip on reflection; Low/N-A on impact for a public image store.
- **impact ceiling:** On public static images: near-nil (bytes already world-readable). Real ceiling ONLY if a dynamic ig_pid-keyed endpoint returns per-user/per-partner non-public data readable with credentials cross-origin -> Low/Medium.
- **probe:**
```
Two probes (>=2.6s), headers only. (1) static: `curl -s -D - -o /dev/null 'https://gaming-cdn.com/images/products/<knownId>/...jpg' -H 'Origin: https://evil.example'` . (2) credentialed dynamic: `curl -s -D - -o /dev/null 'https://gaming-cdn.com/images/marketing/banners/<id>/homepage/en/700x300/homepage-en.jpg' -H 'Origin: https://evil.example' -H 'Cookie: ig_pid=<operator-own-16hex>'` . Record Access-Control-Allow-Origin, Access-Control-Allow-Credentials, Vary, and whether the dynamic body varies per ig_pid.
```
- **oracle:** CONFIRM: ACAO == https://evil.example (Origin reflected verbatim). Ceiling-relevant CONFIRM: that reflection PLUS Access-Control-Allow-Credentials: true on an endpoint whose body varies per ig_pid/session. REFUTE: no ACAO, or ACAO: * (cannot combine with credentials), or ACAO fixed to an instant-gaming.com origin, AND dynamic body identical regardless of ig_pid.
- **floor:** Pure header observation, 2 GETs. ig_pid used is the operator's OWN session cookie, never another user's. Building a cross-origin PoC page is OPERATOR-APPROVAL-ONLY and must read ONE record then stop. Stop on 429/CF-403.

### [9] P9-cache-deception — Flip the ig_pid BYPASS handler to HIT via path/query cloaking (cache deception)
- **tier:** T2-needs-care  ·  **class:** cache-deception  ·  **expected yield:** coin-flip, leaning refute — CF refuses to cache Set-Cookie responses by default.
- **impact ceiling:** Low-Medium: cached entry is an impression/partner-attribution (ig_pid) response, not a session -> affiliate/impression-attribution fraud or tracking confusion. No PII, no auth, unless the handler leaks something user-specific beyond ig_pid.
- **probe:**
```
Against a BENIGN NON-EXISTENT article id, random marker in path. BASELINE: GET https://gaming-cdn.com/images/news/articles/99999999/cover/400x250/z3f8p1m6-coverdeadbeef.jpg (expect BYPASS + Set-Cookie ig_pid). CLOAK VARIANTS, single-variable, one per request, >=2.6s, each issued TWICE to test HIT-on-repeat: (a) .../z3f8p1m6-coverdeadbeef.jpg/n5v9t2r7.css ; (b) .../z3f8p1m6-coverdeadbeef.jpg%3Fn5v9t2r7.css ; (c) .../z3f8p1m6-coverdeadbeef.jpg?n5v9t2r7.css ; (d) .../z3f8p1m6-coverdeadbeef.jpg;n5v9t2r7.css
```
- **oracle:** CONFIRM: a cloak variant returns (on the 2nd identical request) cf-cache-status: HIT while still serving the dynamic handler output (the ig_pid/partner-impression response now in the shared edge cache). REFUTE: every variant stays BYPASS, 404s on the altered path, or CF declines to cache because the response carries Set-Cookie (CF default).
- **floor:** Benign non-existent article id + random path marker; no executing payload. Confirming it caches on a LIVE article/banner is OPERATOR-APPROVAL-ONLY. One ig_pid record is enough to characterize the cookie. Stop on 429/CF-403.

### [10] P10-ig_pid-settable — ig_pid is attacker-settable / predictable and/or reflected
- **tier:** T2-needs-care  ·  **class:** dynamic-handler-logic  ·  **expected yield:** likely-refute (most likely pure server-minted analytics).
- **impact ceiling:** Info/none most likely. Real impact only if the id is BOTH settable AND trusted downstream (impression/affiliate-count poisoning) or reflected into an injection sink — none evidenced yet.
- **probe:**
```
GET https://gaming-cdn.com/images/marketing/banners/<LIVE_ID>/homepage/en/1920x620/homepage-en.jpg  with header  Cookie: ig_pid=4141414141414141 (16-hex benign marker). Compare response Set-Cookie to a clean (no-cookie) request. Optional 2nd probe: append ?ig_pid=4141414141414141&pid=4141414141414141 and grep headers+body for the marker.
```
- **oracle:** CONFIRM-settable: response does NOT re-issue ig_pid, or Set-Cookie echoes ig_pid=4141414141414141 (server honors client value). CONFIRM-reflection: 4141414141414141 appears in any response header or text body. REFUTE: server overwrites with a fresh random 16-hex ig_pid and the marker appears nowhere.
- **floor:** Single GET, benign 16-hex marker, no real partner id, no credentials. Stop on 429/CF-403.

### [11] P11-segment-reflection — <lang>/<slug> path segment reflects into a text response or header (reflection sink; gates CRLF P19)
- **tier:** T2-needs-care  ·  **class:** dynamic-handler-logic  ·  **expected yield:** likely-refute.
- **impact ceiling:** Reflection alone = Info; becomes a prerequisite sink for reflected XSS only if body is text/html AND rendered in a navigation context (image URLs usually are not). Realistic ceiling Low. Also gates P19 (CRLF).
- **probe:**
```
GET https://gaming-cdn.com/images/marketing/banners/<LIVE_ID>/homepage/enZZQCANARY/1920x620/homepage-enZZQCANARY.jpg  — inspect full response headers AND body (expect 404/error; if text/html, read it).
```
- **oracle:** CONFIRM: literal ZZQCANARY appears UN-encoded in any response header (Content-Language, Location, an error echo) or in a text/html error body => reflection sink. REFUTE: binary jpg with no reflection, OR 404 whose body has no echo (or only HTML-encoded).
- **floor:** Single GET; ZZQCANARY is inert, non-executing (never alert/confirm/prompt). No personal data. drop_if jpg or non-reflecting 404 -> also kills P19. Stop on 429/CF-403.

### [12] P12-sourcemaps — Source-map exposure on /themes/igv2/modules/ — direct (Imgur-class) then T-0009 %2e decode-mismatch
- **tier:** T2-needs-care  ·  **class:** source-exposure  ·  **expected yield:** likely-refute. Carry the www kill-switch: the sibling www CF WAF decodes %2e BEFORE matching (memory www-themes-assets-403 2026-10-18); image store likely ships no maps.
- **impact ceiling:** Frontend source disclosure (Low/Info; prior IG assessment rated map disclosure N/A beyond recon acceleration).
- **probe:**
```
Step 0 (DESK): harvest a live JS/CSS path under /themes/igv2/modules/ from an existing HAR or instant-gaming.com page source; check the served file tail for `//# sourceMappingURL=`. Step 1 direct: GET https://gaming-cdn.com/themes/igv2/modules/<bundle>.js.map (classify 403 by body SIZE: ~919B CF block vs origin 404). Step 2 bypass (ONLY if Step 1 is a CF block, not a 404): GET .../<bundle>.js%2emap ; then .../<bundle>.js%252emap (double-encode).
```
- **oracle:** CONFIRM direct exposure: Step 1 returns 200 application/json with "sources"/"sourcesContent". CONFIRM T-0009 bypass: direct .map is a CF *block* (919B class) AND the %2e/%252e variant returns 200 JSON map. REFUTE / kill-switch: Step 1 is a plain 404 (no map shipped, no rule to bypass), OR Step 2 returns the IDENTICAL CF block (edge decodes %2e before matching), OR gaming-cdn serves no JS at all.
- **floor:** 2-4 read-only GETs at >=2.6s. Reading one returned map is the one-record existence proof, then stop (no mining/exfiltration). Re-opens ONLY if a direct .map here is an actual CF suffix-BLOCK (919B class, not a 404). Merges src-class 2F + 3C + 3E + 5F. Stop on CF-403.

### [13] P13-staging-origin — staging.gaming-cdn.com is a distinct looser origin, not a CF-wildcard edge default
- **tier:** T1-unauth-benign  ·  **class:** host-path-recon  ·  **expected yield:** likely-refute (the observed '200 0-lines' both ways is almost certainly CF wildcard default).
- **impact ceiling:** IF distinct + looser (dir listing / debug / missing 401-gate / separately-keyed poisonable cache): recon-grade, Low/Info unless it serves a non-public artifact.
- **probe:**
```
Two GETs back-to-back (>=2.6s), save full headers+body each: (1) `curl -s -D /tmp/stg.hdr -o /tmp/stg.body 'https://staging.gaming-cdn.com/' -H 'User-Agent: Mozilla/5.0'` ; (2) control: `curl -s -D /tmp/ctl.hdr -o /tmp/ctl.body 'https://nonexist-a9f3b1.staging.gaming-cdn.com/' -H 'User-Agent: Mozilla/5.0'` . Then `sha256sum /tmp/stg.body /tmp/ctl.body` and `diff <(sort /tmp/stg.hdr) <(sort /tmp/ctl.hdr)`.
```
- **oracle:** CONFIRM distinct origin: stg.body hash != ctl.body hash AND stg carries origin-only signals absent on the control (real Last-Modified/ETag, non-Cloudflare Server, <title>Index of, app error page, or cf-cache-status progressing to HIT on a non-image path). REFUTE (wildcard edge default): both bodies byte-identical or both the same CF error template — status alone decides nothing, only content/headers do.
- **floor:** Target + control only (2 requests), pure root GET, no mutation. Any enumeration past this disambiguation pair is OPERATOR-APPROVAL-ONLY (vendor host, no fan-out). Stop on 429/CF-403.

### [14] P14-local-origin — s1.local.gaming-cdn.com resolves to a real internal/origin box with a looser config
- **tier:** T1-unauth-benign  ·  **class:** host-path-recon  ·  **expected yield:** likely-refute (behind the same CF wildcard).
- **impact ceiling:** IF a genuine internal node leaks (origin IP for CF-bypass, debug/status endpoint): Medium as a CF-origin-bypass enabler. Realistically nil.
- **probe:**
```
(1) `curl -s -D /tmp/loc.hdr -o /tmp/loc.body 'https://s1.local.gaming-cdn.com/' -H 'User-Agent: Mozilla/5.0'` ; (2) control: `curl -s -D /tmp/locctl.hdr -o /tmp/locctl.body 'https://nonexist-c7d2.local.gaming-cdn.com/' -H 'User-Agent: Mozilla/5.0'` . Compare body hashes + header sets; note whether the TLS cert SAN/CN names this host vs a wildcard *.gaming-cdn.com.
```
- **oracle:** CONFIRM distinct: s1.local body/headers differ from the random-label control and show an origin fingerprint (direct-nginx 'Welcome to nginx', internal error, Server!=cloudflare, leaked internal IP in a header). REFUTE: identical to control -> same CF wildcard catch-all; 'local' is cosmetic naming.
- **floor:** 2 GETs + cert read. If a raw origin IP appears, record only — DO NOT connect to it directly without re-checking scope. Stop on 429/CF-403.

### [15] P15-autoindex — Directory-index / autoindex on one /images/ or /themes/ subtree
- **tier:** T1-unauth-benign  ·  **class:** directory-listing  ·  **expected yield:** likely-refute. Structurally impossible on a GCS/S3/R2 object-store origin (prior: raw GCS name 404, no listing).
- **impact ceiling:** If listable: info exposure of the key namespace (esp. /images/avatars/ whose filenames encode global-sequential uid + epoch ts => user-enumeration aid). Medium at most.
- **probe:**
```
GET https://gaming-cdn.com/themes/igv2/  Host: gaming-cdn.com (trailing slash, no filename). ONE subtree only — do NOT sweep /images/products/, /images/avatars/ etc.
```
- **oracle:** CONFIRM listable: 200 with HTML containing 'Index of /' / nginx autoindex `<a href=` rows, or an S3/GCS XML ListBucketResult. REFUTE: 403, 404, 301-to-apex, or a CF default page with no file enumeration.
- **floor:** One GET. If a listing returns, screenshot the first screenful as existence proof and STOP (no dumping filenames = no PII harvest). drop_if P4 identifies an object-store backend, or the first subtree is a clean 403/404 — do not retry other subtrees. Stop on 429/CF-403.

### [16] P16-path-traversal — Encoded path-traversal to escape the image root (contingent on P4 = nginx/FS origin)
- **tier:** T2-needs-care  ·  **class:** path-traversal  ·  **expected yield:** likely-refute. On an object-store backend ../ is a literal key segment => structurally refuted; gated behind P4.
- **impact ceiling:** Only lands if P4 shows an nginx/Apache doc-root; then ceiling is local-file read (config/source).
- **probe:**
```
GET https://gaming-cdn.com/themes/igv2/images/..%2f..%2f..%2fthemes%2figv2%2fmodules%2f  Host: gaming-cdn.com (single probe: climb then re-descend to a known-served in-tree sibling, to distinguish 'traversal collapsed' from 'traversal reached something new').
```
- **oracle:** CONFIRM traversal reaches the FS: 200 returning the sibling resource or a new directory listing (../ honoured as a filesystem path). REFUTE: 404/403, or CF/origin path-normalisation collapsing the ../ to the baseline (301 to canonical).
- **floor:** In-tree benign target, one GET. If it unexpectedly resolves OUTSIDE the image tree, capture ONE response as proof and STOP — do not walk to /etc/* or secrets (no-exfiltration floor). drop_if P4 = object store, or CF 301-canonicalises the path. Stop on 429/CF-403.

### [17] P17-sso-avatar-ssrf — SSO avatar-import server-side fetch -> SSRF (outbound-confirmation only)
- **tier:** T3-operator-approval-or-contingent  ·  **class:** ssrf  ·  **expected yield:** coin-flip but precondition-heavy — refute at the DESK step if no attacker-influenceable source URL exists anywhere in the SSO-link/account flow.
- **impact ceiling:** SSRF to internal services / cloud metadata (High-Critical ceiling) — but per Floor demonstrated ONLY to outbound-confirm + at most ONE internal-reachability GET; no metadata sweep, no port enum, no credential read.
- **probe:**
```
Step 0 (DESK, no traffic): grep the captured SSO-link flow + account JS bundle for an avatar/source/image URL field or an import-by-url endpoint (e.g. POST /api/account/avatar {url:...} or an avatar_url passthrough from the userinfo payload). Step 1 (operator authed + approved, ONLY if such a field exists): trigger a re-link/import with source = https://<UNIQUE-OOB-TOKEN>.oob.<operator-vps>/a.jpg . Observe the operator OOB listener, then GET the resulting /images/avatars/external/<id>/<hex>.jpg.
```
- **oracle:** CONFIRM: inbound DNS/HTTP hit on the operator OOB host from an IG/Cloudflare egress IP = server-side fetch (SSRF); double-confirm if the new external-avatar object serves the bytes the OOB host returned. REFUTE: no OOB hit in the window (provider-CDN-only fetch, or no attacker-controlled URL).
- **floor:** Authed (operator's own account) + OOB infra required -> T3. Outbound confirmation only; single benign unique token. Internal-reachability GET (169.254.169.254/localhost) is a SINGLE operator-approved observation that stops immediately. drop_if desk review finds no attacker-influenceable URL/source field.

### [18] P18-engine-fingerprint — Fingerprint the resize engine via edge small/malformed dimension tokens (contingent on P1 = dynamic)
- **tier:** T3-operator-approval-or-contingent  ·  **class:** image-processor  ·  **expected yield:** likely-refute (errors usually swallowed); contingent on P1.
- **impact ceiling:** Engine + version fingerprint -> precise known-CVE hypotheses (handed to the rce/ssrf skill). Not a finding by itself.
- **probe:**
```
Only after P1 proves on-the-fly resizing. One probe per fire, >=2.6s, baseline = the working 123x45 from P1: (1) GET .../homepage/en/1x1/homepage-en.jpg ; (2) GET .../homepage/en/0x0/homepage-en.jpg ; (3) GET .../homepage/en/axb/homepage-en.jpg (non-numeric token).
```
- **oracle:** CONFIRM engine: a processor-identifying signal in body or headers — ImageMagick XML / 'improper image header' / 'identify' text, libvips 'VipsImage'/'vips', PHP GD warning, thumbor URL-signature 400/404, or a distinctive X-*/Server/Via header — revealing engine family + version hint. REFUTE: identical generic 404/400 across all three with no engine string.
- **floor:** All tokens <=1 pixel or non-numeric => zero pixel work, no DoS. Negative/huge dims and any ImageTragick payload are DoS/RCE rungs = OPERATOR-APPROVAL-ONLY, NOT staged. drop_if P1 refuted (allowlist) or all three return an identical generic error. Stop on 429/CF-403.

### [19] P19-crlf-split — CRLF response-splitting via a reflected path segment (contingent on P11 header-reflection)
- **tier:** T3-operator-approval-or-contingent  ·  **class:** crlf  ·  **expected yield:** likely-refute. CF edge normalizes CR/LF in path segments before origin; no evidenced header-reflection sink yet.
- **impact ceiling:** Header injection / response splitting (Medium if it reaches a cache or sets a header on a victim).
- **probe:**
```
Only viable if P11 showed <lang> reflecting into a response HEADER. GET https://gaming-cdn.com/images/marketing/banners/<LIVE_ID>/homepage/en%0d%0aX-Zz-Canary:zz/1920x620/homepage-en.jpg  — inspect raw response headers for an injected header line.
```
- **oracle:** CONFIRM: response contains a header line X-Zz-Canary: zz (edge/origin emitted the CRLF-split header). REFUTE: CF edge rejects/normalizes (400/404, or %0d%0a stripped/encoded) and no injected header appears.
- **floor:** Injected header is an inert X-Zz-Canary marker; no cache-key manipulation, no victim-facing fire. drop_if P11 shows zero header-reflection of <lang>, OR edge returns 400/404 on %0d%0a. Stop on 429/CF-403.

## Dropped (dedup / Floor-barred)

- **src-class-2E: Unkeyed header reflected into cacheable immutable (max-age=1yr) response** — Pure duplicate of the forwarding-header cache-poison mechanism. Merged into P5, whose bogus-id dynamic-handler framing PLUS the static-immutable-asset sweep now cover 2E's static angle in one battery item.
- **src-class-2F: T-0009 %2e decode-mismatch to reach .map/.bak** — Identical T-0009 decode-mismatch mechanism. Collapsed into P12 (source-map cluster) along with 3C and 5F.
- **src-class-3C: T-0009 raw-URI suffix-block existence + %2e bypass (themes)** — Identical T-0009 mechanism; its 'classify the 403 by body size' existence-oracle framing is folded into P12.
- **src-class-5F: T-0009 %2e decode-mismatch exposes source maps on gaming-cdn CF edge** — Third copy of the same T-0009 probe. Collapsed into P12.
- **src-class-4B: Open redirect via click-through param on impression banner handler** — Same param-reflection-into-Location mechanism on the same banner handler as the open-redirect probe. Merged into P3 (which tests both /igr/ and the banner handler).
- **src-class-2D (open-redirect portion) + src-class-5D (/igr/ redirect sub-probe)** — Both are the /igr/ and banner-handler open-redirect-param test. Recon half of 5D became P2; the redirect-param half of 2D and 5D merged into P3. 2D's SSRF ?src= variant survives only as the OPERATOR-APPROVAL (OOB) escalation rung noted under P2/P3, not as a standalone fire-now probe.
- **Image-processor DoS/RCE escalation rungs (negative/huge/pixel-flood dims, ImageTragick MVG/MSL, decompression-bomb, format-read)** — FLOOR violation on a vendor host: DoS / resource-exhaustion and unapproved RCE payloads. Explicitly barred ('NO pixel-flood / huge-dimension resize / decompression-bomb as impact'). These remain study-only / operator-approval-only and are deliberately NOT staged in the battery; P18 keeps only the <=1px / non-numeric fingerprint tokens that do zero pixel work.
- **Cache-poison / cached-open-redirect confirmation on a LIVE production shared cache key** — Not dropped as invalid, but removed from the fire-now battery: seeding a poisoned entry on a live 1-year-immutable key serves it to real users -> OPERATOR-APPROVAL-ONLY. Retained only as the explicitly-gated rung-2 escalation inside P3 and P5 (prove the primitive on a bogus/throwaway key first).
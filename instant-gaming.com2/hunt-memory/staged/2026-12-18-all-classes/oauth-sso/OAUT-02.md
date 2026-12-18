# OAUT-02 — `guild_id` parameter injection into the server-built Discord authorize URL

- **Class:** oauth-to-account-takeover / parameter-injection (card: `oauth-to-account-takeover.md` P2.1 redirect_uri tamper + Bypasses; `url-format-bypass.md`)
- **Surface:** `GET https://www.instant-gaming.com/user/connect/discord?context=discord_bot_guild&guild_id=<INJECT>`
- **Evidence pointer:**
  - `recon/deep-recon-2026-12-12/analysis/www/beautified/ig-igv2-js-en-discordBot.js:4596` — `openPopup(sprintf('%s/user/connect/discord?context=discord_bot_guild&guild_id=%s', window.URLS.WEB, encodeURIComponent(guild.id)))` — client `encodeURIComponent`s guild.id, but the attacker hits the server route directly with a raw value.
  - `recon/deep-recon-2026-12-12/analysis/RESULT-round1.json:1385-1387` — scout gap: the Discord authorize URL (`client_id`, `permissions=311654075392`, `guild_id`) is **now built server-side** (the old client-built `discord.com/oauth2/authorize?...guild_id=` string at `sib-0803__www-discordBot.js:4594` was removed). Open question: "When the server builds the Discord URL, is guild_id encoded, or can it inject parameters into the authorize URL?"

## Identity / precondition
- Authed session reaching the `discord_bot_guild` context (partnership/bot area). Try throwaway **D** first; if the context requires a partner role, operator decides (do NOT fire state-changing requests as B=ladnnin — but a GET that only returns a 302 to discord.com and completes no OAuth is a read-only observation; still, prefer D).
- No OAuth completion needed for the oracle — only the first-hop 302 is read.

## Hypothesis
The server interpolates `guild_id` into the `discord.com/oauth2/authorize?...&guild_id=<X>` URL. If it does not URL-encode the value, a crafted `guild_id` injects additional query parameters into the Discord authorize URL — e.g. raise the bot `permissions` bitmask (invite the IG bot with elevated Discord permissions into an attacker guild), inject a second `redirect_uri=`/`state=`, or pollute `client_id`. Classic query-parameter injection at a server-side OAuth URL builder.

## Exact single variable
`guild_id` value: numeric baseline → numeric + injected query param.

## Baseline
```js
// BASELINE — well-formed numeric guild_id; expect 302 to discord.com/oauth2/authorize with guild_id=123... and
// permissions=311654075392 fixed. Read the Location in DevTools Network.
fetch("https://www.instant-gaming.com/user/connect/discord?context=discord_bot_guild&guild_id=123456789012345678",
  {credentials:'include', redirect:'manual'})
  .then(r=>console.log('OAUT-02 baseline', r.type, r.status));
```

## Modified / confirm (single variable = guild_id, one payload per fire)
```js
// CONFIRM — raw & encoded ampersand injections (fire individually, read each Location)
["123456789012345678&permissions=8",
 "123456789012345678%26permissions%3D8",
 "123456789012345678&redirect_uri=https://attacker.example/cb",
 "123456789012345678&client_id=ATTACKER"].forEach((g,i)=>
 fetch("https://www.instant-gaming.com/user/connect/discord?context=discord_bot_guild&guild_id="
   + g, {credentials:'include', redirect:'manual'})
   .then(r=>console.log('OAUT-02 confirm'+i, r.type, r.status)));
```

## Oracle
- Read the first-hop **302 `Location`** (DevTools Network). **Susceptible** = the discord.com authorize URL contains the injected parameter as a *distinct* query key (e.g. a second `permissions=8`, an extra `redirect_uri=`, a polluted `client_id`) — i.e. guild_id was interpolated unencoded. **Not susceptible** = the injected `&`/`%26` is percent-encoded inside a single `guild_id=` value, or the request is rejected (400/404), or guild_id is validated to digits.

## Escalation ladder
- **Rung 1:** fire baseline + confirm payloads, read Location. Oracle above. Stop-if guild_id is encoded/validated (→ REFUTED, record: encoded vs digit-validated vs rejected).
- **Rung 2 (only if `permissions=` injection lands):** demonstrate the elevated-permission bot invite is actually offered by Discord for an attacker-controlled test guild (benign, operator + controlled Discord guild) — do NOT complete the install against any third-party guild. Oracle: Discord's consent screen shows the injected (elevated) permission set. Stop at the consent screen; do not click Authorize.
- **Rung 3 (only if `redirect_uri=` injection lands AND Discord does not reject it):** note as Discord-side code delivery — but Discord validates redirect_uri against the registered app list, so expect rejection; record the rejection as the ceiling if so.

## Why this is NOT dead ground
- The sibling runsheet characterized `/discord/bot/me/` (read) and the `DELETE /discord/bot/guilds/{id}/` (BOLA — separate class) but **never** tested `guild_id` injection into the authorize URL. The old client-side authorize URL (sibling `sib-0803__www-discordBot.js:4594`) built the URL in JS; the current build removed that and moved it server-side (RESULT-round1.json:1385) — a brand-new server-side code path with no prior test.
- `/discord/bot/callback/guild` was found to be dead code in the sibling (`runsheet-discord-surface-2026-08-02.md:344`); this is a different mechanism (the authorize-URL build, not the callback).

## Score: 5.5  (impact M — elevated bot perms / authorize-URL pollution, redirect_uri likely Discord-rejected · exploitability M · evidence M — server-side build confirmed by diff, encoding behavior unobserved)

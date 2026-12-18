# JS drift check — ?v=04f86024 (2026-12-15), desk-only
Source: raw bundle bytes captured by the mitm recorder during today's authed crawls (`recon/authed-crawl-2026-12-15/out-*/bodies/js/`). No new target traffic.
Baseline: `recon/deep-recon-2026-12-14/verify/js-drift/hashes-0bd3808d.txt` (30 bundles) + `baseline-verbs-union.txt` (125 verbs).
Result: **22/22 captured bundles byte-identical** (utf8 bytes + sha256[:16]). **0 net-new verbs.** Classification: cachebuster-only deploy, lead set current.
Authed-only bundles not in the logged-out baseline: userAchievements (11059 B, 3× `.html(`, 1× igSanitizeHtml), userDashboard (1356 B, no sinks). Both are handed to the JS sink review (2026-12-15).
Not captured today (no drift statement): category, discordBot, giftCard, recap, register, reviewPage, subHome, supportThread, topsales, upcoming_games, userFriends.
Per-bundle table: `hashes-04f86024.tsv`.

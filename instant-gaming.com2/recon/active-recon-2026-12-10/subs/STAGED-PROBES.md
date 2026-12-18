# Staged probes — OPERATOR FIRES (not fired by recon)

Passive recon produced these host leads. NONE have been HTTP-probed. Below are the
target-touching follow-ups the operator should fire (orchestrator's job), ranked.

## Tier 1 — live + high value
- **auth.staging.instant-gaming.com** — staging twin of prod auth (`auth.instant-gaming.com`).
  Found ONLY in mobile APK strings (app references it). Resolves, but via the
  `*.staging.instant-gaming.com` Cloudflare WILDCARD → distinct origin UNCONFIRMED.
  Probe: `GET /` + known auth routes w/ Host: auth.staging..., compare to prod; look for
  debug mode, verbose errors, relaxed rate-limit / MFA, test accounts, swagger.
- **gitlab-registry.ig.team** — GitLab Container Registry (CNAME gitlab.ig.team, 193.19.211.29).
  Explicit record, 4 passive sources. Probe: `/v2/` registry API, unauth catalog
  (`/v2/_catalog`), token endpoint; check for anonymous image pulls / leaked images.
- **ig-httpd.ig.ig-prod.instant-gaming.com** — explicit record; internal env/infra naming
  ("ig-prod","ig-httpd") exposed publicly. Probe origin behind CF; default-vhost / status pages.
- **node.ig.team** — explicit CF-proxied; net-new app host. Probe `/`, `/health`, framework fp.

## Tier 2 — live, product/CDN/analytics surfaces
- ads / fps / search / email.instant-gaming.com — explicit CF records (web-facing). Fingerprint each.
- staging.instant-gaming.com, staging-news.instant-gaming.com — explicit CF (staging web).
- staging.fb-analytics.com, www.gaming-cdn.com, wildcard.staging.gaming-cdn.com — CF (analytics/CDN).

## Tier 3 — wildcard-covered (confirm existence before investing)
- wildcard.staging.instant-gaming.com + any `*.staging.instant-gaming.com` leaf → wildcard, need Host-routed probe.
- `*.staging.gaming-cdn.com` and `*.staging.igstaff.com` are ALSO wildcards.

## Email / non-web (no web probe)
- n.instant-gaming.com (SPF+Mailgun MX), servers (SPF -all), email.{email,news,test-email} → mailgun.org,
  o1.{n3,news} → 167.89.51.161 (SendGrid). Mail infra; relevant to spoofing/DMARC review, not web.

## Routing (arsenal) — NOT a finding, a lead
- tk.instant-gaming.com → tk-instant-gaming-com.wizaly.net : confirms Wizaly analytics tag.
  Fire arsenal **T-0005** (Wizaly @js: op XSS) against the wiztrack/tag_<AID>_<TID>.js surface.

## Decommissioned (NXDOMAIN, 3-resolver confirmed) — skip unless re-provisioned
Most ig.team infra (metabase*, airflow*, rancher*, prometheus*, n8n, prod, staging), most
igstaff.com (admin, cc, int, mlflow, n8n, rancher2, www, m, whw, ww45, staart, battleroyal),
gaming-cdn s1/s2/s3. Watch for revival (change-watch).

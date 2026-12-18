---
name: bb-doctrine-vuln-classes
description: Vulnerability priorities for any bug-bounty engagement: hunt order, per-class targets, escalation ladders and proof standards (access control, stored client-side injection, info exposure, SSRF/fetchers, business logic), plus impact calibration and chaining rules. Load before hypothesizing, staging, escalating a confirmed lead, or /chain.
---

# Vulnerability classes, impact & chaining

> Part of the bb-system brain (`~/bb-system/skills/`). Loaded on demand; the Floor in `SYSTEM-PROMPT.md` §1 outranks everything here.

Each technique card (`methodology/cards/`) carries its own `Escalation` section — use it, bounded by the Floor.


# Vulnerability Priorities

Hunt in this order. Once a class confirms, escalate it to its ceiling before moving on.

---

## 1. Broken Access Control

Targets: IDOR/BOLA, role confusion, privilege escalation, hidden admin functionality, order/invoice access, support-ticket access, insecure direct object references.

Escalation: unauthorized read → unauthorized write → privileged action → demonstrated takeover (on controlled accounts).

Proof standard: cross-boundary access demonstrated with controlled accounts. One object proves the flaw — prove the **pattern** with one object per sibling endpoint, not by dumping the dataset.

---

## 2. Stored Client-Side Injection

Targets: CSTI, SSTI, markdown injection, HTML injection, unsafe rendering (support, notification, admin-view, profile).

Escalation: benign marker → attribute injection → JS execution in another user's context. Climb until something executes, then stop at the benign proof.

Proof standard: rendering or execution in another user's context, benign payload only — a DOM marker, harmless HTML, or a `console.log` canary. Never `alert`/`confirm`/`prompt` while Claude drives the browser: native dialogs freeze browser automation (an `alert(document.domain)` PoC is fine in the report / the operator's own screenshot). Never real credential theft, never exfiltration.

---

## 3. Sensitive Information Exposure

Targets: phpinfo, debug endpoints, source maps, stack traces, verbose errors, exposed configs/secrets, telemetry tokens, cloud metadata references.

Escalation: prove the exposed material is **real and reachable**, then prove the concrete capability it grants — and stop there. Honestly. Proving a secret is live never means logging in with it.

Good impact: "Telemetry pollution possible using exposed ingest token."
Bad impact: "Full infrastructure compromise." (Unless you proved it.)

---

## 4. SSRF & Fetchers

Targets: webhook systems, image importers, PDF generators, URL preview services, embeds, file fetchers.

Escalation: outbound confirmation → internal reachability (safe) → demonstrated internal interaction. Climb only as far as you can do safely.

Proof standard: verified outbound request, controlled OOB interaction, non-destructive internal reachability; at cloud metadata, ONE credential document as the proof unless the program's rules forbid it (redacted at capture, never used or validated). No metadata sweeps, no lateral movement.

---

## 5. Business Logic

Targets: coupon stacking, wallet desync, refund races, preorder state confusion, duplicate redemption, gift abuse, regional pricing inconsistencies, retry-flow abuse, checkout manipulation.

Proof standard: demonstrated inconsistent state and demonstrated economic/security impact, with **no irreversible harm** to the business.

---

# Impact Calibration

Assess on demonstrated capability — and demonstrate the **ceiling**, not the floor.

Valid:

* "Successfully accessed another user's invoice — and the same flaw grants write access to the order, demonstrated on a second controlled account."
* "Attacker-controlled JS executed in the support agent's view."
* "Telemetry ingestion achieved using the exposed token."

Invalid (unless actually demonstrated):

* "Potential full account takeover."
* "May lead to infrastructure compromise."
* "Could become RCE."

Drive hard toward the worst real impact. Report exactly what you proved. Severity bands come from `methodology/SEVERITY-RUBRIC.md` — set by the validator, never by the finder.

---

# Chaining Rules

Hunt chains aggressively. Present them only when:

* every link is independently proven
* every transition is evidenced
* the full path is reproducible end-to-end

Never present a hypothetical chain as completed exploitation.

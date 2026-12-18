# access-control lane — index (staged 2026-12-18, operator fires everything)

Desk only. Nothing sent. No severity set here; the validator decides. Dead ground re-checked against
00-DEADGROUND.md, notes.md, MEMORY.md + linked memory files, hunt-memory/journal.jsonl, universe.tsv,
and the sibling `~/Targets/instant-gaming.com/` records before staging each lead.

## Fire order (lowest blast radius / highest EV first)
| # | id | lead | fireable now? | tag | score |
|---|---|---|---|---|---|
| 1 | ACCE-01 | downloadPartnerInvoice: non-partner A reads B's own partner invoice (BFLA, function-gate) | **YES** — controlled A+B, GET, no money, zero 3rd-party PII at R1 | BFLA (R3 cross-partner = HOLD-ASK IDOR) | 7 |
| 2 | ACCE-02 | switchPartner: as real partner B, does the server validate userId ∈ switchablePartners? | needs **operator OK to fire as B**; confirm uses controlled A uid | partner-tenancy BOLA — HOLD-ASK-OPERATOR | 5 |
| 3 | ACCE-03 | update_profile_settings dispatched on /en/user/<handle> → cross-account privacy-flag WRITE | **blocked** — needs a loadable non-B controlled victim profile (A/D 404) | BFLA/BOLA write — HOLD-ASK-OPERATOR (IDOR-class) | 4 |
| 4 | ACCE-04 | getUserGames pager ignores victim's hide_games → privacy read | **blocked** — same profile-404 precondition | privacy-read BOLA — HOLD-ASK-OPERATOR | 3 |

ACCE-01 is the only lead fireable with no new precondition and no operator identity concern. It also resolves a
standing CONTRADICTION: the www-authz desk pass called downloadPartnerInvoice "role-gate-not-IDOR, analyze
false-positive," but requests.tsv:97 shows a 200 from account A's (non-partner) session. Firing settles it.

## Killed / not-restaged (with reason)
| hypothesis | class | kill reason | evidence |
|---|---|---|---|
| toggle_feedback_ban cross-acct | BFLA | REFUTED 2026-12-17 — non-staff throwaway → "You are not authorized to perform this action." (server staff-role check). No new vector. | authed-gap-hunt-2026-12-17; evidence/census-gap-2026-12-18/CG-01 |
| switchPartner standalone A→B id swap | BOLA | REFUTED — fired as NON-partner A, context unchanged. (The as-partner path is re-staged separately as ACCE-02 with named new evidence, not a re-fire of this.) | notes.md:138 |
| update_profile_settings privileged-key mass-assign | mass-assign | REFUTED — 12 privileged keys (level/is_admin/verified/ewallet…) all success:false; key allowlist. | notes.md:154; journal |
| edit_user_data mass-assign | mass-assign | REFUTED — empty 200, no priv reflection, allowlisted. | notes.md:97 |
| update_nickname / update_communication_settings mass-assign | mass-assign | REFUTED — echo/scoped to allowlisted keys. | notes.md:94 |
| change_rname injected user_id | IDOR | REFUTED — changed B's OWN handle, client user_id ignored (session-scoped). | notes.md:155 |
| fetchMoreSales lastOrderId | IDOR-read | REFUTED — match-all cursor as B → owner-scoped empty. | notes.md:266 |
| update_status order path-id / body pollution | IDOR/HPP | REFUTED — B→A 404, body order_id ignored. | findings/www-authz-order-updatestatus-pollution.md |
| selectBillingAddress / deleteBillingAddress address_id | BOLA | REFUTED + IDOR-class dropped; destructive delete reference-only. | findings/www-authz-billing-address-bola.md |
| delete_feedback_admin / delete_review_admin | BFLA | REFUTED — server-side authz present (sibling f01). | notes.md:129 |
| loginAcp (staff ACP login as customer) | authbypass | REFUTED/dup. | universe.tsv:60 |
| api/users via www cookie session (B) | BFLA | REFUTED — still 401; api auth independent of www session. | memory/api-dotnet-surface-2026-12-16 |
| /api/users 401-bypass battery (XFF/X-Original-URL/case/traversal/HEAD) | authbypass | REFUTED — consistently-enforced app gate (T-0012). | arsenal T-0012 Live results |
| news comment x-acct edit / report admin-flag / author mass-assign | BOLA/mass-assign | DEAD GROUND — refuted in sibling (runsheet-news-rehunt-2026-06-19 Round-4; runsheet-www-comment-surface-2026-08-05 §6c). Do not restage. | authed-gap-hunt-2026-12-17 |
| order_mat foreign write | IDOR/analytics | DEFERRED no-oracle — B's order already is_tracked:1, foreign write is a no-op. | universe.tsv:64; CG run-order |
| getLinks (dormant) | privacy | DROPPED — no boundary; fed already-public profile links. | CG run-order:17 |
| register / partner_register privileged-field mass-assign | mass-assign | NOT STAGED — no evidence of a bindable privileged field on the create flow; "tested/refuted/dup" and "conflicting record→dropped". Re-open only with a captured register body showing a server-managed field. | universe.tsv:70,85 |

## Notes for the orchestrator
- The 153-verb universe is essentially fully classified (universe.tsv). The access-control residue is small and mostly precondition/operator-gated. ACCE-01 is the clear priority.
- ACCE-03/04 share one blocker: no loadable, controlled, non-B public profile. Resolving that (current handle for A/D, opened by hand) unblocks both profile-path leads at once.
- Pure-IDOR escalation rungs (ACCE-01 R3, ACCE-02 R2) are HOLD-ASK-OPERATOR and need either operator approval or a 2nd operator-controlled partner — never a real foreign partner.

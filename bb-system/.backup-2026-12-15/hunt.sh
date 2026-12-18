# =====================================================================
# hunt — bug-bounty engagement scaffolding (bb-system edition)
#
# `hunt <name>` creates a per-target engagement folder under ~/Targets/
# wired to the central bb-system brain (~/bb-system). Default layout is
# HYBRID (C): the brain + methodology spine + floor are copied in (editable
# per target), while the heavy card/HackTricks corpus is symlinked to
# ~/bb-system so it is not duplicated. Skills + arsenal load globally.
#
# Usage:
#   hunt acme                 # scaffold ~/Targets/acme (hybrid)
#   hunt acme --go            # scaffold, then cd in and launch Claude
#   hunt acme --layout B      # central+light (CBH-style) instead of hybrid
#   hunt acme --rules         # also generate rules.md via bbrs (scoped)
#   hunt acme --git           # git init + first commit
#   hunt                      # show usage
#
# Env overrides: HUNT_BASE (default ~/Targets), BB_SYSTEM (default ~/bb-system),
#                HUNT_LAYOUT (default C).
#
# Install: source this file from ~/.bashrc  (already wired on this box).
# =====================================================================

_hunt_usage() {
  cat <<'USAGE'
hunt — scaffold a bug-bounty engagement wired to ~/bb-system

  hunt <name> [options]

Options:
  --layout A|B|C   A=self-contained copy, B=central+light (@-import),
                   C=hybrid (copy brain+spine, symlink corpus)  [default C]
  --go             after scaffolding, cd into the folder and launch Claude
  --rules          run `bb-rules apply --target <name>` (bbrs retrieval join;
                   writes rules.md + wires @./rules.md). Scoped to this target.
  --git            git init + first commit of the scaffold
  --system <path>  bb-system install to wire against      [default ~/bb-system]
  --base <dir>     engagement parent dir                  [default ~/Targets]
  -h, --help       this help

Creates (all layouts): scope.md, fingerprint.md (with a Retrieval-tags fence),
notes.md, findings/, recon/, reports/, evidence/ (gitignored), hunt-memory/,
submissions.txt, .gitignore, a per-engagement execution/profiles/live.json
(fail-closed, confirmed:false), and a CLAUDE.md that loads the bb-system brain.

Note: `hunt` is the TERMINAL scaffolder (runs before a session). The in-session
`/hunt` slash-command is a different thing (active-hunt dispatcher) and is
unchanged.
USAGE
}

_hunt_launch() {
  if command -v claude-safe >/dev/null 2>&1; then claude-safe
  else claude; fi
}

hunt() {
  local name="" layout="${HUNT_LAYOUT:-C}" go=0 rules=0 gitinit=0
  local system="${BB_SYSTEM:-$HOME/bb-system}"
  local base="${HUNT_BASE:-$HOME/Targets}"

  while [ $# -gt 0 ]; do
    case "$1" in
      -h|--help) _hunt_usage; return 0 ;;
      --layout)  layout="$2"; shift 2 ;;
      --go)      go=1; shift ;;
      --rules)   rules=1; shift ;;
      --git)     gitinit=1; shift ;;
      --system)  system="$2"; shift 2 ;;
      --base)    base="$2"; shift 2 ;;
      --)        shift; break ;;
      -*)        echo "hunt: unknown option: $1" >&2; return 2 ;;
      *)         if [ -z "$name" ]; then name="$1"; shift
                 else echo "hunt: unexpected extra argument: $1" >&2; return 2; fi ;;
    esac
  done

  if [ -z "$name" ]; then _hunt_usage; return 1; fi

  layout=$(printf '%s' "$layout" | tr 'abc' 'ABC')
  case "$layout" in A|B|C) ;; *) echo "hunt: --layout must be A, B or C" >&2; return 2 ;; esac

  # name must be a safe single path component / memory slug
  case "$name" in
    *"/"*|.|..|-*|*" "*|*'$'*|*';'*|*'&'*|*'|'*|*'`'*|*'*'*|*'('*|*')'*|*'<'*|*'>'*)
      echo "hunt: invalid name '$name' (no /, .., leading '-', spaces or shell metacharacters)" >&2; return 2 ;;
  esac

  local dir="$base/$name"

  # refuse to clobber; with --go on an existing folder, resume instead
  if [ -e "$dir" ] && [ -n "$(ls -A "$dir" 2>/dev/null)" ]; then
    if [ "$go" -eq 1 ]; then
      echo "hunt: '$name' already exists — resuming (no scaffold)."
      cd "$dir" && _hunt_launch; return $?
    fi
    echo "hunt: '$dir' already exists and is not empty — cd into it to continue, or pick another name." >&2
    return 1
  fi

  if [ ! -f "$system/SYSTEM-PROMPT.md" ]; then
    echo "hunt: bb-system not found at '$system' (no SYSTEM-PROMPT.md). Install it or pass --system <path>." >&2
    return 1
  fi

  local today; today=$(date -u +%F)
  echo "hunt: scaffolding '$name' at $dir  (layout $layout)"

  mkdir -p "$dir"/findings "$dir"/recon "$dir"/reports "$dir"/evidence "$dir"/hunt-memory || return 1
  : > "$dir"/hunt-memory/journal.jsonl
  : > "$dir"/hunt-memory/patterns.jsonl

  # ---------- scope.md (authorization boundary + bbrs precondition) ----------
  cat > "$dir"/scope.md <<'EOF'
# Scope — __NAME__

> THE authorization boundary. Read first, every session. Fill from the program
> page BEFORE any active testing. This file is also the precondition the bbrs
> tooling and the arsenal activation gate key on — no scope.md ⇒ invisible/inert.

## In scope
- (paste the in-scope asset list here)

## Out of scope
- (paste OOS assets + excluded bug classes; include look-alike/affiliate domains that are NOT the target)

## Focus areas / accepted impacts
- (highest-leverage targets per the program)

## Bounty bands
| Severity | Band |
|---|---|
| P1 Critical | |
| P2 High | |
| P3 Medium | |
| P4 Low | |
| P5 Info | (often unrewarded) |

## Engagement rules / safe harbor
- (researcher-conduct rules: rate caps, no-DoS, KYC, contact channel, disclosure policy)

## Account / testing setup
- Test account(s) (operator-owned, authorized):
- Production vs QA in scope:
- Mobile builds (APK/IPA URLs):
- Auth notes (SSO/MFA):

> After verifying scope, copy it into execution/profiles/live.json `in_scope`
> and set `confirmed:true` (with confirmed_by/at). The floor DENIES all active
> actions while confirmed:false.
EOF

  # ---------- fingerprint.md (Retrieval-tags fence required by bb-rules) ----------
  cat > "$dir"/fingerprint.md <<'EOF'
# Fingerprint — __NAME__

> Record RAW observables as you see them — response headers, cookie names, JS
> bundle strings, vendor/version banners, URL shapes, feature names. These drive
> the arsenal routing table (match-on-sight) and the bb-rules retrieval join.

## Stack / observations
- Server / headers:
- Cookies:
- JS bundles / frameworks:
- Vendors / third-party tags:
- Notable URL shapes / endpoints / params:

## Retrieval tags

```
unfingerprinted
```
> ^ Replace the placeholder with space-separated tags once you have observables
> (e.g. `php nginx vue nuxt cloudflare session-cookie oauth`). bb-rules reads the
> first fenced block under this heading.
EOF

  # ---------- notes.md ----------
  cat > "$dir"/notes.md <<'EOF'
# Notes — __NAME__

> Running scratchpad. Leads, hypotheses, dead ends (with the reason, so you don't re-walk them).

## Leads to investigate

## Hypotheses being tested

## Dead ends (reason + alternate vector if new evidence appears)

## Tooling / setup notes for this target
EOF

  # ---------- submissions.txt ----------
  cat > "$dir"/submissions.txt <<'EOF'
# Submissions tracker — __NAME__
# Format (tab-separated): <UUID>  <severity>  <VRT-or-class>  <one-line title>
# Append with /remember after each submission; use for chain cross-references.

EOF

  # ---------- findings/README.md ----------
  cat > "$dir"/findings/README.md <<'EOF'
# Findings — __NAME__

One markdown file per lead: `finding-<NN>-<slug>.md`.

Per-finding: status (lead/validated/drafted/submitted/triaged/paid/closed) ·
7-Question-Gate summary · exact repro requests/responses · evidence inventory
(redacted, in ../evidence/) · severity + CVSS/VRT reasoning · submission UUID ·
triager dialogue. Validate with the 8-gate (methodology/VALIDATORS.md) before drafting.
EOF

  # ---------- .gitignore ----------
  cat > "$dir"/.gitignore <<'EOF'
# Never commit raw evidence — live cookies, PII, HARs
evidence/
raw/
execution/runs/
*.har
*.png
*.jpg
*.jpeg
*.mp4
*.mov
# Local OS noise
.DS_Store
Thumbs.db
# Secrets / config
.env
*.pem
*.key
.claude/settings.local.json
EOF

  # ---------- layout payload ----------
  case "$layout" in
    A)
      cp -a "$system"/SYSTEM-PROMPT.md "$system"/architecture "$system"/methodology \
            "$system"/knowledge "$system"/execution "$system"/tools "$dir"/ 2>/dev/null
      rm -rf "$dir"/execution/__pycache__ "$dir"/execution/runs 2>/dev/null
      ;;
    B)
      cp -a "$system"/execution/profiles/live.json "$dir"/profile.live.json 2>/dev/null
      ;;
    C)
      cp -a "$system"/SYSTEM-PROMPT.md "$system"/architecture "$system"/execution "$system"/tools "$dir"/ 2>/dev/null
      rm -rf "$dir"/execution/__pycache__ "$dir"/execution/runs 2>/dev/null
      mkdir -p "$dir"/methodology "$dir"/knowledge
      find "$system"/methodology -maxdepth 1 -type f -name '*.md' -exec cp -a {} "$dir"/methodology/ \;
      ln -s "$system"/methodology/cards "$dir"/methodology/cards
      ln -s "$system"/knowledge/raw    "$dir"/knowledge/raw
      ;;
  esac

  # ---------- CLAUDE.md : header + layout wiring + footer ----------
  cat > "$dir"/CLAUDE.md <<'EOF'
# Engagement: __NAME__

**Target:** __NAME__
**Started (UTC):** __DATE__
**Platform:** [TBD — HackerOne / Bugcrowd / Intigriti / Immunefi / self-hosted / private]
**Program URL:** [paste the program page URL]

This is one bug-bounty engagement, run operator-in-the-loop under the bb-system brain.
First actions: fill `scope.md` (authorization boundary), then `fingerprint.md`
(`## Retrieval tags`), then verify scope into `execution/profiles/live.json` and set
`confirmed:true`. The floor denies all active actions until you do.

EOF

  case "$layout" in
    A) cat >> "$dir"/CLAUDE.md <<'EOF'
## System brain
Self-contained copy — the whole bb-system lives in this folder; the brain's relative
paths (`methodology/`, `knowledge/`, `tools/`, `execution/`) resolve here.

@./SYSTEM-PROMPT.md
EOF
    ;;
    B) cat >> "$dir"/CLAUDE.md <<'EOF'
## System brain
> **Knowledge-base root = `__SYSTEM__/`.** Every `methodology/`, `architecture/`,
> `knowledge/`, `tools/` path in the brain below is relative to THAT root, not this folder.
> Cards under `__SYSTEM__/` are READ-ONLY central reference — write `## Live results`
> to `hunt-memory/` + MEMORY.md, never back to the shared system.

@__SYSTEM__/SYSTEM-PROMPT.md
EOF
    ;;
    C) cat >> "$dir"/CLAUDE.md <<'EOF'
## System brain
> Hybrid layout: this folder has its own editable brain + methodology spine + floor.
> `methodology/cards/` and `knowledge/raw/` are SYMLINKS into `__SYSTEM__/` (shared,
> read-only) — write `## Live results` to `hunt-memory/` + MEMORY.md, never onto the
> shared symlinked cards.

@./SYSTEM-PROMPT.md
EOF
    ;;
  esac

  cat >> "$dir"/CLAUDE.md <<'EOF'

## Engagement-specific rules
- Controlled accounts only; attacker + victim both operator-owned.
- Burp (or equivalent) proxy on for ALL authenticated traffic — no blind traffic.
- Stop on first third-party PII: capture one redacted record, then stop.
- Honest severity — the validator's oracle sets it, never the finder.

## Useful in-session commands
- `/scope <asset>` · `/recon` · `/stage <hyp>` · `/triage` · `/validate` · `/report` · `/remember`
- `/hunt <target>` — active-hunt dispatcher (distinct from the terminal `hunt` scaffolder)
- Skills (112, global) auto-surface by topic; the arsenal (`~/.claude/arsenal/`) fires on fingerprint match (see methodology/ARSENAL-BRIDGE.md).
EOF

  # ---------- substitute placeholders across generated files ----------
  local f
  for f in CLAUDE.md scope.md fingerprint.md notes.md submissions.txt findings/README.md; do
    [ -f "$dir/$f" ] && sed -i "s/__NAME__/$name/g; s/__DATE__/$today/g; s#__SYSTEM__#$system#g" "$dir/$f"
  done

  # ---------- optional: bbrs rules.md (scoped to this target) ----------
  if [ "$rules" -eq 1 ]; then
    if [ -x /home/turb0/bbrs/tools/bb-rules ]; then
      /home/turb0/bbrs/tools/bb-rules apply --target "$name" \
        && echo "hunt: bb-rules wrote rules.md (+ wired @./rules.md)" \
        || echo "hunt: bb-rules apply failed (non-fatal); run it by hand if you want rules.md" >&2
    else
      echo "hunt: --rules requested but /home/turb0/bbrs/tools/bb-rules not found/executable" >&2
    fi
  fi

  # ---------- optional: git ----------
  if [ "$gitinit" -eq 1 ]; then
    ( cd "$dir" && git init -q && git add -A && git commit -qm "scaffold: $name engagement (bb-system layout $layout)" ) \
      && echo "hunt: git initialized + first commit"
  fi

  # ---------- confirmation ----------
  echo "hunt: created $dir"
  echo "      next: fill scope.md + fingerprint.md tags, verify scope into execution/profiles/live.json (confirmed:true)"
  echo "      then: cd '$dir'   (or re-run with --go to cd + launch)"

  if [ "$go" -eq 1 ]; then
    cd "$dir" && _hunt_launch
  fi
}

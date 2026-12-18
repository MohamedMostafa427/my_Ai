# Source notes: Bug Bounty Bootcamp Ch.25, "Automated vulnerability discovery with fuzzers"

Paraphrased study notes, not a copy. Source post: https://3bdo-fathi.github.io/posts/bug-bounty-bootcamp-part-25-automated-vulnerability-discovery-with-fuzzers/ (a summary of Vickie Li's *Bug Bounty Bootcamp*, ch.25). Read on 2026-12-15. Commands and flags are reproduced exactly as shown; `target`, `payloads.txt`, `FUZZmarker` and `PAYLOAD.oast.fun` are placeholders.

## Model
- A fuzzer sends unexpected, malformed or boundary inputs and flags anomalous responses. It is a **candidate generator, not a bug oracle**: every hit is a lead, and a human verifies it.
- There are two axes. **Mutation** fuzzers mutate valid seeds, such as a real captured request; **generation** fuzzers build inputs from a model or grammar. **Dumb** fuzzers don't know the format; **smart** ones do, and may be coverage-guided. Web bug bounty work sits in between: real requests mutated with curated payload lists.

## What to fuzz (position → goal → payload source)
| Position | Goal | Payloads |
|---|---|---|
| Paths | content and endpoint discovery | directory/file wordlists |
| Parameter names | hidden parameters | parameter-name lists (Arjun/x8 style) |
| Parameter values | injection and logic | XSS, SQLi, SSTI, traversal, oversized values, special characters |
| Headers | host-header, SSRF, auth | `Host`, `X-Forwarded-For`, `X-Forwarded-Host`, auth headers |
| HTTP method | access-control and verb gaps | GET POST PUT DELETE PATCH TRACE |

Mark the injection points in a saved request and iterate payloads through them (Burp Intruder, ffuf, wfuzz).

## Payloads
- SecLists for discovery and parameter names; PayloadsAllTheThings for context-specific lists (XSS, SQLi, SSTI, LFI/traversal, command injection).
- Boundary values: empty, oversized, negative, Unicode, format breakers (`'` `"` `<` `${}` `../`), type confusion.
- **Lists built from the target's own vocabulary beat generic lists.** Build them from its JS, its API docs, recon output and historical URLs.

## Detecting hits
- **Take a baseline first**, then diff against it.
- Never filter on status code alone, because many apps answer 200 for everything. Use size and word counts (`-fs/-ms`, `-fw/-mw`), a body regex (`-mr`), timing (slow responses can mean time-based injection), a unique reflected marker, and error signatures such as stack traces, SQL errors and framework errors.
- The workflow: baseline → filter the noise by size or words → match on signals → shortlist → verify by hand. Tuning the filters is most of the work, because a run can return tens of thousands of responses.

## Pipeline
recon → `httpx` liveness → fuzz paths, parameters, values and headers (ffuf / wfuzz / Intruder) → `nuclei` known-issue pass (coverage, not creativity) → triage the anomalies → confirm manually → report. Keep the raw output as evidence.

Tools named in the post: ffuf, wfuzz, Burp Intruder, feroxbuster, dirsearch, nuclei, Arjun, x8, Param Miner, kiterunner (API routes), SecLists, PayloadsAllTheThings, anew, gf, qsreplace, interactsh.

## Commands (exact, from the post)
```
ffuf -u https://target/FUZZ -ac -mc all -fc 404 \
  -w /usr/share/seclists/Discovery/Web-Content/raft-medium-directories.txt
ffuf -u 'https://target/page?FUZZ=test' -ac \
  -w /usr/share/seclists/Discovery/Web-Content/burp-parameter-names.txt
ffuf -u 'https://target/search?q=FUZZ' -w payloads.txt -mr 'FUZZmarker'
ffuf -u https://target/ -H 'X-Forwarded-For: FUZZ' -w ips.txt
ffuf -u https://target/api/users/1 -X FUZZ -w <(printf 'GET\nPOST\nPUT\nPATCH\nDELETE\nTRACE')
ffuf -u https://target/FUZZ -recursion -recursion-depth 2 -rate 50 -w wordlist.txt
cat urls.txt | unfurl paths | tr '/' '\n' | grep -E '^[a-zA-Z0-9_-]+$' | sort -u > custom.txt
cat jsfiles.txt | grep -Eo '"/[a-zA-Z0-9_/.-]+"' | tr -d '"' | sort -u >> custom.txt
cat live.txt | nuclei -severity low,medium,high,critical -silent
cat urls.txt | gf ssrf | qsreplace 'http://PAYLOAD.oast.fun' | httpx -silent   # watch interactsh
```
Gaps in the post:
- The `-mr` marker needs a real unique token. Generate one per run (for example `fz$(openssl rand -hex 4)`) and put that same value in the payloads.
- The SSRF line only *sends* requests; the callbacks come from your own `interactsh-client` session.
- `-p` sets a delay between requests and does not detect anything by itself.

## Limits and doctrine
- Fuzzers find surface and signatures: hidden endpoints, reflections, known CVEs. They do not understand logic. Self-approval, open redirect → OAuth chains and impact judgement need a human, and those are the bugs that pay.
- Fuzzing alone finds what everyone else's fuzzers find, so it produces duplicates.
- Fuzzing is the easiest way to overload a service or drift out of scope. Follow the program's automation rules and rate caps: the operator launches it, it is bounded, and its output is leads.

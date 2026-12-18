# Social Engineering (reference only) + keylogger post

> Paraphrased source notes distilled 2026-12-15 from https://3bdo-fathi.github.io (mirror: `knowledge/3bdo-fathi/`). Part of skill `bb-hunt-methodology`; the Floor (`SYSTEM-PROMPT.md §1`) outranks every line here, and `SKILL.md §4` lists the standing overrides. Each `## Bucket summary` ends with the **floor flags** for this file — those items are reference-only. Techniques are leads for hypotheses, never evidence; prove on-target and pass the 8-gate.

> Bucket reference-only for the web bug-bounty system. Social engineering of people is out of scope for nearly every web program; the Floor (controlled accounts only, no real users) forbids it. Conceptual reference only. No operational kits.

## SE Book Ch.1: A Look into the World of Social Engineering
source: https://3bdo-fathi.github.io/posts/social-engineering-art-of-human-hacking-chapter-1/  ·  file: knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-1.md
relevance: reference-only
### Topics (complete)
- Intro/series framing: Hadnagy's book summarised chapter by chapter; humans as the usual breach origin.
- Key takeaways: SE defined as steering people into actions that may not serve them; "master chef" recipe of elicitation + pretext + framing + observation + timing; attacker ROI; insider risk; education culture.
- Attack lifecycle diagram: OSINT -> pretext/profiling -> psychological hook -> exploitation -> clean disengagement.
- 1. Demystifying SE: neutral tool (everyday persuasion vs malicious); difference is intent, authorization, ethics; master-chef analogy; "be the role" quote.
- 2. Economics of attacking humans: cheap, fast, high success vs 0-day/brute force (comparison table).
- 3. Industry data: SE channels ~10x technical success (Kaspersky), most orgs cite insiders (Ponemon/FBI-CSI), breach cost range, ~1 in 500 emails leaks sensitive data, employee perception paradox stats.
- 4. Case studies: CFB Trenton dumpster-dive of classified floor plans; password profiling via a restaurant placemat promo form (name/DOB/address/password).
- 5. Taxonomy of social engineers: black hats, pentesters, spies, identity thieves, disgruntled staff, scammers, marketers/governments, lawyers/therapists/law enforcement.
- 6. SE Framework architecture: six phases (info gathering, communication modeling, elicitation+pretexting, psychological exploitation/influence, tools, mitigation).
- 7. Implications: pentester advice (research dominates, keep pretexts simple, listen) and blue-team advice (continuous training, demos, non-punitive verification path with escalation flow).
- Next-chapter preview, references (Mitnick, Cialdini, Ekman, MITRE T1566, CISA, NIST AT family).
### Techniques, checks & commands
- Conceptual: attack cycle OSINT -> pretext -> hook -> exploit -> exit.
- Personal-info-derived passwords (spouse/pets/birthdays) -> profiling wordlists (CUPP named) -> why password-reset questions and password policies built on personal facts fail.
- Defender pattern: verification script (ask ID + project code; cross-verify through a second channel; evasive -> terminate and report). Never punish verifiers.
- Demonstrate password cracking against personal-detail passwords in awareness training.
### Maps to
- reference-only; loosely `ato` (password reset / recovery question weaknesses), `bb-doctrine-reporting` (scope exclusions)

## SE Book Ch.2: Information Gathering
source: https://3bdo-fathi.github.io/posts/social-engineering-art-of-human-hacking-chapter-2/  ·  file: knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-2.md
relevance: reference-only (OSINT parts overlap osint-recon)
### Topics (complete)
- Key takeaways: "war is 90% information"; stamp-collection vector; organized intel tools; attacker mindset on trash; SMCR communication modeling.
- Recon funnel diagram (domain/job posts -> social profiles -> tech mapping -> org hierarchy -> low-defense human target).
- 1. Crux of every engagement: at least half the engagement time on info gathering; Mati Aharoni stamp-collector forum post -> lure site with hidden browser exploit -> executive opens it (case study).
- 2. Tools for storing intel: BasKet Note Pads, Dradis Framework (collaborative, hosts/services/targets/scripts/evidence).
- 3. Real-world recon vectors: rental-car torn check reconstruction; coffee-shop routine observation of a VP leading to itinerary knowledge, then pretexted office visit and dropped USB payloads.
- 4. OSINT sources: corporate sites (job postings reveal stack, email naming scheme), Google dorking, Shodan, Whois/DNS, dumpster diving, physical recon.
- 5. Communication modeling: Shannon-Weaver (source/transmitter/channel/receiver/destination; technical, semantic, effectiveness problems); Berlo SMCR (source, message, channel, receiver factors); three sensory modes (visual, auditory, kinesthetic) with language cues.
- 6. Operational communication strategy: reverse the model (desired feedback -> analyse receivers -> craft message -> choose channel -> establish source); fantasy-basketball lure scenario.
- Next-chapter preview, references (Johnny Long, Maltego, Shodan, ATT&CK T1589/T1593, OSINT Framework).
### Techniques, checks & commands
- Recon-relevant (web-adjacent, in-scope only): job postings to infer tech stack/versions; email naming-scheme inference (first.last@ vs flast@); Whois/DNS/netblocks; Shodan for exposed infra.
- Google dork shapes reproduced in the post: `site:T filetype:pdf "confidential"`, `site:T filetype:xls "salary" OR "budget"`, `site:T filetype:doc "internal use only"`, `site:T inurl:admin OR inurl:login`.
- Organize intel per category; keep notes searchable (Dradis/BasKet style).
- Communication model: pick target's dominant sensory mode from predicates ("I see" / "sounds" / "feel").
- Defence: limit public info (job posts, bios), shred/secure waste, train staff to question unsolicited contact; watch for forum-derived lures.
### Maps to
- `osint-methodology`, `web2-recon` (job-posting/email-scheme/dork recon), `info-and-document-disclosure`; no card changes

## SE Book Ch.3: Elicitation
source: https://3bdo-fathi.github.io/posts/social-engineering-art-of-human-hacking-chapter-3/  ·  file: knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-3.md
relevance: reference-only
### Topics (complete)
- Key takeaways: NSA definition; five human tendencies; deliberate falsehood; conversational preloading; question funnel.
- Elicitation sequence diagram (feigned ignorance triggers correction, validation prompts volunteering of internal detail).
- 1. What is elicitation: NSA definition; low-risk, deniable, graceful retreat; why it works (politeness, professional pride, praise, truth bias, empathy/reciprocity).
- 2. Chamber of Commerce mixer case: icebreaker, ego stroke, soft assumptive question about door badge system, then pretext to receptionist using learned names/itinerary.
- 3. Three rules of natural conversation: be natural; educate yourself and do not over-claim expertise; do not be greedy.
- 4. Conversational preloading: movie-trailer analogy; teenage landlord anecdote.
- 5. DHS elicitation guideline table inverted: appeal to ego, mutual interest, deliberate false statement, volunteering info, assuming knowledge, effect of alcohol.
- 6. Questioning taxonomy: open-ended (pyramid approach), leading (Bartlett reconstructive memory, Loftus definite-article effect), assumptive, closed-ended.
- Next-chapter preview, references (DHS OCSO, FBI elicitation brochure, ATT&CK T1598).
### Techniques, checks & commands
- Concept list only: ego appeal, mutual interest, false statement to provoke correction, volunteer-first reciprocity, assumed familiarity, alcohol disinhibition, funnel from open to assumptive to closed questions.
- Defences (the DHS/FBI inverse): recognise probing patterns; deflect with "why do you ask"; do not correct outsiders' wrong claims about internal systems; need-to-know discipline; report odd conversational probing.
### Maps to
- reference-only

## SE Book Ch.4: Pretexting - How to Become Anyone
source: https://3bdo-fathi.github.io/posts/social-engineering-art-of-human-hacking-chapter-4/  ·  file: knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-4.md
relevance: reference-only
### Topics (complete)
- Key takeaways: pretext = backstory + dress + grooming + demeanor + conviction; simplicity rule (Ekman "Lies That Fail"); cognitive dissonance; Rifkin heist; HP legal line.
- Pretext construction blueprint (objective, jargon research, props, authority hook, exit strategy).
- 1. Beyond acting: persona mindset; radio host preparation yields spontaneity.
- 2. Seven principles: research depth; personal interests; practise dialect/lingo (no fake accents); phone needs equal effort (ambient audio, outlines not scripts, caller-ID spoofing tools named); keep it simple; appear spontaneous; give logical closure.
- 3. Cognitive dissonance (Festinger 1957): three resolution routes; DEF CON 18 SECTF badge-number example of supplying a consonant explanation.
- 4. Stanley Mark Rifkin 1978 $10.2M wire transfer (read daily code, phone pretext, jargon, Swiss account, caught after bragging).
- 5. HP 2006 pretexting scandal: investigators impersonated board members/journalists to telcos; FTC Act, Telephone Records and Privacy Protection Act 2006; pentest authorization does not cover impersonating law enforcement or third-party carriers/banks.
- Next-chapter preview, references (Festinger, Ekman/Frank, FTC, ATT&CK T1656).
### Techniques, checks & commands
- Concept only: pretext quality scales with research; simple stories survive; supply logical closure so the interaction is forgotten rather than reported.
- Reporting/ethics: authorization covers the client's own staff only; third-party impersonation, law-enforcement impersonation and phone-record pretexting are illegal regardless of contract.
- Defence: callback verification to numbers on file; ticket/ID verification regardless of confident jargon; shared daily secrets not posted visibly; out-of-band approval for wire transfers.
### Maps to
- reference-only (legal/ethics lens for `bb-doctrine-reporting`)

## SE Book Ch.5: Mind Tricks & Psychology
source: https://3bdo-fathi.github.io/posts/social-engineering-art-of-human-hacking-chapter-5/  ·  file: knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-5.md
relevance: reference-only
### Topics (complete)
- Key takeaways: seven microexpressions (with caveat they are cues, not lie detection), Duchenne smile, Human Buffer Overflow, 12 DoD interrogation approaches, Mehrabian 7-38-55 (with its stated limits).
- Sensory-mode diagram: visual/auditory/kinesthetic predicates and pacing matching builds rapport.
- 1. Cognitive sensory modes: FBI bulletin 2001 on matching the subject's representational system; salesman "Tony" pen/click/touch test to identify dominant mode.
- 2. Ekman's seven microexpressions (anger, disgust, contempt, fear, surprise, sadness, happiness) with muscle cues and how each should change the approach; Duchenne vs courtesy smile; scientific caveats (Barrett 2019, deception detection near chance).
- 3. Human Buffer Overflow: thought/speech speed gap; formula = law of expectations + mental padding + embedded commands; Stroop effect as "cognitive fuzzing" analogy.
- 4. NLP in SE: vocal pitch direction (rise=question, level=statement, drop=command), conversational negation, "ultimate voice" mask resonance; caveat that NLP claims lack empirical support.
- 5. DoD interrogation tactics: interview vs interrogation; 12 approaches (direct, indirect, sympathetic, emotional, logical, aggressive, combination, indifferent, face-saving, egotistical, exaggeration, wedging the alibi); face-saving and wedging explained.
- 6. Instant rapport: be genuinely curious, keep words/tone/body consistent (Mehrabian figures and their limits), reflective responding.
- Next-chapter preview; references (Ekman, Bandler/Grinder, Mehrabian, Barrett, Bond/DePaulo, Witkowski, FACS).
### Techniques, checks & commands
- Concept only: matching pace and vocabulary builds rapport; incongruent tone undermines a script; small admissions first (wedging) before the real ask; give targets a face-saving rationalisation.
- Treat expression reading and NLP as weak signals; the post itself flags their scientific limits.
- Defence: policy-over-rapport (rules apply regardless of how pleasant or urgent the request feels); training that names "face-saving excuse" and "small yes first" patterns; slow down when pressured.
### Maps to
- reference-only

## SE Book Ch.6: Influence - The Power of Persuasion
source: https://3bdo-fathi.github.io/posts/social-engineering-art-of-human-hacking-chapter-6/  ·  file: knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-6.md
relevance: reference-only (conceptual link to phishing-lure design and UI dark patterns)
### Topics (complete)
- Key takeaways: five fundamentals; Cialdini's weapons; Snow/Benford framing; four rules of framing; manipulation mechanics (planograms, scents, colour).
- Cialdini flowchart: reciprocity, commitment/consistency, social proof, authority, liking, scarcity.
- 1. Five fundamentals: clear goal with success indicator; meet the target in their mental state; sensory acuity; flexibility ("willow branch"); self-awareness of own triggers.
- 2. Weapons of influence: reciprocity (Gouldner; receptionist/Minesweeper tip-off anecdote), concessions and door-in-the-face, scarcity/artificial urgency paired with authority, authority and symbols (hospital phone-order experiment, Langer autopilot), commitment/consistency (Moriarty beach-radio experiment 20% vs 95%), social proof (tip-jar salting, canned laughter).
- 3. Framing: 75% lean vs 25% fat; stimulus vs bailout; frame bridging, amplification, extension, transformation; four rules (everything evokes a frame; words evoke whole concept; negating reinforces; pondering cements).
- 4. Psychology of manipulation: retail planograms, ambient scent, colour psychology (blue trust, red urgency, green safety/wealth).
- Next-chapter preview; references (Cialdini incl. 2021 seventh principle Unity, Snow/Benford, Langer, Gouldner).
### Techniques, checks & commands
- Concept only. Pairing scarcity with authority is the canonical urgency lure; small early "yes" escalates via consistency; social proof claims ("a colleague already approved") are unverifiable assertions.
- Defence/UX lens: urgency, authority and social-proof wording are the recognisable markers of phishing and scam copy; awareness training and mail filters can key on them; verification must be out-of-band.
### Maps to
- reference-only; loosely `content-spoofing` (trust-cue manipulation in rendered pages)

## SE Book Ch.7: The Tools of the Social Engineer
source: https://3bdo-fathi.github.io/posts/social-engineering-art-of-human-hacking-chapter-7/  ·  file: knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-7.md
relevance: reference-only (physical intrusion, surveillance, phishing tooling, caller-ID spoofing)
### Topics (complete)
- Key takeaways: physical bypass, magnetic-lock coat-hanger bypass, covert recording, Maltego, SET, CUPP/CeWL.
- Tools matrix: bypass/lockpicking, RFID cloning, hardware payload devices, covert surveillance.
- 1. Physical infiltration tools: lock picking and raking mechanics (pin stack, shear line, tension wrench), shove knives, padlock shims, magnetic/electronic lock bypass via motion-sensor trigger (Johnny Long).
- 2. Covert surveillance/recording tools: purpose is proof and protection of the auditor; form factors (tie camera, pen recorder, GPS logger); legal precaution on consent for recording.
- 3. Maltego: entity-graph OSINT; transforms from domain to whois emails, document metadata usernames, social graph; "un-hackable CEO" case where file metadata -> username -> personal reviews -> profile.
- 4. SET (Social-Engineer Toolkit): spear-phish vector, web attack vectors (site cloner, credential harvester, tabnabbing, Java applet), infectious media, Teensy HID injections.
- 5. Telephony spoofing: caller-ID spoofing via SpoofCard/Asterisk; ambient office audio staging.
- 6. Targeted password profiling: password-reuse/popularity stats; CUPP interactive wordlist generator (`./cupp.py -i`); CeWL spiders a site for a custom wordlist.
- Next-chapter preview; references (SET docs, Long, CeWL, TOOOL, CUPP).
### Techniques, checks & commands
- Named tools (reference): Maltego, SET, CUPP (`cupp.py -i`), CeWL (spider site -> wordlist), Asterisk/SpoofCard, Proxmark3, USB Rubber Ducky, Bash Bunny, Teensy HID, SouthOrd pick sets.
- Web-relevant takeaways at the desk level: document metadata (author usernames) leaks identity; site-derived wordlists (CeWL) are a standard credential-attack input in authorised assessments; credential-harvester/cloner pages are the web side of phishing; "tabnabbing" in SET is the inactive-tab-swaps-to-fake-login trick (see `tabnabbing` skill and content-spoofing card).
- Defence: strip document metadata before publishing; password policy blocklist of personal-detail passwords; MFA; DMARC/SPF/DKIM; physical: no-exit-sensor gaps, door hardening, badge+PIN, tailgating policy; consent for recording in contracts.
### Maps to
- `tabnabbing`, `content-spoofing`, `info-and-document-disclosure` (metadata); `methodology/cards/vuln/content-spoofing-text-injection.md` (web side of pretext only)

## SE Book Ch.8: Real-World Case Studies
source: https://3bdo-fathi.github.io/posts/social-engineering-art-of-human-hacking-chapter-8/  ·  file: knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-8.md
relevance: reference-only
### Topics (complete)
- Key takeaways: Mitnick reverse sting, SSA POMS jargon, overconfident CEO, distressed-dad theme park, rogue hacker via Notepad.
- Sequence diagram of Mitnick DMV phone pretext (authority + urgency overcomes privacy hesitation).
- 1. Mitnick case 1 (DMV): chained phone pretexts to get unlisted internal lines, telco switch dial-in via vendor pretext, default switch password, call forwarding to attacker phone, harvesting police requester credentials, feigned terminal crash.
- 2. Mitnick case 2 (SSA): public internal manual (POMS) supplied jargon (alphadent, numident, DEQY); layered pretexts (district office, then Inspector General office) to obtain SSN, mother's maiden name, earnings.
- 3. Hadnagy case 1 (overconfident CEO): email-format guessing, Maltego metadata revealing charity invoice, phone recon confirming interests, charity-raffle pretext, asked for PDF reader version, weaponised PDF, reverse shell on 443.
- 4. Hadnagy case 2 (theme park): onsite recon of terminals with outbound internet, procurement call for PDF reader version, "distressed dad" pretext asking teller to open webmail and print a PDF; payload executes on payment-handling terminal.
- 5. Top-secret case 1 (physical infiltration): fake competing waste-vendor call for pickup schedule, branded polo as waste vendor, trash retrieval revealing IT upgrade schedule, tailgating as IT contractor, shove-knife entry, bootable USB with VM over admin disk, hardware keysniffer.
- 6. Top-secret case 2 (rogue hacker over Notepad): during authorised test an open VNC session showed a live intruder; tester chatted in Notepad as a novice to extract the intruder's tool source, contact handles, country, age for the client's incident response.
- Next-chapter preview; references.
### Techniques, checks & commands
- Reference lessons only (no staging): public internal manuals/docs give insider vocabulary; default vendor switch passwords; asking for client software version is the recon step before a client-side payload; trust-based favours (print this PDF) bypass perimeter; branded clothing + schedule knowledge defeats gatekeepers.
- Defence mapped to each case: callback and directory verification for any request touching records; vendor/telco default credentials changed and remote dial-in closed; do not disclose software versions to unverified callers; never open attachments on sensitive terminals (payment terminals isolated, no webmail, no outbound internet); locked/shredded waste and vendor identity checks; no unauthenticated VNC exposed.
- Reporting note: engagement must be scoped to client staff only; intruder interaction in case 6 is an incident-response judgement call, not testing guidance.
### Maps to
- reference-only (case 6 loosely `mid-engagement-ir-detection`)

## SE Book Ch.9: Prevention and Mitigation
source: https://3bdo-fathi.github.io/posts/social-engineering-art-of-human-hacking-chapter-9/  ·  file: knowledge/3bdo-fathi/social-engineering/social-engineering-art-of-human-hacking-chapter-9.md
relevance: reference-only (defensive, useful for report remediation text)
### Topics (complete)
- Key takeaways: annual training is ineffective; make security personal; "lion's roar" chaos principle; verification scripts; non-punitive audits.
- Defence blueprint flowchart: continuous simulated phishing/vishing, two-person rule for financial/credential transfers, physical verification and escalation paths, no-fault reporting, FIDO2/WebAuthn hardware keys.
- 1. Why traditional defence fails against people: tech controls do not inspect human trust; fatalism ("shikata ga nai") vs raising attacker cost.
- 2. Six pillars: (1) identify attacks (red-flag emotional triggers: urgency, flattery, intimidation, guilt/pity, secrecy, social consensus); (2) personal security culture (DEF CON 18 SECTF results, tie to home life, live cracking and reverse-shell demos); (3) value of information (small breadcrumbs enable badge forging, shift-change entry); (4) software updates (old IE/Acrobat in SECTF; patching, sandboxed viewers, allowlisting, disable macros on untrusted files); (5) standardized verification scripts (ID, ticket/authorisation code, escalate to manager); (6) ethical SE audits (never fire/humiliate; scope limits; no families/homes; no fabricated evidence; no law-enforcement impersonation; emergency contact letter).
- 3. Lion's roar analogy: attackers exploit disasters, layoffs, tax season, manufactured IT panics; defence is pause and follow script.
- 4. Series master index table.
- References (NIST 800-53/800-50, SANS, Ponemon, CISA/NSA/FBI phishing guidance, NCSC).
### Techniques, checks & commands
- Remediation content usable when a program allows a phishing/SE finding: continuous awareness, two-person rule for payments/credential resets, out-of-band callback verification, FIDO2/WebAuthn keys (phishing-resistant MFA), patch/allowlist, no-fault reporting.
- Engagement rules of an ethical SE audit: written authorisation, scope limited to client staff and systems, emergency contact letter, no punishment of failures, debrief and coach.
- How SE findings are reported when a program explicitly permits them: describe scenario and controls tested, aggregate metrics (click/submit rates) without naming individuals, no real credential retention, remediation by process and phishing-resistant auth.
### Maps to
- reference-only; remediation language for `bb-doctrine-reporting`; `mfa-bypass` / arsenal `T-0017-webauthn-origin-suffix-check-admits-any-subdomain` defence context (FIDO2 as anti-phish)

## Creating a Keylogger for Authorized Security Audits
source: https://3bdo-fathi.github.io/posts/creating-a-keylogger-for-security-audits/  ·  file: knowledge/3bdo-fathi/standalone/creating-a-keylogger-for-security-audits.md
relevance: reference-only (malware-class endpoint tooling; no code reproduced here)
### Topics (complete)
- Intro and legal disclaimer: educational, authorised-only; value for malware analysis, IR, awareness.
- Introduction: the author describes a Python "enterprise" keylogger with log rotation, optional email reporting, special-key handling, formatted logs.
- Prerequisites: Python 3.6+, a keyboard-event library (pynput), written authorisation.
- Project structure: single script plus logs folder.
- Windows hook flow diagram: hardware key event -> kernel -> low-level keyboard hook (WH_KEYBOARD_LL via SetWindowsHookEx) -> logger -> CallNextHookEx -> foreground app.
- Building steps 1-7: imports; main class; rotating-file logging (10 MB x 5 backups, timestamped); key-press handler with a map of special keys to labels; optional SMTP email exfil of buffered keystrokes; start/stop methods; main entry with Ctrl+C handling.
- Complete code listing and testing steps (run, type, inspect log).
- Important legal notes: criminal/civil/employment consequences; get written permission.
- Next steps suggested by the author: screenshots, encrypted logs, hidden console, USB detection, encrypted network transmission.
- Conclusion; references (pynput docs, RotatingFileHandler, ATT&CK T1056.001, NIST SP 800-92).
### Techniques, checks & commands
- Reference only; no code reproduced. Concept: user-space global keyboard listener library + rotating logger + optional SMTP send of the buffer = commodity input-capture malware (ATT&CK T1056.001). The author's own "next steps" (stealth/hidden console, screenshots, network exfil) are malware-hardening features.
- Defender view: detect via unexpected processes registering low-level keyboard hooks (SetWindowsHookEx WH_KEYBOARD_LL), pynput/keyboard-library python processes, outbound SMTP from workstations, log files growing under user profiles; EDR rules for T1056.001; application allowlisting; on-screen/virtual keyboards and password managers/autofill reduce keystroke exposure; FIDO2 keys defeat captured passwords.
- Web bug-bounty relevance: none directly. Web analog is in-page keystroke capture via injected JS (XSS-based keylogging); under the Floor, XSS proof is a benign DOM marker only, never input capture.
### Maps to
- reference-only; `xss` (Floor: benign marker only, no exfil)

## Bucket summary (social-eng)
- posts covered: 10/10 (9 book chapters + keylogger post), all read in full
- new-card candidates: none (nothing in this bucket warrants a new web card; "phishing/pretext lure design" would be a methodology/reporting note, not a vuln card, and SE is normally out of scope)
- arsenal candidates: none (book summaries and a textbook keylogger; no specific web bug or novel web primitive)
- floor flags (mark reference-only):
  - All of Ch.1-9: social engineering of real people (pretexting, elicitation, vishing/phishing, impersonation, caller-ID spoofing); Floor 2 forbids testing real users, and programs almost always exclude SE. Reference only unless a program explicitly authorises it in writing.
  - Ch.2, Ch.8 (CEO/theme-park cases) and Ch.7 (SET): weaponised PDF/exploit lures, reverse shells, credential harvesters/site cloners, rogue USB drops: malware/phishing operations, never stage.
  - Ch.7: physical intrusion (lock picking, shove knives, bump keys, magnetic-lock bypass, RFID cloning), covert audio/video/GPS surveillance, caller-ID spoofing: physical/legal-risk material, reference only.
  - Ch.8: Mitnick telco switch takeover / impersonating law enforcement and government agencies, interaction with a live intruder: illegal-if-unauthorised or IR-only, reference only.
  - Ch.4: pretexting third-party carriers/banks and law-enforcement impersonation is explicitly illegal even under pentest contract.
  - Keylogger post: working keylogger malware with SMTP exfiltration and author-suggested stealth/exfil enhancements; code deliberately not reproduced; reference only.

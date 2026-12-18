# Next-pass plan — www authed surface (2026-12-15, from the WSTG coverage walk)

Source: the bb-wstg-auditor walk of the 2026-12-15 authed crawl against WSTG-CHECKLIST, plus every prior record (com2 + sibling).
Method: bb-hunt-methodology §1 step 4→5. Ranked by impact × exploitability × evidence, with ties broken by class priority.
Identities: see `scope.md` (A gamer-e92adsdef4, B ladnnin, D gamer-26e8c53, mailbox E-spare).

## Tier 1 — Claude can run end-to-end (no password typed, no CAPTCHA, no money, reversible or own-throwaway only)
| # | WSTG | Test | Who | Oracle |
|---|---|---|---|---|
| 1 | ATHN-09 | **Step-up bypass on `changeemail`**: `oldpassword` ABSENT / empty / `oldpassword[]=x` / HPP query-vs-body; `newemail` = E-spare | D | D's email actually changes (settings readback + confirm mail in E-spare). `success:true` alone ≠ finding |
| 2 | SESS-05 | **CSRF on the blog REST controller** (not the dispatcher): comments POST / votes / reactions / DELETE / PATCH report, with (a) no usid, (b) a foreign usid, (c) no X-Requested-With, text/plain | D | 201/204 + stored → vulnerable; csrf_error/4xx → safe. Clean up |
| 3 | ATHZ-04 | **Partner invoice by foreign `paymentId`**: B reads its own ids; A and D request `?process=downloadPartnerInvoice&paymentId=` | B→A,D | A/D get application/pdf (keep ct/len/sha256 only) |
| 4 | ATHZ-04 | **Billing address book cross-account**: A creates a dummy address; D `selectBillingAddress address_id=<A's>` and `saveBillingAddress current_address[id]=<A's>` (never delete) | A,D | A's address is rendered for D or changed on A's readback |
| 5 | INPV-05 | **SQLi / type confusion on the blog controller**: `id'`, `AND 1=1/1=2`, `reaction=drooling'`, array params; + deferred verb tampering (PUT/PATCH/X-HTTP-Method-Override on own comment) | D | boolean/500/error differential; second edit route skips the ownership check |
| 6 | INPV-14 (step 1) | **Order invoice PDF**: download B's own 175040813 invoice twice, diff /CreationDate + /ID, extract which text fields come from the profile | B | Generated per request → step 2 becomes worth asking for |
| 7 | CLNT-04 | **Discord connect `redirect_to`** off-origin (D1) + register/login `redirectionUrl` reflection read from the captured responses | A | redirect_to is echoed into state or honoured after OAuth |
| 8 | ATHN-09 (P6) | **Consumed reset link replay**: one GET of the old 33257291 link | — | 302 → `?process=newpassword` = the token was not consumed |
| 9 | CLNT-12 | localStorage / sessionStorage / IndexedDB dump, logged in and after logout | A | usid/PII/token persists (Info ceiling) |

## Tier 2 — needs the operator (password, CAPTCHA, 2FA, a real-account change, or money)
| # | WSTG | Test | Why gated |
|---|---|---|---|
| 1b | ATHN-09 | `changepass` omission/array arms; `delete_account password[]` on a throwaway | sets a password / destroys an account |
| 3 | ATHN-05/SESS-06 | `auto` remember-me survival across logout, changepass and reset (sibling Part A, never fired; pre-committed Medium-High) | logins/passwords, reCAPTCHA |
| 4 | SESS-08 | Session puzzling while 2FA-pending or reset-pending (authed endpoints honoured mid-auth?) | needs a 2FA-ON account |
| 5 | ATHN-09 / T-0014 | `dissociateUserFromAccount` + password-less `delete_account` on SSO-only accounts | sets a password; Google test identity; B unlink may be irreversible |
| 6b | INPV-14 / SSRF | TCPDF order invoice: benign marker, then `<img src=OAST>`, via B's profile/address | edits B's real profile |
| 9b | ATHN-09 / INPV-17 | Reset-token tamper, older-token survival, `X-Forwarded-Host` in the reset mail | reset request is reCAPTCHA-gated |
| 11 | ATHZ-04 | `confirm_friend` on someone else's behalf | `/en/user/*` CF-challenged under automation; operator passes the challenge |
| 13 | IDNT-02 | Registration mass-assign, pre-activation use, federated pre-ATO merge | reCAPTCHA + password + Google identity |
| 14 | BUSL-02 | `partner_register` mass-assign (status/commission/managed) | writes payout identity on A |
| 2 | BUSL-03 | Unsigned Adyen IPN `success:false` against A's own pending orders (runsheet-payment-flow P3) | **forged payment-provider notification to prod; explicit per-action yes + void plan required** |

## Out of floor (not planned)
Brute force / lockout ladders (ATHN-03) · gift-card and e-wallet races, `pay`, `transfer_money`, `partnerPayment` (BUSL-04) · `cancel_preorder` refunds · support ticket / attachment / thread (bug-bounty intake channel) · permanent public reviews and feedback · partner-invoice injection (needs a new real payout) · gift-code probing on /en/redeem/.

## Covered / N/A (auditor)
INFO, CONF, ERRH, CRYP covered. HSTS is now present on authed routes, which supersedes notes.md:157. CSP is still absent (known). N/A: security questions, default creds, LDAP/XML/SSI/XPath/exec inputs, Flash, websockets, CBC tokens, GraphQL.

## Tier 1 RESULTS (fired 2026-12-15 ~14:47–15:00Z by Claude in recorded windows; evidence under `evidence/<item>-2026-12-15/`)
| # | Result | Disposition |
|---|---|---|
| 1 changeemail step-up | wrong pw / ABSENT / empty / `oldpassword[]` / pw only in query → account email unchanged (GTM dataLayer + settings), no mail to E-spare; form just re-renders with the input | REFUTED |
| 2 blog REST CSRF | reactions: no usid / bogus usid → `csrf_error`; no XRW + usid → 201 (XRW is not the control, usid is); text/plain → 400; comment POST without usid → 401 "Invalid request" | REFUTED |
| 3 partner invoice foreign paymentId | owner B → 302 to a presigned S3 URL (`s3.eu-central-1/com.instant-gaming.partners-files/<paymentId>/auto_invoice_partner_<date>-<id>.pdf`); A and D → 200 partnership HTML, no PDF | REFUTED. Follow-up anonymous unsigned GET on object + bucket list → both 403 AccessDenied (bucket private) → REFUTED |
| 4 billing address x-acct | select A's 23867810 from D → "billing address is not found"; save with `current_address[id]=A's` → creates a new D-owned address, A unchanged | REFUTED (D dummy removed) |
| 5 blog SQLi / type / verbs | path id digit-routed (anything else → 404); vote/reaction allowlisted (quote/list/array → 400); PUT/PATCH → 405 (stock Apache page = Apache behind nginx, Info); X-HTTP-Method-Override → 404 | REFUTED (probe comment 28067 removed) |
| 6 order invoice PDF | B's 175040813 invoice is **regenerated per request** (CreationDate/ID differ 3 s apart). Producer **TCPDF 8.92.1** (tc-lib line, not 6.11.x) | step 2 (benign marker via B's billing name/address) is WORTH ASKING. Tier 2 because it edits B |
| 7 discord redirect_to (D1) | not propagated: authorize `redirect_uri` is fixed `/user/connect/discord?context=discord_bot` | D1 refuted; post-OAuth honouring (D2) needs an operator Discord identity |
| 8 reset link replay | skipped: unknown whether the link was ever consumed, and opening it in a logged-in window adds a reset context | not run |
| 9 browser storage | only tracker ids (_uetsid/_uetvid, tt_*, NRBA); no usid/email/token; no IndexedDB | REFUTED (nothing) |


## Tier 2 item 6b RESULT (2026-12-15, operator-approved)
Order-invoice PDF injection via B's billing address → **REFUTED for existing orders.** The invoice is regenerated per request but prints the ORDER-TIME billing snapshot. With the marker address selected, the text was identical to the baseline. Billing address fields are stored raw (no stripping), so a marker would only reach the PDF on a NEW order, which needs `pay` (out of floor). B restored: dummy 23546684 → 23868675 (identical values), 23546701 selected. Side fact: `saveBillingAddress` has no edit path (an id is ignored and it always creates); the cap is 10 addresses.

## Tier 2 item 3 RESULT (2026-12-15): `auto` remember-me lifecycle on D
ARM0 control OK (auto alone re-auths and rotates). **ARM3 logout → revoked. ARM1 password change → revoked** (replays in a clean jar were rejected and the cookie deleted; the change was confirmed by the 'Your password was modified' mail). Open: ARM4 (replay an already-rotated token) and ARM2 (emailed reset). Both need one more operator login/reCAPTCHA.

## Tier 2 item 6b FOLLOW-UP (2026-12-15 ~15:45Z, payment-lane session)
The "new order needs `pay` (out of floor)" blocker doesn't hold. `pay` creates a pending order with no money moved (PayPal never approved), and IG serves an invoice for unpaid orders. That was run on A: the marker name/address print **literally** in the NEW order's invoice (W 190348106), with identical fonts. **6b REFUTED end-to-end.** Details: `execution/runsheet-payment-flow-2026-12-15.md` (Follow-ups), `evidence/payment-invoice-chain-2026-12-15/`.

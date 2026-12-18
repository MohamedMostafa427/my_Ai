# READY TO FILE — paste `submission.txt` into the IG support form (plain text). This .md is the same text, for the record.

**Subject:** Information disclosure (Low): FastSpring private key and Chatwoot identity key in the archived Instant Gaming Hosting app (servers.instant-gaming.com)

## Summary
The Internet Archive holds copies of the Instant Gaming Hosting web app ("The official hosting platform of Instant Gaming") that was served on https://servers.instant-gaming.com. Its client-side files contain two credentials that are meant to stay on a server:

1. A structurally valid 2048-bit RSA private key (checked locally with openssl; never used against any live service), hard-coded in the app as the default value of the setting fastSpring.sblPrivateKey, which, going by its name, is the private key for FastSpring Store Builder (SBL) secure payloads. The archived Instant Gaming configuration does not set sblPrivateKey, so, by code inspection, the hard-coded default is the value the app uses.
2. A Chatwoot identity-validation key (configuration field chatwootSecretKey), which the app uses in the browser to compute the identifier_hash it passes to $chatwoot.setUser.

Both belong to the external hosting platform the app runs on (see WHO OPERATES IT), not to Instant Gaming's own systems. I am reporting this because the app was served under your brand on an instant-gaming.com subdomain, so that you can pass it to that operator for rotation.

## Suggested severity
Low (P4) at most. This may well be assessed as Informational, and I defer entirely to your rating. CVSS 3.1 for the exposure alone: AV:N/AC:L/PR:N/UI:N/S:U/C:L/I:N/A:N (5.3). The host is retired, the only exposure path is the public archive, and I never tested the keys, so no downstream impact is demonstrated.

## Scope
servers.instant-gaming.com is a subdomain of instant-gaming.com, and your team confirmed in ticket 12889489 that all subdomains related to instant-gaming.com may be tested. The host is publicly listed in Certificate Transparency logs and in 43 Internet Archive captures (2025-02-06 to 2025-10-15). No request was sent to the host or to any vendor system: everything below comes from the public archive.

## Affected asset
- Host: servers.instant-gaming.com (Instant Gaming Hosting, a white-label app run by an external hosting operator). It is now parked: DNS returns no A/AAAA records (a "v=spf1 -all" TXT record remains; checked 2026-12-12), so no live system serves these files today.
- Archived files, captured 2025-09-26 (the original responses came from Amazon S3 through CloudFront):
  - main.dart.js: the compiled Flutter web bundle (last modified 2025-09-17). It contains the private-key default and the Chatwoot code.
  - core-config.json?cachebuster=1758915653694: the Instant Gaming tenant configuration (last modified 2025-02-03). It contains chatwootSecretKey and does not contain sblPrivateKey.

## Who operates it
The configuration points to third-party domains, not to Instant Gaming infrastructure: cookie domain pockethost.app, images on cdn.assets.pockethost.app, FastSpring storefront pockethostapp.onfastspring.com, API https://instantgaming.coreapi.xrealm.cloud/api/, and legal pages on pockethost.app. In Certificate Transparency, one Amazon-issued certificate (CertSpotter id 14772997081, valid 2026-05-05 to 2026-11-18) covers servers.instant-gaming.com together with *.pockethost.app, *.xrealm.com and other customers' hostnames, which indicates that a single hosting operator runs this platform for several tenants.

## Steps to reproduce (public archive only; neither key needs to be used)
1. curl "https://web.archive.org/web/20250926194053id_/https://servers.instant-gaming.com/core-config.json?cachebuster=1758915653694"
   Result: HTTP 200 JSON. chatwootSecretKey is present. Neither the top level nor the fastSpring object contains sblPrivateKey.
2. curl --compressed -o main.dart.js "https://web.archive.org/web/20250926194050id_/https://servers.instant-gaming.com/main.dart.js"
   Result: HTTP 200, 8,702,618 bytes after decompression (SHA-256 begins fa33a30d).
3. Search main.dart.js for sblPrivateKey. The setting is read with a nullable decoder, f=A.aq(e.h(f,"sblPrivateKey")), and the next statement is if(f==null)f="-----BEGIN PRIVATE KEY-----\n... The key literal starts at byte offset 1,437,145. Because the configuration omits the setting, the hard-coded key is the effective value.
4. Copy the PEM text (turn the \n escapes into line breaks) and check it locally: openssl rsa -check -noout prints "RSA key ok"; the key is 2048-bit.
5. Search main.dart.js for identifier_hash. The app computes an HMAC over the signed-in user's Firebase uid, keyed with chatwootSecretKey, and passes the result as identifier_hash to $chatwoot.setUser. (The HMAC uses a 64-byte block; the hash function's name is removed by minification, and Chatwoot's documented scheme is HMAC-SHA256.)

## Evidence (fingerprints only; this report contains no key material)
- RSA private key: "RSA key ok", 2048-bit. SHA-256 of the public key (SPKI, DER): 4fa87b738f27700cb460585e9846b7dacb4e0ce800c48b0108a40318a248473d. The operator can compare this with the public certificate registered in its FastSpring store to see whether the key is still in use, without touching the private key.
- Chatwoot key: 24 alphanumeric characters, SHA-256 f757a403ee9e487cec7327097b11ce67728c0fc5a558702c446faec430b9dca4. The operator can compare this with its inbox's identity-validation (HMAC) token.
- Public-by-design identifiers in the same configuration, not reported as secrets: fastSpring.dataAccessKey, gleapApiToken, firebaseTenantId.
- Video PoC: not applicable, as no live system is involved; the steps above reproduce everything from the public archive.

## Security impact
Demonstrated: two credentials that must stay server-side are publicly retrievable from the archived copy of an app served from an instant-gaming.com subdomain. They should be treated as compromised and rotated.

Not demonstrated (never tested, and I will not test them): whether either key is still live. If the FastSpring store still trusts this key pair, a holder could create forged secure storefront payloads, for example to change prices at checkout. If a live Chatwoot inbox still uses this key, a holder who also has that inbox's public website token and a user's identifier could pose as that user in identity-validated support chat. Because the private key is a default in shared platform code, other tenants of the same platform may also be affected.

## Remediation
- Pass this report to the hosting operator so it can rotate the FastSpring key pair and the Chatwoot identity-validation key.
- Remove the hard-coded private-key default from the client bundle (a missing setting should fail closed), and compute FastSpring secure payloads and the Chatwoot identifier_hash on a server only.
- Because the default sits in shared platform code, the operator should check its other tenants.
- Once you have verified this report, you may ask the Internet Archive to remove the affected captures.

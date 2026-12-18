# Android Security Internals + Mobile Pentesting + TLS pinning

> Paraphrased source notes distilled 2026-12-15 from https://3bdo-fathi.github.io (mirror: `knowledge/3bdo-fathi/`). Part of skill `bb-hunt-methodology`; the Floor (`SYSTEM-PROMPT.md §1`) outranks every line here, and `SKILL.md §4` lists the standing overrides. Each `## Bucket summary` ends with the **floor flags** for this file — those items are reference-only. Techniques are leads for hypotheses, never evidence; prove on-target and pass the 8-gate.

> Organisation note: the Mobile Pentesting Guide posts come first (they are the operational checklist:
> static -> dynamic -> component attacks -> TLS pinning). The 13 Android Security Internals chapters follow
> (platform internals that explain *why* each check works). Every post section keeps the BRIEF format
> (Topics / Techniques / Maps to). A consolidated mobile-testing checklist sits just before the Bucket summary.
> No existing card in cardlist.txt is mobile-specific; mobile material maps to global skills
> `apk-redteam-pipeline`, `sec-88` (Android/iOS pentest section) and to web cards only where the
> app hands off to web/API surface (firebase, open-redirect, xss, idor, sqlite-injection, client-side-path-traversal, oauth).

## Mobile Penetration Testing Guide: Chapter 1 - Modern Lab Setup, Architecture & Testing Methodology
source: https://3bdo-fathi.github.io/posts/mobile-pentesting-guide-chapter-1/  ·  file: knowledge/3bdo-fathi/mobile-pentesting/mobile-pentesting-guide-chapter-1.md
relevance: mobile
### Topics (complete)
- MASTG 5-phase pipeline: scope/architecture -> static (SAST) -> dynamic (DAST) -> network & crypto -> reporting.
- Alternative 5-phase lifecycle diagram: recon & intel, static, dynamic, IPC & component auditing, network & API testing (BOLA, business logic, WebSockets, gRPC).
- Comprehensive Android AppSec checklist table (9 domains: network/transport, device & runtime defences, local storage, logs, UI protection, IPC, WebView, crypto & key mgmt, client code tampering).
- Android architecture stack: apps -> framework (Activity/Package/Telephony managers, providers) -> ART + Bionic + WebKit -> HAL -> Linux kernel (Binder, UIDs, SELinux).
- Sandboxing: one Linux UID per app (u0_a145 = UID 10145); /data/data/<pkg> is drwx------ owned by that UID.
- SELinux MAC in Enforcing mode; apps confined in `untrusted_app` domain.
- Binder IPC via /dev/binder: kernel-mediated RPC with UID verification.
- Lab choice: rooted physical device (Pixel) vs AVD emulator — pros/cons.
- Rooted AVD prep: Google APIs image (not Google Play image), writable system, disable-verity, remount.
- Core toolchain: ADB, jadx, apktool, MobSF, drozer, Frida, objection, Burp, Ghidra.
- Vulnerable practice targets: InjuredAndroid, Sieve, InsecureBankv2.
- Lab cheat-sheet + references (MASVS, MASTG, AOSP security docs, MITRE ATT&CK Mobile T1404/T1418/T1426).
### Techniques, checks & commands
**Checklist domains (use as test-plan columns)**
- Network: TLS enforced? custom CA trusted? pinning present/bypassable? `cleartextTrafficPermitted` allowed? -> Burp/Caido + Frida/objection + read NetworkSecurityConfig.
- Runtime defences: root/emulator/debugger (`ptrace`) detection, integrity checks -> Magisk DenyList, Zygisk, Frida anti-root scripts, Smali patch.
- Local storage: plaintext SharedPreferences, unencrypted SQLite, external-storage files, world-readable files -> `adb shell`, `sqlite3`, `run-as <pkg>`, `strings`, MobSF.
- Logs: tokens/PII in logcat, crash dumps -> `adb logcat`, `pidcat`, grep.
- UI: screenshot in recents (missing `FLAG_SECURE`), keyboard caching on sensitive fields (needs `textNoSuggestions`) -> manual + `adb shell screencap`.
- IPC: exported activities, intent redirection, broadcast interception, provider SQLi + path traversal -> drozer, `am`, `content`.
- WebView: JS bridges (`addJavascriptInterface`), `file://` access, universal file access, XSS -> drozer, Chrome remote debugger (chrome://inspect), Frida.
- Crypto: hardcoded symmetric keys, ECB, static IVs, weak PRNG, Keystore misuse -> jadx, Ghidra, Frida crypto hooks.
- Tampering: Smali modification, signature-check bypass, repackaging -> apktool, uber-apk-signer, zipalign, Ghidra.
**Sandbox check**
- `ls -la /data/data/ | grep com.target.app` -> expect `drwx------ u0_aNNN u0_aNNN`; anything world-readable inside the app dir is a local data-exposure finding.
**Rooted AVD**
- Image: Google APIs x86_64 (e.g. API 33). `emulator -avd Pixel_6_API_33 -writable-system -no-snapshot-load`
- `adb root` ; `adb disable-verity` ; `adb reboot` ; `adb root` ; `adb remount`
**ADB essentials**
- `adb devices -l` ; `adb shell pm list packages | grep target` ; `adb shell pm path com.target.app` ; `adb pull <path>/base.apk ./target_base.apk` (also pull split_*.apk if present)
- `adb shell ps -A | grep com.target.app` ; `adb shell "logcat --pid=$(adb shell pidof -s com.target.app) -v time"`
- `adb shell getprop ro.build.version.release` (Android version)
**jadx**: `jadx-gui target.apk`; Preferences -> enable Deobfuscation, enable "Show inconsistent code"; File -> Save as gradle project (then grep the tree).
**apktool/sign**: `apktool d target_base.apk -o ./out/` ; `apktool b ./out/ -o patched.apk` ; `zipalign -v 4 patched.apk aligned.apk` ; `keytool -genkey -v -keystore debug.keystore -storepass android -alias androiddebugkey -keypass android -keyalg RSA -keysize 2048 -validity 10000` ; `apksigner sign --ks debug.keystore --ks-pass pass:android --out signed.apk aligned.apk`
**MobSF**: `docker run -it --rm -p 8000:8000 opensecurity/mobsf:latest` -> upload APK at http://127.0.0.1:8000 -> manifest audit, secrets, dangerous APIs.
**drozer**: `adb install drozer-agent.apk` ; `adb forward tcp:31415 tcp:31415` ; enable embedded server in agent ; `drozer console connect` ; `dz> list` ; `dz> run app.package.info -a com.target.app`
**Frida/objection**: `pip install frida-tools objection` ; `adb shell getprop ro.product.cpu.abi` (pick matching frida-server) ; `adb push frida-server-16.x.x-android-x86_64 /data/local/tmp/frida-server` ; `chmod 755` ; `adb shell "/data/local/tmp/frida-server &"` ; `frida-ps -U` ; `objection -g com.target.app explore`
**BB angle**: phase 5 (network & API) is where web findings come from — BOLA, business logic, payment flows, WebSockets, gRPC behind the app.
### Maps to
- skills: `apk-redteam-pipeline`, `sec-88` (Android pentest), `idor`, `business-logic`, `websocket`, `grpc-web`
- cards: methodology/cards/vuln/web-api-pentesting.md, methodology/cards/vuln/idor.md, methodology/cards/vuln/grpc-web-pentest.md, methodology/cards/vuln/websocket-attacks.md

## Mobile Penetration Testing Guide: Chapter 2 - APK Dissection, Reverse Engineering, Smali Patching & Native Layer Analysis
source: https://3bdo-fathi.github.io/posts/mobile-pentesting-guide-chapter-2/  ·  file: knowledge/3bdo-fathi/mobile-pentesting/mobile-pentesting-guide-chapter-2.md
relevance: mobile
### Topics (complete)
- Why static first; obfuscation (ProGuard, R8, DexGuard), multidex, logic moved to native via JNI.
- APK anatomy: AndroidManifest.xml (binary XML), classes*.dex, resources.arsc, res/, assets/, lib/<abi>/, META-INF/ (MANIFEST.MF, CERT.SF, CERT.RSA).
- APK signing schemes v1 (JAR; Janus CVE-2017-13156), v2 (Android 7, whole-file), v3 (Android 9, key rotation proof), v4 (Android 11, .idsig Merkle tree for streaming install).
- Decompilation pipeline: apktool (lossless Smali + decoded XML) vs jadx (lossy Java, cross-refs).
- Why Smali matters (1:1 with bytecode; safe rebuild when jadx fails on flattening/reflection).
- Dalvik register architecture: register-based, vN locals, pN params, p0=this in instance methods.
- Dalvik type descriptors (Z B C S I J F D V L...; [).
- Core Smali instructions: const/4, const-string, if-eqz/if-nez/if-eq, goto, invoke-virtual/static/direct, move-result.
- Practical tampering: defeat root detection (short-circuit method; invert conditional).
- Rebuild, zipalign, sign, verify, install.
- Native layer: JNI, System.loadLibrary, `native` methods, Ghidra import of lib/*.so.
- Static JNI naming `Java_<pkg>_<Class>_<method>`; dynamic registration via JNI_OnLoad + RegisterNatives.
- Frida hook at the Java/native boundary to dump decrypted secrets.
- MobSF static triage checklist (manifest flags, secrets, crypto, WebView settings).
- Cheat-sheet + references (MASVS-CODE, MASTG, smali/baksmali, Ghidra) + ATT&CK T1406/T1407/T1444.
### Techniques, checks & commands
**Where secrets/endpoints hide (BB surface harvest)**
- `assets/` (bundled JS, certs, config JSON), `res/raw/` (.p12/.pem/.key), `res/values/strings.xml` (API keys, Firebase URL `*.firebaseio.com`, `google_api_key`), `resources.arsc`, `lib/*/*.so` (`strings -n 8 lib.so | grep -iE 'https?://|api|key|secret'`).
- MobSF flags: hardcoded AWS / Google Maps / Firebase keys; private keys in assets or res/raw.
- Native secrets: if jadx shows `public static native String getApiKey()` -> hook it with Frida rather than reverse it (see below) -> the returned value is the key; then test what the key reaches on the API (scope permitting; report, do not abuse).
**Manifest red flags**
- `android:debuggable="true"` -> JDWP debugger attach possible.
- `android:allowBackup="true"` -> `adb backup` extracts the app sandbox.
- exported activities/services/providers without `android:permission`.
**Code red flags**: DES/MD5/SHA1, hardcoded IV, AES/ECB, `setAllowUniversalAccessFromFileURLs(true)` in WebView.
**Signing**: v1-only signed APK on old Android -> Janus (prepend DEX to APK without breaking v1 hashes). Check with `apksigner verify --verbose --print-certs app.apk`.
**Smali patching**
- Registers: `.registers N` total; params occupy the last slots; long/double take 2 registers.
- Short-circuit a boolean check: replace body with `.registers 1` / `const/4 v0, 0x0` / `return v0` (root check -> false).
- Invert branch: `if-nez v0, :license_ok` -> `if-eqz` or replace with `goto :license_ok`.
- Rebuild chain: `apktool b ./src/ -o patched.apk` ; `zipalign -v -p 4 patched.apk aligned.apk` ; `apksigner sign --ks ~/.android/debug.keystore --ks-pass pass:android --key-pass pass:android --out final.apk aligned.apk` ; `apksigner verify --verbose final.apk` ; `adb install -r final.apk` (uninstall original first if signature differs).
- `apktool d -r target.apk -o out` (`-r` = don't decode resources; faster, safer rebuild when only Smali is patched).
**Native (.so)**
- `readelf -Ws libnative-lib.so | grep -i JNI` -> static exports `Java_com_target_core_SecurityCore_verifyIntegrity`.
- No `Java_` symbols -> find `JNI_OnLoad` in Ghidra -> look at `RegisterNatives` -> the `JNINativeMethod{name, sig, fnPtr}` array points to real implementations.
- Frida hook at Java boundary: `Java.perform(()=>{const C=Java.use("com.target.core.SecurityCore"); C.decryptMasterToken.implementation=function(p){const r=this.decryptMasterToken(p); console.log("[+] "+r); return r;};});` run `frida -U -f com.target.app -l hook.js`.
**Decision rule**: client-side root/licence/premium checks are bypassable by definition; they are only a BB finding when the *server* trusts the client result (e.g. a paid feature unlocked server-side by a client flag) — test the API, not the patch.
### Maps to
- skills: `apk-redteam-pipeline`, `sec-88`, `token-scan`, `business-logic`
- cards: methodology/cards/recon/github-leaked-secrets.md (secret triage), methodology/cards/vuln/firebase-realtime-database.md, methodology/cards/vuln/business-logic-vulnerabilities.md

## Mobile Penetration Testing Guide: Chapter 3 - Android Component Security, IPC & Deep Link Hijacking to RCE
source: https://3bdo-fathi.github.io/posts/mobile-pentesting-guide-chapter-3/  ·  file: knowledge/3bdo-fathi/mobile-pentesting/mobile-pentesting-guide-chapter-3.md
relevance: mobile
### Topics (complete)
- Android IPC architecture: Intents routed by ActivityManagerService (system_server) over Binder; four component types (activities, receivers, providers, services).
- Explicit vs implicit intents (named class vs action/data/category resolution).
- Mapping attack surface with drozer (`app.package.attacksurface`).
- `android:exported` semantics and the Android 12 (API 31) rule: intent-filter components must declare exported explicitly; before 12 an intent-filter implied exported=true.
- Exported activities & intent spoofing: bypass PIN/biometric gate by launching an internal screen directly.
- Injecting intent extras (strings, floats, booleans) into exported activities.
- Broadcast receivers: injection (forged broadcast to exported receiver) and sniffing (implicit broadcast carrying tokens/OTP caught by a rogue receiver).
- Intent redirection / confused deputy: exported proxy unparcels a nested Intent and starts it with the victim UID -> reach unexported components/FileProvider.
- Deep links (custom scheme) & App Links (https verified); manifest audit for VIEW + BROWSABLE; handler logic; chaining an unvalidated `url` param into an internal WebView with a JS bridge.
- Hardening: exported=false default, signature-level permissions, validate nested intents against allow-list, deep-link domain allow-list.
- IPC cheat-sheet + references (MASVS-PLATFORM, drozer, Frida, objection) + ATT&CK T1428/T1437/T1440.
### Techniques, checks & commands
**Enumerate**
- `dz> run app.package.attacksurface com.target.app` -> counts of exported activities/receivers/providers/services + debuggable flag.
- `dz> run app.activity.info -a com.target.app` ; `dz> run app.broadcast.info -a com.target.app` (look for `Permission: null`) ; `app.service.info` ; `app.provider.info`.
- Manifest grep (apktool output): `grep -nE 'exported="true"|<intent-filter|android:permission|BROWSABLE|android:scheme|android:host|pathPrefix|pathPattern' AndroidManifest.xml`.
- Decision: targetSdk < 31 and component has `<intent-filter>` without `android:exported` -> treat as exported.
**Exported activity -> auth-gate bypass**
- `adb shell am start -n com.target.app/com.target.app.AdminDashboardActivity` or `dz> run app.activity.start --component com.target.app com.target.app.AdminDashboardActivity`.
- Signal: internal screen renders without PIN/login. Then check whether the *server* calls it makes succeed without a session (that is the web-relevant impact; a UI-only bypass with no backend data is usually low).
- Extras: `dz> run app.activity.start --component <pkg> <cls> --extra string recipient X --extra float amount 1.00 --extra boolean is_admin true`; ADB equivalents `--es`, `--ei`, `--ez`, `--ef`.
**Broadcasts**
- Inject: `adb shell am broadcast -a com.target.app.ACTION_X -n com.target.app/.receivers.SomeReceiver --es key value` / `dz> run app.broadcast.send --action ... --component ... --extra string k v`.
- Sniff: register a receiver for the app's custom implicit action (drozer `app.broadcast.sniff --action <action>`) -> signal = tokens/OTP in captured extras.
**Intent redirection (confused deputy)**
- Source grep in jadx: `getParcelableExtra(` + `startActivity(` / `startService(` / `sendBroadcast(` / `setResult(` on an attacker-supplied Intent; also `Intent.parseUri(`.
- PoC shape: helper app builds inner Intent `setClassName("<pkg>","<pkg>.internal.Unexported")` and wraps it as extra `next_intent` of an Intent to the exported proxy. Signal: unexported component starts (benign marker: open a non-sensitive internal screen, or a FileProvider read of the app's own non-PII file).
- Note: inner intent with `FLAG_GRANT_READ_URI_PERMISSION` + content:// URI of the app's FileProvider -> file read from victim sandbox.
**Deep links (web<->app boundary — main BB value)**
- Find: activities with `android.intent.action.VIEW` + `android.intent.category.BROWSABLE` + `<data android:scheme/host/pathPrefix>`.
- Fire: `adb shell am start -W -a android.intent.action.VIEW -d "targetbank://webview/load?url=https://example.test/marker.html"`.
- Trace handler: `getIntent().getData()` -> `getQueryParameter("url"|"redirect"|"next"|"link")` -> passed to WebView `loadUrl` / `startActivity` / OkHttp without host allow-list -> open-redirect-into-WebView.
- Escalation if WebView has `addJavascriptInterface` (e.g. `window.AndroidBridge`): attacker page can call bridge methods (e.g. token getter). Floor-safe proof: page calls the bridge and writes a benign DOM marker / `console.log(typeof window.AndroidBridge)` observed via chrome://inspect — never exfiltrate a real token.
- Delivery vectors: browser link (`<a href="targetbank://...">`), `intent://` URL from a web page, SMS/email (do not phish real users).
**Hardening checks to report against**: no `android:permission` / no `protectionLevel="signature"` on cross-app components; nested intents forwarded without component allow-list; deep-link URLs not host-validated.
### Maps to
- skills: `sec-88` (deeplinks/intents), `apk-redteam-pipeline`, `open-redirect`, `xss`, `oauth`
- cards: methodology/cards/vuln/open-redirect.md, methodology/cards/vuln/xss-cross-site-scripting.md, methodology/cards/vuln/oauth-to-account-takeover.md (deep-link redirect_uri), methodology/cards/vuln/client-side-path-traversal.md

## Advanced Mobile Pentesting Playbook: Bypassing Modern TLS Pinning in Android & Hybrid Apps
source: https://3bdo-fathi.github.io/posts/mobile-pentesting-playbook-tls-pinning-bypass/  ·  file: knowledge/3bdo-fathi/mobile-pentesting/mobile-pentesting-playbook-tls-pinning-bypass.md
relevance: mobile (gatekeeper for all web/API testing of the app backend)
### Topics (complete)
- Why simple proxies fail: since Android 7 (API 24) apps ignore user-installed CAs by default.
- Trust path: system store `/system/etc/security/cacerts` vs user store `/data/misc/user/0/cacerts-added`.
- Tier 1 — Network Security Config (`res/xml/network_security_config.xml`, trust-anchors `system` only, `cleartextTrafficPermitted`).
- Tier 2 — app-level pinning (OkHttp `CertificatePinner` with `sha256/<SPKI-hash>` pins; `SSLPeerUnverifiedException` on mismatch).
- Frida bypass for native Java apps: Conscrypt `TrustManagerImpl.checkTrustedRecursive` hook; OkHttp3/4 `CertificatePinner.check` / `check$okhttp` stubs.
- Flutter/hybrid challenge: own BoringSSL inside `libflutter.so`, Dart AOT in `libapp.so`, ignores system CA store and system proxy.
- Reversing BoringSSL verify routine (`ssl_verify_result` / `session_verify_cert_chain`, `ssl_verify_ok` == 0) in ARM64.
- Frida `Memory.scan` pattern scanning of libflutter.so + `Interceptor.attach` onLeave retval -> 0; fallback to exported `SSL_set_custom_verify` / `ssl_crypto_x509`.
- Forcing non-proxy-aware apps through Burp: iptables NAT DNAT of 80/443 to Burp in invisible-proxy mode.
- Defensive counter-engineering: StrongBox-backed Keystore keys, Play Integrity API, symbol stripping + OLLVM flattening, server-verified signed nonces.
- Cheat-sheet (objection one-liners, frida spawn/attach) + references (MASVS-NETWORK/RESILIENCE, Android NSC docs, HackTricks, objection, Burp).
### Techniques, checks & commands
**Triage which tier blocks you (decision tree)**
1. No traffic in Burp at all -> app is not proxy-aware (Flutter/Xamarin/React Native custom stack, or `Proxy.NO_PROXY`) -> use iptables redirect (below) or a VPN-style capture.
2. TLS handshake errors in Burp ("client failed to negotiate"/unknown CA) -> CA not trusted: read `network_security_config.xml`; if `<certificates src="user"/>` absent, either install Burp CA into the *system* store (rooted/AVD with `-writable-system`) or patch the NSC to add `src="user"` and rebuild/sign.
3. CA trusted but still failing for specific hosts -> app pinning: look for `<pin-set>` in NSC, `CertificatePinner`, `sha256/` strings in jadx, custom `X509TrustManager`, or `libflutter.so` in `lib/`.
- jadx greps: `CertificatePinner`, `sha256/`, `checkServerTrusted`, `X509TrustManager`, `HostnameVerifier`, `pin-set`, `TrustKit`, `SSLPeerUnverifiedException`.
**Java-layer bypass**
- One-liner: `objection -g com.target.app explore -q --startup-command "android sslpinning disable"`.
- Conscrypt hook: `Java.use("com.android.org.conscrypt.TrustManagerImpl").checkTrustedRecursive.implementation = function(certs,host,clientAuth,untrustedChain,trustAnchorChain,used){ return Java.use("java.util.ArrayList").$new(); }` (Android 7–15).
- OkHttp: `CertificatePinner.check.overload('java.lang.String','java.util.List').implementation = function(h,c){return;}` and OkHttp4 `CertificatePinner['check$okhttp'].overload('java.lang.String','kotlin.jvm.functions.Function0')`. Wrap in try/catch — class names are obfuscated in R8 builds (find the pinner by the `sha256/` string xref in jadx and hook the renamed class).
- Spawn (`-f`) not attach, so hooks land before the first TLS client is built: `frida -U -f com.target.app -l universal-ssl-bypass.js`.
**Flutter / native BoringSSL**
- Fingerprint: `lib/arm64-v8a/libflutter.so` + `libapp.so` in the APK.
- Locate `ssl_verify_peer_cert`/`session_verify_cert_chain` in Ghidra (string xrefs like `ssl_client`, `x509.cc`), confirm it returns 0 on success, then `Interceptor.attach(addr,{onLeave(r){r.replace(ptr(0));}})`.
- Wait-for-load loop: `Process.findModuleByName("libflutter.so")` with `setTimeout` retry.
- Fallback: enumerate exports for `SSL_set_custom_verify` / `ssl_crypto_x509` and null the callback arg.
- Caveat (desk note): the post's scan signature `ff 83 00 d1 f6 57 01 a9` is a generic ARM64 function prologue — it can match many functions and hooking all of them can crash the app; prefer a version-specific signature (e.g. from published per-Flutter-version patterns) or the Ghidra-located address. Treat the post's sample patterns as illustrative.
**Routing non-proxy-aware apps (rooted device)**
- Burp: Proxy settings -> listener on 0.0.0.0:8080 -> enable "Support invisible proxying".
- `sysctl -w net.ipv4.ip_forward=1` ; `iptables -t nat -F` ; `iptables -t nat -A OUTPUT -p tcp --dport 80 -j DNAT --to-destination <burp-ip>:8080` ; same for `--dport 443` ; `iptables -t nat -A POSTROUTING -p tcp --dport 8080 -j MASQUERADE`.
- Then `frida -U -f com.target.app -l bypass.js`.
**Root detection**: `objection -g com.target.app explore -q --startup-command "android root disable"` (covers `which su`, `test-keys`, Magisk path checks).
**Floor/evidence note**: the bypass is tooling, not a finding. Missing pinning on its own is typically informational in BB; the value is the API surface it unlocks (BOLA/IDOR, business logic, auth flaws). Capture decrypted API traffic to evidence/ (Burp project/HAR) per §9.1.
**Server-side checks it unlocks**: if the backend relies on Play Integrity / signed nonces, test whether the API actually enforces them (replay a request without the attestation header).
### Maps to
- skills: `sec-88` (SSL-pinning bypass), `apk-redteam-pipeline`, `idor`, `business-logic`, `websocket`
- cards: methodology/cards/tool/burp-suite.md, methodology/cards/vuln/web-api-pentesting.md, methodology/cards/vuln/idor.md

## Android Security Internals: Chapter 1 - Android's Security Model
source: https://3bdo-fathi.github.io/posts/android-security-internals-chapter-1/  ·  file: knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-1.md
relevance: mobile (platform internals; reference for why sandbox/IPC checks work)
### Topics (complete)
- Key takeaways: defence in depth (runtime -> Binder auth -> UID/GID -> SELinux -> kernel -> TEE/StrongBox); app sandbox via per-app UID from 10000 (AID_APP); kernel "Androidisms"; Zygote spawning; Binder as security backbone; Binder kernel bugs as LPE path.
- Architectural layers: Linux kernel; native userspace & HAL (`init`, `vold`, `netd`, `keystore`, `installd`, `servicemanager`); ART/Dalvik; framework services in `system_server` (AMS, PMS, WMS, ConnectivityService); app sandbox.
- Ashmem (`/dev/ashmem`): fd-passed shared memory, pin/unpin reclamation (ASHMEM_SET_NAME/SET_SIZE/PIN ioctls).
- Low Memory Killer: no swap; kills by `oom_score_adj` (foreground 0, visible 100, perceptible 200, service 500, cached 900–1000).
- Paranoid networking: socket creation gated by supplementary GIDs AID_INET 3003 (IP sockets) and AID_NET_RAW 3004 (raw/packet); no INTERNET permission -> no GID 3003 -> `socket()` EACCES.
- UID allocation matrix: 0 root, 1000 system, 1001 radio, 1002 bluetooth, 1003 graphics, 1004 input, 1005 audio, 1006 camera, 1017 keystore, 1023 media_rw, 2000 shell, 10000–19999 apps, 99000+ isolated.
- Sandbox directories: `/data/system/packages.list` maps pkg -> UID -> data dir -> seinfo -> GIDs; `/data/data/<pkg>` drwx------.
- Isolated processes (`android:isolatedProcess="true"`): UID 99000–99999, no supplementary GIDs, no system-service Binder calls.
- Boot: kernel -> /init (PID 1, init.rc, mounts, cgroups, loads /sepolicy, spawns servicemanager/vold/netd/debuggerd/surfaceflinger) -> Zygote (`/system/bin/app_process`).
- Zygote: preloads `/system/etc/preloaded-classes` + framework resources, listens on `/dev/socket/zygote`, forks apps (COW), drops to app UID via setgroups/setgid/setuid, sets SELinux context, calls `ActivityThread.main()`.
- Binder IPC deep dive: why Binder (one-copy mmap, kernel-stamped caller UID/PID, refcounting + `linkToDeath`); transaction pipeline (BpBinder proxy -> Parcel -> IPCThreadState -> `ioctl(BINDER_WRITE_READ)` -> driver BC_TRANSACTION, copies payload, stamps `sender_pid`/`sender_euid` -> BBinder `onTransact()` -> service checks `Binder.getCallingUid()`).
- Inspecting Binder state: `/d/binder/stats`, `/d/binder/proc/<pid>`, `service list`.
- Dalvik vs ART vs JVM (register vs stack, single classes.dex, 2-byte opcodes, shared constant pools, AOT `dex2oat` + profile-guided JIT); bytecode verifier as a safety barrier.
- Case study CVE-2019-2215 (Bad Binder): `binder_poll` wait-queue + `BINDER_THREAD_EXIT` frees `binder_thread` while epoll still references it -> UAF -> iovec spray -> kernel R/W -> overwrite creds and `selinux_enforcing`; used in-the-wild from a browser renderer.
- Chapter-2 preview (permissions, packages.xml, GIDs, grantUriPermission, StrandHogg CVE-2019-8660, confused deputy) + references.
### Techniques, checks & commands
- Map app UID/GIDs: `cat /data/system/packages.list | grep <pkg>` (root) -> last field lists supplementary GIDs (3003 = INTERNET). `adb shell id` inside `run-as <pkg>` shows the app identity.
- Verify sandbox perms: `ls -la /data/data/<pkg>` should be `drwx------ u0_aNN`. Any file in it with world-readable mode (`-rw-rw-r--`) or MODE_WORLD_READABLE -> cross-app data leak.
- Binder enumeration (root): `cat /d/binder/stats`, `cat /d/binder/proc/<pid>`, `service list` (registered system services; custom vendor services there are IPC surface).
- Server-side IPC authz pattern: services must check `Binder.getCallingUid()`/permissions — when auditing an app's exported AIDL/bound service, look for missing calling-UID/permission checks in `onTransact`/stub methods.
- Kernel/Binder LPE (CVE-2019-2215) is device-level reference knowledge, out of scope for web BB.
### Maps to
- skills: `sec-88` (Android internals background), `apk-redteam-pipeline`
- cards: none (platform internals; no web card fits)

## Android Security Internals: Chapter 2 - Permissions Architecture
source: https://3bdo-fathi.github.io/posts/android-security-internals-chapter-2/  ·  file: knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-2.md
relevance: mobile
### Topics (complete)
- Declaration (`<permission>`) vs request (`<uses-permission>`).
- Protection levels: normal (auto), dangerous (runtime prompt), signature (same signing cert, silent), signatureOrSystem/privileged (/system/priv-app).
- Modern protection flags: `privileged`, `development` (grantable via `pm grant`), `preinstalled`.
- PMS registration: parses framework-res.apk, scans /system/app, /system/priv-app, /vendor/app, /data/app; verifies signatures; persists to `/data/system/packages.xml` (sigs, perms, userId, codePath).
- Kernel GID mapping via `/etc/permissions/platform.xml` (INTERNET -> inet 3003, WRITE_EXTERNAL_STORAGE -> sdcard_rw 1015); Zygote `setgroups()`; kernel EACCES independent of ART.
- Framework enforcement: `enforceCallingPermission`, `checkCallingPermission`, `checkPermission(perm,pid,uid)` with `Binder.getCallingUid/Pid` (LocationManagerService example).
- Identity switching `Binder.clearCallingIdentity()` / `restoreCallingIdentity()` and confused-deputy risk.
- Content-provider URI permissions: `android:grantUriPermissions="true"`, `FLAG_GRANT_READ_URI_PERMISSION`; AMS creates ephemeral UriPermission (uri, targetUid, flag) and revokes after.
- StrandHogg task hijacking via `android:taskAffinity` (post cites CVE-2019-8660) — fake permission prompt on top of a legit task.
- PendingIntent mutability hijacking (post cites CVE-2021-0309); Android 12 requires `FLAG_IMMUTABLE`/`FLAG_MUTABLE`.
- Chapter-3 preview + references (Elenkov ch.2, Promon, Android 12 behaviour changes, MASTG).
### Techniques, checks & commands
**Custom-permission audit (app under test)**
- Manifest: list `<permission android:protectionLevel=...>` the app declares and the `android:permission` on each exported component. A component guarded by a `normal`/`dangerous` custom permission is reachable by any app that simply requests it -> treat as effectively exported. Only `signature` blocks third parties.
- Typo/undeclared permission: component references `android:permission="com.x.FOO"` that the app never declares with `signature` -> an attacker app can declare it first (permission squatting) and gain access.
- `pm grant <pkg> android.permission.DUMP` (development-flag permissions only) — lab use.
- Root view of grants: `grep -A20 'name="<pkg>"' /data/system/packages.xml`; `dumpsys package <pkg> | grep -A50 "granted"`.
**IPC authz in app code**
- In exported bound services/AIDL stubs/providers: look for missing `checkCallingPermission`/`enforceCallingPermission`/`Binder.getCallingUid()` checks; look for work done between `clearCallingIdentity()` and `restoreCallingIdentity()` using caller-controlled input (confused deputy).
**URI grants**
- Provider with `exported="false"` + `grantUriPermissions="true"` -> reachable only via grants; combine with intent redirection (ch.3 guide) where attacker-controlled Intent carrying `FLAG_GRANT_READ_URI_PERMISSION|FLAG_GRANT_WRITE_URI_PERMISSION` is started/returned (`setResult`) by the victim -> attacker reads/writes victim provider.
**PendingIntent**
- jadx grep: `PendingIntent.getActivity|getBroadcast|getService` with flags lacking `FLAG_IMMUTABLE` and a base Intent that is implicit (no component) -> recipient can fill in component/data and act as the victim app. Signal: on targetSdk < 31 apps, mutable implicit PendingIntents handed to notifications/other apps.
**Task hijacking (StrandHogg-class)**
- Manifest: victim activities with default `taskAffinity`, `launchMode="singleTask"` and `allowTaskReparenting` are hijackable by a malicious app's matching `taskAffinity`. Reference/report-only on most BB programs (requires malicious installed app + user interaction).
**Accuracy notes (desk)**: the post's platform.xml sample maps ACCESS_NETWORK_STATE to net_raw — on real AOSP the net_raw/net_admin GIDs are tied to other permissions; verify on device (`cat /etc/permissions/platform.xml`). CVE numbers for StrandHogg/PendingIntent are as cited by the post — verify before quoting.
### Maps to
- skills: `sec-88` (Android components/intents), `apk-redteam-pipeline`
- cards: none (mobile-only IPC authorization); conceptually parallels methodology/cards/vuln/idor.md (missing caller check)

## Android Security Internals: Chapter 3 - Package Management
source: https://3bdo-fathi.github.io/posts/android-security-internals-chapter-3/  ·  file: knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-3.md
relevance: mobile
### Topics (complete)
- Key takeaways: APK = ZIP; signing evolution v1->v4; PMS delegates filesystem work to root `installd` over a UNIX socket; `android:sharedUserId` lets same-cert APKs share a UID/process/data; historic parser-differential bugs (Master Key CVE-2013-4787, FakeID CVE-2014-4451, Janus CVE-2017-13156).
- APK anatomy tree (manifest, classes.dex, resources.arsc, res/, assets/, lib/<abi>/, META-INF MANIFEST.MF/CERT.SF/CERT.RSA).
- Binary XML (AXML): string pool, integer-tokenised tags/attributes, attribute IDs map to framework resource constants (0x01010003 = android:name).
- DEX: `d8` converts .class -> classes.dex; 112-byte header (magic `dex\n035\0`, Adler32 checksum, SHA-1 signature, file_size, header_size 0x70, endian_tag 0x12345678, string/type/proto/field/method/class_defs counts, data_size).
- Optimisation: Dalvik `dexopt` -> .odex in /data/dalvik-cache; ART `dex2oat` -> AOT ELF `.oat`.
- Code signing: self-signed X.509 (no CA); four schemes table (v1 Android 1.0 per-file; v2 7.0 whole-file; v3 9.0 key rotation lineage; v4 11.0 fs-verity streaming).
- APK Signing Block placed before Central Directory; IDs 0x7109871a (v2) and 0xf05368c0 (v3); covers entries + CD + EOCD.
- Install lifecycle: copy to /data/app/vmdl<id>.tmp -> parse manifest -> verify sigs -> version/update checks -> installd mkdir/chown/chmod 0751 /data/data/<pkg> + dexopt.
- `apksigner verify -v --verbose` output interpretation.
- FakeID: issuer-DN claimed but signature link not verified -> forged "Adobe" cert -> WebView plugin privilege -> sandbox escape.
- Janus: prepend DEX to v1-only APK; ZIP parsed from EOCD, ART sees dex magic at offset 0.
- Chapter-4 preview (multi-user, UID = userId*100000 + appId, /data/user/<id>, work profiles) + references.
### Techniques, checks & commands
- Signature-scheme triage: `apksigner verify -v --verbose --print-certs target.apk` -> if only v1 is true and `minSdkVersion` < 24, app is Janus-exposed on unpatched devices (mobile-only finding, generally low BB value).
- Signing-cert fingerprint: `apksigner verify --print-certs` (or `keytool -printcert -jarfile app.apk`) -> SHA-256 cert digest; useful for (a) assetlinks.json App Links verification checks (see consolidated checklist below), (b) Google API key restrictions tied to package+SHA-1 (a leaked Maps/Firebase key restricted by package+cert can still be abused by spoofing headers `X-Android-Package` / `X-Android-Cert` — test only on your own requests, report not abuse).
- `sharedUserId` in manifest: two apps from same vendor share a UID -> compromise/IPC weakness in one exposes the other's data; note in report scope.
- AXML: decode with `apktool d` or `aapt dump xmltree app.apk AndroidManifest.xml` / `aapt dump badging app.apk` (package, versionCode, targetSdk, permissions) for fast triage without full decompile.
- DEX header magic `dex\n035\0` (also 037/038/039 on newer); `file classes*.dex` to enumerate multidex.
- Installed paths: `/data/app/<pkg>-*/base.apk` (+ split APKs), `/data/data/<pkg>` (0751 dir, files inside app-private).
### Maps to
- skills: `apk-redteam-pipeline`, `sec-88`, `token-scan` (key-restriction header spoofing)
- cards: methodology/cards/recon/github-leaked-secrets.md (Google API key restriction headers), otherwise none

## Android Security Internals: Chapter 4 - User Management
source: https://3bdo-fathi.github.io/posts/android-security-internals-chapter-4/  ·  file: knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-4.md
relevance: mobile (reference-only for web BB)
### Topics (complete)
- Multi-user history (Android 4.2 tablets, 5.0 phones) and the problem of UIDs already used for app sandboxing.
- Formula `UID = userId*100000 + appId`; user 0 primary; 10, 11… secondary/guest/work profile; allocation matrix (root/system/media/app UIDs per user; `u10_a87` naming).
- Cross-user process isolation (no ptrace/kill across users).
- Storage virtualisation: single APK in /data/app, per-user data in /data/user/<id>/<pkg> (/data/data -> /data/user/0), DB files 0700.
- External storage: /data/media/<id> owned media_rw, exposed through FUSE/sdcardfs at /storage/emulated/<id>; per-user mount namespaces (`unshare(CLONE_NEWNS)`).
- UserManagerService: /data/system/users/userlist.xml, <id>.xml, per-user dirs.
- ADB multi-user commands.
- Cross-user broadcasts `sendBroadcastAsUser(intent, UserHandle)` / `UserHandle.ALL`; `INTERACT_ACROSS_USERS` vs `INTERACT_ACROSS_USERS_FULL`.
- Attack surfaces: cross-user IPC leakage (notifications/caller-ID broadcast to ALL in guest mode), physical FAT32 SD card shared across users, historic lockscreen bypass race in `KeyguardViewMediator` during user switch.
- Chapter-5 preview + references.
### Techniques, checks & commands
- `pm list users` ; `pm create-user "TestUser"` ; `am switch-user 10` ; `dumpsys user`.
- Testing an app in a work profile/secondary user: `adb install --user 10 app.apk`; app data path `/data/user/10/<pkg>`; useful for running controlled A/B identities of the same app on one device.
- App audit: anything the app writes to external storage (`/sdcard`, `getExternalFilesDir` pre-scoped-storage, removable SD) is readable by other apps/users with storage permission -> check for tokens, exports, cached API responses there.
### Maps to
- skills: `sec-88`
- cards: none

## Android Security Internals: Chapter 5 - Cryptographic Providers
source: https://3bdo-fathi.github.io/posts/android-security-internals-chapter-5/  ·  file: knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-5.md
relevance: mobile (+ appsec-code-review for client-side crypto)
### Topics (complete)
- JCA: engine classes (`Cipher`, `Signature`, `MessageDigest`, `KeyStore`, `SecureRandom`) vs providers; provider resolution by priority.
- Provider registry `/system/etc/security/java.security` (HarmonyJSSE, Conscrypt OpenSSLProvider, BouncyCastle, Harmony CryptoProvider, AndroidKeyStoreProvider).
- Stack: app -> JCA -> AndroidKeyStore (keystore2 / KeyMint HAL -> TEE/StrongBox) or Conscrypt (BoringSSL).
- Bouncy Castle (pure Java, broad algos, slow) vs AndroidOpenSSL/Conscrypt (native libcrypto.so, HW accel, keys off the GC heap).
- PRNG & entropy: kernel pool sources; /dev/random (blocking) vs /dev/urandom (CSPRNG); SecureRandom bound to /dev/urandom.
- CVE-2013-7372 Android PRNG flaw: OpenSSL PRNG not seeded via JNI path -> seeded by PID/UID/time -> repeated ECDSA nonce k -> Bitcoin wallet private keys recovered.
- ECDSA math: r=(kG)_x, s=k^-1(z+r·d); shared r => k=(z1-z2)/(s1-s2), d=(s1·k-z1)/r mod n; Python recovery PoC.
- Google's `PRNGFixes.java` (seed OpenSSL from 32 bytes of /dev/urandom via `NativeCrypto.RAND_seed`, insert `LinuxPRNGSecureRandomProvider` at priority 1).
- Anti-patterns: AES/ECB; static/zero IV; hardcoded `SecretKeySpec` keys; remediations (AES/GCM/NoPadding or CBC+HMAC, random IV per op, Keystore or PBKDF2WithHmacSHA256/scrypt).
- Chapter-6 preview + references (Android SecureRandom blog, NIST SP 800-90A, Conscrypt, MASVS-CRYPTO).
### Techniques, checks & commands
- jadx greps: `Cipher.getInstance("AES/ECB`, `"AES"` (defaults to ECB on Android), `new IvParameterSpec(new byte[16])`, `IvParameterSpec(` with constant bytes, `SecretKeySpec(` with literal `.getBytes()`, `MessageDigest.getInstance("MD5"|"SHA-1")`, `new Random(` used for tokens/nonces, `SecureRandom.setSeed(` with constant.
- BB angle — request signing/encryption: many apps encrypt or HMAC-sign API bodies with a key in the APK (Java const or native `getKey()`). Extract key (jadx const / Frida hook on `SecretKeySpec.$init` or `Mac.init`) -> you can now craft arbitrary signed/encrypted API requests -> unlocks fuzzing of the backend for IDOR/injection. The key itself is usually a low/informative finding; the server-side bugs it unlocks are the payload.
- Frida key dump: hook `javax.crypto.spec.SecretKeySpec.$init.overload('[B','java.lang.String')` and log bytes + algorithm; hook `javax.crypto.Cipher.doFinal` to log plaintext before encryption (objection shortcut: `android hooking watch class javax.crypto.Cipher --dump-args --dump-return`).
- Nonce-reuse check (crypto/wallet apps): collect two signatures from your own key; identical r => k reuse => key recoverable — report-only, own keys only.
### Maps to
- skills: `sec-88`, `apk-redteam-pipeline`, `web3-audit` (wallet nonce reuse)
- cards: methodology/cards/vuln/web-api-pentesting.md (signed-request APIs), otherwise none

## Android Security Internals: Chapter 6 - Network Security and PKI
source: https://3bdo-fathi.github.io/posts/android-security-internals-chapter-6/  ·  file: knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-6.md
relevance: mobile (interception prerequisite)
### Topics (complete)
- TLS stack history: Apache HttpClient (deprecated 5.1, removed 6.0) -> HttpURLConnection over Conscrypt/BoringSSL (SNI, session resumption).
- Handshake flow: App -> HttpsURLConnection -> Conscrypt -> libssl -> `TrustManagerImpl.verifyChain()` (system CA store, validity dates, hostname CN/SAN, pinning rules).
- `TrustManagerImpl` algorithm: chain parsing, anchor resolution, per-link signature verification, Not Before/Not After, hostname verification; CRL/OCSP mention.
- System CA store `/system/etc/security/cacerts/` (`<subject_hash_old>.0`, root:root 0644, ~130+ CAs).
- Installing a custom system CA with openssl (DER->PEM, `-subject_hash_old`, rename to `<hash>.0`, push, chmod 644).
- User CA store `/data/misc/keychain/cacerts-added/` (needs lockscreen PIN to install; ignored by apps targeting API 24+ unless opted in). (Note: the TLS playbook post cites `/data/misc/user/0/cacerts-added` — that is the per-user path on modern Android.)
- Android 7.0 default NSC (system anchors only) and opt-in via `<debug-overrides>` with `src="user"`.
- Insecure custom TrustManager "trust-all" anti-pattern (empty `checkServerTrusted`, `HttpsURLConnection.setDefaultSSLSocketFactory`).
- Frida universal unpinning (hook `TrustManagerImpl.verifyChain` to return the untrusted chain; OkHttp3 `CertificatePinner.check` no-op).
- Chapter-7 preview + references (NSC docs, Conscrypt, MASVS-NETWORK, PortSwigger Android config guide).
### Techniques, checks & commands
**System-CA install (rooted/AVD with -writable-system)**
- `openssl x509 -inform DER -in burp.der -out burp.pem` ; `HASH=$(openssl x509 -inform PEM -subject_hash_old -in burp.pem | head -n 1)` ; `mv burp.pem ${HASH}.0` ; `adb root && adb remount` ; `adb push ${HASH}.0 /system/etc/security/cacerts/` ; `adb shell chmod 644 /system/etc/security/cacerts/${HASH}.0` ; reboot.
- (Android 14+ moved the store to an APEX `/apex/com.android.conscrypt/cacerts` — the /system path trick no longer applies there; use Magisk module / tmpfs bind-mount into each process namespace, or Frida.) [desk note, not in post]
**NSC review (static)**
- `res/xml/network_security_config.xml` referenced by `android:networkSecurityConfig` in `<application>`.
- Findings to note: `<certificates src="user"/>` in `<base-config>` (not only `<debug-overrides>`) -> any user CA trusted in prod; `cleartextTrafficPermitted="true"` (base or `<domain-config>`) -> HTTP endpoints = list them as web surface; `<pin-set expiration=...>` (expired pins silently disable pinning); `android:usesCleartextTraffic="true"` in manifest.
- `<debug-overrides>` only applies when `android:debuggable="true"`.
**Trust-all detection (static)**
- jadx grep: `checkServerTrusted` with empty body, `getAcceptedIssuers` returning empty, `setDefaultSSLSocketFactory`, `ALLOW_ALL_HOSTNAME_VERIFIER`, `HostnameVerifier` returning `true`, WebView `onReceivedSslError` calling `handler.proceed()`.
- Signal (dynamic): app accepts Burp's cert with *no* CA installed at all -> real MITM weakness (reportable on many mobile programs as "improper certificate validation"; needs network-adjacent attacker).
**Frida unpinning (Conscrypt verifyChain variant)**
- `Java.use('com.android.org.conscrypt.TrustManagerImpl').verifyChain.implementation = function(untrustedChain, trustAnchorChain, host, clientAuth, ocspData, tlsSctData){ return untrustedChain; }` + OkHttp3 `CertificatePinner.check` no-op (see TLS playbook for checkTrustedRecursive + check$okhttp + Flutter variants).
### Maps to
- skills: `sec-88` (SSL pinning bypass), `apk-redteam-pipeline`
- cards: methodology/cards/tool/burp-suite.md

## Android Security Internals: Chapter 7 - Credential Storage
source: https://3bdo-fathi.github.io/posts/android-security-internals-chapter-7/  ·  file: knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-7.md
relevance: mobile (+ web-bb-support: server-side attestation verification)
### Topics (complete)
- Key takeaways: software storage insecure; keystore daemon (UID 1017 AID_KEYSTORE); per-UID key namespaces; master key from lockscreen PIN via PBKDF2 (legacy) vs keystore2 super-encryption bound to Synthetic Password; hardware root of trust (Keymaster/KeyMint in TEE or StrongBox; data still passes normal-world RAM).
- Storage landscape table: SharedPreferences (plaintext XML), SQLite (plaintext; SQLCipher), files/ (plaintext), Android KeyStore (/data/misc/keystore, encrypted/TEE).
- keystore init.rc service definition (user keystore, group keystore drmrpc readproc).
- Rust `keystore2` (Android 12) to kill memory-safety bug classes.
- Legacy on-disk naming `<caller_uid>_<key_type>_<alias>` (e.g. `10087_USRPKEY_auth_key`) in /data/misc/keystore/user_0/.
- keystore2 `persistent.sqlite`, domain/namespace/alias tuples (APP, SELINUX, GRANT, BLOB); SELinux `keystore2_key` perms (use, get_info, delete); unlocked-device-required super-encryption (`setUnlockedDeviceRequired(true)`).
- Hardware-backed keys: TEE (TrustZone, SMC, QSEE/Trusty) vs StrongBox (separate chip — Titan M/M2, Knox Vault; side-channel/physical resistance; smaller algo set, slower).
- KeyGenParameterSpec example (RSA-PSS SHA-256, `setUserAuthenticationRequired`, `setUserAuthenticationParameters(30, AUTH_BIOMETRIC_STRONG|AUTH_DEVICE_CREDENTIAL)`, `setIsStrongBoxBacked(true)`, `setAttestationChallenge(serverNonce)`).
- Code-review notes: catch `StrongBoxUnavailableException` -> fall back to TEE (check `FEATURE_STRONGBOX_KEYSTORE`), never to software; verify `KeyInfo.getSecurityLevel()` (TRUSTED_ENVIRONMENT/STRONGBOX/SOFTWARE).
- Key attestation: X.509 chain to Google hardware root; extension OID `1.3.6.1.4.1.11129.2.1.17` KeyDescription (security levels, attestationChallenge, RootOfTrust {verifiedBootKey, deviceLocked, verifiedBootState, verifiedBootHash}, os/patch levels, attestationApplicationId).
- Server-side attestation verification rules (chain to Google roots + revocation list `https://android.googleapis.com/attestation/status`; challenge match; read hardware-enforced list only; check app id + cert digest; enforce locked/Verified/patch level). On-device-only verification is pointless.
- Gal Beniamini 2016 Qualcomm QSEE research: Widevine trustlet CVE-2015-6639 -> QSEE kernel CVE-2016-2431 -> extract Keymaster-derived keys -> offline brute force of FDE scrypt chain; lessons (StrongBox/Titan, Weaver/Gatekeeper throttling, non-readable derivation keys, TEE bugs are 2nd stage).
- Assessment checklist (MASVS-CRYPTO/STORAGE) table.
- Chapter-8 preview + references.
### Techniques, checks & commands
**Local storage sweep (rooted test device, own account only)**
- `adb shell su -c "tar -C /data/data -cf - <pkg>" | tar -xf - -C ./evidence/sandbox/` (or `run-as <pkg>` on debuggable builds) -> grep for `token|jwt|eyJ|password|pin|secret|api_key|Bearer|refresh`.
- `shared_prefs/*.xml`, `databases/*.db` (`sqlite3 x.db .dump`), `files/`, `cache/`, WebView `app_webview/` (Cookies, Local Storage leveldb).
- Signal: long-lived refresh token / session in plaintext -> combine with allowBackup/backup extraction for impact; note as storage finding.
**Keystore usage**
- Static: `SecretKeySpec(` with constant arrays (imported hardcoded keys, not generated) ; `KeyGenParameterSpec`, `setUserAuthenticationRequired`, `setInvalidatedByBiometricEnrollment`.
- Dynamic: Frida hook `KeyInfo.getSecurityLevel()` / `isInsideSecureHardware()` to see where keys landed.
**Biometric bypass**
- `BiometricPrompt.authenticate(promptInfo)` without a `CryptoObject` -> hook `BiometricPrompt$AuthenticationCallback.onAuthenticationSucceeded` and call it with a null-crypto result -> local auth bypass (objection: `android hooking ... ` / community "fingerprint-bypass" Frida scripts). Real impact only if the unlock then releases a server session token.
**Server-side attestation (web/API-relevant)**
- When the app sends an attestation chain / Play Integrity token to the backend (look for headers/body fields with base64 cert chains or JWS integrity verdicts): replay an old chain (stale challenge), one from a different package, or one with `softwareEnforced`-only claims, or omit it entirely -> backend should reject. Acceptance = server trusts client-side integrity -> enables emulator/rooted automation, bypass of device-binding.
- Compare: `attestationChallenge` reused across sessions? -> nonce not bound.
### Maps to
- skills: `sec-88`, `apk-redteam-pipeline`, `mfa-bypass` (device-binding/biometric step-up), `business-logic`
- cards: methodology/cards/vuln/web-api-pentesting.md, methodology/cards/vuln/2fa-bypass.md (device-binding as second factor)

## Android Security Internals: Chapter 8 - Online Account Management
source: https://3bdo-fathi.github.io/posts/android-security-internals-chapter-8/  ·  file: knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-8.md
relevance: mobile + web-bb-core (native-app OAuth: custom-scheme redirect, PKCE, WebView login)
### Topics (complete)
- Key takeaways: centralised identity via AccountManager; `AbstractAccountAuthenticator`; tokens/passwords in accounts.db (unencrypted by framework; split into `accounts_de.db` / `accounts_ce.db` since 7.0); same-signer silent grant else consent; authenticator attack surfaces.
- Components: AccountManager facade, AccountManagerService in system_server, AbstractAccountAuthenticator, per-user DBs owned by system.
- Implementing an authenticator: exported service with `android.accounts.AccountAuthenticator` action + `res/xml/authenticator.xml` (accountType, icons, label, accountPreferences); exported-by-necessity is not itself a bug.
- Storage table: 4.x–6.0 `/data/system/users/<id>/accounts.db`; 7.0+ `/data/system_de/<id>/accounts_de.db` and `/data/system_ce/<id>/accounts_ce.db`.
- Good-authenticator rules: never `setPassword()` real password, short-lived scoped tokens, `customTokens=true` to disable AMS caching.
- Who gets a token: same signer silent; otherwise `KEY_INTENT` consent screen + `grants` table; account visibility since 8.0 (`setAccountVisibility`, `newChooseAccountIntent`); USE_CREDENTIALS/MANAGE_ACCOUNTS/AUTHENTICATE_ACCOUNTS removed in 6.0.
- OAuth 2.0 for Native Apps (RFC 8252): system browser/Custom Tab not WebView (Google blocks embedded WebView sign-in since 2021); App Link redirect not custom scheme; PKCE always.
- PKCE (RFC 7636) S256 mechanics, never `plain`; AppAuth-Android example.
- Credential Manager API (`androidx.credentials`) & passkeys (Android 14+); legacy Google Sign-In deprecated.
- Attacks: LaunchAnyWhere CVE-2014-8609 (Settings starts authenticator-returned KEY_INTENT as system); Bundle/Parcel mismatch CVE-2017-13315 family (asymmetric writeToParcel/readFromParcel -> checker vs launcher see different KEY_INTENT; fixes: re-parcel compare, Android 13 length-prefixed lazy Bundles).
- Typical third-party authenticator bugs table.
- MASVS-AUTH assessment checklist.
- Chapter-9 preview + references (RFC 7636/8252/9700, MASVS-AUTH, Credential Manager, NVD CVEs, Chin et al. 2011).
### Techniques, checks & commands
**Device-side**
- `adb shell dumpsys account` (accounts + authenticator packages, no root).
- Rooted: `adb shell su -c "sqlite3 /data/system_ce/0/accounts_ce.db '.tables'"`; `... 'SELECT a.name,a.type,t.type,substr(t.authtoken,1,16) FROM authtokens t JOIN accounts a ON a._id=t.accounts_id;'` (truncate tokens in evidence).
- Second test app signed with a different key calls `AccountManager.getAuthToken()` -> must get a consent `KEY_INTENT`, never a token.
- Exported login activity returning tokens via `setResult()` -> any app can `startActivityForResult()` and receive a token (grep jadx: `setResult(` with `putExtra("token"|"access_token"|"authtoken"`).
- Authenticator `addAccount()`/`confirmCredentials()` returning attacker-influenced `KEY_INTENT` -> LaunchAnyWhere-class.
**OAuth/OIDC in the app (web-relevant — capture `/authorize` in Burp)**
- Redirect URI is a custom scheme (`myapp://callback`, `com.example.app:/oauth2redirect`) -> any installed app can register the same scheme; if PKCE is absent or `code_challenge_method=plain`, a code intercepted by a rogue app is redeemable -> ATO. Test on the *server*: (1) start auth without `code_challenge` — does the AS still issue a code? (2) redeem a code without `code_verifier` / with wrong verifier — accepted? (3) `plain` accepted?
- Redirect URI is an https App Link -> verify `/.well-known/assetlinks.json` on that host lists the app's package + SHA-256 cert and the intent-filter has `android:autoVerify="true"`; if unverified, the link opens a chooser/browser and can be hijacked.
- Login rendered in an app WebView (not Custom Tab) with `addJavascriptInterface` -> credential-phishing/JS-bridge surface; note the IdP's policy (Google blocks it).
- Long-lived bearer tokens: check `expires_in`, whether refresh tokens rotate, whether logout calls a revoke endpoint (server-side session invalidation testing — see `jwt` skill lifecycle checks).
### Maps to
- skills: `oauth`, `ato`, `jwt`, `sec-88`
- cards: methodology/cards/vuln/oauth-to-account-takeover.md, methodology/cards/vuln/account-takeover.md, methodology/cards/vuln/hacking-jwt-json-web-tokens.md

## Android Security Internals: Chapter 9 - Enterprise Security
source: https://3bdo-fathi.github.io/posts/android-security-internals-chapter-9/  ·  file: knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-9.md
relevance: mobile (reference-only for web BB; MDM/DPC app audits)
### Topics (complete)
- Key takeaways: Device Administration API (Android 2.2); `DeviceAdminReceiver` callbacks (`onPasswordFailed`, `onPasswordSucceeded`, `onLockTaskModeEntering`); declarative `res/xml/device_admin.xml`; dual-persona (Managed Profiles, Samsung KNOX); ransomware abuse.
- Components: DevicePolicyManager (`lockNow()`, `wipeData()`), DevicePolicyManagerService (system_server, coordinates WMS/Keyguard/vold), persistence `/data/system/device_policies.xml` (+ per-user copies).
- Inspection: `dumpsys device_policy`, `dpm list-owners`.
- Implementing an admin: receiver guarded by `BIND_DEVICE_ADMIN`, meta-data `android.app.device_admin`, action `DEVICE_ADMIN_ENABLED`; policies limit-password, watch-login, reset-password, force-lock, wipe-data, expire-password, encrypted-storage, disable-camera.
- KNOX: warranty eFuse (blown on non-Samsung-signed boot), TIMA integrity measurement + attestation, RKP (TrustZone / EL2 hypervisor "uH") protecting kernel page tables & cred; Project Zero 2017 "Lifting the (Hyper) Visor" bypass.
- Managed Profiles (Android 5.0): separate user with `FLAG_MANAGED_PROFILE`, own data/FBE keys/keystore namespace; cross-profile intents only via `addCrossProfileIntentFilter()`; selective wipe.
- Modern Android Enterprise modes: Device Owner, Profile Owner, work profile on company-owned (Android 11+, replaced COMP), dedicated/Lock Task; Device Owner set only at setup (QR/NFC/zero-touch/`dpm set-device-owner` with no accounts); legacy admin policies deprecated (9) and blocked for API 29+ (10).
- Ransomware abuse 2014–2018 (Koler, Simplocker, LockerPin) via `resetPassword` + `lockNow` + overlay; ATT&CK T1626.001; LockerPin overlay on deactivate dialog via `onDisableRequested`.
- Defence: Safe Mode to revoke admin; platform hardening (7.0 resetPassword only when none set; 8.0 `resetPasswordWithToken()`; 9–10 deprecations; Play policy/Play Protect); modern trojans (Anatsa, Hook, Octo) moved to Accessibility; Android 13 "Restricted settings" for sideloaded apps.
- Assessment checklist (MDM/DPC, BIND_DEVICE_ADMIN policy review, cross-profile filters, IR triage) + references.
### Techniques, checks & commands
- `adb shell dumpsys device_policy | head -60` ; `adb shell dpm list-owners`.
- App requests `BIND_DEVICE_ADMIN`: read `device_admin.xml`; `wipe-data`/`reset-password`/`force-lock` in a non-enterprise app = red flag.
- MDM/DPC apps: enrollment/provisioning reachable by other apps? check exported activities handling `android.app.action.PROVISION_*`.
- BYOD: `dumpsys device_policy` -> list cross-profile intent filters/user restrictions; broad filters leak work data.
- IR: `/data/system/device_policies.xml` shows which package became admin.
### Maps to
- skills: `sec-88`, `mid-engagement-ir-detection` (loosely)
- cards: none

## Android Security Internals: Chapter 10 - Device Security
source: https://3bdo-fathi.github.io/posts/android-security-internals-chapter-10/  ·  file: knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-10.md
relevance: mobile (reference-only for web BB; app storage checks)
### Topics (complete)
- Key takeaways: physical threat (chip-off, JTAG, bootloader flashing); FDE via dm-crypt (AES-CBC-ESSIV / AES-XTS); 16 KB `crypto_footer`; FBE (Android 7+) with CE/DE + Direct Boot; hardware-bound KDF (scrypt + Keymaster; broken by Beniamini 2016); dm-verity Merkle integrity with lazy block checks and error modes.
- Classic partition layout (boot, system, recovery, cache, vendor, misc, data + crypto_footer).
- Modern changes: A/B slots (7.0), dynamic partitions in `super` (10, `lpdump`), `vbmeta` (8.0, AVB 2.0), `init_boot`/`vendor_boot` (12–13, matters for Magisk).
- Layout inspection commands.
- FDE/dm-crypt: physical block -> `/dev/block/dm-0` -> ext4; `aes-cbc-essiv:sha256` 128-bit, 512-byte sectors; VEK encrypted by KEK.
- `struct crypt_mnt_ftr` (magic 0xD0B5B1C4, keysize, crypto_type_name, encrypted master_key, salt, kdf_type, scrypt N/r/p, keymaster_blob, scrypted_intermediate_key); footer vs metadata partition (`encryptable=footer`).
- KEK ladder (5.0–9): PIN -scrypt-> IK1 -Keymaster RSA sign-> IK2 -scrypt-> IK3 -> KEK+IV -> AES-128-CBC decrypt master_key -> VEK. Pre-4.4 PBKDF2 2,000 iterations; 4.4 scrypt without HW binding -> offline brute force (`bruteforce_stdcrypto`).
- FBE: CE (`/data/user/0/<pkg>`, after unlock) vs DE (`/data/user_de/0/<pkg>`, at boot); `android:directBootAware`, `LOCKED_BOOT_COMPLETED` vs `BOOT_COMPLETED`, `createDeviceProtectedStorageContext()`; never store secrets in DE.
- fscrypt internals (per-file keys, AES-256-XTS contents, AES-256-CTS names, Adiantum), Synthetic Password + Gatekeeper/Weaver throttling, metadata encryption (9+), hardware-wrapped keys (11+), timeline (FBE 7.0, mandatory 10, FDE removed 13).
- Verified boot: dm-verity Merkle tree (4 KB blocks, SHA-256, root hash), AVB 2.0 vbmeta; chain of trust BootROM -> bootloader -> vbmeta -> boot/init_boot/vendor_boot (hash) + system/vendor/product (hashtree).
- Boot states GREEN/YELLOW/ORANGE/RED; rollback index in RPMB/SE; `fastboot flashing unlock` wipes /data (why forensics targets BootROM/EDL).
- Assessment checklist (DE storage secrets, directBootAware components, device posture via server-side attestation, backups/`dataExtractionRules` — MASVS-STORAGE-2) + references.
### Techniques, checks & commands
- Layout: `adb shell getprop ro.boot.slot_suffix` ; `adb shell ls -l /dev/block/by-name/` ; `adb shell lpdump | head -40` (root).
- Encryption: `adb shell getprop ro.crypto.type` (file|block) ; `getprop ro.crypto.state` ; `dumpsys lock_settings | head` (root).
- Boot: `getprop ro.boot.verifiedbootstate` (green/yellow/orange) ; `getprop ro.boot.vbmeta.device_state` ; `avbtool info_image --image vbmeta.img`.
- App checks: grep `/data/user_de/0/<pkg>/` for tokens (readable before first unlock); list `directBootAware="true"` components; manifest `android:allowBackup` / `android:fullBackupContent` / `android:dataExtractionRules` — credentials must be excluded (backups sit outside FBE).
- Device posture claims: rely on server-side attestation/Play Integrity; client-read props (`ro.boot.*`) are spoofable with root.
### Maps to
- skills: `sec-88`
- cards: none

## Android Security Internals: Chapter 11 - NFC and Secure Elements
source: https://3bdo-fathi.github.io/posts/android-security-internals-chapter-11/  ·  file: knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-11.md
relevance: mobile (reference-only for web BB; NFC/payment app audits)
### Topics (complete)
- Key takeaways: three NFC modes; hardware SE bottleneck (carrier-owned GlobalPlatform keys over SWP); HCE (Android 4.4); ISO 7816-4 APDUs routed by AID; cloud tokenization (DPAN) + single-use cryptograms.
- NFC modes: reader/writer (NDEF tags), P2P/Android Beam (SNEP; deprecated 10, removed 14 -> Quick Share), card emulation.
- Secure elements: UICC/SIM (Java Card, SWP) vs embedded eSE.
- OMAPI (`android.se.omapi`, Android 9+; earlier seek-for-android): SEService -> reader -> session -> logical channel to applet AID; access governed by ARF/ARA-M rules (signing-cert hash -> AID).
- Why hardware SE failed (carrier tollgate, fragmentation).
- HCE pipeline: POS RF (ISO 14443-4) -> NFC controller listen-mode routing table -> NCI -> libnfc-nci.so -> NfcService (AID lookup) -> HostApduService via Binder.
- APDU format: command [CLA INS P1 P2 Lc Data Le]; response [Data SW1 SW2], 90 00 = success.
- HostApduService manifest (`BIND_NFC_SERVICE`, `HOST_APDU_SERVICE` action, meta-data) + `apduservice.xml` (`requireDeviceUnlock`, aid-group category payment, AIDs A0000000041010 Mastercard, A0000000031010 Visa).
- EMV flow: SELECT PPSE (`2PAY.SYS.DDF01`), SELECT AID, GPO (AIP/AFL), READ RECORDS, GENERATE AC with Limited-Use Key from TSP.
- AID routing rules: payment category = one default wallet; other category = chooser on conflict; `requireDeviceUnlock`; rogue app racing an `other` AID (e.g. access-control badge) -> services must authenticate the reader.
- Attacks: relay (reader-mode phone <-> internet <-> HCE phone; Francis et al. 2011–12; NFCGate); EMV timing/relay-resistance; NGate 2024 malware (phished fake bank app, card tap + PIN, ATM cash-out).
- Other surfaces: libnfc-nci RCE bugs (proximity), malicious NDEF tags triggering intents (`NDEF_DISCOVERED`), HCE LUKs in memory on rooted devices.
- Assessment checklist + references (HCE docs, ISO 7816-4, EMVCo, Francis et al., OMAPI, NFCGate, ESET NGate).
### Techniques, checks & commands
- `adb shell dumpsys nfc` -> registered AID cache and routing table.
- Review `apduservice.xml`: `requireDeviceUnlock`, category, whether the service authenticates the reader (mutual auth/cryptogram) rather than trusting the AID.
- Payment apps: no static PAN/CVV on device; keys limited-use and replenished server-side.
- Fuzz `processCommandApdu()` with malformed APDUs (bad `Lc`, truncated data) — radio-fed IPC entry point.
- NDEF: apps with `NDEF_DISCOVERED` intent filters must treat tag URLs/payloads as untrusted (same handling as deep links — open-redirect/WebView load).
### Maps to
- skills: `sec-88`
- cards: none (NDEF->URL handling parallels methodology/cards/vuln/open-redirect.md)

## Android Security Internals: Chapter 12 - SELinux in Android
source: https://3bdo-fathi.github.io/posts/android-security-internals-chapter-12/  ·  file: knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-12.md
relevance: mobile (reference-only; device/firmware research)
### Topics (complete)
- Key takeaways: DAC vs MAC; SEAndroid via LSM hooks, Security Server + AVC; context `user:role:type:sensitivity[:categories]`; policy mapping via `mac_permissions.xml`, `seapp_contexts`, `file_contexts`; Treble split (plat vs vendor sepolicy).
- Why DAC failed: root daemons (vold, netd, installd, debuggerd, rild) -> one memory bug = full root.
- Rollout timeline: 4.3 permissive; 4.4 enforcing for installd/netd/vold/zygote; 5.0 full enforcing (CTS); 8.0 Treble; 9+ per-app MCS categories and untrusted_app split by targetSdk.
- Decision pipeline: syscall -> DAC -> LSM hook -> AVC hit/miss -> Security Server on `/sepolicy` -> allow or `avc: denied`.
- Context anatomy `u:r:untrusted_app:s0:c512,c768`; MCS categories derived from app ID + user ID (API 28+) blocking cross-app file access even if DAC leaks.
- Domains: untrusted_app(_25/27/29/30/32), isolated_app, platform_app/system_app, priv_app, shell, init/vold/zygote/system_server; `seapp_contexts` selectors (`user=`, `seinfo=`, `isPrivApp=`, `minTargetSdkVersion=`).
- TE rules: `allow ...` and `neverallow ...`.
- Treble files: `/system/etc/selinux/plat_sepolicy.cil`, `/vendor/etc/selinux/vendor_sepolicy.cil`, `/system/etc/selinux/mapping/`; neverallow enforced in CTS/VTS.
- Denials, `audit2allow` (usually wrong fix — label the file with its own type instead), `sesearch` attack-surface mapping.
- Kernel-level SELinux exploitation: flip `selinux_enforcing` / `selinux_state` (noisy); overwrite task cred SID to `kernel`/`init` (stealthy); policy-level injection (Magisk `magiskpolicy`, `magisk` domain as root-detection signal); mitigations (CFI, SCS, PAN/PXN, MTE on Pixel 8+, RO cred on hypervisors, ioctl surface reduction).
- Chapter-13 preview + references.
### Techniques, checks & commands
- `adb shell ps -AZ | grep -E 'untrusted_app|platform_app' | head` ; `adb shell ls -Z /data/data/<pkg>` ; `adb shell getenforce`.
- Denial reading: `adb logcat | grep "avc: denied"` / `dmesg | grep avc` -> scontext/tcontext/tclass.
- Policy audit: `adb pull /sys/fs/selinux/policy ./policy` ; `sesearch --allow -t block_device -c blk_file ./policy` ; `sesearch --allow -s untrusted_app -p ioctl ./policy | wc -l`.
- Root-detection signal: presence of `magisk` SELinux domain (relevant when bypassing app root checks).
### Maps to
- skills: `sec-88`, `memory-corruption` (kernel exploitation background)
- cards: none

## Android Security Internals: Chapter 13 - System Updates and Root Access
source: https://3bdo-fathi.github.io/posts/android-security-internals-chapter-13/  ·  file: knowledge/3bdo-fathi/android-security-internals/android-security-internals-chapter-13.md
relevance: mobile (lab-building: rooting, root detection, Play Integrity)
### Topics (complete)
- Key takeaways: Recovery OS as second OS; signed OTA ZIPs verified against `/res/keys`; four rooting eras (SUID, daemonized su, systemless SuperSU/Magisk, kernel KernelSU/APatch); Magisk mount namespaces; Play Integrity + hardware attestation.
- AVB chain: Boot ROM (PBL) -> XBL/SBL -> ABL/fastboot -> boot.img (vbmeta) -> system/vendor (dm-verity).
- Boot flow branches: standard boot, fastboot, recovery (`/sbin/recovery`; no Zygote/ART/system_server).
- OTA package anatomy: boot.img, system/, META-INF CERT.SF/CERT.RSA, `META-INF/com/google/android/update-binary` + `updater-script` (Edify).
- A/B seamless updates via `update_engine`, slot switch, automatic rollback.
- Era 1 SUID `/system/xbin/su` 04755 (killed by 4.3 `nosuid`); Era 2 daemonSU/SuperSU via init.rc + UNIX socket + live SELinux policy patching (killed by dm-verity enforcement in 7.0); Era 3 systemless SuperSU (2015)/Magisk (2016): boot ramdisk patch, `magiskd`, mount-namespace overlays, Zygisk; Era 4 KernelSU (GKI, syscall hooks on execve/faccessat/stat, per-app su visibility, cred + SELinux domain swap) and APatch (KernelPatch on compiled kernel image); detection residue (manager app, module mounts, kernel strings, side channels).
- Root-detection heuristics: `Build.TAGS` contains `test-keys`, su paths, `which su`, mounts.
- Play Integrity tiers MEETS_BASIC / DEVICE (HW-attested on 13+) / STRONG (HW boot integrity + patch within a year on 13+); SafetyNet shut down 2025; bypasses rely on leaked keyboxes that get revoked.
- Series retrospective architecture stack + complete index + references.
### Techniques, checks & commands
- Lab rooting choice: Magisk (patch `boot.img` or `init_boot.img` on Android 13+ devices) + Zygisk + DenyList to hide root from the target app; KernelSU for apps with aggressive userspace detection.
- Root-detection bypass paths: objection `android root disable`; Frida hook `Build.TAGS` / `File.exists` on su paths / `Runtime.exec("which su")`; Smali short-circuit `isDeviceRooted()` (see guide ch.2); Magisk DenyList.
- Play Integrity is server-verifiable: if the backend gates features on the integrity verdict, test whether it really verifies the signed token server-side (decrypt/verify via Google API) vs trusting a client-supplied boolean — replay an old token, strip it, or send a verdict string from a rooted device. Client-side-only checks = the server trusts the client.
- Do not use leaked attestation keyboxes (third-party key material; out of floor).
### Maps to
- skills: `sec-88`, `apk-redteam-pipeline`
- cards: methodology/cards/vuln/web-api-pentesting.md (server trusting client integrity flags)

## Consolidated mobile-testing checklist (derived from all 17 posts; for the integrator)
> Ordering = how a web-BB operator should use a mobile app: harvest web/API surface first, then mobile-specific bugs.
> Floor: controlled device + controlled accounts; benign markers; no money movement; no real-user data.

### A. Static (no device traffic)
1. Acquire: `adb shell pm path <pkg>` -> `adb pull .../base.apk` (+ split_*.apk); or store/mirror copy (see `apk-redteam-pipeline`).
2. Fast triage: `aapt dump badging app.apk` (package, versionCode, minSdk/targetSdk, permissions); `apksigner verify -v --print-certs app.apk` (schemes v1–v4, signing-cert SHA-1/SHA-256).
3. Decode: `apktool d app.apk -o out/` (manifest, smali, res); `jadx-gui` / `jadx -d src/ app.apk` (deobfuscation on). MobSF docker for an automated pass.
4. Manifest review: `debuggable`, `allowBackup` / `fullBackupContent` / `dataExtractionRules`, `usesCleartextTraffic`, `networkSecurityConfig`, `sharedUserId`, every `exported="true"` (and pre-API-31 intent-filter-implied exports), `android:permission` + custom `<permission protectionLevel>` (non-signature = reachable), `<provider grantUriPermissions>`, `taskAffinity`/`launchMode`, `directBootAware`, deep-link `<intent-filter>` (VIEW+BROWSABLE+`<data scheme/host/path*>`, `autoVerify`), `HOST_APDU_SERVICE`, `BIND_DEVICE_ADMIN`, `android.accounts.AccountAuthenticator`.
5. Web/API surface harvest (main BB value): base URLs, API paths, GraphQL/gRPC/WebSocket endpoints, staging hosts, Firebase (`firebase_database_url`, `google_storage_bucket` in `res/values/strings.xml`), cloud keys (AWS/GCP/Maps), OAuth client IDs + redirect URIs, JWTs, hardcoded creds — grep `src/`, `out/res/`, `out/assets/` (bundled JS for React Native/Cordova/Capacitor), `strings -n 8 lib/*/*.so`. Persist everything to `recon/` per §9.1.
6. Network config: `res/xml/network_security_config.xml` — `src="user"` in base-config, cleartext domains, `<pin-set>`/expiration; code pinning (`CertificatePinner`, `sha256/`, custom `X509TrustManager`, trust-all `checkServerTrusted`, `HostnameVerifier` -> true, `onReceivedSslError` -> `proceed()`); Flutter (`libflutter.so`).
7. Crypto/secrets in code: `SecretKeySpec(` literals, AES/ECB, static IVs, MD5/SHA1, request-signing (`Mac.getInstance`, HMAC) -> extract key to forge API requests.
8. WebView: `setJavaScriptEnabled`, `addJavascriptInterface`, `setAllowFileAccess*`, `setAllowUniversalAccessFromFileURLs`, `loadUrl(` fed by intents/deep links, `setWebContentsDebuggingEnabled`.
9. IPC code: `getParcelableExtra(`+`startActivity/startService/sendBroadcast/setResult` (intent redirection), `Intent.parseUri`, mutable implicit `PendingIntent`, `setResult(` returning tokens, providers' `query()` building SQL from selection/projection, `openFile()` path handling.
10. Native: `readelf -Ws lib.so | grep -i Java_`; else `JNI_OnLoad`/`RegisterNatives` in Ghidra.

### B. Dynamic (rooted AVD/test device)
1. Lab: AVD Google APIs image `-writable-system`, `adb root/disable-verity/remount`; or Magisk (boot/init_boot patch) + Zygisk + DenyList.
2. Instrumentation: matching `frida-server` in /data/local/tmp; `frida-ps -U`; `objection -g <pkg> explore`.
3. Interception: Burp CA as system cert (`<subject_hash_old>.0`; APEX store on 14+); pinning bypass ladder: objection `android sslpinning disable` -> Frida Conscrypt (`checkTrustedRecursive`/`verifyChain`) + OkHttp (`check`, `check$okhttp`) -> obfuscated pinner via `sha256/` xref -> Flutter native BoringSSL hook + iptables DNAT to Burp invisible proxy.
4. Root/emulator detection: objection `android root disable`, Frida hooks (`Build.TAGS`, su path `File.exists`), Smali short-circuit + re-sign (zipalign -p 4, apksigner).
5. Runtime secrets: hook `SecretKeySpec.$init`, `Mac.init`, `Cipher.doFinal`, native JNI getters; dump only what proves the point.
6. Local data: `run-as <pkg>` / root tar of `/data/data/<pkg>` and `/data/user_de/0/<pkg>`: shared_prefs, databases, files, cache, `app_webview`; external storage files; `adb logcat --pid=...` for tokens/PII; recents screenshot (`FLAG_SECURE`), keyboard cache.
7. Then test the **backend** with decrypted traffic: IDOR/BOLA, auth/session lifecycle, business logic, mass assignment, GraphQL/gRPC — the usual web cards apply.
8. Server-trust checks: does the API accept requests with stripped/replayed Play Integrity tokens, attestation chains, request signatures, device-binding headers?

### C. Component attacks (attacker = another app on the device, or a web page for deep links)
1. Enumerate: drozer `app.package.attacksurface`, `app.activity.info`, `app.broadcast.info`, `app.service.info`, `app.provider.info` (+ `scanner.provider.finduris`, `scanner.provider.injection`, `scanner.provider.traversal`).
2. Activities: `adb shell am start -n <pkg>/<cls> [--es k v --ez k true]` -> auth-gate bypass; check backend calls succeed.
3. Receivers: `adb shell am broadcast -a <action> -n <pkg>/<rcv> --es k v` (injection); sniff implicit app broadcasts for tokens/OTPs. Keep forged actions non-destructive (no credential resets on real accounts, no money).
4. Services/AIDL: missing `Binder.getCallingUid()`/permission checks; `clearCallingIdentity` misuse.
5. Providers: `adb shell content query --uri content://<auth>/<path>`; SQLi in projection/selection; `../` traversal in `openFile`; URI-grant abuse via intent redirection.
6. Intent redirection: nested Intent extra -> unexported component / FileProvider with grant flags.
7. Deep links / App Links: `adb shell am start -W -a android.intent.action.VIEW -d "<scheme>://<host>/<path>?url=https://example.test/m.html"`; web delivery via `intent://...#Intent;scheme=...;package=...;end`; verify `/.well-known/assetlinks.json` + `autoVerify`; OAuth redirect on custom scheme -> PKCE enforcement tests on the AS.
8. WebView: JS bridge enumeration via chrome://inspect, benign `typeof window.<Bridge>` marker; `file://` access flags; deep-link-fed `loadUrl`.
9. Account authenticators: second app with different key calls `getAuthToken()` -> must get consent intent; exported login activity returning tokens via `setResult`.
10. Task hijacking / PendingIntent / NFC (`dumpsys nfc`, APDU fuzz of `processCommandApdu`) — mobile-only, usually reference or low.

## Bucket summary (mobile)
- posts covered: 17/17 (mobile-pentesting-guide ch.1–3, TLS-pinning playbook, android-security-internals ch.1–13). All read in full; none skipped.
- new-card candidates (no matching card in cardlist.txt — there is no mobile card at all):
  - `android-app-surface-harvest` (recon/tech): APK acquisition -> apktool/jadx/MobSF -> endpoints, keys, Firebase, OAuth config, bundled JS; feeds web cards. (Recon cards are count-locked at 8 — may need to be a tech card or fold into `apk-redteam-pipeline` skill.)
  - `android-component-ipc-attacks` (vuln): exported activities/receivers/services/providers, intent redirection (confused deputy), PendingIntent mutability, URI-grant abuse, custom-permission squatting, drozer/am/content commands.
  - `android-deeplink-webview` (vuln): deep link / App Link handlers -> unvalidated URL into WebView -> addJavascriptInterface bridge / file access; assetlinks.json verification; intent:// delivery from web.
  - `mobile-tls-interception-pinning-bypass` (tool): system-CA install, NSC review, objection/Frida Conscrypt+OkHttp hooks, Flutter BoringSSL native hook, iptables + Burp invisible proxy.
  - `frida-objection` (tool): instrumentation setup, crypto/key hooks, root-detection bypass, native JNI hooks.
  - `mobile-local-data-exposure` (vuln): SharedPreferences/SQLite/files/external storage/DE storage, allowBackup/dataExtractionRules, logcat, FLAG_SECURE, keyboard cache, accounts_ce.db.
  - `client-integrity-attestation-trust` (vuln): backend trusting client posture — Play Integrity / key attestation / request-signing / device-binding verified only on device, replayable nonces.
  - `native-app-oauth` (could instead extend oauth-to-account-takeover): custom-scheme redirect hijack, PKCE plain/missing-verifier acceptance, embedded-WebView login, AccountManager token grants.
- arsenal candidates: none (all content is textbook/book-summary; the real-world bugs cited — CVE-2019-2215 Bad Binder, Janus CVE-2017-13156, FakeID CVE-2014-4451, LaunchAnyWhere CVE-2014-8609, Parcel-mismatch CVE-2017-13315, StrandHogg, PRNG CVE-2013-7372, Beniamini QSEE, NGate — are historical platform CVEs/malware, not web-BB primitives).
- floor flags (mark reference-only):
  - Guide ch.3: deep-link exploit page sample uses `fetch` to exfiltrate a session token — rephrased in Output 1 to a benign `typeof window.<Bridge>` marker; broadcast-injection sample resets an "admin" password and an activity-extras sample moves funds (`amount 50000`) — state-changing / money; only non-destructive actions on controlled accounts.
  - Guide ch.2: Smali patching/repackaging of a banking app — lab/own-copy only; may violate program ToS; client-side bypass is tooling, not a finding.
  - ASI ch.1: CVE-2019-2215 kernel UAF exploitation (LPE) — reference only.
  - ASI ch.2: StrandHogg fake permission dialogs (social engineering of users) — reference only.
  - ASI ch.5: ECDSA nonce-reuse private-key recovery PoC (wallet theft context) — own keys only.
  - ASI ch.7/10: TEE key extraction and offline FDE brute force (Beniamini) — reference only.
  - ASI ch.9: Device-Admin ransomware (resetPassword/lockNow/overlay) — malware, reference only.
  - ASI ch.11: NFC relay attacks / NGate cash-out malware — reference only.
  - ASI ch.13: Play Integrity bypass via leaked attestation keyboxes — third-party key material, never use.
  - TLS playbook: generic-prologue `Memory.scan` hook can crash the app (not destructive to target, but unreliable); `iptables -t nat -F` is lab-device only.
- accuracy caveats noted inline: ASI ch.2 platform.xml sample (ACCESS_NETWORK_STATE -> net_raw) and cited CVE numbers for StrandHogg/PendingIntent need verification; the TLS playbook's ATT&CK IDs look mis-mapped; user-CA path differs between posts (`/data/misc/keychain/cacerts-added` vs `/data/misc/user/0/cacerts-added`).

---

## Completeness-pass additions (2026-12-15)

> Items a second, independent pass found missing from the first distillation (checked against the source posts' headings and command blocks).

###Android Security Internals: Chapter 8 - Online Account Management
source: https://3bdo-fathi.github.io/posts/android-security-internals-chapter-8/
- [Assessment checklist: authenticator credential hygiene] The distilled notes give the good-authenticator rules only as topics. The post also turns them into review steps. (1) In jadx, find calls to `AccountManager.setPassword(` in the authenticator. If the value is the user's real password rather than a refresh token, it is stored as-is in `accounts_ce.db`. (2) On a rooted test device, after logging in with your own controlled account, read `accounts_ce.db` (the `accounts` table's password column, next to the existing `authtokens` query) and confirm that no plaintext password is cached. (3) Check whether the app calls `invalidateAuthToken()` on logout or on a 401. Without it, a cached token can stay valid for months. (4) Check `authenticator.xml` for `customTokens="true"`. If it is absent, AMS caches every token in `accounts_ce.db`. All of this is a mobile-only storage finding. Use your own account only and truncate any token in evidence.

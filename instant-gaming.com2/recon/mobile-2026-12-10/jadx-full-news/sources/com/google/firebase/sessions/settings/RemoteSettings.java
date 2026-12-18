package com.google.firebase.sessions.settings;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
import b9.a;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.ApplicationInfo;
import com.google.firebase.sessions.InstallationId;
import com.google.firebase.sessions.TimeProvider;
import com.karumi.dexter.R;
import e8.c;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.w;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import kotlin.text.Regex;
import kotlin.time.DurationUnit;
import z7.g;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteSettings implements SettingsProvider {
    private static final Companion Companion = new Companion(null);
    private static final int defaultCacheDuration;
    private static final Regex sanitizeRegex;
    private final ApplicationInfo appInfo;
    private final CrashlyticsSettingsFetcher configsFetcher;
    private final a fetchInProgress;
    private final FirebaseInstallationsApi firebaseInstallationsApi;
    private final SettingsCache settingsCache;
    private final TimeProvider timeProvider;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final int getDefaultCacheDuration() {
            return RemoteSettings.defaultCacheDuration;
        }

        public final Regex getSanitizeRegex() {
            return RemoteSettings.sanitizeRegex;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.settings.RemoteSettings$updateSettings$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    @d(c = "com.google.firebase.sessions.settings.RemoteSettings", f = "RemoteSettings.kt", l = {165, R.styleable.AppCompatTheme_listPopupWindowStyle, R.styleable.AppCompatTheme_searchViewStyle}, m = "updateSettings")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= RecyclerView.UNDEFINED_DURATION;
            return RemoteSettings.this.updateSettings(this);
        }
    }

    static {
        v8.a.C0257a c0257a = v8.a.f17750c;
        defaultCacheDuration = (int) v8.a.q(v8.c.o(24, DurationUnit.HOURS));
        sanitizeRegex = new Regex("com/google/firebase/sessions//");
    }

    public RemoteSettings(TimeProvider timeProvider, FirebaseInstallationsApi firebaseInstallationsApi, ApplicationInfo appInfo, CrashlyticsSettingsFetcher configsFetcher, SettingsCache settingsCache) {
        k.f(timeProvider, "timeProvider");
        k.f(firebaseInstallationsApi, "firebaseInstallationsApi");
        k.f(appInfo, "appInfo");
        k.f(configsFetcher, "configsFetcher");
        k.f(settingsCache, "settingsCache");
        this.timeProvider = timeProvider;
        this.firebaseInstallationsApi = firebaseInstallationsApi;
        this.appInfo = appInfo;
        this.configsFetcher = configsFetcher;
        this.settingsCache = settingsCache;
        this.fetchInProgress = b9.d.b(false, 1, null);
    }

    private final String sanitize(String str) {
        return sanitizeRegex.d(str, "");
    }

    public final Object clearCachedSettings$com_google_firebase_firebase_sessions(c cVar) {
        Object objUpdateConfigs = this.settingsCache.updateConfigs(SessionConfigsSerializer.INSTANCE.getDefaultValue(), cVar);
        return objUpdateConfigs == kotlin.coroutines.intrinsics.a.f() ? objUpdateConfigs : m.f18828a;
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    public Double getSamplingRate() {
        return this.settingsCache.sessionSamplingRate();
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    public Boolean getSessionEnabled() {
        return this.settingsCache.sessionsEnabled();
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    /* JADX INFO: renamed from: getSessionRestartTimeout-FghU774 */
    public v8.a mo3getSessionRestartTimeoutFghU774() {
        Integer numSessionRestartTimeout = this.settingsCache.sessionRestartTimeout();
        if (numSessionRestartTimeout == null) {
            return null;
        }
        v8.a.C0257a c0257a = v8.a.f17750c;
        return v8.a.c(v8.c.o(numSessionRestartTimeout.intValue(), DurationUnit.SECONDS));
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    public boolean isSettingsStale() {
        return this.settingsCache.hasCacheExpired();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ae A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #2 {all -> 0x0048, blocks: (B:21:0x0044, B:46:0x00a0, B:48:0x00ae, B:51:0x00b4), top: B:63:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4 A[Catch: all -> 0x0048, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0048, blocks: (B:21:0x0044, B:46:0x00a0, B:48:0x00ae, B:51:0x00b4), top: B:63:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0124  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00b4, please report this as an issue */
    @Override // com.google.firebase.sessions.settings.SettingsProvider
    public Object updateSettings(c cVar) throws Throwable {
        AnonymousClass1 anonymousClass1;
        a aVar;
        a aVar2;
        Throwable th;
        a aVar3;
        String fid;
        Map<String, String> mapK;
        CrashlyticsSettingsFetcher crashlyticsSettingsFetcher;
        RemoteSettings$updateSettings$2$1 remoteSettings$updateSettings$2$1;
        RemoteSettings$updateSettings$2$2 remoteSettings$updateSettings$2$2;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i10 = anonymousClass1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                anonymousClass1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object obj = anonymousClass1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                kotlin.d.b(obj);
                if (!this.fetchInProgress.d() && !this.settingsCache.hasCacheExpired()) {
                    return m.f18828a;
                }
                aVar = this.fetchInProgress;
                anonymousClass1.L$0 = aVar;
                anonymousClass1.label = 1;
                if (aVar.f(null, anonymousClass1) != objF) {
                }
                return objF;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (a) anonymousClass1.L$0;
                    try {
                        kotlin.d.b(obj);
                        m mVar = m.f18828a;
                        aVar2.e(null);
                        return m.f18828a;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.e(null);
                        throw th;
                    }
                }
                aVar3 = (a) anonymousClass1.L$0;
                try {
                    kotlin.d.b(obj);
                    fid = ((InstallationId) obj).getFid();
                    if (k.a(fid, "")) {
                        m mVar2 = m.f18828a;
                        aVar3.e(null);
                        return mVar2;
                    }
                    Pair pairA = g.a("X-Crashlytics-Installation-ID", fid);
                    Pair pairA2 = g.a("X-Crashlytics-Device-Model", sanitize(Build.MANUFACTURER + Build.MODEL));
                    String INCREMENTAL = Build.VERSION.INCREMENTAL;
                    k.e(INCREMENTAL, "INCREMENTAL");
                    Pair pairA3 = g.a("X-Crashlytics-OS-Build-Version", sanitize(INCREMENTAL));
                    String RELEASE = Build.VERSION.RELEASE;
                    k.e(RELEASE, "RELEASE");
                    mapK = w.k(pairA, pairA2, pairA3, g.a("X-Crashlytics-OS-Display-Version", sanitize(RELEASE)), g.a("X-Crashlytics-API-Client-Version", this.appInfo.getSessionSdkVersion()));
                    crashlyticsSettingsFetcher = this.configsFetcher;
                    remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(this, null);
                    remoteSettings$updateSettings$2$2 = new RemoteSettings$updateSettings$2$2(null);
                    anonymousClass1.L$0 = aVar3;
                    anonymousClass1.label = 3;
                    if (crashlyticsSettingsFetcher.doConfigFetch(mapK, remoteSettings$updateSettings$2$1, remoteSettings$updateSettings$2$2, anonymousClass1) != objF) {
                        aVar2 = aVar3;
                        m mVar3 = m.f18828a;
                        aVar2.e(null);
                        return m.f18828a;
                    }
                    return objF;
                } catch (Throwable th3) {
                    th = th3;
                    aVar2 = aVar3;
                    aVar2.e(null);
                    throw th;
                }
            }
            a aVar4 = (a) anonymousClass1.L$0;
            kotlin.d.b(obj);
            aVar = aVar4;
            if (!this.settingsCache.hasCacheExpired()) {
                m mVar4 = m.f18828a;
                aVar.e(null);
                return mVar4;
            }
            InstallationId.Companion companion = InstallationId.Companion;
            FirebaseInstallationsApi firebaseInstallationsApi = this.firebaseInstallationsApi;
            anonymousClass1.L$0 = aVar;
            anonymousClass1.label = 2;
            Object objCreate = companion.create(firebaseInstallationsApi, anonymousClass1);
            if (objCreate != objF) {
                aVar3 = aVar;
                obj = objCreate;
                fid = ((InstallationId) obj).getFid();
                if (k.a(fid, "")) {
                    m mVar5 = m.f18828a;
                    aVar3.e(null);
                    return mVar5;
                }
                Pair pairA4 = g.a("X-Crashlytics-Installation-ID", fid);
                Pair pairA5 = g.a("X-Crashlytics-Device-Model", sanitize(Build.MANUFACTURER + Build.MODEL));
                String INCREMENTAL2 = Build.VERSION.INCREMENTAL;
                k.e(INCREMENTAL2, "INCREMENTAL");
                Pair pairA6 = g.a("X-Crashlytics-OS-Build-Version", sanitize(INCREMENTAL2));
                String RELEASE2 = Build.VERSION.RELEASE;
                k.e(RELEASE2, "RELEASE");
                mapK = w.k(pairA4, pairA5, pairA6, g.a("X-Crashlytics-OS-Display-Version", sanitize(RELEASE2)), g.a("X-Crashlytics-API-Client-Version", this.appInfo.getSessionSdkVersion()));
                crashlyticsSettingsFetcher = this.configsFetcher;
                remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(this, null);
                remoteSettings$updateSettings$2$2 = new RemoteSettings$updateSettings$2$2(null);
                anonymousClass1.L$0 = aVar3;
                anonymousClass1.label = 3;
                if (crashlyticsSettingsFetcher.doConfigFetch(mapK, remoteSettings$updateSettings$2$1, remoteSettings$updateSettings$2$2, anonymousClass1) != objF) {
                    aVar2 = aVar3;
                    m mVar6 = m.f18828a;
                    aVar2.e(null);
                    return m.f18828a;
                }
            }
            return objF;
        } catch (Throwable th4) {
            aVar2 = aVar;
            th = th4;
            aVar2.e(null);
            throw th;
        }
    }
}

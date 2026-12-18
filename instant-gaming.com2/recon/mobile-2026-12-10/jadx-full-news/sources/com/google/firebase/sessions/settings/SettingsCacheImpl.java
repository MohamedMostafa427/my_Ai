package com.google.firebase.sessions.settings;

import android.util.Log;
import androidx.datastore.core.g;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.internal.t;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.sessions.FirebaseSessions;
import com.google.firebase.sessions.TimeProvider;
import com.karumi.dexter.R;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.k;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.h;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.m0;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class SettingsCacheImpl implements SettingsCache {
    private final d backgroundDispatcher;
    private final AtomicReference<SessionConfigs> sessionConfigsAtomicReference;
    private final g sessionConfigsDataStore;
    private final TimeProvider timeProvider;

    /* JADX INFO: renamed from: com.google.firebase.sessions.settings.SettingsCacheImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    @kotlin.coroutines.jvm.internal.d(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$1", f = "SettingsCache.kt", l = {73}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p {
        int label;

        /* JADX INFO: renamed from: com.google.firebase.sessions.settings.SettingsCacheImpl$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        /* synthetic */ class C01481 implements c, kotlin.jvm.internal.g {
            final /* synthetic */ AtomicReference<SessionConfigs> $tmp0;

            C01481(AtomicReference<SessionConfigs> atomicReference) {
                this.$tmp0 = atomicReference;
            }

            @Override // kotlinx.coroutines.flow.c
            public final Object emit(SessionConfigs sessionConfigs, e8.c cVar) {
                Object objInvokeSuspend$set = AnonymousClass1.invokeSuspend$set(this.$tmp0, sessionConfigs, cVar);
                return objInvokeSuspend$set == a.f() ? objInvokeSuspend$set : m.f18828a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof c) && (obj instanceof kotlin.jvm.internal.g)) {
                    return k.a(getFunctionDelegate(), ((kotlin.jvm.internal.g) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.g
            public final z7.c getFunctionDelegate() {
                return new AdaptedFunctionReference(2, this.$tmp0, AtomicReference.class, "set", "set(Ljava/lang/Object;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        AnonymousClass1(e8.c cVar) {
            super(2, cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object invokeSuspend$set(AtomicReference atomicReference, SessionConfigs sessionConfigs, e8.c cVar) {
            atomicReference.set(sessionConfigs);
            return m.f18828a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e8.c create(Object obj, e8.c cVar) {
            return SettingsCacheImpl.this.new AnonymousClass1(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = a.f();
            int i10 = this.label;
            if (i10 == 0) {
                kotlin.d.b(obj);
                b data = SettingsCacheImpl.this.sessionConfigsDataStore.getData();
                C01481 c01481 = new C01481(SettingsCacheImpl.this.sessionConfigsAtomicReference);
                this.label = 1;
                if (data.a(c01481, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
            }
            return m.f18828a;
        }

        @Override // m8.p
        public final Object invoke(l0 l0Var, e8.c cVar) {
            return ((AnonymousClass1) create(l0Var, cVar)).invokeSuspend(m.f18828a);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.settings.SettingsCacheImpl$updateConfigs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    @kotlin.coroutines.jvm.internal.d(c = "com.google.firebase.sessions.settings.SettingsCacheImpl", f = "SettingsCache.kt", l = {R.styleable.AppCompatTheme_selectableItemBackgroundBorderless}, m = "updateConfigs")
    static final class C02891 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C02891(e8.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= RecyclerView.UNDEFINED_DURATION;
            return SettingsCacheImpl.this.updateConfigs(null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.settings.SettingsCacheImpl$updateConfigs$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    @kotlin.coroutines.jvm.internal.d(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$updateConfigs$2", f = "SettingsCache.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements p {
        final /* synthetic */ SessionConfigs $sessionConfigs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(SessionConfigs sessionConfigs, e8.c cVar) {
            super(2, cVar);
            this.$sessionConfigs = sessionConfigs;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e8.c create(Object obj, e8.c cVar) {
            return new AnonymousClass2(this.$sessionConfigs, cVar);
        }

        @Override // m8.p
        public final Object invoke(SessionConfigs sessionConfigs, e8.c cVar) {
            return ((AnonymousClass2) create(sessionConfigs, cVar)).invokeSuspend(m.f18828a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            a.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
            return this.$sessionConfigs;
        }
    }

    public SettingsCacheImpl(@Background d backgroundDispatcher, TimeProvider timeProvider, g sessionConfigsDataStore) {
        k.f(backgroundDispatcher, "backgroundDispatcher");
        k.f(timeProvider, "timeProvider");
        k.f(sessionConfigsDataStore, "sessionConfigsDataStore");
        this.backgroundDispatcher = backgroundDispatcher;
        this.timeProvider = timeProvider;
        this.sessionConfigsDataStore = sessionConfigsDataStore;
        this.sessionConfigsAtomicReference = new AtomicReference<>();
        i.d(m0.a(backgroundDispatcher), null, null, new AnonymousClass1(null), 3, null);
    }

    private final SessionConfigs getSessionConfigs() {
        if (this.sessionConfigsAtomicReference.get() == null) {
            t.a(this.sessionConfigsAtomicReference, null, h.b(null, new SettingsCacheImpl$sessionConfigs$1(this, null), 1, null));
        }
        SessionConfigs sessionConfigs = this.sessionConfigsAtomicReference.get();
        k.e(sessionConfigs, "get(...)");
        return sessionConfigs;
    }

    @Override // com.google.firebase.sessions.settings.SettingsCache
    public boolean hasCacheExpired() {
        Long cacheUpdatedTimeSeconds = getSessionConfigs().getCacheUpdatedTimeSeconds();
        Integer cacheDurationSeconds = getSessionConfigs().getCacheDurationSeconds();
        return cacheUpdatedTimeSeconds == null || cacheDurationSeconds == null || this.timeProvider.currentTime().getSeconds() - cacheUpdatedTimeSeconds.longValue() >= ((long) cacheDurationSeconds.intValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object removeConfigs$com_google_firebase_firebase_sessions(e8.c cVar) throws Throwable {
        SettingsCacheImpl$removeConfigs$1 settingsCacheImpl$removeConfigs$1;
        if (cVar instanceof SettingsCacheImpl$removeConfigs$1) {
            settingsCacheImpl$removeConfigs$1 = (SettingsCacheImpl$removeConfigs$1) cVar;
            int i10 = settingsCacheImpl$removeConfigs$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                settingsCacheImpl$removeConfigs$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                settingsCacheImpl$removeConfigs$1 = new SettingsCacheImpl$removeConfigs$1(this, cVar);
            }
        } else {
            settingsCacheImpl$removeConfigs$1 = new SettingsCacheImpl$removeConfigs$1(this, cVar);
        }
        Object obj = settingsCacheImpl$removeConfigs$1.result;
        Object objF = a.f();
        int i11 = settingsCacheImpl$removeConfigs$1.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
                return obj;
            }
            kotlin.d.b(obj);
            g gVar = this.sessionConfigsDataStore;
            SettingsCacheImpl$removeConfigs$2 settingsCacheImpl$removeConfigs$2 = new SettingsCacheImpl$removeConfigs$2(null);
            settingsCacheImpl$removeConfigs$1.label = 1;
            Object objA = gVar.a(settingsCacheImpl$removeConfigs$2, settingsCacheImpl$removeConfigs$1);
            return objA == objF ? objF : objA;
        } catch (IOException e10) {
            return kotlin.coroutines.jvm.internal.a.b(Log.w(FirebaseSessions.TAG, "Failed to remove config values: " + e10));
        }
    }

    @Override // com.google.firebase.sessions.settings.SettingsCache
    public Integer sessionRestartTimeout() {
        return getSessionConfigs().getSessionTimeoutSeconds();
    }

    @Override // com.google.firebase.sessions.settings.SettingsCache
    public Double sessionSamplingRate() {
        return getSessionConfigs().getSessionSamplingRate();
    }

    @Override // com.google.firebase.sessions.settings.SettingsCache
    public Boolean sessionsEnabled() {
        return getSessionConfigs().getSessionsEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.firebase.sessions.settings.SettingsCache
    public Object updateConfigs(SessionConfigs sessionConfigs, e8.c cVar) throws Throwable {
        C02891 c02891;
        if (cVar instanceof C02891) {
            c02891 = (C02891) cVar;
            int i10 = c02891.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                c02891.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                c02891 = new C02891(cVar);
            }
        } else {
            c02891 = new C02891(cVar);
        }
        Object obj = c02891.result;
        Object objF = a.f();
        int i11 = c02891.label;
        try {
            if (i11 == 0) {
                kotlin.d.b(obj);
                g gVar = this.sessionConfigsDataStore;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(sessionConfigs, null);
                c02891.label = 1;
                if (gVar.a(anonymousClass2, c02891) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
            }
        } catch (IOException e10) {
            e10.toString();
        }
        return m.f18828a;
    }
}

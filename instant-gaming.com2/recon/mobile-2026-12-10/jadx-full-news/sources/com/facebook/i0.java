package com.facebook;

import android.content.Intent;
import com.facebook.internal.w0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f7891d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile i0 f7892e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q1.a f7893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f7894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Profile f7895c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final synchronized i0 a() {
            i0 i0Var;
            try {
                if (i0.f7892e == null) {
                    q1.a aVarB = q1.a.b(z.m());
                    kotlin.jvm.internal.k.e(aVarB, "getInstance(applicationContext)");
                    i0.f7892e = new i0(aVarB, new h0());
                }
                i0Var = i0.f7892e;
                if (i0Var == null) {
                    kotlin.jvm.internal.k.u("instance");
                    i0Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
            return i0Var;
        }

        private a() {
        }
    }

    public i0(q1.a localBroadcastManager, h0 profileCache) {
        kotlin.jvm.internal.k.f(localBroadcastManager, "localBroadcastManager");
        kotlin.jvm.internal.k.f(profileCache, "profileCache");
        this.f7893a = localBroadcastManager;
        this.f7894b = profileCache;
    }

    private final void e(Profile profile, Profile profile2) {
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", profile);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", profile2);
        this.f7893a.d(intent);
    }

    private final void g(Profile profile, boolean z10) {
        Profile profile2 = this.f7895c;
        this.f7895c = profile;
        if (z10) {
            if (profile != null) {
                this.f7894b.c(profile);
            } else {
                this.f7894b.a();
            }
        }
        if (w0.e(profile2, profile)) {
            return;
        }
        e(profile2, profile);
    }

    public final Profile c() {
        return this.f7895c;
    }

    public final boolean d() {
        Profile profileB = this.f7894b.b();
        if (profileB == null) {
            return false;
        }
        g(profileB, false);
        return true;
    }

    public final void f(Profile profile) {
        g(profile, true);
    }
}

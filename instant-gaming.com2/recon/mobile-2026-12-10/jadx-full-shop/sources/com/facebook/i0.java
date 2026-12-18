package com.facebook;

import android.content.Intent;
import com.facebook.internal.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f7904d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile i0 f7905e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q1.a f7906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f7907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Profile f7908c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final synchronized i0 a() {
            i0 i0Var;
            try {
                if (i0.f7905e == null) {
                    q1.a aVarB = q1.a.b(z.m());
                    kotlin.jvm.internal.j.e(aVarB, "getInstance(applicationContext)");
                    i0.f7905e = new i0(aVarB, new h0());
                }
                i0Var = i0.f7905e;
                if (i0Var == null) {
                    kotlin.jvm.internal.j.u("instance");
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
        kotlin.jvm.internal.j.f(localBroadcastManager, "localBroadcastManager");
        kotlin.jvm.internal.j.f(profileCache, "profileCache");
        this.f7906a = localBroadcastManager;
        this.f7907b = profileCache;
    }

    private final void e(Profile profile, Profile profile2) {
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", profile);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", profile2);
        this.f7906a.d(intent);
    }

    private final void g(Profile profile, boolean z10) {
        Profile profile2 = this.f7908c;
        this.f7908c = profile;
        if (z10) {
            if (profile != null) {
                this.f7907b.c(profile);
            } else {
                this.f7907b.a();
            }
        }
        if (y0.e(profile2, profile)) {
            return;
        }
        e(profile2, profile);
    }

    public final Profile c() {
        return this.f7908c;
    }

    public final boolean d() {
        Profile profileB = this.f7907b.b();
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

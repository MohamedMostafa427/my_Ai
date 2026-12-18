package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.internal.w0;
import com.facebook.internal.x0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f8314d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f8315e = k.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BroadcastReceiver f8316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q1.a f8317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8318c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(intent, "intent");
            if (kotlin.jvm.internal.k.a("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED", intent.getAction())) {
                w0.l0(k.f8315e, "AccessTokenChanged");
                k.this.d((AccessToken) intent.getParcelableExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN"), (AccessToken) intent.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN"));
            }
        }
    }

    public k() {
        x0.o();
        this.f8316a = new b();
        q1.a aVarB = q1.a.b(z.m());
        kotlin.jvm.internal.k.e(aVarB, "getInstance(FacebookSdk.getApplicationContext())");
        this.f8317b = aVarB;
        e();
    }

    private final void b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        this.f8317b.c(this.f8316a, intentFilter);
    }

    public final boolean c() {
        return this.f8318c;
    }

    protected abstract void d(AccessToken accessToken, AccessToken accessToken2);

    public final void e() {
        if (this.f8318c) {
            return;
        }
        b();
        this.f8318c = true;
    }

    public final void f() {
        if (this.f8318c) {
            this.f8317b.e(this.f8316a);
            this.f8318c = false;
        }
    }
}

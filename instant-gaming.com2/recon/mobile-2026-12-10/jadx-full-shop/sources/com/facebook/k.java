package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.internal.y0;
import com.facebook.internal.z0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f8328d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f8329e = k.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BroadcastReceiver f8330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q1.a f8331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8332c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(intent, "intent");
            if (kotlin.jvm.internal.j.a("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED", intent.getAction())) {
                y0.l0(k.f8329e, "AccessTokenChanged");
                k.this.d((AccessToken) intent.getParcelableExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN"), (AccessToken) intent.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN"));
            }
        }
    }

    public k() {
        z0.o();
        this.f8330a = new b();
        q1.a aVarB = q1.a.b(z.m());
        kotlin.jvm.internal.j.e(aVarB, "getInstance(FacebookSdk.getApplicationContext())");
        this.f8331b = aVarB;
        e();
    }

    private final void b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        this.f8331b.c(this.f8330a, intentFilter);
    }

    public final boolean c() {
        return this.f8332c;
    }

    protected abstract void d(AccessToken accessToken, AccessToken accessToken2);

    public final void e() {
        if (this.f8332c) {
            return;
        }
        b();
        this.f8332c = true;
    }

    public final void f() {
        if (this.f8332c) {
            this.f8331b.e(this.f8330a);
            this.f8332c = false;
        }
    }
}

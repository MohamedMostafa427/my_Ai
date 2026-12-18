package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.internal.z0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BroadcastReceiver f8324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q1.a f8325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8326c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(intent, "intent");
            if (kotlin.jvm.internal.j.a("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED", intent.getAction())) {
                j0.this.c((Profile) intent.getParcelableExtra("com.facebook.sdk.EXTRA_OLD_PROFILE"), (Profile) intent.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_PROFILE"));
            }
        }
    }

    public j0() {
        z0.o();
        this.f8324a = new a();
        q1.a aVarB = q1.a.b(z.m());
        kotlin.jvm.internal.j.e(aVarB, "getInstance(FacebookSdk.getApplicationContext())");
        this.f8325b = aVarB;
        d();
    }

    private final void a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        this.f8325b.c(this.f8324a, intentFilter);
    }

    public final boolean b() {
        return this.f8326c;
    }

    protected abstract void c(Profile profile, Profile profile2);

    public final void d() {
        if (this.f8326c) {
            return;
        }
        a();
        this.f8326c = true;
    }

    public final void e() {
        if (this.f8326c) {
            this.f8325b.e(this.f8324a);
            this.f8326c = false;
        }
    }
}

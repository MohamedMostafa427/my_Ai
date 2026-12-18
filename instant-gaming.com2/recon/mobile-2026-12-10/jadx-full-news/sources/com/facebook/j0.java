package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.internal.x0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BroadcastReceiver f8310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q1.a f8311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8312c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(intent, "intent");
            if (kotlin.jvm.internal.k.a("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED", intent.getAction())) {
                j0.this.c((Profile) intent.getParcelableExtra("com.facebook.sdk.EXTRA_OLD_PROFILE"), (Profile) intent.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_PROFILE"));
            }
        }
    }

    public j0() {
        x0.o();
        this.f8310a = new a();
        q1.a aVarB = q1.a.b(z.m());
        kotlin.jvm.internal.k.e(aVarB, "getInstance(FacebookSdk.getApplicationContext())");
        this.f8311b = aVarB;
        d();
    }

    private final void a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        this.f8311b.c(this.f8310a, intentFilter);
    }

    public final boolean b() {
        return this.f8312c;
    }

    protected abstract void c(Profile profile, Profile profile2);

    public final void d() {
        if (this.f8312c) {
            return;
        }
        a();
        this.f8312c = true;
    }

    public final void e() {
        if (this.f8312c) {
            this.f8311b.e(this.f8310a);
            this.f8312c = false;
        }
    }
}

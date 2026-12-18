package com.google.android.play.core.assetpacks;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a0 extends c6.e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final n2 f10764g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w1 f10765h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final e1 f10766i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final z1 f10767j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final k3 f10768k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Handler f10769l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final c6.m f10770m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final c6.m f10771n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final c6.m f10772o;

    a0(Context context, n2 n2Var, w1 w1Var, c6.m mVar, z1 z1Var, e1 e1Var, c6.m mVar2, c6.m mVar3, k3 k3Var) {
        super(new c6.f0("AssetPackServiceListenerRegistry"), new IntentFilter("com.google.android.play.core.assetpacks.receiver.ACTION_SESSION_UPDATE"), context);
        this.f10769l = new Handler(Looper.getMainLooper());
        this.f10764g = n2Var;
        this.f10765h = w1Var;
        this.f10770m = mVar;
        this.f10767j = z1Var;
        this.f10766i = e1Var;
        this.f10771n = mVar2;
        this.f10772o = mVar3;
        this.f10768k = k3Var;
    }

    public static /* synthetic */ void f(a0 a0Var, Bundle bundle) {
        if (a0Var.f10764g.n(bundle)) {
            a0Var.f10765h.a();
        }
    }

    public static /* synthetic */ void g(final a0 a0Var, Bundle bundle, final AssetPackState assetPackState) {
        if (a0Var.f10764g.m(bundle)) {
            a0Var.f10769l.post(new Runnable() { // from class: com.google.android.play.core.assetpacks.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f11142a.d(assetPackState);
                }
            });
            ((t4) a0Var.f10770m.a()).f();
        }
    }

    @Override // c6.e0
    protected final void b(Context context, Intent intent) {
        Bundle bundleExtra = intent.getBundleExtra("com.google.android.play.core.FLAGS");
        if (bundleExtra == null || !bundleExtra.getBoolean("enableWorkManager")) {
            final Bundle bundleExtra2 = intent.getBundleExtra("com.google.android.play.core.assetpacks.receiver.EXTRA_SESSION_STATE");
            if (bundleExtra2 == null) {
                this.f6388a.b("Empty bundle received from broadcast.", new Object[0]);
                return;
            }
            ArrayList<String> stringArrayList = bundleExtra2.getStringArrayList("pack_names");
            if (stringArrayList == null || stringArrayList.size() != 1) {
                this.f6388a.b("Corrupt bundle received from broadcast.", new Object[0]);
                return;
            }
            final AssetPackState assetPackStateC = AssetPackState.c(bundleExtra2, stringArrayList.get(0), this.f10767j, this.f10768k);
            this.f6388a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", assetPackStateC);
            PendingIntent pendingIntent = (PendingIntent) bundleExtra2.getParcelable("confirmation_intent");
            if (pendingIntent != null) {
                this.f10766i.a(pendingIntent);
            }
            ((Executor) this.f10772o.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.y
                @Override // java.lang.Runnable
                public final void run() {
                    a0.g(this.f11204a, bundleExtra2, assetPackStateC);
                }
            });
            ((Executor) this.f10771n.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.z
                @Override // java.lang.Runnable
                public final void run() {
                    a0.f(this.f11214a, bundleExtra2);
                }
            });
        }
    }
}

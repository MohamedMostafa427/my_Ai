package com.google.android.play.core.assetpacks;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkManager;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class r1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c6.f0 f11067i = new c6.f0("ExtractionWorkScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n2 f11068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z1 f11069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k3 f11070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e1 f11071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f0 f11072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c6.m f11073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c6.m f11074g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c6.m f11075h;

    r1(n2 n2Var, z1 z1Var, k3 k3Var, e1 e1Var, c6.m mVar, c6.m mVar2, f0 f0Var, c6.m mVar3) {
        this.f11073f = mVar;
        this.f11068a = n2Var;
        this.f11069b = z1Var;
        this.f11070c = k3Var;
        this.f11071d = e1Var;
        this.f11074g = mVar2;
        this.f11072e = f0Var;
        this.f11075h = mVar3;
    }

    public static /* synthetic */ void a(r1 r1Var, Bundle bundle, AssetPackState assetPackState) {
        if (r1Var.f11068a.m(bundle)) {
            r1Var.f11072e.b(assetPackState);
            ((t4) r1Var.f11074g.a()).f();
        }
    }

    final void b(final Bundle bundle, Bundle bundle2, Bundle bundle3) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
        if (stringArrayList == null || stringArrayList.size() != 1) {
            f11067i.b("Corrupt packStateBundle.", new Object[0]);
            return;
        }
        boolean z10 = bundle2.getBoolean("enableExpeditedWork");
        if (z10 && bundle3 == null) {
            f11067i.b("Notification options must be present when expedited work is enabled.", new Object[0]);
            return;
        }
        final AssetPackState assetPackStateC = AssetPackState.c(bundle, stringArrayList.get(0), this.f11069b, this.f11070c);
        f11067i.a("ExtractionWorkScheduler.scheduleExtraction: %s", assetPackStateC);
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("confirmation_intent");
        if (pendingIntent != null) {
            this.f11071d.a(pendingIntent);
        }
        ((Executor) this.f11075h.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.q1
            @Override // java.lang.Runnable
            public final void run() {
                r1.a(this.f11052a, bundle, assetPackStateC);
            }
        });
        if (z10) {
            ((WorkManager) this.f11073f.a()).c("extractAssetPacks", ExistingWorkPolicy.APPEND, (androidx.work.v) ((androidx.work.v.a) ((androidx.work.v.a) new androidx.work.v.a(ExtractionWorker.class).h(OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST)).j(z0.c(bundle, bundle3))).a());
        } else {
            ((WorkManager) this.f11073f.a()).c("extractAssetPacks", ExistingWorkPolicy.APPEND, (androidx.work.v) ((androidx.work.v.a) new androidx.work.v.a(ExtractionWorker.class).j(z0.c(bundle, new Bundle()))).a());
        }
    }
}

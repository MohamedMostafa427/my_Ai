package com.google.android.play.core.assetpacks;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class f4 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final c6.f0 f10842l = new c6.f0("AssetPackManager");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f10843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f10844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0 f10845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c6.b f10846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n2 f10847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final z1 f10848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e1 f10849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final k3 f10850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Handler f10851i = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c6.m f10852j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c6.m f10853k;

    f4(k0 k0Var, c6.m mVar, a0 a0Var, f0 f0Var, c6.b bVar, n2 n2Var, z1 z1Var, e1 e1Var, c6.m mVar2, k3 k3Var) {
        this.f10843a = k0Var;
        this.f10852j = mVar;
        this.f10844b = a0Var;
        this.f10845c = f0Var;
        this.f10846d = bVar;
        this.f10847e = n2Var;
        this.f10848f = z1Var;
        this.f10849g = e1Var;
        this.f10853k = mVar2;
        this.f10850h = k3Var;
    }

    public static /* synthetic */ void b(f4 f4Var) {
        Task taskD = ((t4) f4Var.f10852j.a()).d(f4Var.f10843a.F());
        Executor executor = (Executor) f4Var.f10853k.a();
        final k0 k0Var = f4Var.f10843a;
        Objects.requireNonNull(k0Var);
        taskD.addOnSuccessListener(executor, new OnSuccessListener() { // from class: com.google.android.play.core.assetpacks.u2
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                k0Var.c((List) obj);
            }
        }).addOnFailureListener((Executor) f4Var.f10853k.a(), new OnFailureListener() { // from class: com.google.android.play.core.assetpacks.t3
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                f4.f10842l.e(String.format("Could not sync active asset packs. %s", exc), new Object[0]);
            }
        });
    }

    private final void e() {
        ((Executor) this.f10853k.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.e4
            @Override // java.lang.Runnable
            public final void run() {
                f4.b(this.f10830a);
            }
        });
    }

    final void d(boolean z10) {
        a0 a0Var = this.f10844b;
        boolean zE = a0Var.e();
        a0Var.c(z10);
        if (!z10 || zE) {
            return;
        }
        e();
    }
}

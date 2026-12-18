package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class x extends c6.z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c6.f0 f11169h = new c6.f0("AssetPackExtractionService");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Context f11170i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k0 f11171j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f4 f11172k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final o1 f11173l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final i3 f11174m;

    x(Context context, k0 k0Var, f4 f4Var, o1 o1Var, i3 i3Var) {
        this.f11170i = context;
        this.f11171j = k0Var;
        this.f11172k = f4Var;
        this.f11173l = o1Var;
        this.f11174m = i3Var;
    }

    private final synchronized void r0(Bundle bundle, c6.b0 b0Var) {
        this.f11169h.a("updateServiceState AIDL call", new Object[0]);
        if (c6.g.b(this.f11170i) && c6.g.a(this.f11170i)) {
            int i10 = bundle.getInt("action_type");
            this.f11173l.c(b0Var);
            if (i10 == 1) {
                this.f11174m.b(bundle);
                this.f11172k.d(true);
                this.f11173l.a(this.f11174m.a(bundle));
                this.f11170i.bindService(new Intent(this.f11170i, (Class<?>) ExtractionForegroundService.class), this.f11173l, 1);
                return;
            }
            if (i10 == 2) {
                this.f11172k.d(false);
                this.f11173l.b();
                return;
            } else {
                this.f11169h.b("Unknown action type received: %d", Integer.valueOf(i10));
                b0Var.Q(new Bundle());
                return;
            }
        }
        b0Var.Q(new Bundle());
    }

    @Override // c6.a0
    public final void e(Bundle bundle, c6.b0 b0Var) {
        r0(bundle, b0Var);
    }

    @Override // c6.a0
    public final void i0(Bundle bundle, c6.b0 b0Var) {
        this.f11169h.a("clearAssetPackStorage AIDL call", new Object[0]);
        if (!c6.g.b(this.f11170i) || !c6.g.a(this.f11170i)) {
            b0Var.Q(new Bundle());
        } else {
            this.f11171j.H();
            b0Var.a(new Bundle());
        }
    }
}

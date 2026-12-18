package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class x extends c6.z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c6.f0 f11183h = new c6.f0("AssetPackExtractionService");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Context f11184i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k0 f11185j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f4 f11186k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final o1 f11187l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final i3 f11188m;

    x(Context context, k0 k0Var, f4 f4Var, o1 o1Var, i3 i3Var) {
        this.f11184i = context;
        this.f11185j = k0Var;
        this.f11186k = f4Var;
        this.f11187l = o1Var;
        this.f11188m = i3Var;
    }

    private final synchronized void r0(Bundle bundle, c6.b0 b0Var) {
        this.f11183h.a("updateServiceState AIDL call", new Object[0]);
        if (c6.g.b(this.f11184i) && c6.g.a(this.f11184i)) {
            int i10 = bundle.getInt("action_type");
            this.f11187l.c(b0Var);
            if (i10 == 1) {
                this.f11188m.b(bundle);
                this.f11186k.d(true);
                this.f11187l.a(this.f11188m.a(bundle));
                this.f11184i.bindService(new Intent(this.f11184i, (Class<?>) ExtractionForegroundService.class), this.f11187l, 1);
                return;
            }
            if (i10 == 2) {
                this.f11186k.d(false);
                this.f11187l.b();
                return;
            } else {
                this.f11183h.b("Unknown action type received: %d", Integer.valueOf(i10));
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
        this.f11183h.a("clearAssetPackStorage AIDL call", new Object[0]);
        if (!c6.g.b(this.f11184i) || !c6.g.a(this.f11184i)) {
            b0Var.Q(new Bundle());
        } else {
            this.f11185j.H();
            b0Var.a(new Bundle());
        }
    }
}

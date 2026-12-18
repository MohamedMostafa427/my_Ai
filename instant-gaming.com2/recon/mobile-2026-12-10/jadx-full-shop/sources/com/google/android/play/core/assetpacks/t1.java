package com.google.android.play.core.assetpacks;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class t1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c6.f0 f11121d = new c6.f0("ExtractionWorker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n2 f11122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w1 f11123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i3 f11124c;

    t1(n2 n2Var, w1 w1Var, i3 i3Var) {
        this.f11122a = n2Var;
        this.f11123b = w1Var;
        this.f11124c = i3Var;
    }

    final androidx.work.i a(androidx.work.f fVar) {
        i3 i3Var = this.f11124c;
        Bundle bundleA = z0.a(fVar);
        i3Var.b(bundleA);
        return new androidx.work.i(-1883842196, this.f11124c.a(bundleA));
    }

    final androidx.work.s.a b(androidx.work.f fVar) {
        try {
            if (this.f11122a.n(z0.b(fVar))) {
                this.f11123b.a();
            }
            return androidx.work.s.a.e();
        } catch (cz e10) {
            f11121d.b("Error while updating ExtractorSessionStoreView: %s", e10.getMessage());
            return androidx.work.s.a.a();
        }
    }
}

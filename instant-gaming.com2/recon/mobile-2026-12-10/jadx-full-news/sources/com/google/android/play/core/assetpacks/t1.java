package com.google.android.play.core.assetpacks;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class t1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c6.f0 f11107d = new c6.f0("ExtractionWorker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n2 f11108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w1 f11109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i3 f11110c;

    t1(n2 n2Var, w1 w1Var, i3 i3Var) {
        this.f11108a = n2Var;
        this.f11109b = w1Var;
        this.f11110c = i3Var;
    }

    final androidx.work.i a(androidx.work.f fVar) {
        i3 i3Var = this.f11110c;
        Bundle bundleA = z0.a(fVar);
        i3Var.b(bundleA);
        return new androidx.work.i(-1883842196, this.f11110c.a(bundleA));
    }

    final androidx.work.s.a b(androidx.work.f fVar) {
        try {
            if (this.f11108a.n(z0.b(fVar))) {
                this.f11109b.a();
            }
            return androidx.work.s.a.e();
        } catch (cz e10) {
            f11107d.b("Error while updating ExtractorSessionStoreView: %s", e10.getMessage());
            return androidx.work.s.a.a();
        }
    }
}

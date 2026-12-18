package com.google.android.play.core.assetpacks;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f11216a = new HashMap();

    z1() {
    }

    final synchronized double a(String str) {
        Double d10 = (Double) this.f11216a.get(str);
        if (d10 == null) {
            return 0.0d;
        }
        return d10.doubleValue();
    }

    final synchronized double b(String str, p2 p2Var) {
        double d10;
        k1 k1Var = (k1) p2Var;
        d10 = (((double) k1Var.f10951h) + 1.0d) / ((double) k1Var.f10952i);
        this.f11216a.put(str, Double.valueOf(d10));
        return d10;
    }

    final synchronized void c(String str) {
        this.f11216a.put(str, Double.valueOf(0.0d));
    }
}

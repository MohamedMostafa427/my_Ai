package com.google.android.play.core.assetpacks;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f11230a = new HashMap();

    z1() {
    }

    final synchronized double a(String str) {
        Double d10 = (Double) this.f11230a.get(str);
        if (d10 == null) {
            return 0.0d;
        }
        return d10.doubleValue();
    }

    final synchronized double b(String str, p2 p2Var) {
        double d10;
        k1 k1Var = (k1) p2Var;
        d10 = (((double) k1Var.f10965h) + 1.0d) / ((double) k1Var.f10966i);
        this.f11230a.put(str, Double.valueOf(d10));
        return d10;
    }

    final synchronized void c(String str) {
        this.f11230a.put(str, Double.valueOf(0.0d));
    }
}

package com.bumptech.glide.load.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f6916a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f6917b = new HashMap();

    n() {
    }

    private Map b(boolean z10) {
        return z10 ? this.f6917b : this.f6916a;
    }

    i a(u2.b bVar, boolean z10) {
        return (i) b(z10).get(bVar);
    }

    void c(u2.b bVar, i iVar) {
        b(iVar.p()).put(bVar, iVar);
    }

    void d(u2.b bVar, i iVar) {
        Map mapB = b(iVar.p());
        if (iVar.equals(mapB.get(bVar))) {
            mapB.remove(bVar);
        }
    }
}

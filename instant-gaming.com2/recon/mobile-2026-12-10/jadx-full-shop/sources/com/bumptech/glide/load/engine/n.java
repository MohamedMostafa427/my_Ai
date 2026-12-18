package com.bumptech.glide.load.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f6929a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f6930b = new HashMap();

    n() {
    }

    private Map b(boolean z10) {
        return z10 ? this.f6930b : this.f6929a;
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

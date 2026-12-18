package androidx.work.impl;

import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface a1 {
    void a(y yVar, WorkerParameters.a aVar);

    default void b(y workSpecId) {
        kotlin.jvm.internal.k.f(workSpecId, "workSpecId");
        a(workSpecId, null);
    }

    void c(y yVar, int i10);

    default void d(y workSpecId, int i10) {
        kotlin.jvm.internal.k.f(workSpecId, "workSpecId");
        c(workSpecId, i10);
    }

    default void e(y workSpecId) {
        kotlin.jvm.internal.k.f(workSpecId, "workSpecId");
        c(workSpecId, -512);
    }
}

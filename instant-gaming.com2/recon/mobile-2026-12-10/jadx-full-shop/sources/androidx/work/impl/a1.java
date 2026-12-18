package androidx.work.impl;

import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface a1 {
    void a(y yVar, WorkerParameters.a aVar);

    default void b(y workSpecId) {
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        a(workSpecId, null);
    }

    void c(y yVar, int i10);

    default void d(y workSpecId, int i10) {
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        c(workSpecId, i10);
    }

    default void e(y workSpecId) {
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        c(workSpecId, -512);
    }
}

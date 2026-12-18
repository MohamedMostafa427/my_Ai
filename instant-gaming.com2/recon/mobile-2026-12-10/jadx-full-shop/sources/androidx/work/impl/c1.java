package androidx.work.impl;

import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c1 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f5600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o2.b f5601b;

    public c1(s processor, o2.b workTaskExecutor) {
        kotlin.jvm.internal.j.f(processor, "processor");
        kotlin.jvm.internal.j.f(workTaskExecutor, "workTaskExecutor");
        this.f5600a = processor;
        this.f5601b = workTaskExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(c1 c1Var, y yVar, WorkerParameters.a aVar) throws Throwable {
        c1Var.f5600a.o(yVar, aVar);
    }

    @Override // androidx.work.impl.a1
    public void a(final y workSpecId, final WorkerParameters.a aVar) {
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        this.f5601b.d(new Runnable() { // from class: androidx.work.impl.b1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                c1.g(this.f5588a, workSpecId, aVar);
            }
        });
    }

    @Override // androidx.work.impl.a1
    public void c(y workSpecId, int i10) {
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        this.f5601b.d(new androidx.work.impl.utils.m0(this.f5600a, workSpecId, false, i10));
    }
}

package androidx.work.impl;

import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c1 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f5605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o2.b f5606b;

    public c1(s processor, o2.b workTaskExecutor) {
        kotlin.jvm.internal.k.f(processor, "processor");
        kotlin.jvm.internal.k.f(workTaskExecutor, "workTaskExecutor");
        this.f5605a = processor;
        this.f5606b = workTaskExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(c1 c1Var, y yVar, WorkerParameters.a aVar) throws Throwable {
        c1Var.f5605a.o(yVar, aVar);
    }

    @Override // androidx.work.impl.a1
    public void a(final y workSpecId, final WorkerParameters.a aVar) {
        kotlin.jvm.internal.k.f(workSpecId, "workSpecId");
        this.f5606b.d(new Runnable() { // from class: androidx.work.impl.b1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                c1.g(this.f5593a, workSpecId, aVar);
            }
        });
    }

    @Override // androidx.work.impl.a1
    public void c(y workSpecId, int i10) {
        kotlin.jvm.internal.k.f(workSpecId, "workSpecId");
        this.f5606b.d(new androidx.work.impl.utils.m0(this.f5605a, workSpecId, false, i10));
    }
}

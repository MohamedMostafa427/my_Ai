package z8;

import java.util.concurrent.Executor;
import kotlinx.coroutines.l1;
import kotlinx.coroutines.scheduling.CoroutineScheduler;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends l1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f18833h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f18834i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f18835j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f18836k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CoroutineScheduler f18837l = K0();

    public e(int i10, int i11, long j10, String str) {
        this.f18833h = i10;
        this.f18834i = i11;
        this.f18835j = j10;
        this.f18836k = str;
    }

    private final CoroutineScheduler K0() {
        return new CoroutineScheduler(this.f18833h, this.f18834i, this.f18835j, this.f18836k);
    }

    @Override // kotlinx.coroutines.l1
    public Executor J0() {
        return this.f18837l;
    }

    public final void L0(Runnable runnable, boolean z10, boolean z11) {
        this.f18837l.n(runnable, z10, z11);
    }

    @Override // kotlinx.coroutines.h0
    public void w0(kotlin.coroutines.d dVar, Runnable runnable) {
        CoroutineScheduler.o(this.f18837l, runnable, false, false, 6, null);
    }

    @Override // kotlinx.coroutines.h0
    public void y0(kotlin.coroutines.d dVar, Runnable runnable) {
        CoroutineScheduler.o(this.f18837l, runnable, false, true, 2, null);
    }
}

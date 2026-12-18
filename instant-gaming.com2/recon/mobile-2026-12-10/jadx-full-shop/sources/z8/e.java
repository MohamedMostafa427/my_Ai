package z8;

import java.util.concurrent.Executor;
import kotlinx.coroutines.l1;
import kotlinx.coroutines.scheduling.CoroutineScheduler;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends l1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f18849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f18850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f18851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f18852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CoroutineScheduler f18853l = K0();

    public e(int i10, int i11, long j10, String str) {
        this.f18849h = i10;
        this.f18850i = i11;
        this.f18851j = j10;
        this.f18852k = str;
    }

    private final CoroutineScheduler K0() {
        return new CoroutineScheduler(this.f18849h, this.f18850i, this.f18851j, this.f18852k);
    }

    @Override // kotlinx.coroutines.l1
    public Executor J0() {
        return this.f18853l;
    }

    public final void L0(Runnable runnable, boolean z10, boolean z11) {
        this.f18853l.n(runnable, z10, z11);
    }

    @Override // kotlinx.coroutines.h0
    public void w0(kotlin.coroutines.d dVar, Runnable runnable) {
        CoroutineScheduler.o(this.f18853l, runnable, false, false, 6, null);
    }

    @Override // kotlinx.coroutines.h0
    public void y0(kotlin.coroutines.d dVar, Runnable runnable) {
        CoroutineScheduler.o(this.f18853l, runnable, false, true, 2, null);
    }
}

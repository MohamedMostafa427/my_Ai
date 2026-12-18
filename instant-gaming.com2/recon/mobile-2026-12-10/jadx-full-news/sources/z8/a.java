package z8;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.l1;
import x8.b0;
import x8.d0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends l1 implements Executor {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f18829h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final h0 f18830i = h0.I0(j.f18847e, d0.e("kotlinx.coroutines.io.parallelism", r8.g.b(64, b0.a()), 0, 0, 12, null), null, 2, null);

    private a() {
    }

    @Override // kotlinx.coroutines.h0
    public h0 H0(int i10, String str) {
        return j.f18847e.H0(i10, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        w0(EmptyCoroutineContext.f14977a, runnable);
    }

    @Override // kotlinx.coroutines.h0
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // kotlinx.coroutines.h0
    public void w0(kotlin.coroutines.d dVar, Runnable runnable) {
        f18830i.w0(dVar, runnable);
    }

    @Override // kotlinx.coroutines.h0
    public void y0(kotlin.coroutines.d dVar, Runnable runnable) {
        f18830i.y0(dVar, runnable);
    }

    @Override // kotlinx.coroutines.l1
    public Executor J0() {
        return this;
    }
}

package x8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends kotlinx.coroutines.h0 implements s0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f18570m = AtomicIntegerFieldUpdater.newUpdater(k.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final /* synthetic */ s0 f18571e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final kotlinx.coroutines.h0 f18572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f18573i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f18574j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final n f18575k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f18576l;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Runnable f18577a;

        public a(Runnable runnable) {
            this.f18577a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f18577a.run();
                } catch (Throwable th) {
                    kotlinx.coroutines.j0.a(EmptyCoroutineContext.f14994a, th);
                }
                try {
                    Runnable runnableO0 = k.this.O0();
                    if (runnableO0 == null) {
                        return;
                    }
                    this.f18577a = runnableO0;
                    i10++;
                    if (i10 >= 16 && i.d(k.this.f18572h, k.this)) {
                        i.c(k.this.f18572h, k.this, this);
                        return;
                    }
                } catch (Throwable th2) {
                    Object obj = k.this.f18576l;
                    k kVar = k.this;
                    synchronized (obj) {
                        k.N0().decrementAndGet(kVar);
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(kotlinx.coroutines.h0 h0Var, int i10, String str) {
        s0 s0Var = h0Var instanceof s0 ? (s0) h0Var : null;
        this.f18571e = s0Var == null ? p0.a() : s0Var;
        this.f18572h = h0Var;
        this.f18573i = i10;
        this.f18574j = str;
        this.f18575k = new n(false);
        this.f18576l = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicIntegerFieldUpdater N0() {
        return f18570m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable O0() {
        while (true) {
            Runnable runnable = (Runnable) this.f18575k.e();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f18576l) {
                f18570m.decrementAndGet(this);
                if (this.f18575k.c() == 0) {
                    return null;
                }
                f18570m.incrementAndGet(this);
            }
        }
    }

    private final boolean P0() {
        synchronized (this.f18576l) {
            if (f18570m.get(this) >= this.f18573i) {
                return false;
            }
            f18570m.incrementAndGet(this);
            return true;
        }
    }

    @Override // kotlinx.coroutines.h0
    public kotlinx.coroutines.h0 H0(int i10, String str) {
        l.a(i10);
        return i10 >= this.f18573i ? l.b(this, str) : super.H0(i10, str);
    }

    @Override // kotlinx.coroutines.s0
    public a1 J(long j10, Runnable runnable, kotlin.coroutines.d dVar) {
        return this.f18571e.J(j10, runnable, dVar);
    }

    @Override // kotlinx.coroutines.s0
    public void o(long j10, kotlinx.coroutines.l lVar) {
        this.f18571e.o(j10, lVar);
    }

    @Override // kotlinx.coroutines.h0
    public String toString() {
        String str = this.f18574j;
        if (str != null) {
            return str;
        }
        return this.f18572h + ".limitedParallelism(" + this.f18573i + ')';
    }

    @Override // kotlinx.coroutines.h0
    public void w0(kotlin.coroutines.d dVar, Runnable runnable) {
        Runnable runnableO0;
        this.f18575k.a(runnable);
        if (f18570m.get(this) >= this.f18573i || !P0() || (runnableO0 = O0()) == null) {
            return;
        }
        try {
            i.c(this.f18572h, this, new a(runnableO0));
        } catch (Throwable th) {
            f18570m.decrementAndGet(this);
            throw th;
        }
    }

    @Override // kotlinx.coroutines.h0
    public void y0(kotlin.coroutines.d dVar, Runnable runnable) {
        Runnable runnableO0;
        this.f18575k.a(runnable);
        if (f18570m.get(this) >= this.f18573i || !P0() || (runnableO0 = O0()) == null) {
            return;
        }
        try {
            this.f18572h.y0(this, new a(runnableO0));
        } catch (Throwable th) {
            f18570m.decrementAndGet(this);
            throw th;
        }
    }
}

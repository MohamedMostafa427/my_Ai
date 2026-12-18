package x8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends kotlinx.coroutines.h0 implements s0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f18554m = AtomicIntegerFieldUpdater.newUpdater(k.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final /* synthetic */ s0 f18555e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final kotlinx.coroutines.h0 f18556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f18557i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f18558j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final n f18559k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f18560l;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Runnable f18561a;

        public a(Runnable runnable) {
            this.f18561a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f18561a.run();
                } catch (Throwable th) {
                    kotlinx.coroutines.j0.a(EmptyCoroutineContext.f14977a, th);
                }
                try {
                    Runnable runnableO0 = k.this.O0();
                    if (runnableO0 == null) {
                        return;
                    }
                    this.f18561a = runnableO0;
                    i10++;
                    if (i10 >= 16 && i.d(k.this.f18556h, k.this)) {
                        i.c(k.this.f18556h, k.this, this);
                        return;
                    }
                } catch (Throwable th2) {
                    Object obj = k.this.f18560l;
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
        this.f18555e = s0Var == null ? p0.a() : s0Var;
        this.f18556h = h0Var;
        this.f18557i = i10;
        this.f18558j = str;
        this.f18559k = new n(false);
        this.f18560l = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicIntegerFieldUpdater N0() {
        return f18554m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable O0() {
        while (true) {
            Runnable runnable = (Runnable) this.f18559k.e();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f18560l) {
                f18554m.decrementAndGet(this);
                if (this.f18559k.c() == 0) {
                    return null;
                }
                f18554m.incrementAndGet(this);
            }
        }
    }

    private final boolean P0() {
        synchronized (this.f18560l) {
            if (f18554m.get(this) >= this.f18557i) {
                return false;
            }
            f18554m.incrementAndGet(this);
            return true;
        }
    }

    @Override // kotlinx.coroutines.h0
    public kotlinx.coroutines.h0 H0(int i10, String str) {
        l.a(i10);
        return i10 >= this.f18557i ? l.b(this, str) : super.H0(i10, str);
    }

    @Override // kotlinx.coroutines.s0
    public a1 J(long j10, Runnable runnable, kotlin.coroutines.d dVar) {
        return this.f18555e.J(j10, runnable, dVar);
    }

    @Override // kotlinx.coroutines.s0
    public void o(long j10, kotlinx.coroutines.l lVar) {
        this.f18555e.o(j10, lVar);
    }

    @Override // kotlinx.coroutines.h0
    public String toString() {
        String str = this.f18558j;
        if (str != null) {
            return str;
        }
        return this.f18556h + ".limitedParallelism(" + this.f18557i + ')';
    }

    @Override // kotlinx.coroutines.h0
    public void w0(kotlin.coroutines.d dVar, Runnable runnable) {
        Runnable runnableO0;
        this.f18559k.a(runnable);
        if (f18554m.get(this) >= this.f18557i || !P0() || (runnableO0 = O0()) == null) {
            return;
        }
        try {
            i.c(this.f18556h, this, new a(runnableO0));
        } catch (Throwable th) {
            f18554m.decrementAndGet(this);
            throw th;
        }
    }

    @Override // kotlinx.coroutines.h0
    public void y0(kotlin.coroutines.d dVar, Runnable runnable) {
        Runnable runnableO0;
        this.f18559k.a(runnable);
        if (f18554m.get(this) >= this.f18557i || !P0() || (runnableO0 = O0()) == null) {
            return;
        }
        try {
            this.f18556h.y0(this, new a(runnableO0));
        } catch (Throwable th) {
            f18554m.decrementAndGet(this);
            throw th;
        }
    }
}

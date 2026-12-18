package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.k;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import kotlinx.coroutines.sync.SemaphoreAndMutexImpl;
import kotlinx.coroutines.w2;
import m8.q;
import x8.x;
import x8.y;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class SemaphoreAndMutexImpl {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15316e = AtomicReferenceFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f15317h = AtomicLongFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15318i = AtomicReferenceFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f15319j = AtomicLongFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15320k = AtomicIntegerFieldUpdater.newUpdater(SemaphoreAndMutexImpl.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15321a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f15322c;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public SemaphoreAndMutexImpl(int i10, int i11) {
        this.f15321a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i10).toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i10).toString());
        }
        f fVar = new f(0L, null, 2);
        this.head$volatile = fVar;
        this.tail$volatile = fVar;
        this._availablePermits$volatile = i10 - i11;
        this.f15322c = new q() { // from class: b9.f
            @Override // m8.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SemaphoreAndMutexImpl.s(this.f6220a, (Throwable) obj, (m) obj2, (kotlin.coroutines.d) obj3);
            }
        };
    }

    private final Object j(e8.c cVar) {
        n nVarB = p.b(kotlin.coroutines.intrinsics.a.d(cVar));
        try {
            if (!k(nVarB)) {
                i(nVarB);
            }
            Object objY = nVarB.y();
            if (objY == kotlin.coroutines.intrinsics.a.f()) {
                kotlin.coroutines.jvm.internal.f.c(cVar);
            }
            return objY == kotlin.coroutines.intrinsics.a.f() ? objY : m.f18828a;
        } catch (Throwable th) {
            nVarB.N();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean k(w2 w2Var) {
        Object objC;
        f fVar = (f) f15318i.get(this);
        long andIncrement = f15319j.getAndIncrement(this);
        SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1.f15323a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15318i;
        long j10 = andIncrement / ((long) e.f15339f);
        loop0: while (true) {
            objC = x8.b.c(fVar, j10, semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1);
            if (!y.c(objC)) {
                x xVarB = y.b(objC);
                while (true) {
                    x xVar = (x) atomicReferenceFieldUpdater.get(this);
                    if (xVar.f18586c >= xVarB.f18586c) {
                        break loop0;
                    }
                    if (!xVarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, xVar, xVarB)) {
                        if (!xVar.p()) {
                            break loop0;
                        }
                        xVar.n();
                        break loop0;
                    }
                    if (xVarB.p()) {
                        xVarB.n();
                    }
                }
            } else {
                break;
            }
        }
        f fVar2 = (f) y.b(objC);
        int i10 = (int) (andIncrement % ((long) e.f15339f));
        if (com.google.android.gms.internal.measurement.b.a(fVar2.v(), i10, null, w2Var)) {
            w2Var.b(fVar2, i10);
            return true;
        }
        if (!com.google.android.gms.internal.measurement.b.a(fVar2.v(), i10, e.f15335b, e.f15336c)) {
            return false;
        }
        if (w2Var instanceof l) {
            k.d(w2Var, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((l) w2Var).g(m.f18828a, this.f15322c);
            return true;
        }
        throw new IllegalStateException(("unexpected: " + w2Var).toString());
    }

    private final void l() {
        int i10;
        do {
            i10 = f15320k.get(this);
            if (i10 <= this.f15321a) {
                return;
            }
        } while (!f15320k.compareAndSet(this, i10, this.f15321a));
    }

    private final int m() {
        int andDecrement;
        do {
            andDecrement = f15320k.getAndDecrement(this);
        } while (andDecrement > this.f15321a);
        return andDecrement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m s(SemaphoreAndMutexImpl semaphoreAndMutexImpl, Throwable th, m mVar, kotlin.coroutines.d dVar) {
        semaphoreAndMutexImpl.release();
        return m.f18828a;
    }

    private final boolean u(Object obj) {
        if (!(obj instanceof l)) {
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        l lVar = (l) obj;
        Object objC = lVar.c(m.f18828a, null, this.f15322c);
        if (objC == null) {
            return false;
        }
        lVar.w(objC);
        return true;
    }

    private final boolean v() {
        Object objC;
        f fVar = (f) f15316e.get(this);
        long andIncrement = f15317h.getAndIncrement(this);
        long j10 = andIncrement / ((long) e.f15339f);
        SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1.f15324a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15316e;
        loop0: while (true) {
            objC = x8.b.c(fVar, j10, semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1);
            if (y.c(objC)) {
                break;
            }
            x xVarB = y.b(objC);
            while (true) {
                x xVar = (x) atomicReferenceFieldUpdater.get(this);
                if (xVar.f18586c >= xVarB.f18586c) {
                    break loop0;
                }
                if (!xVarB.u()) {
                    break;
                }
                if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, xVar, xVarB)) {
                    if (!xVar.p()) {
                        break loop0;
                    }
                    xVar.n();
                    break loop0;
                }
                if (xVarB.p()) {
                    xVarB.n();
                }
            }
        }
        f fVar2 = (f) y.b(objC);
        fVar2.c();
        if (fVar2.f18586c > j10) {
            return false;
        }
        int i10 = (int) (andIncrement % ((long) e.f15339f));
        Object andSet = fVar2.v().getAndSet(i10, e.f15335b);
        if (andSet != null) {
            if (andSet == e.f15338e) {
                return false;
            }
            return u(andSet);
        }
        int i11 = e.f15334a;
        for (int i12 = 0; i12 < i11; i12++) {
            if (fVar2.v().get(i10) == e.f15336c) {
                return true;
            }
        }
        return !com.google.android.gms.internal.measurement.b.a(fVar2.v(), i10, e.f15335b, e.f15337d);
    }

    public final int a() {
        return Math.max(f15320k.get(this), 0);
    }

    public final Object c(e8.c cVar) {
        if (m() > 0) {
            return m.f18828a;
        }
        Object objJ = j(cVar);
        return objJ == kotlin.coroutines.intrinsics.a.f() ? objJ : m.f18828a;
    }

    protected final void i(l lVar) {
        while (m() <= 0) {
            k.d(lVar, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (k((w2) lVar)) {
                return;
            }
        }
        lVar.g(m.f18828a, this.f15322c);
    }

    public final void release() {
        do {
            int andIncrement = f15320k.getAndIncrement(this);
            if (andIncrement >= this.f15321a) {
                l();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f15321a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!v());
    }

    public final boolean t() {
        while (true) {
            int i10 = f15320k.get(this);
            if (i10 > this.f15321a) {
                l();
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (f15320k.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }
}

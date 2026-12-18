package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f1 extends g1 implements s0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15144j = AtomicReferenceFieldUpdater.newUpdater(f1.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15145k = AtomicReferenceFieldUpdater.newUpdater(f1.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15146l = AtomicIntegerFieldUpdater.newUpdater(f1.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class a extends c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final l f15147e;

        public a(long j10, l lVar) {
            super(j10);
            this.f15147e = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15147e.m(f1.this, z7.m.f18828a);
        }

        @Override // kotlinx.coroutines.f1.c
        public String toString() {
            return super.toString() + this.f15147e;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b extends c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Runnable f15149e;

        public b(long j10, Runnable runnable) {
            super(j10);
            this.f15149e = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15149e.run();
        }

        @Override // kotlinx.coroutines.f1.c
        public String toString() {
            return super.toString() + this.f15149e;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class c implements Runnable, Comparable, a1, x8.m0 {
        private volatile Object _heap;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f15150a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f15151c = -1;

        public c(long j10) {
            this.f15150a = j10;
        }

        @Override // x8.m0
        public x8.l0 b() {
            Object obj = this._heap;
            if (obj instanceof x8.l0) {
                return (x8.l0) obj;
            }
            return null;
        }

        @Override // x8.m0
        public void c(x8.l0 l0Var) {
            if (this._heap == i1.f15245a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = l0Var;
        }

        @Override // kotlinx.coroutines.a1
        public final void d() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == i1.f15245a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.h(this);
                    }
                    this._heap = i1.f15245a;
                    z7.m mVar = z7.m.f18828a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            long j10 = this.f15150a - cVar.f15150a;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        @Override // x8.m0
        public int getIndex() {
            return this.f15151c;
        }

        public final int h(long j10, d dVar, f1 f1Var) {
            synchronized (this) {
                if (this._heap == i1.f15245a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        c cVar = (c) dVar.b();
                        if (f1Var.i0()) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.f15152c = j10;
                        } else {
                            long j11 = cVar.f15150a;
                            if (j11 - j10 < 0) {
                                j10 = j11;
                            }
                            if (j10 - dVar.f15152c > 0) {
                                dVar.f15152c = j10;
                            }
                        }
                        long j12 = this.f15150a;
                        long j13 = dVar.f15152c;
                        if (j12 - j13 < 0) {
                            this.f15150a = j13;
                        }
                        dVar.a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final boolean i(long j10) {
            return j10 - this.f15150a >= 0;
        }

        @Override // x8.m0
        public void setIndex(int i10) {
            this.f15151c = i10;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f15150a + ']';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class d extends x8.l0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f15152c;

        public d(long j10) {
            this.f15152c = j10;
        }
    }

    private final void Z0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15144j;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.a.a(f15144j, this, null, i1.f15246b)) {
                    return;
                }
            } else if (obj instanceof x8.o) {
                ((x8.o) obj).d();
                return;
            } else {
                if (obj == i1.f15246b) {
                    return;
                }
                x8.o oVar = new x8.o(8, true);
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                oVar.a((Runnable) obj);
                if (androidx.concurrent.futures.a.a(f15144j, this, obj, oVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable a1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15144j;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof x8.o) {
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                x8.o oVar = (x8.o) obj;
                Object objM = oVar.m();
                if (objM != x8.o.f18573h) {
                    return (Runnable) objM;
                }
                androidx.concurrent.futures.a.a(f15144j, this, obj, oVar.l());
            } else {
                if (obj == i1.f15246b) {
                    return null;
                }
                if (androidx.concurrent.futures.a.a(f15144j, this, obj, null)) {
                    kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final void c1() {
        x8.m0 m0VarI;
        d dVar = (d) f15145k.get(this);
        if (dVar == null || dVar.e()) {
            return;
        }
        kotlinx.coroutines.c.a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    x8.m0 m0VarB = dVar.b();
                    m0VarI = null;
                    if (m0VarB != null) {
                        c cVar = (c) m0VarB;
                        m0VarI = cVar.i(jNanoTime) ? d1(cVar) : false ? dVar.i(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (((c) m0VarI) != null);
    }

    private final boolean d1(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15144j;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (i0()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.a.a(f15144j, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof x8.o) {
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                x8.o oVar = (x8.o) obj;
                int iA = oVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.a.a(f15144j, this, obj, oVar.l());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == i1.f15246b) {
                    return false;
                }
                x8.o oVar2 = new x8.o(8, true);
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                oVar2.a((Runnable) obj);
                oVar2.a(runnable);
                if (androidx.concurrent.futures.a.a(f15144j, this, obj, oVar2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i0() {
        return f15146l.get(this) == 1;
    }

    private final void i1() {
        c cVar;
        kotlinx.coroutines.c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f15145k.get(this);
            if (dVar == null || (cVar = (c) dVar.j()) == null) {
                return;
            } else {
                W0(jNanoTime, cVar);
            }
        }
    }

    private final int l1(long j10, c cVar) {
        if (i0()) {
            return 1;
        }
        d dVar = (d) f15145k.get(this);
        if (dVar == null) {
            androidx.concurrent.futures.a.a(f15145k, this, null, new d(j10));
            Object obj = f15145k.get(this);
            kotlin.jvm.internal.k.c(obj);
            dVar = (d) obj;
        }
        return cVar.h(j10, dVar, this);
    }

    private final void n1(boolean z10) {
        f15146l.set(this, z10 ? 1 : 0);
    }

    private final boolean o1(c cVar) {
        d dVar = (d) f15145k.get(this);
        return (dVar != null ? (c) dVar.f() : null) == cVar;
    }

    @Override // kotlinx.coroutines.s0
    public a1 J(long j10, Runnable runnable, kotlin.coroutines.d dVar) {
        return s0.a.a(this, j10, runnable, dVar);
    }

    @Override // kotlinx.coroutines.e1
    protected long N0() {
        c cVar;
        if (super.N0() == 0) {
            return 0L;
        }
        Object obj = f15144j.get(this);
        if (obj != null) {
            if (!(obj instanceof x8.o)) {
                return obj == i1.f15246b ? Long.MAX_VALUE : 0L;
            }
            if (!((x8.o) obj).j()) {
                return 0L;
            }
        }
        d dVar = (d) f15145k.get(this);
        if (dVar == null || (cVar = (c) dVar.f()) == null) {
            return Long.MAX_VALUE;
        }
        long j10 = cVar.f15150a;
        kotlinx.coroutines.c.a();
        return r8.g.c(j10 - System.nanoTime(), 0L);
    }

    @Override // kotlinx.coroutines.e1
    public long S0() {
        if (T0()) {
            return 0L;
        }
        c1();
        Runnable runnableA1 = a1();
        if (runnableA1 == null) {
            return N0();
        }
        runnableA1.run();
        return 0L;
    }

    public void b1(Runnable runnable) {
        c1();
        if (d1(runnable)) {
            X0();
        } else {
            o0.f15270m.b1(runnable);
        }
    }

    protected boolean h1() {
        if (!R0()) {
            return false;
        }
        d dVar = (d) f15145k.get(this);
        if (dVar != null && !dVar.e()) {
            return false;
        }
        Object obj = f15144j.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof x8.o) {
            return ((x8.o) obj).j();
        }
        return obj == i1.f15246b;
    }

    protected final void j1() {
        f15144j.set(this, null);
        f15145k.set(this, null);
    }

    public final void k1(long j10, c cVar) {
        int iL1 = l1(j10, cVar);
        if (iL1 == 0) {
            if (o1(cVar)) {
                X0();
            }
        } else if (iL1 == 1) {
            W0(j10, cVar);
        } else if (iL1 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    protected final a1 m1(long j10, Runnable runnable) {
        long jC = i1.c(j10);
        if (jC >= 4611686018427387903L) {
            return f2.f15153a;
        }
        kotlinx.coroutines.c.a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jC + jNanoTime, runnable);
        k1(jNanoTime, bVar);
        return bVar;
    }

    @Override // kotlinx.coroutines.s0
    public void o(long j10, l lVar) {
        long jC = i1.c(j10);
        if (jC < 4611686018427387903L) {
            kotlinx.coroutines.c.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, lVar);
            k1(jNanoTime, aVar);
            p.a(lVar, aVar);
        }
    }

    @Override // kotlinx.coroutines.e1
    public void shutdown() {
        p2.f15276a.c();
        n1(true);
        Z0();
        while (S0() <= 0) {
        }
        i1();
    }

    @Override // kotlinx.coroutines.h0
    public final void w0(kotlin.coroutines.d dVar, Runnable runnable) {
        b1(runnable);
    }
}

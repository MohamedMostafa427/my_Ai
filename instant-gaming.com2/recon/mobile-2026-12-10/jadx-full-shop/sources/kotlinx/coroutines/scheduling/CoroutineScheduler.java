package kotlinx.coroutines.scheduling;

import com.google.android.gms.common.api.Api;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.n0;
import x8.a0;
import x8.v;
import z7.m;
import z8.g;
import z8.i;
import z8.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class CoroutineScheduler implements Executor, Closeable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f15303l = new a(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f15304m = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f15305n = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState$volatile");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15306o = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a0 f15307p = new a0("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15308a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15309c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f15310e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f15311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z8.c f15312i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z8.c f15313j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v f15314k;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum WorkerState {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED;


        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final /* synthetic */ f8.a f15321k = kotlin.enums.a.a(a());
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15322a;

        static {
            int[] iArr = new int[WorkerState.values().length];
            try {
                iArr[WorkerState.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkerState.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkerState.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkerState.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkerState.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f15322a = iArr;
        }
    }

    public CoroutineScheduler(int i10, int i11, long j10, String str) {
        this.f15308a = i10;
        this.f15309c = i11;
        this.f15310e = j10;
        this.f15311h = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i10 + " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should be greater than or equals to core pool size " + i10).toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 > 0) {
            this.f15312i = new z8.c();
            this.f15313j = new z8.c();
            this.f15314k = new v((i10 + 1) * 2);
            this.controlState$volatile = ((long) i10) << 42;
            return;
        }
        throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
    }

    private final c E() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15304m;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            c cVar = (c) this.f15314k.b((int) (2097151 & j10));
            if (cVar == null) {
                return null;
            }
            long j11 = (2097152 + j10) & (-2097152);
            int iZ = z(cVar);
            if (iZ >= 0 && f15304m.compareAndSet(this, j10, ((long) iZ) | j11)) {
                cVar.o(f15307p);
                return cVar;
            }
        }
    }

    private final boolean b(g gVar) {
        return gVar.f18855c ? this.f15313j.a(gVar) : this.f15312i.a(gVar);
    }

    private final void c0(long j10) {
        if (q0() || i0(j10)) {
            return;
        }
        q0();
    }

    private final int d() {
        synchronized (this.f15314k) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j10 = f15305n.get(this);
                int i10 = (int) (j10 & 2097151);
                int iB = r8.g.b(i10 - ((int) ((j10 & 4398044413952L) >> 21)), 0);
                if (iB >= this.f15308a) {
                    return 0;
                }
                if (i10 >= this.f15309c) {
                    return 0;
                }
                int i11 = ((int) (p().get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.f15314k.b(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i11);
                this.f15314k.c(i11, cVar);
                if (i11 != ((int) (2097151 & f15305n.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i12 = iB + 1;
                cVar.start();
                return i12;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final c f() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !j.a(CoroutineScheduler.this, this)) {
            return null;
        }
        return cVar;
    }

    private final g f0(c cVar, g gVar, boolean z10) {
        WorkerState workerState;
        if (cVar == null || (workerState = cVar.f15326e) == WorkerState.TERMINATED) {
            return gVar;
        }
        if (!gVar.f18855c && workerState == WorkerState.BLOCKING) {
            return gVar;
        }
        cVar.f15330k = true;
        return cVar.f15324a.a(gVar, z10);
    }

    private final boolean i0(long j10) {
        if (r8.g.b(((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21)), 0) < this.f15308a) {
            int iD = d();
            if (iD == 1 && this.f15308a > 1) {
                d();
            }
            if (iD > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean j0(CoroutineScheduler coroutineScheduler, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f15305n.get(coroutineScheduler);
        }
        return coroutineScheduler.i0(j10);
    }

    public static /* synthetic */ void o(CoroutineScheduler coroutineScheduler, Runnable runnable, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        coroutineScheduler.n(runnable, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater p() {
        return f15305n;
    }

    private final boolean q0() {
        c cVarE;
        do {
            cVarE = E();
            if (cVarE == null) {
                return false;
            }
        } while (!c.f15323m.compareAndSet(cVarE, -1, 0));
        LockSupport.unpark(cVarE);
        return true;
    }

    private final int z(c cVar) {
        Object objG = cVar.g();
        while (objG != f15307p) {
            if (objG == null) {
                return 0;
            }
            c cVar2 = (c) objG;
            int iF = cVar2.f();
            if (iF != 0) {
                return iF;
            }
            objG = cVar2.g();
        }
        return -1;
    }

    public final boolean F(c cVar) {
        long j10;
        int iF;
        if (cVar.g() != f15307p) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15304m;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            iF = cVar.f();
            cVar.o(this.f15314k.b((int) (2097151 & j10)));
        } while (!f15304m.compareAndSet(this, j10, ((2097152 + j10) & (-2097152)) | ((long) iF)));
        return true;
    }

    public final void J(c cVar, int i10, int i11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15304m;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int iZ = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (iZ == i10) {
                iZ = i11 == 0 ? z(cVar) : i11;
            }
            if (iZ >= 0) {
                if (f15304m.compareAndSet(this, j10, j11 | ((long) iZ))) {
                    return;
                }
            }
        }
    }

    public final void V(g gVar) {
        try {
            gVar.run();
            kotlinx.coroutines.c.a();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            } finally {
                kotlinx.coroutines.c.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    public final void Z(long j10) throws InterruptedException {
        int i10;
        g gVarE;
        if (f15306o.compareAndSet(this, 0, 1)) {
            c cVarF = f();
            synchronized (this.f15314k) {
                i10 = (int) (p().get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    Object objB = this.f15314k.b(i11);
                    j.c(objB);
                    c cVar = (c) objB;
                    if (cVar != cVarF) {
                        while (cVar.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(cVar);
                            cVar.join(j10);
                        }
                        cVar.f15324a.j(this.f15313j);
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f15313j.b();
            this.f15312i.b();
            while (true) {
                if (cVarF == null) {
                    gVarE = (g) this.f15312i.e();
                    if (gVarE == null && (gVarE = (g) this.f15313j.e()) == null) {
                        break;
                    }
                } else {
                    gVarE = cVarF.e(true);
                    if (gVarE == null) {
                        gVarE = (g) this.f15312i.e();
                        if (gVarE == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                V(gVarE);
            }
            if (cVarF != null) {
                cVarF.r(WorkerState.TERMINATED);
            }
            f15304m.set(this, 0L);
            f15305n.set(this, 0L);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        Z(10000L);
    }

    public final void d0() {
        if (q0() || j0(this, 0L, 1, null)) {
            return;
        }
        q0();
    }

    public final g e(Runnable runnable, boolean z10) {
        long jA = i.f18862f.a();
        if (!(runnable instanceof g)) {
            return i.b(runnable, jA, z10);
        }
        g gVar = (g) runnable;
        gVar.f18854a = jA;
        gVar.f18855c = z10;
        return gVar;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        o(this, runnable, false, false, 6, null);
    }

    public final boolean isTerminated() {
        return f15306o.get(this) == 1;
    }

    public final void n(Runnable runnable, boolean z10, boolean z11) {
        kotlinx.coroutines.c.a();
        g gVarE = e(runnable, z10);
        boolean z12 = gVarE.f18855c;
        long jAddAndGet = z12 ? f15305n.addAndGet(this, 2097152L) : 0L;
        g gVarF0 = f0(f(), gVarE, z11);
        if (gVarF0 != null && !b(gVarF0)) {
            throw new RejectedExecutionException(this.f15311h + " was terminated");
        }
        if (z12) {
            c0(jAddAndGet);
        } else {
            d0();
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.f15314k.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iA; i15++) {
            c cVar = (c) this.f15314k.b(i15);
            if (cVar != null) {
                int i16 = cVar.f15324a.i();
                int i17 = b.f15322a[cVar.f15326e.ordinal()];
                if (i17 == 1) {
                    i12++;
                } else if (i17 == 2) {
                    i11++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i16);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i17 == 3) {
                    i10++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i16);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i17 == 4) {
                    i13++;
                    if (i16 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i16);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (i17 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i14++;
                }
            }
        }
        long j10 = f15305n.get(this);
        return this.f15311h + '@' + n0.b(this) + "[Pool Size {core = " + this.f15308a + ", max = " + this.f15309c + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f15312i.c() + ", global blocking queue size = " + this.f15313j.c() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.f15308a - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public final class c extends Thread {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f15323m = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f15324a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Ref$ObjectRef f15325c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public WorkerState f15326e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f15327h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f15328i;
        private volatile int indexInArray;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f15329j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f15330k;
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        private c() {
            setDaemon(true);
            setContextClassLoader(CoroutineScheduler.this.getClass().getClassLoader());
            this.f15324a = new k();
            this.f15325c = new Ref$ObjectRef();
            this.f15326e = WorkerState.DORMANT;
            this.nextParkedWorker = CoroutineScheduler.f15307p;
            int iNanoTime = (int) System.nanoTime();
            this.f15329j = iNanoTime == 0 ? 42 : iNanoTime;
        }

        private final void b(g gVar) {
            this.f15327h = 0L;
            if (this.f15326e == WorkerState.PARKING) {
                this.f15326e = WorkerState.BLOCKING;
            }
            if (!gVar.f18855c) {
                CoroutineScheduler.this.V(gVar);
                return;
            }
            if (r(WorkerState.BLOCKING)) {
                CoroutineScheduler.this.d0();
            }
            CoroutineScheduler.this.V(gVar);
            CoroutineScheduler.p().addAndGet(CoroutineScheduler.this, -2097152L);
            if (this.f15326e != WorkerState.TERMINATED) {
                this.f15326e = WorkerState.DORMANT;
            }
        }

        private final g c(boolean z10) {
            g gVarL;
            g gVarL2;
            if (z10) {
                boolean z11 = j(CoroutineScheduler.this.f15308a * 2) == 0;
                if (z11 && (gVarL2 = l()) != null) {
                    return gVarL2;
                }
                g gVarK = this.f15324a.k();
                if (gVarK != null) {
                    return gVarK;
                }
                if (!z11 && (gVarL = l()) != null) {
                    return gVarL;
                }
            } else {
                g gVarL3 = l();
                if (gVarL3 != null) {
                    return gVarL3;
                }
            }
            return s(3);
        }

        private final g d() {
            g gVarL = this.f15324a.l();
            if (gVarL != null) {
                return gVarL;
            }
            g gVar = (g) CoroutineScheduler.this.f15313j.e();
            return gVar == null ? s(1) : gVar;
        }

        private final boolean i() {
            return this.nextParkedWorker != CoroutineScheduler.f15307p;
        }

        private final void k() {
            if (this.f15327h == 0) {
                this.f15327h = System.nanoTime() + CoroutineScheduler.this.f15310e;
            }
            LockSupport.parkNanos(CoroutineScheduler.this.f15310e);
            if (System.nanoTime() - this.f15327h >= 0) {
                this.f15327h = 0L;
                t();
            }
        }

        private final g l() {
            if (j(2) == 0) {
                g gVar = (g) CoroutineScheduler.this.f15312i.e();
                return gVar != null ? gVar : (g) CoroutineScheduler.this.f15313j.e();
            }
            g gVar2 = (g) CoroutineScheduler.this.f15313j.e();
            return gVar2 != null ? gVar2 : (g) CoroutineScheduler.this.f15312i.e();
        }

        private final void m() {
            loop0: while (true) {
                boolean z10 = false;
                while (true) {
                    if (CoroutineScheduler.this.isTerminated() || this.f15326e == WorkerState.TERMINATED) {
                        break loop0;
                    }
                    g gVarE = e(this.f15330k);
                    if (gVarE != null) {
                        this.f15328i = 0L;
                        b(gVarE);
                        break;
                    }
                    this.f15330k = false;
                    if (this.f15328i == 0) {
                        q();
                    } else {
                        if (z10) {
                            r(WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f15328i);
                            this.f15328i = 0L;
                            break;
                        }
                        z10 = true;
                    }
                }
            }
            r(WorkerState.TERMINATED);
        }

        private final boolean p() {
            long j10;
            if (this.f15326e == WorkerState.CPU_ACQUIRED) {
                return true;
            }
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterP = CoroutineScheduler.p();
            do {
                j10 = atomicLongFieldUpdaterP.get(coroutineScheduler);
                if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                    return false;
                }
            } while (!CoroutineScheduler.p().compareAndSet(coroutineScheduler, j10, j10 - 4398046511104L));
            this.f15326e = WorkerState.CPU_ACQUIRED;
            return true;
        }

        private final void q() {
            if (!i()) {
                CoroutineScheduler.this.F(this);
                return;
            }
            f15323m.set(this, -1);
            while (i() && f15323m.get(this) == -1 && !CoroutineScheduler.this.isTerminated() && this.f15326e != WorkerState.TERMINATED) {
                r(WorkerState.PARKING);
                Thread.interrupted();
                k();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final g s(int i10) {
            int i11 = (int) (CoroutineScheduler.p().get(CoroutineScheduler.this) & 2097151);
            if (i11 < 2) {
                return null;
            }
            int iJ = j(i11);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long jMin = Long.MAX_VALUE;
            for (int i12 = 0; i12 < i11; i12++) {
                iJ++;
                if (iJ > i11) {
                    iJ = 1;
                }
                c cVar = (c) coroutineScheduler.f15314k.b(iJ);
                if (cVar != null && cVar != this) {
                    long jR = cVar.f15324a.r(i10, this.f15325c);
                    if (jR == -1) {
                        Ref$ObjectRef ref$ObjectRef = this.f15325c;
                        g gVar = (g) ref$ObjectRef.element;
                        ref$ObjectRef.element = null;
                        return gVar;
                    }
                    if (jR > 0) {
                        jMin = Math.min(jMin, jR);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f15328i = jMin;
            return null;
        }

        private final void t() {
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            synchronized (coroutineScheduler.f15314k) {
                try {
                    if (coroutineScheduler.isTerminated()) {
                        return;
                    }
                    if (((int) (CoroutineScheduler.p().get(coroutineScheduler) & 2097151)) <= coroutineScheduler.f15308a) {
                        return;
                    }
                    if (f15323m.compareAndSet(this, -1, 1)) {
                        int i10 = this.indexInArray;
                        n(0);
                        coroutineScheduler.J(this, i10, 0);
                        int andDecrement = (int) (CoroutineScheduler.p().getAndDecrement(coroutineScheduler) & 2097151);
                        if (andDecrement != i10) {
                            Object objB = coroutineScheduler.f15314k.b(andDecrement);
                            j.c(objB);
                            c cVar = (c) objB;
                            coroutineScheduler.f15314k.c(i10, cVar);
                            cVar.n(i10);
                            coroutineScheduler.J(cVar, andDecrement, i10);
                        }
                        coroutineScheduler.f15314k.c(andDecrement, null);
                        m mVar = m.f18844a;
                        this.f15326e = WorkerState.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final g e(boolean z10) {
            return p() ? c(z10) : d();
        }

        public final int f() {
            return this.indexInArray;
        }

        public final Object g() {
            return this.nextParkedWorker;
        }

        public final int j(int i10) {
            int i11 = this.f15329j;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f15329j = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i14 & i15 : (i14 & Api.BaseClientBuilder.API_PRIORITY_OTHER) % i10;
        }

        public final void n(int i10) {
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.f15311h);
            sb.append("-worker-");
            sb.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb.toString());
            this.indexInArray = i10;
        }

        public final void o(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean r(WorkerState workerState) {
            WorkerState workerState2 = this.f15326e;
            boolean z10 = workerState2 == WorkerState.CPU_ACQUIRED;
            if (z10) {
                CoroutineScheduler.p().addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.f15326e = workerState;
            }
            return z10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m();
        }

        public c(CoroutineScheduler coroutineScheduler, int i10) {
            this();
            n(i10);
        }
    }
}

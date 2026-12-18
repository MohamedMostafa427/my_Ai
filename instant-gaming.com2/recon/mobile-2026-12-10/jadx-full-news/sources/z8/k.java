package z8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f18848b = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f18849c = AtomicIntegerFieldUpdater.newUpdater(k.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f18850d = AtomicIntegerFieldUpdater.newUpdater(k.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f18851e = AtomicIntegerFieldUpdater.newUpdater(k.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReferenceArray f18852a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    private final g b(g gVar) {
        if (e() == 127) {
            return gVar;
        }
        if (gVar.f18839c) {
            f18851e.incrementAndGet(this);
        }
        int i10 = f18849c.get(this) & 127;
        while (this.f18852a.get(i10) != null) {
            Thread.yield();
        }
        this.f18852a.lazySet(i10, gVar);
        f18849c.incrementAndGet(this);
        return null;
    }

    private final void c(g gVar) {
        if (gVar == null || !gVar.f18839c) {
            return;
        }
        f18851e.decrementAndGet(this);
    }

    private final int e() {
        return f18849c.get(this) - f18850d.get(this);
    }

    private final g m() {
        g gVar;
        while (true) {
            int i10 = f18850d.get(this);
            if (i10 - f18849c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (f18850d.compareAndSet(this, i10, i10 + 1) && (gVar = (g) this.f18852a.getAndSet(i11, null)) != null) {
                c(gVar);
                return gVar;
            }
        }
    }

    private final boolean n(c cVar) {
        g gVarM = m();
        if (gVarM == null) {
            return false;
        }
        cVar.a(gVarM);
        return true;
    }

    private final g o(boolean z10) {
        g gVar;
        do {
            gVar = (g) f18848b.get(this);
            if (gVar == null || gVar.f18839c != z10) {
                int i10 = f18850d.get(this);
                int i11 = f18849c.get(this);
                while (i10 != i11) {
                    if (z10 && f18851e.get(this) == 0) {
                        return null;
                    }
                    i11--;
                    g gVarQ = q(i11, z10);
                    if (gVarQ != null) {
                        return gVarQ;
                    }
                }
                return null;
            }
        } while (!androidx.concurrent.futures.a.a(f18848b, this, gVar, null));
        return gVar;
    }

    private final g p(int i10) {
        int i11 = f18850d.get(this);
        int i12 = f18849c.get(this);
        boolean z10 = i10 == 1;
        while (i11 != i12) {
            if (z10 && f18851e.get(this) == 0) {
                return null;
            }
            int i13 = i11 + 1;
            g gVarQ = q(i11, z10);
            if (gVarQ != null) {
                return gVarQ;
            }
            i11 = i13;
        }
        return null;
    }

    private final g q(int i10, boolean z10) {
        int i11 = i10 & 127;
        g gVar = (g) this.f18852a.get(i11);
        if (gVar == null || gVar.f18839c != z10 || !com.google.android.gms.internal.measurement.b.a(this.f18852a, i11, gVar, null)) {
            return null;
        }
        if (z10) {
            f18851e.decrementAndGet(this);
        }
        return gVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object, z8.g] */
    private final long s(int i10, Ref$ObjectRef ref$ObjectRef) {
        ?? r10;
        do {
            r10 = (g) f18848b.get(this);
            if (r10 == 0) {
                return -2L;
            }
            if (((r10.f18839c ? 1 : 2) & i10) == 0) {
                return -2L;
            }
            long jA = i.f18846f.a() - r10.f18838a;
            long j10 = i.f18842b;
            if (jA < j10) {
                return j10 - jA;
            }
        } while (!androidx.concurrent.futures.a.a(f18848b, this, r10, null));
        ref$ObjectRef.element = r10;
        return -1L;
    }

    public final g a(g gVar, boolean z10) {
        if (z10) {
            return b(gVar);
        }
        g gVar2 = (g) f18848b.getAndSet(this, gVar);
        if (gVar2 == null) {
            return null;
        }
        return b(gVar2);
    }

    public final int i() {
        return f18848b.get(this) != null ? e() + 1 : e();
    }

    public final void j(c cVar) {
        g gVar = (g) f18848b.getAndSet(this, null);
        if (gVar != null) {
            cVar.a(gVar);
        }
        while (n(cVar)) {
        }
    }

    public final g k() {
        g gVar = (g) f18848b.getAndSet(this, null);
        return gVar == null ? m() : gVar;
    }

    public final g l() {
        return o(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long r(int i10, Ref$ObjectRef ref$ObjectRef) {
        T tM = i10 == 3 ? m() : p(i10);
        if (tM == 0) {
            return s(i10, ref$ObjectRef);
        }
        ref$ObjectRef.element = tM;
        return -1L;
    }
}

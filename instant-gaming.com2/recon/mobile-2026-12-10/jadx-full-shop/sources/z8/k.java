package z8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f18864b = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f18865c = AtomicIntegerFieldUpdater.newUpdater(k.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f18866d = AtomicIntegerFieldUpdater.newUpdater(k.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f18867e = AtomicIntegerFieldUpdater.newUpdater(k.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReferenceArray f18868a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    private final g b(g gVar) {
        if (e() == 127) {
            return gVar;
        }
        if (gVar.f18855c) {
            f18867e.incrementAndGet(this);
        }
        int i10 = f18865c.get(this) & 127;
        while (this.f18868a.get(i10) != null) {
            Thread.yield();
        }
        this.f18868a.lazySet(i10, gVar);
        f18865c.incrementAndGet(this);
        return null;
    }

    private final void c(g gVar) {
        if (gVar == null || !gVar.f18855c) {
            return;
        }
        f18867e.decrementAndGet(this);
    }

    private final int e() {
        return f18865c.get(this) - f18866d.get(this);
    }

    private final g m() {
        g gVar;
        while (true) {
            int i10 = f18866d.get(this);
            if (i10 - f18865c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (f18866d.compareAndSet(this, i10, i10 + 1) && (gVar = (g) this.f18868a.getAndSet(i11, null)) != null) {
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
            gVar = (g) f18864b.get(this);
            if (gVar == null || gVar.f18855c != z10) {
                int i10 = f18866d.get(this);
                int i11 = f18865c.get(this);
                while (i10 != i11) {
                    if (z10 && f18867e.get(this) == 0) {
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
        } while (!androidx.concurrent.futures.a.a(f18864b, this, gVar, null));
        return gVar;
    }

    private final g p(int i10) {
        int i11 = f18866d.get(this);
        int i12 = f18865c.get(this);
        boolean z10 = i10 == 1;
        while (i11 != i12) {
            if (z10 && f18867e.get(this) == 0) {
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
        g gVar = (g) this.f18868a.get(i11);
        if (gVar == null || gVar.f18855c != z10 || !com.google.android.gms.internal.measurement.b.a(this.f18868a, i11, gVar, null)) {
            return null;
        }
        if (z10) {
            f18867e.decrementAndGet(this);
        }
        return gVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object, z8.g] */
    private final long s(int i10, Ref$ObjectRef ref$ObjectRef) {
        ?? r10;
        do {
            r10 = (g) f18864b.get(this);
            if (r10 == 0) {
                return -2L;
            }
            if (((r10.f18855c ? 1 : 2) & i10) == 0) {
                return -2L;
            }
            long jA = i.f18862f.a() - r10.f18854a;
            long j10 = i.f18858b;
            if (jA < j10) {
                return j10 - jA;
            }
        } while (!androidx.concurrent.futures.a.a(f18864b, this, r10, null));
        ref$ObjectRef.element = r10;
        return -1L;
    }

    public final g a(g gVar, boolean z10) {
        if (z10) {
            return b(gVar);
        }
        g gVar2 = (g) f18864b.getAndSet(this, gVar);
        if (gVar2 == null) {
            return null;
        }
        return b(gVar2);
    }

    public final int i() {
        return f18864b.get(this) != null ? e() + 1 : e();
    }

    public final void j(c cVar) {
        g gVar = (g) f18864b.getAndSet(this, null);
        if (gVar != null) {
            cVar.a(gVar);
        }
        while (n(cVar)) {
        }
    }

    public final g k() {
        g gVar = (g) f18864b.getAndSet(this, null);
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

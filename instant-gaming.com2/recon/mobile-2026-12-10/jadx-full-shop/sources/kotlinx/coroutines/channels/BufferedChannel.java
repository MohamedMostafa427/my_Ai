package kotlinx.coroutines.channels;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.w2;
import x8.u;
import x8.x;
import x8.y;
import x8.z;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class BufferedChannel implements d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f15094h = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f15095i = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f15096j = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f15097k = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15098l = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15099m = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15100n = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15101o = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15102p = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15103a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m8.l f15104c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m8.q f15105e;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class a implements f, w2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f15106a = BufferedChannelKt.f15124p;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private kotlinx.coroutines.n f15107c;

        public a() {
        }

        private final Object f(i iVar, int i10, long j10, e8.c cVar) throws Throwable {
            Boolean boolA;
            m8.l lVar;
            i iVarX;
            BufferedChannel bufferedChannel = BufferedChannel.this;
            kotlinx.coroutines.n nVarB = kotlinx.coroutines.p.b(kotlin.coroutines.intrinsics.a.d(cVar));
            try {
                this.f15107c = nVarB;
                try {
                    Object objH1 = bufferedChannel.h1(iVar, i10, j10, this);
                    if (objH1 == BufferedChannelKt.f15121m) {
                        bufferedChannel.P0(this, iVar, i10);
                    } else {
                        m8.q qVarI = null;
                        if (objH1 == BufferedChannelKt.f15123o) {
                            if (j10 < bufferedChannel.m0()) {
                                iVar.c();
                            }
                            i iVar2 = (i) BufferedChannel.g0().get(bufferedChannel);
                            while (true) {
                                if (bufferedChannel.u0()) {
                                    h();
                                } else {
                                    long andIncrement = BufferedChannel.h0().getAndIncrement(bufferedChannel);
                                    int i11 = BufferedChannelKt.f15110b;
                                    long j11 = andIncrement / ((long) i11);
                                    int i12 = (int) (andIncrement % ((long) i11));
                                    if (iVar2.f18602c != j11) {
                                        iVarX = bufferedChannel.X(j11, iVar2);
                                        if (iVarX == null) {
                                        }
                                    } else {
                                        iVarX = iVar2;
                                    }
                                    objH1 = bufferedChannel.h1(iVarX, i12, andIncrement, this);
                                    if (objH1 == BufferedChannelKt.f15121m) {
                                        bufferedChannel.P0(this, iVarX, i12);
                                    } else if (objH1 == BufferedChannelKt.f15123o) {
                                        if (andIncrement < bufferedChannel.m0()) {
                                            iVarX.c();
                                        }
                                        iVar2 = iVarX;
                                    } else {
                                        if (objH1 == BufferedChannelKt.f15122n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        iVarX.c();
                                        this.f15106a = objH1;
                                        this.f15107c = null;
                                        boolA = kotlin.coroutines.jvm.internal.a.a(true);
                                        lVar = bufferedChannel.f15104c;
                                        if (lVar != null) {
                                            qVarI = bufferedChannel.I(lVar, objH1);
                                        }
                                        nVarB.g(boolA, qVarI);
                                    }
                                }
                            }
                        } else {
                            iVar.c();
                            this.f15106a = objH1;
                            this.f15107c = null;
                            boolA = kotlin.coroutines.jvm.internal.a.a(true);
                            lVar = bufferedChannel.f15104c;
                            if (lVar != null) {
                                qVarI = bufferedChannel.I(lVar, objH1);
                            }
                            nVarB.g(boolA, qVarI);
                        }
                    }
                    Object objY = nVarB.y();
                    if (objY == kotlin.coroutines.intrinsics.a.f()) {
                        kotlin.coroutines.jvm.internal.f.c(cVar);
                    }
                    return objY;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    nVarB.N();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        private final boolean g() throws Throwable {
            this.f15106a = BufferedChannelKt.z();
            Throwable thC0 = BufferedChannel.this.c0();
            if (thC0 == null) {
                return false;
            }
            throw z.a(thC0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h() {
            kotlinx.coroutines.n nVar = this.f15107c;
            kotlin.jvm.internal.j.c(nVar);
            this.f15107c = null;
            this.f15106a = BufferedChannelKt.z();
            Throwable thC0 = BufferedChannel.this.c0();
            if (thC0 == null) {
                Result.a aVar = Result.f14944a;
                nVar.resumeWith(Result.b(Boolean.FALSE));
            } else {
                Result.a aVar2 = Result.f14944a;
                nVar.resumeWith(Result.b(kotlin.d.a(thC0)));
            }
        }

        @Override // kotlinx.coroutines.channels.f
        public Object a(e8.c cVar) throws Throwable {
            i iVarX;
            boolean zG = true;
            if (this.f15106a == BufferedChannelKt.f15124p || this.f15106a == BufferedChannelKt.z()) {
                BufferedChannel bufferedChannel = BufferedChannel.this;
                i iVar = (i) BufferedChannel.g0().get(bufferedChannel);
                while (!bufferedChannel.u0()) {
                    long andIncrement = BufferedChannel.h0().getAndIncrement(bufferedChannel);
                    int i10 = BufferedChannelKt.f15110b;
                    long j10 = andIncrement / ((long) i10);
                    int i11 = (int) (andIncrement % ((long) i10));
                    if (iVar.f18602c != j10) {
                        iVarX = bufferedChannel.X(j10, iVar);
                        if (iVarX == null) {
                            continue;
                        }
                    } else {
                        iVarX = iVar;
                    }
                    Object objH1 = bufferedChannel.h1(iVarX, i11, andIncrement, null);
                    if (objH1 == BufferedChannelKt.f15121m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objH1 == BufferedChannelKt.f15123o) {
                        if (andIncrement < bufferedChannel.m0()) {
                            iVarX.c();
                        }
                        iVar = iVarX;
                    } else {
                        if (objH1 == BufferedChannelKt.f15122n) {
                            return f(iVarX, i11, andIncrement, cVar);
                        }
                        iVarX.c();
                        this.f15106a = objH1;
                    }
                }
                zG = g();
            }
            return kotlin.coroutines.jvm.internal.a.a(zG);
        }

        @Override // kotlinx.coroutines.w2
        public void b(x xVar, int i10) {
            kotlinx.coroutines.n nVar = this.f15107c;
            if (nVar != null) {
                nVar.b(xVar, i10);
            }
        }

        public final boolean i(Object obj) {
            kotlinx.coroutines.n nVar = this.f15107c;
            kotlin.jvm.internal.j.c(nVar);
            this.f15107c = null;
            this.f15106a = obj;
            Boolean bool = Boolean.TRUE;
            BufferedChannel bufferedChannel = BufferedChannel.this;
            m8.l lVar = bufferedChannel.f15104c;
            return BufferedChannelKt.B(nVar, bool, lVar != null ? bufferedChannel.I(lVar, obj) : null);
        }

        public final void j() {
            kotlinx.coroutines.n nVar = this.f15107c;
            kotlin.jvm.internal.j.c(nVar);
            this.f15107c = null;
            this.f15106a = BufferedChannelKt.z();
            Throwable thC0 = BufferedChannel.this.c0();
            if (thC0 == null) {
                Result.a aVar = Result.f14944a;
                nVar.resumeWith(Result.b(Boolean.FALSE));
            } else {
                Result.a aVar2 = Result.f14944a;
                nVar.resumeWith(Result.b(kotlin.d.a(thC0)));
            }
        }

        @Override // kotlinx.coroutines.channels.f
        public Object next() throws Throwable {
            Object obj = this.f15106a;
            if (obj == BufferedChannelKt.f15124p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f15106a = BufferedChannelKt.f15124p;
            if (obj != BufferedChannelKt.z()) {
                return obj;
            }
            throw z.a(BufferedChannel.this.f0());
        }
    }

    public BufferedChannel(int i10, m8.l lVar) {
        this.f15103a = i10;
        this.f15104c = lVar;
        if (i10 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i10 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = BufferedChannelKt.A(i10);
        this.completedExpandBuffersAndPauseFlag$volatile = a0();
        i iVar = new i(0L, null, this, 3);
        this.sendSegment$volatile = iVar;
        this.receiveSegment$volatile = iVar;
        if (y0()) {
            iVar = BufferedChannelKt.f15109a;
            kotlin.jvm.internal.j.d(iVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = iVar;
        this.f15105e = lVar != null ? new m8.q() { // from class: kotlinx.coroutines.channels.a
            @Override // m8.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                BufferedChannel bufferedChannel = this.f15130a;
                android.support.v4.media.a.a(obj);
                return BufferedChannel.N0(bufferedChannel, null, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = BufferedChannelKt.f15127s;
    }

    private final void A0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15094h;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, BufferedChannelKt.w(1152921504606846975L & j10, 1)));
    }

    private final void B0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15094h;
        do {
            j10 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, BufferedChannelKt.w(1152921504606846975L & j10, 3)));
    }

    private final void C0() {
        long j10;
        long jW;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15094h;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 >> 60);
            if (i10 == 0) {
                jW = BufferedChannelKt.w(1152921504606846975L & j10, 2);
            } else if (i10 != 1) {
                return;
            } else {
                jW = BufferedChannelKt.w(1152921504606846975L & j10, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, jW));
    }

    private final void D0(long j10, i iVar) {
        i iVar2;
        i iVar3;
        while (iVar.f18602c < j10 && (iVar3 = (i) iVar.f()) != null) {
            iVar = iVar3;
        }
        while (true) {
            if (!iVar.k() || (iVar2 = (i) iVar.f()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15100n;
                while (true) {
                    x xVar = (x) atomicReferenceFieldUpdater.get(this);
                    if (xVar.f18602c >= iVar.f18602c) {
                        return;
                    }
                    if (!iVar.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, xVar, iVar)) {
                        if (xVar.p()) {
                            xVar.n();
                            return;
                        }
                        return;
                    } else if (iVar.p()) {
                        iVar.n();
                    }
                }
            } else {
                iVar = iVar2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E0(Throwable th, Object obj, kotlin.coroutines.d dVar) {
        m8.l lVar = this.f15104c;
        kotlin.jvm.internal.j.c(lVar);
        Object objF = h.f(obj);
        kotlin.jvm.internal.j.c(objF);
        u.a(lVar, objF, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F0(Throwable th, Object obj, kotlin.coroutines.d dVar) {
        m8.l lVar = this.f15104c;
        kotlin.jvm.internal.j.c(lVar);
        u.a(lVar, obj, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H0(kotlinx.coroutines.l lVar) {
        Result.a aVar = Result.f14944a;
        lVar.resumeWith(Result.b(h.b(h.f15139b.a(c0()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m8.q I(final m8.l lVar, final Object obj) {
        return new m8.q() { // from class: kotlinx.coroutines.channels.b
            @Override // m8.q
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return BufferedChannel.K(lVar, obj, (Throwable) obj2, obj3, (kotlin.coroutines.d) obj4);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I0(kotlinx.coroutines.l lVar) {
        Result.a aVar = Result.f14944a;
        lVar.resumeWith(Result.b(kotlin.d.a(f0())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s8.e J(m8.l lVar) {
        return new BufferedChannel$bindCancellationFun$2(this);
    }

    private final Object J0(Object obj, e8.c cVar) {
        UndeliveredElementException undeliveredElementExceptionC;
        kotlinx.coroutines.n nVar = new kotlinx.coroutines.n(kotlin.coroutines.intrinsics.a.d(cVar), 1);
        nVar.E();
        m8.l lVar = this.f15104c;
        if (lVar == null || (undeliveredElementExceptionC = u.c(lVar, obj, null, 2, null)) == null) {
            Throwable thJ0 = j0();
            Result.a aVar = Result.f14944a;
            nVar.resumeWith(Result.b(kotlin.d.a(thJ0)));
        } else {
            z7.a.a(undeliveredElementExceptionC, j0());
            Result.a aVar2 = Result.f14944a;
            nVar.resumeWith(Result.b(kotlin.d.a(undeliveredElementExceptionC)));
        }
        Object objY = nVar.y();
        if (objY == kotlin.coroutines.intrinsics.a.f()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objY == kotlin.coroutines.intrinsics.a.f() ? objY : z7.m.f18844a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m K(m8.l lVar, Object obj, Throwable th, Object obj2, kotlin.coroutines.d dVar) {
        u.a(lVar, obj, dVar);
        return z7.m.f18844a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K0(Object obj, kotlinx.coroutines.l lVar) {
        m8.l lVar2 = this.f15104c;
        if (lVar2 != null) {
            u.a(lVar2, obj, lVar.getContext());
        }
        Throwable thJ0 = j0();
        Result.a aVar = Result.f14944a;
        lVar.resumeWith(Result.b(kotlin.d.a(thJ0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s8.e L(m8.l lVar) {
        return new BufferedChannel$bindCancellationFunResult$1(this);
    }

    private final boolean M(long j10) {
        return j10 < a0() || j10 < i0() + ((long) this.f15103a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m8.q N0(final BufferedChannel bufferedChannel, final a9.a aVar, Object obj, final Object obj2) {
        return new m8.q(obj2, bufferedChannel, aVar) { // from class: kotlinx.coroutines.channels.c

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Object f15133a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ BufferedChannel f15134c;

            @Override // m8.q
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return BufferedChannel.O0(this.f15133a, this.f15134c, null, (Throwable) obj3, obj4, (kotlin.coroutines.d) obj5);
            }
        };
    }

    private final void O(i iVar, long j10) {
        Object objB = x8.j.b(null, 1, null);
        loop0: while (iVar != null) {
            for (int i10 = BufferedChannelKt.f15110b - 1; -1 < i10; i10--) {
                if ((iVar.f18602c * ((long) BufferedChannelKt.f15110b)) + ((long) i10) < j10) {
                    break loop0;
                }
                while (true) {
                    Object objB2 = iVar.B(i10);
                    if (objB2 != null && objB2 != BufferedChannelKt.f15113e) {
                        if (!(objB2 instanceof r)) {
                            if (!(objB2 instanceof w2)) {
                                break;
                            }
                            if (iVar.v(i10, objB2, BufferedChannelKt.z())) {
                                objB = x8.j.c(objB, objB2);
                                iVar.C(i10, true);
                                break;
                            }
                        } else {
                            if (iVar.v(i10, objB2, BufferedChannelKt.z())) {
                                objB = x8.j.c(objB, ((r) objB2).f15148a);
                                iVar.C(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (iVar.v(i10, objB2, BufferedChannelKt.z())) {
                            iVar.t();
                            break;
                        }
                    }
                }
            }
            iVar = (i) iVar.h();
        }
        if (objB != null) {
            if (!(objB instanceof ArrayList)) {
                W0((w2) objB);
                return;
            }
            kotlin.jvm.internal.j.d(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objB;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                W0((w2) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m O0(Object obj, BufferedChannel bufferedChannel, a9.a aVar, Throwable th, Object obj2, kotlin.coroutines.d dVar) {
        if (obj != BufferedChannelKt.z()) {
            u.a(bufferedChannel.f15104c, obj, aVar.getContext());
        }
        return z7.m.f18844a;
    }

    private final i P() {
        Object obj = f15100n.get(this);
        i iVar = (i) f15098l.get(this);
        if (iVar.f18602c > ((i) obj).f18602c) {
            obj = iVar;
        }
        i iVar2 = (i) f15099m.get(this);
        if (iVar2.f18602c > ((i) obj).f18602c) {
            obj = iVar2;
        }
        return (i) x8.b.b((x8.c) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P0(w2 w2Var, i iVar, int i10) {
        M0();
        w2Var.b(iVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q0(w2 w2Var, i iVar, int i10) {
        w2Var.b(iVar, i10 + BufferedChannelKt.f15110b);
    }

    private final void R(long j10) {
        V0(S(j10));
    }

    static /* synthetic */ Object R0(BufferedChannel bufferedChannel, e8.c cVar) throws Throwable {
        i iVar;
        i iVar2 = (i) g0().get(bufferedChannel);
        while (!bufferedChannel.u0()) {
            long andIncrement = h0().getAndIncrement(bufferedChannel);
            int i10 = BufferedChannelKt.f15110b;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (iVar2.f18602c != j10) {
                i iVarX = bufferedChannel.X(j10, iVar2);
                if (iVarX == null) {
                    continue;
                } else {
                    iVar = iVarX;
                }
            } else {
                iVar = iVar2;
            }
            BufferedChannel bufferedChannel2 = bufferedChannel;
            Object objH1 = bufferedChannel2.h1(iVar, i11, andIncrement, null);
            if (objH1 == BufferedChannelKt.f15121m) {
                throw new IllegalStateException("unexpected");
            }
            if (objH1 != BufferedChannelKt.f15123o) {
                if (objH1 == BufferedChannelKt.f15122n) {
                    return bufferedChannel2.U0(iVar, i11, andIncrement, cVar);
                }
                iVar.c();
                return objH1;
            }
            if (andIncrement < bufferedChannel2.m0()) {
                iVar.c();
            }
            bufferedChannel = bufferedChannel2;
            iVar2 = iVar;
        }
        throw z.a(bufferedChannel.f0());
    }

    private final i S(long j10) {
        i iVarP = P();
        if (x0()) {
            long jZ0 = z0(iVarP);
            if (jZ0 != -1) {
                U(jZ0);
            }
        }
        O(iVarP, j10);
        return iVarP;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    static /* synthetic */ Object S0(BufferedChannel bufferedChannel, e8.c cVar) throws Throwable {
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$1;
        i iVar;
        if (cVar instanceof BufferedChannel$receiveCatching$1) {
            bufferedChannel$receiveCatching$1 = (BufferedChannel$receiveCatching$1) cVar;
            int i10 = bufferedChannel$receiveCatching$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                bufferedChannel$receiveCatching$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bufferedChannel, cVar);
            }
        } else {
            bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bufferedChannel, cVar);
        }
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$2 = bufferedChannel$receiveCatching$1;
        Object obj = bufferedChannel$receiveCatching$2.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = bufferedChannel$receiveCatching$2.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
            return ((h) obj).k();
        }
        kotlin.d.b(obj);
        i iVar2 = (i) g0().get(bufferedChannel);
        while (!bufferedChannel.u0()) {
            long andIncrement = h0().getAndIncrement(bufferedChannel);
            int i12 = BufferedChannelKt.f15110b;
            long j10 = andIncrement / ((long) i12);
            int i13 = (int) (andIncrement % ((long) i12));
            if (iVar2.f18602c != j10) {
                i iVarX = bufferedChannel.X(j10, iVar2);
                if (iVarX == null) {
                    continue;
                } else {
                    iVar = iVarX;
                }
            } else {
                iVar = iVar2;
            }
            BufferedChannel bufferedChannel2 = bufferedChannel;
            Object objH1 = bufferedChannel2.h1(iVar, i13, andIncrement, null);
            if (objH1 == BufferedChannelKt.f15121m) {
                throw new IllegalStateException("unexpected");
            }
            if (objH1 != BufferedChannelKt.f15123o) {
                if (objH1 != BufferedChannelKt.f15122n) {
                    iVar.c();
                    return h.f15139b.c(objH1);
                }
                bufferedChannel$receiveCatching$2.label = 1;
                Object objT0 = bufferedChannel2.T0(iVar, i13, andIncrement, bufferedChannel$receiveCatching$2);
                return objT0 == objF ? objF : objT0;
            }
            if (andIncrement < bufferedChannel2.m0()) {
                iVar.c();
            }
            bufferedChannel = bufferedChannel2;
            iVar2 = iVar;
        }
        return h.f15139b.a(bufferedChannel.c0());
    }

    private final void T() {
        v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object T0(i iVar, int i10, long j10, e8.c cVar) throws Throwable {
        BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 bufferedChannel$receiveCatchingOnNoWaiterSuspend$1;
        h hVarB;
        i iVar2;
        if (cVar instanceof BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = (BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) cVar;
            int i11 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
            if ((i11 & RecyclerView.UNDEFINED_DURATION) != 0) {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = i11 - RecyclerView.UNDEFINED_DURATION;
            } else {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, cVar);
            }
        } else {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, cVar);
        }
        Object objY = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i12 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
        if (i12 == 0) {
            kotlin.d.b(objY);
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$0 = this;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$1 = iVar;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.I$0 = i10;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.J$0 = j10;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = 1;
            kotlinx.coroutines.n nVarB = kotlinx.coroutines.p.b(kotlin.coroutines.intrinsics.a.d(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1));
            try {
                kotlin.jvm.internal.j.d(nVarB, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel>>");
                o oVar = new o(nVarB);
                try {
                    Object objH1 = h1(iVar, i10, j10, oVar);
                    if (objH1 == BufferedChannelKt.f15121m) {
                        P0(oVar, iVar, i10);
                    } else {
                        s8.e eVarL = null;
                        if (objH1 == BufferedChannelKt.f15123o) {
                            if (j10 < m0()) {
                                iVar.c();
                            }
                            i iVar3 = (i) g0().get(this);
                            while (true) {
                                if (u0()) {
                                    H0(nVarB);
                                } else {
                                    long andIncrement = h0().getAndIncrement(this);
                                    int i13 = BufferedChannelKt.f15110b;
                                    long j11 = andIncrement / ((long) i13);
                                    int i14 = (int) (andIncrement % ((long) i13));
                                    if (iVar3.f18602c != j11) {
                                        i iVarX = X(j11, iVar3);
                                        if (iVarX != null) {
                                            iVar2 = iVarX;
                                        }
                                    } else {
                                        iVar2 = iVar3;
                                    }
                                    Object objH2 = h1(iVar2, i14, andIncrement, oVar);
                                    i iVar4 = iVar2;
                                    if (objH2 == BufferedChannelKt.f15121m) {
                                        P0(oVar, iVar4, i14);
                                    } else if (objH2 == BufferedChannelKt.f15123o) {
                                        if (andIncrement < m0()) {
                                            iVar4.c();
                                        }
                                        iVar3 = iVar4;
                                    } else {
                                        if (objH2 == BufferedChannelKt.f15122n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        iVar4.c();
                                        hVarB = h.b(h.f15139b.c(objH2));
                                        m8.l lVar = this.f15104c;
                                        if (lVar != null) {
                                            eVarL = L(lVar);
                                        }
                                    }
                                }
                            }
                        } else {
                            iVar.c();
                            hVarB = h.b(h.f15139b.c(objH1));
                            m8.l lVar2 = this.f15104c;
                            if (lVar2 != null) {
                                eVarL = L(lVar2);
                            }
                        }
                        nVarB.g(hVarB, (m8.q) eVarL);
                    }
                    objY = nVarB.y();
                    if (objY == kotlin.coroutines.intrinsics.a.f()) {
                        kotlin.coroutines.jvm.internal.f.c(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1);
                    }
                    if (objY == objF) {
                        return objF;
                    }
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    nVarB.N();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(objY);
        }
        return ((h) objY).k();
    }

    private final Object U0(i iVar, int i10, long j10, e8.c cVar) {
        i iVar2;
        kotlinx.coroutines.n nVarB = kotlinx.coroutines.p.b(kotlin.coroutines.intrinsics.a.d(cVar));
        try {
            Object objH1 = h1(iVar, i10, j10, nVarB);
            if (objH1 != BufferedChannelKt.f15121m) {
                s8.e eVarJ = null;
                eVarJ = null;
                if (objH1 == BufferedChannelKt.f15123o) {
                    if (j10 < m0()) {
                        iVar.c();
                    }
                    i iVar3 = (i) g0().get(this);
                    while (true) {
                        if (u0()) {
                            I0(nVarB);
                            break;
                        }
                        long andIncrement = h0().getAndIncrement(this);
                        int i11 = BufferedChannelKt.f15110b;
                        long j11 = andIncrement / ((long) i11);
                        int i12 = (int) (andIncrement % ((long) i11));
                        if (iVar3.f18602c != j11) {
                            i iVarX = X(j11, iVar3);
                            if (iVarX != null) {
                                iVar2 = iVarX;
                            }
                        } else {
                            iVar2 = iVar3;
                        }
                        objH1 = h1(iVar2, i12, andIncrement, nVarB);
                        i iVar4 = iVar2;
                        if (objH1 == BufferedChannelKt.f15121m) {
                            kotlinx.coroutines.n nVar = nVarB != null ? nVarB : null;
                            if (nVar == null) {
                                break;
                            }
                            P0(nVar, iVar4, i12);
                            break;
                        }
                        if (objH1 == BufferedChannelKt.f15123o) {
                            if (andIncrement < m0()) {
                                iVar4.c();
                            }
                            iVar3 = iVar4;
                        } else {
                            if (objH1 == BufferedChannelKt.f15122n) {
                                throw new IllegalStateException("unexpected");
                            }
                            iVar4.c();
                            m8.l lVar = this.f15104c;
                            if (lVar != null) {
                                eVarJ = J(lVar);
                            }
                        }
                    }
                } else {
                    iVar.c();
                    m8.l lVar2 = this.f15104c;
                    if (lVar2 != null) {
                        eVarJ = J(lVar2);
                    }
                }
                nVarB.g(objH1, (m8.q) eVarJ);
                break;
            }
            P0(nVarB, iVar, i10);
            Object objY = nVarB.y();
            if (objY == kotlin.coroutines.intrinsics.a.f()) {
                kotlin.coroutines.jvm.internal.f.c(cVar);
            }
            return objY;
        } catch (Throwable th) {
            nVarB.N();
            throw th;
        }
    }

    private final void V() {
        if (y0()) {
            return;
        }
        i iVar = (i) f15100n.get(this);
        while (true) {
            long andIncrement = f15096j.getAndIncrement(this);
            int i10 = BufferedChannelKt.f15110b;
            long j10 = andIncrement / ((long) i10);
            if (m0() <= andIncrement) {
                if (iVar.f18602c < j10 && iVar.f() != null) {
                    D0(j10, iVar);
                }
                q0(this, 0L, 1, null);
                return;
            }
            if (iVar.f18602c != j10) {
                i iVarW = W(j10, iVar, andIncrement);
                if (iVarW == null) {
                    continue;
                } else {
                    iVar = iVarW;
                }
            }
            if (f1(iVar, (int) (andIncrement % ((long) i10)), andIncrement)) {
                q0(this, 0L, 1, null);
                return;
            }
            q0(this, 0L, 1, null);
        }
    }

    private final void V0(i iVar) {
        m8.l lVar = this.f15104c;
        UndeliveredElementException undeliveredElementExceptionB = null;
        Object objB = x8.j.b(null, 1, null);
        loop0: do {
            for (int i10 = BufferedChannelKt.f15110b - 1; -1 < i10; i10--) {
                long j10 = (iVar.f18602c * ((long) BufferedChannelKt.f15110b)) + ((long) i10);
                while (true) {
                    Object objB2 = iVar.B(i10);
                    if (objB2 == BufferedChannelKt.f15117i) {
                        break loop0;
                    }
                    if (objB2 != BufferedChannelKt.f15112d) {
                        if (objB2 != BufferedChannelKt.f15113e && objB2 != null) {
                            if (!(objB2 instanceof w2) && !(objB2 instanceof r)) {
                                if (objB2 != BufferedChannelKt.f15115g && objB2 != BufferedChannelKt.f15114f) {
                                    if (objB2 != BufferedChannelKt.f15115g) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j10 < i0()) {
                                    break loop0;
                                }
                                w2 w2Var = objB2 instanceof r ? ((r) objB2).f15148a : (w2) objB2;
                                if (iVar.v(i10, objB2, BufferedChannelKt.z())) {
                                    if (lVar != null) {
                                        undeliveredElementExceptionB = u.b(lVar, iVar.A(i10), undeliveredElementExceptionB);
                                    }
                                    objB = x8.j.c(objB, w2Var);
                                    iVar.w(i10);
                                    iVar.t();
                                    break;
                                }
                            }
                        } else {
                            if (iVar.v(i10, objB2, BufferedChannelKt.z())) {
                                iVar.t();
                                break;
                            }
                        }
                    } else {
                        if (j10 < i0()) {
                            break loop0;
                        }
                        if (iVar.v(i10, objB2, BufferedChannelKt.z())) {
                            if (lVar != null) {
                                undeliveredElementExceptionB = u.b(lVar, iVar.A(i10), undeliveredElementExceptionB);
                            }
                            iVar.w(i10);
                            iVar.t();
                            break;
                        }
                    }
                }
            }
            iVar = (i) iVar.h();
        } while (iVar != null);
        if (objB != null) {
            if (objB instanceof ArrayList) {
                kotlin.jvm.internal.j.d(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
                ArrayList arrayList = (ArrayList) objB;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    X0((w2) arrayList.get(size));
                }
            } else {
                X0((w2) objB);
            }
        }
        if (undeliveredElementExceptionB != null) {
            throw undeliveredElementExceptionB;
        }
    }

    private final i W(long j10, i iVar, long j11) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15100n;
        m8.p pVar = (m8.p) BufferedChannelKt.y();
        loop0: while (true) {
            objC = x8.b.c(iVar, j10, pVar);
            if (!y.c(objC)) {
                x xVarB = y.b(objC);
                while (true) {
                    x xVar = (x) atomicReferenceFieldUpdater.get(this);
                    if (xVar.f18602c >= xVarB.f18602c) {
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
        if (y.c(objC)) {
            T();
            D0(j10, iVar);
            q0(this, 0L, 1, null);
            return null;
        }
        i iVar2 = (i) y.b(objC);
        if (iVar2.f18602c <= j10) {
            return iVar2;
        }
        long j12 = iVar2.f18602c;
        int i10 = BufferedChannelKt.f15110b;
        if (f15096j.compareAndSet(this, j11 + 1, j12 * ((long) i10))) {
            p0((iVar2.f18602c * ((long) i10)) - j11);
        } else {
            q0(this, 0L, 1, null);
        }
        return null;
    }

    private final void W0(w2 w2Var) {
        Y0(w2Var, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i X(long j10, i iVar) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15099m;
        m8.p pVar = (m8.p) BufferedChannelKt.y();
        loop0: while (true) {
            objC = x8.b.c(iVar, j10, pVar);
            if (!y.c(objC)) {
                x xVarB = y.b(objC);
                while (true) {
                    x xVar = (x) atomicReferenceFieldUpdater.get(this);
                    if (xVar.f18602c >= xVarB.f18602c) {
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
        if (y.c(objC)) {
            T();
            if (iVar.f18602c * ((long) BufferedChannelKt.f15110b) < m0()) {
                iVar.c();
            }
            return null;
        }
        i iVar2 = (i) y.b(objC);
        if (!y0() && j10 <= a0() / ((long) BufferedChannelKt.f15110b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f15100n;
            while (true) {
                x xVar2 = (x) atomicReferenceFieldUpdater2.get(this);
                if (xVar2.f18602c >= iVar2.f18602c || !iVar2.u()) {
                    break;
                }
                if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater2, this, xVar2, iVar2)) {
                    if (!xVar2.p()) {
                        break;
                    }
                    xVar2.n();
                    break;
                }
                if (iVar2.p()) {
                    iVar2.n();
                }
            }
        }
        long j11 = iVar2.f18602c;
        if (j11 <= j10) {
            return iVar2;
        }
        int i10 = BufferedChannelKt.f15110b;
        l1(j11 * ((long) i10));
        if (iVar2.f18602c * ((long) i10) < m0()) {
            iVar2.c();
        }
        return null;
    }

    private final void X0(w2 w2Var) {
        Y0(w2Var, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i Y(long j10, i iVar) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15098l;
        m8.p pVar = (m8.p) BufferedChannelKt.y();
        loop0: while (true) {
            objC = x8.b.c(iVar, j10, pVar);
            if (!y.c(objC)) {
                x xVarB = y.b(objC);
                while (true) {
                    x xVar = (x) atomicReferenceFieldUpdater.get(this);
                    if (xVar.f18602c >= xVarB.f18602c) {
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
        if (y.c(objC)) {
            T();
            if (iVar.f18602c * ((long) BufferedChannelKt.f15110b) < i0()) {
                iVar.c();
            }
            return null;
        }
        i iVar2 = (i) y.b(objC);
        long j11 = iVar2.f18602c;
        if (j11 <= j10) {
            return iVar2;
        }
        int i10 = BufferedChannelKt.f15110b;
        m1(j11 * ((long) i10));
        if (iVar2.f18602c * ((long) i10) < i0()) {
            iVar2.c();
        }
        return null;
    }

    private final void Y0(w2 w2Var, boolean z10) {
        if (w2Var instanceof kotlinx.coroutines.l) {
            e8.c cVar = (e8.c) w2Var;
            Result.a aVar = Result.f14944a;
            cVar.resumeWith(Result.b(kotlin.d.a(z10 ? f0() : j0())));
        } else if (w2Var instanceof o) {
            kotlinx.coroutines.n nVar = ((o) w2Var).f15147a;
            Result.a aVar2 = Result.f14944a;
            nVar.resumeWith(Result.b(h.b(h.f15139b.a(c0()))));
        } else {
            if (w2Var instanceof a) {
                ((a) w2Var).j();
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + w2Var).toString());
        }
    }

    static /* synthetic */ Object Z0(BufferedChannel bufferedChannel, Object obj, e8.c cVar) {
        i iVar;
        i iVar2 = (i) k0().get(bufferedChannel);
        while (true) {
            long andIncrement = l0().getAndIncrement(bufferedChannel);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zW0 = bufferedChannel.w0(andIncrement);
            int i10 = BufferedChannelKt.f15110b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (iVar2.f18602c != j11) {
                i iVarY = bufferedChannel.Y(j11, iVar2);
                if (iVarY != null) {
                    iVar = iVarY;
                } else if (zW0) {
                    Object objJ0 = bufferedChannel.J0(obj, cVar);
                    if (objJ0 != kotlin.coroutines.intrinsics.a.f()) {
                        break;
                    }
                    return objJ0;
                }
            } else {
                iVar = iVar2;
            }
            BufferedChannel bufferedChannel2 = bufferedChannel;
            Object obj2 = obj;
            int iJ1 = bufferedChannel2.j1(iVar, i11, obj2, j10, null, zW0);
            if (iJ1 == 0) {
                iVar.c();
                break;
            }
            if (iJ1 != 1) {
                if (iJ1 == 2) {
                    if (!zW0) {
                        break;
                    }
                    iVar.t();
                    Object objJ1 = bufferedChannel2.J0(obj2, cVar);
                    if (objJ1 != kotlin.coroutines.intrinsics.a.f()) {
                        break;
                    }
                    return objJ1;
                }
                if (iJ1 == 3) {
                    Object objA1 = bufferedChannel2.a1(iVar, i11, obj2, j10, cVar);
                    if (objA1 != kotlin.coroutines.intrinsics.a.f()) {
                        break;
                    }
                    return objA1;
                }
                if (iJ1 == 4) {
                    if (j10 < bufferedChannel2.i0()) {
                        iVar.c();
                    }
                    Object objJ2 = bufferedChannel2.J0(obj2, cVar);
                    if (objJ2 != kotlin.coroutines.intrinsics.a.f()) {
                        break;
                    }
                    return objJ2;
                }
                if (iJ1 == 5) {
                    iVar.c();
                }
                bufferedChannel = bufferedChannel2;
                iVar2 = iVar;
                obj = obj2;
            } else {
                break;
            }
        }
        return z7.m.f18844a;
    }

    private final long a0() {
        return f15096j.get(this);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x00fe  */
    private final Object a1(i iVar, int i10, Object obj, long j10, e8.c cVar) {
        z7.m mVar;
        Object objY;
        i iVarY;
        kotlinx.coroutines.n nVarB = kotlinx.coroutines.p.b(kotlin.coroutines.intrinsics.a.d(cVar));
        try {
            int iJ1 = j1(iVar, i10, obj, j10, nVarB, false);
            if (iJ1 == 0) {
                iVar.c();
                Result.a aVar = Result.f14944a;
                mVar = z7.m.f18844a;
            } else {
                if (iJ1 != 1) {
                    if (iJ1 != 2) {
                        if (iJ1 != 4) {
                            String str = "unexpected";
                            if (iJ1 != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            iVar.c();
                            i iVar2 = (i) k0().get(this);
                            while (true) {
                                long andIncrement = l0().getAndIncrement(this);
                                long j11 = 1152921504606846975L & andIncrement;
                                boolean zW0 = w0(andIncrement);
                                int i11 = BufferedChannelKt.f15110b;
                                long j12 = j11 / ((long) i11);
                                int i12 = (int) (j11 % ((long) i11));
                                str = str;
                                if (iVar2.f18602c != j12) {
                                    iVarY = Y(j12, iVar2);
                                    if (iVarY == null) {
                                        if (zW0) {
                                        }
                                    }
                                } else {
                                    iVarY = iVar2;
                                }
                                int iJ2 = j1(iVarY, i12, obj, j11, nVarB, zW0);
                                if (iJ2 == 0) {
                                    iVarY.c();
                                    Result.a aVar2 = Result.f14944a;
                                    mVar = z7.m.f18844a;
                                } else if (iJ2 == 1) {
                                    Result.a aVar3 = Result.f14944a;
                                    mVar = z7.m.f18844a;
                                } else if (iJ2 == 2) {
                                    if (!zW0) {
                                        kotlinx.coroutines.n nVar = nVarB != null ? nVarB : null;
                                        if (nVar == null) {
                                            break;
                                        }
                                        Q0(nVar, iVarY, i12);
                                        break;
                                    }
                                    iVarY.t();
                                } else {
                                    if (iJ2 == 3) {
                                        throw new IllegalStateException(str);
                                    }
                                    if (iJ2 != 4) {
                                        if (iJ2 == 5) {
                                            iVarY.c();
                                        }
                                        iVar2 = iVarY;
                                    } else if (j11 < i0()) {
                                        iVarY.c();
                                    }
                                }
                            }
                        } else if (j10 < i0()) {
                            iVar.c();
                        }
                        K0(obj, nVarB);
                        break;
                    } else {
                        Q0(nVarB, iVar, i10);
                    }
                    objY = nVarB.y();
                    if (objY == kotlin.coroutines.intrinsics.a.f()) {
                        kotlin.coroutines.jvm.internal.f.c(cVar);
                    }
                    if (objY == kotlin.coroutines.intrinsics.a.f()) {
                        return objY;
                    }
                    return z7.m.f18844a;
                }
                Result.a aVar4 = Result.f14944a;
                mVar = z7.m.f18844a;
            }
            nVarB.resumeWith(Result.b(mVar));
            objY = nVarB.y();
            if (objY == kotlin.coroutines.intrinsics.a.f()) {
                kotlin.coroutines.jvm.internal.f.c(cVar);
            }
            if (objY == kotlin.coroutines.intrinsics.a.f()) {
                return objY;
            }
            return z7.m.f18844a;
        } catch (Throwable th) {
            nVarB.N();
            throw th;
        }
    }

    private final boolean b1(long j10) {
        if (w0(j10)) {
            return false;
        }
        return !M(j10 & 1152921504606846975L);
    }

    private final boolean c1(Object obj, Object obj2) {
        if (obj instanceof o) {
            kotlin.jvm.internal.j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            kotlinx.coroutines.n nVar = ((o) obj).f15147a;
            h hVarB = h.b(h.f15139b.c(obj2));
            m8.l lVar = this.f15104c;
            return BufferedChannelKt.B(nVar, hVarB, (m8.q) (lVar != null ? L(lVar) : null));
        }
        if (obj instanceof a) {
            kotlin.jvm.internal.j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).i(obj2);
        }
        if (obj instanceof kotlinx.coroutines.l) {
            kotlin.jvm.internal.j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            kotlinx.coroutines.l lVar2 = (kotlinx.coroutines.l) obj;
            m8.l lVar3 = this.f15104c;
            return BufferedChannelKt.B(lVar2, obj2, (m8.q) (lVar3 != null ? J(lVar3) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    private final boolean d1(Object obj, i iVar, int i10) {
        if (obj instanceof kotlinx.coroutines.l) {
            kotlin.jvm.internal.j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return BufferedChannelKt.C((kotlinx.coroutines.l) obj, z7.m.f18844a, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable f0() {
        Throwable thC0 = c0();
        return thC0 == null ? new ClosedReceiveChannelException("Channel was closed") : thC0;
    }

    private final boolean f1(i iVar, int i10, long j10) {
        Object objB = iVar.B(i10);
        if (!(objB instanceof w2) || j10 < f15095i.get(this) || !iVar.v(i10, objB, BufferedChannelKt.f15115g)) {
            return g1(iVar, i10, j10);
        }
        if (d1(objB, iVar, i10)) {
            iVar.F(i10, BufferedChannelKt.f15112d);
            return true;
        }
        iVar.F(i10, BufferedChannelKt.f15118j);
        iVar.C(i10, false);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater g0() {
        return f15099m;
    }

    private final boolean g1(i iVar, int i10, long j10) {
        while (true) {
            Object objB = iVar.B(i10);
            if (objB instanceof w2) {
                if (j10 < f15095i.get(this)) {
                    if (iVar.v(i10, objB, new r((w2) objB))) {
                        return true;
                    }
                } else if (iVar.v(i10, objB, BufferedChannelKt.f15115g)) {
                    if (d1(objB, iVar, i10)) {
                        iVar.F(i10, BufferedChannelKt.f15112d);
                        return true;
                    }
                    iVar.F(i10, BufferedChannelKt.f15118j);
                    iVar.C(i10, false);
                    return false;
                }
            } else {
                if (objB == BufferedChannelKt.f15118j) {
                    return false;
                }
                if (objB == null) {
                    if (iVar.v(i10, objB, BufferedChannelKt.f15113e)) {
                        return true;
                    }
                } else {
                    if (objB == BufferedChannelKt.f15112d || objB == BufferedChannelKt.f15116h || objB == BufferedChannelKt.f15117i || objB == BufferedChannelKt.f15119k || objB == BufferedChannelKt.z()) {
                        return true;
                    }
                    if (objB != BufferedChannelKt.f15114f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objB).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater h0() {
        return f15095i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object h1(i iVar, int i10, long j10, Object obj) {
        Object objB = iVar.B(i10);
        if (objB == null) {
            if (j10 >= (f15094h.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return BufferedChannelKt.f15122n;
                }
                if (iVar.v(i10, objB, obj)) {
                    V();
                    return BufferedChannelKt.f15121m;
                }
            }
        } else if (objB == BufferedChannelKt.f15112d && iVar.v(i10, objB, BufferedChannelKt.f15117i)) {
            V();
            return iVar.D(i10);
        }
        return i1(iVar, i10, j10, obj);
    }

    private final Object i1(i iVar, int i10, long j10, Object obj) {
        while (true) {
            Object objB = iVar.B(i10);
            if (objB == null || objB == BufferedChannelKt.f15113e) {
                if (j10 < (f15094h.get(this) & 1152921504606846975L)) {
                    if (iVar.v(i10, objB, BufferedChannelKt.f15116h)) {
                        V();
                        return BufferedChannelKt.f15123o;
                    }
                } else {
                    if (obj == null) {
                        return BufferedChannelKt.f15122n;
                    }
                    if (iVar.v(i10, objB, obj)) {
                        V();
                        return BufferedChannelKt.f15121m;
                    }
                }
            } else {
                if (objB != BufferedChannelKt.f15112d) {
                    if (objB != BufferedChannelKt.f15118j && objB != BufferedChannelKt.f15116h) {
                        if (objB == BufferedChannelKt.z()) {
                            V();
                            return BufferedChannelKt.f15123o;
                        }
                        if (objB != BufferedChannelKt.f15115g && iVar.v(i10, objB, BufferedChannelKt.f15114f)) {
                            boolean z10 = objB instanceof r;
                            if (z10) {
                                objB = ((r) objB).f15148a;
                            }
                            if (d1(objB, iVar, i10)) {
                                iVar.F(i10, BufferedChannelKt.f15117i);
                                V();
                                return iVar.D(i10);
                            }
                            iVar.F(i10, BufferedChannelKt.f15118j);
                            iVar.C(i10, false);
                            if (z10) {
                                V();
                            }
                            return BufferedChannelKt.f15123o;
                        }
                    }
                    return BufferedChannelKt.f15123o;
                }
                if (iVar.v(i10, objB, BufferedChannelKt.f15117i)) {
                    V();
                    return iVar.D(i10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int j1(i iVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        iVar.G(i10, obj);
        if (z10) {
            return k1(iVar, i10, obj, j10, obj2, z10);
        }
        Object objB = iVar.B(i10);
        if (objB == null) {
            if (M(j10)) {
                if (iVar.v(i10, null, BufferedChannelKt.f15112d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (iVar.v(i10, null, obj2)) {
                    return 2;
                }
            }
        } else if (objB instanceof w2) {
            iVar.w(i10);
            if (c1(objB, obj)) {
                iVar.F(i10, BufferedChannelKt.f15117i);
                L0();
                return 0;
            }
            if (iVar.x(i10, BufferedChannelKt.f15119k) == BufferedChannelKt.f15119k) {
                return 5;
            }
            iVar.C(i10, true);
            return 5;
        }
        return k1(iVar, i10, obj, j10, obj2, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater k0() {
        return f15098l;
    }

    private final int k1(i iVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        while (true) {
            Object objB = iVar.B(i10);
            if (objB == null) {
                if (!M(j10) || z10) {
                    if (z10) {
                        if (iVar.v(i10, null, BufferedChannelKt.f15118j)) {
                            iVar.C(i10, false);
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (iVar.v(i10, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (iVar.v(i10, null, BufferedChannelKt.f15112d)) {
                    return 1;
                }
            } else {
                if (objB != BufferedChannelKt.f15113e) {
                    if (objB == BufferedChannelKt.f15119k) {
                        iVar.w(i10);
                        return 5;
                    }
                    if (objB == BufferedChannelKt.f15116h) {
                        iVar.w(i10);
                        return 5;
                    }
                    if (objB == BufferedChannelKt.z()) {
                        iVar.w(i10);
                        T();
                        return 4;
                    }
                    iVar.w(i10);
                    if (objB instanceof r) {
                        objB = ((r) objB).f15148a;
                    }
                    if (c1(objB, obj)) {
                        iVar.F(i10, BufferedChannelKt.f15117i);
                        L0();
                        return 0;
                    }
                    if (iVar.x(i10, BufferedChannelKt.f15119k) != BufferedChannelKt.f15119k) {
                        iVar.C(i10, true);
                    }
                    return 5;
                }
                if (iVar.v(i10, objB, BufferedChannelKt.f15112d)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater l0() {
        return f15094h;
    }

    private final void l1(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15095i;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= j10) {
                return;
            }
            long j12 = j10;
            if (f15095i.compareAndSet(this, j11, j12)) {
                return;
            } else {
                j10 = j12;
            }
        }
    }

    private final void m1(long j10) {
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15094h;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            j12 = 1152921504606846975L & j11;
            if (j12 >= j10) {
                return;
            }
        } while (!f15094h.compareAndSet(this, j11, BufferedChannelKt.w(j12, (int) (j11 >> 60))));
    }

    private final void p0(long j10) {
        if ((f15097k.addAndGet(this, j10) & 4611686018427387904L) != 0) {
            while ((f15097k.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    static /* synthetic */ void q0(BufferedChannel bufferedChannel, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i10 & 1) != 0) {
            j10 = 1;
        }
        bufferedChannel.p0(j10);
    }

    private final void r0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15102p;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, obj, obj == null ? BufferedChannelKt.f15125q : BufferedChannelKt.f15126r));
        if (obj == null) {
            return;
        }
        ((m8.l) obj).invoke(c0());
    }

    private final boolean s0(i iVar, int i10, long j10) {
        Object objB;
        do {
            objB = iVar.B(i10);
            if (objB != null && objB != BufferedChannelKt.f15113e) {
                if (objB == BufferedChannelKt.f15112d) {
                    return true;
                }
                if (objB == BufferedChannelKt.f15118j || objB == BufferedChannelKt.z() || objB == BufferedChannelKt.f15117i || objB == BufferedChannelKt.f15116h) {
                    return false;
                }
                if (objB == BufferedChannelKt.f15115g) {
                    return true;
                }
                return objB != BufferedChannelKt.f15114f && j10 == i0();
            }
        } while (!iVar.v(i10, objB, BufferedChannelKt.f15116h));
        V();
        return false;
    }

    private final boolean t0(long j10, boolean z10) {
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            S(j10 & 1152921504606846975L);
            return (z10 && o0()) ? false : true;
        }
        if (i10 == 3) {
            R(j10 & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i10).toString());
    }

    private final boolean v0(long j10) {
        return t0(j10, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean w0(long j10) {
        return t0(j10, false);
    }

    private final boolean y0() {
        long jA0 = a0();
        return jA0 == 0 || jA0 == Long.MAX_VALUE;
    }

    private final long z0(i iVar) {
        do {
            int i10 = BufferedChannelKt.f15110b;
            while (true) {
                i10--;
                if (-1 < i10) {
                    long j10 = (iVar.f18602c * ((long) BufferedChannelKt.f15110b)) + ((long) i10);
                    if (j10 >= i0()) {
                        while (true) {
                            Object objB = iVar.B(i10);
                            if (objB != null && objB != BufferedChannelKt.f15113e) {
                                if (objB != BufferedChannelKt.f15112d) {
                                    break;
                                }
                                return j10;
                            }
                            if (iVar.v(i10, objB, BufferedChannelKt.z())) {
                                iVar.t();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            iVar = (i) iVar.h();
        } while (iVar != null);
        return -1L;
    }

    public boolean N(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return Q(th, true);
    }

    protected boolean Q(Throwable th, boolean z10) {
        if (z10) {
            A0();
        }
        boolean zA = androidx.concurrent.futures.a.a(f15101o, this, BufferedChannelKt.f15127s, th);
        if (z10) {
            B0();
        } else {
            C0();
        }
        T();
        G0();
        if (zA) {
            r0();
        }
        return zA;
    }

    protected final void U(long j10) {
        i iVarX;
        UndeliveredElementException undeliveredElementExceptionC;
        i iVar = (i) f15099m.get(this);
        while (true) {
            long j11 = f15095i.get(this);
            if (j10 < Math.max(((long) this.f15103a) + j11, a0())) {
                return;
            }
            if (f15095i.compareAndSet(this, j11, 1 + j11)) {
                int i10 = BufferedChannelKt.f15110b;
                long j12 = j11 / ((long) i10);
                int i11 = (int) (j11 % ((long) i10));
                if (iVar.f18602c != j12) {
                    iVarX = X(j12, iVar);
                    if (iVarX == null) {
                        continue;
                    }
                } else {
                    iVarX = iVar;
                }
                Object objH1 = h1(iVarX, i11, j11, null);
                if (objH1 != BufferedChannelKt.f15123o) {
                    iVarX.c();
                    m8.l lVar = this.f15104c;
                    if (lVar != null && (undeliveredElementExceptionC = u.c(lVar, objH1, null, 2, null)) != null) {
                        throw undeliveredElementExceptionC;
                    }
                } else if (j11 < m0()) {
                    iVarX.c();
                }
                iVar = iVarX;
            }
        }
    }

    protected final Throwable c0() {
        return (Throwable) f15101o.get(this);
    }

    @Override // kotlinx.coroutines.channels.p
    public final void d(CancellationException cancellationException) {
        N(cancellationException);
    }

    protected final Object e1(Object obj) {
        i iVarY;
        Object obj2 = BufferedChannelKt.f15112d;
        i iVar = (i) k0().get(this);
        while (true) {
            long andIncrement = l0().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zW0 = w0(andIncrement);
            int i10 = BufferedChannelKt.f15110b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (iVar.f18602c != j11) {
                iVarY = Y(j11, iVar);
                if (iVarY == null) {
                    if (zW0) {
                        return h.f15139b.a(j0());
                    }
                }
            } else {
                iVarY = iVar;
            }
            Object obj3 = obj;
            int iJ1 = j1(iVarY, i11, obj3, j10, obj2, zW0);
            iVar = iVarY;
            if (iJ1 == 0) {
                iVar.c();
                return h.f15139b.c(z7.m.f18844a);
            }
            if (iJ1 == 1) {
                return h.f15139b.c(z7.m.f18844a);
            }
            if (iJ1 == 2) {
                if (zW0) {
                    iVar.t();
                    return h.f15139b.a(j0());
                }
                w2 w2Var = obj2 instanceof w2 ? (w2) obj2 : null;
                if (w2Var != null) {
                    Q0(w2Var, iVar, i11);
                }
                U((iVar.f18602c * ((long) i10)) + ((long) i11));
                return h.f15139b.c(z7.m.f18844a);
            }
            if (iJ1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iJ1 == 4) {
                if (j10 < i0()) {
                    iVar.c();
                }
                return h.f15139b.a(j0());
            }
            if (iJ1 == 5) {
                iVar.c();
            }
            obj = obj3;
        }
    }

    @Override // kotlinx.coroutines.channels.p
    public Object h() {
        i iVarX;
        long j10 = f15095i.get(this);
        long j11 = f15094h.get(this);
        if (v0(j11)) {
            return h.f15139b.a(c0());
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            return h.f15139b.b();
        }
        Object obj = BufferedChannelKt.f15119k;
        i iVar = (i) g0().get(this);
        while (!u0()) {
            long andIncrement = h0().getAndIncrement(this);
            int i10 = BufferedChannelKt.f15110b;
            long j12 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (iVar.f18602c != j12) {
                iVarX = X(j12, iVar);
                if (iVarX == null) {
                    continue;
                }
            } else {
                iVarX = iVar;
            }
            Object objH1 = h1(iVarX, i11, andIncrement, obj);
            if (objH1 == BufferedChannelKt.f15121m) {
                w2 w2Var = obj instanceof w2 ? (w2) obj : null;
                if (w2Var != null) {
                    P0(w2Var, iVarX, i11);
                }
                n1(andIncrement);
                iVarX.t();
                return h.f15139b.b();
            }
            if (objH1 != BufferedChannelKt.f15123o) {
                if (objH1 == BufferedChannelKt.f15122n) {
                    throw new IllegalStateException("unexpected");
                }
                iVarX.c();
                return h.f15139b.c(objH1);
            }
            if (andIncrement < m0()) {
                iVarX.c();
            }
            iVar = iVarX;
        }
        return h.f15139b.a(c0());
    }

    @Override // kotlinx.coroutines.channels.q
    public Object i(Object obj, e8.c cVar) {
        return Z0(this, obj, cVar);
    }

    public final long i0() {
        return f15095i.get(this);
    }

    @Override // kotlinx.coroutines.channels.p
    public f iterator() {
        return new a();
    }

    protected final Throwable j0() {
        Throwable thC0 = c0();
        return thC0 == null ? new ClosedSendChannelException("Channel was closed") : thC0;
    }

    @Override // kotlinx.coroutines.channels.p
    public Object k(e8.c cVar) {
        return R0(this, cVar);
    }

    public final long m0() {
        return f15094h.get(this) & 1152921504606846975L;
    }

    public final void n1(long j10) {
        BufferedChannel bufferedChannel = this;
        if (bufferedChannel.y0()) {
            return;
        }
        while (bufferedChannel.a0() <= j10) {
            bufferedChannel = this;
        }
        int i10 = BufferedChannelKt.f15111c;
        for (int i11 = 0; i11 < i10; i11++) {
            long jA0 = bufferedChannel.a0();
            if (jA0 == (4611686018427387903L & f15097k.get(bufferedChannel)) && jA0 == bufferedChannel.a0()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15097k;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(bufferedChannel);
            if (atomicLongFieldUpdater.compareAndSet(bufferedChannel, j11, BufferedChannelKt.v(j11 & 4611686018427387903L, true))) {
                break;
            } else {
                bufferedChannel = this;
            }
        }
        while (true) {
            long jA1 = bufferedChannel.a0();
            long j12 = f15097k.get(bufferedChannel);
            long j13 = j12 & 4611686018427387903L;
            boolean z10 = (4611686018427387904L & j12) != 0;
            if (jA1 == j13 && jA1 == bufferedChannel.a0()) {
                break;
            }
            if (z10) {
                bufferedChannel = this;
            } else {
                bufferedChannel = this;
                f15097k.compareAndSet(bufferedChannel, j12, BufferedChannelKt.v(j13, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f15097k;
        while (true) {
            long j14 = atomicLongFieldUpdater2.get(bufferedChannel);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(bufferedChannel, j14, BufferedChannelKt.v(j14 & 4611686018427387903L, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            bufferedChannel = this;
        }
    }

    @Override // kotlinx.coroutines.channels.q
    public boolean o(Throwable th) {
        return Q(th, false);
    }

    public final boolean o0() {
        while (true) {
            i iVarX = (i) f15099m.get(this);
            long jI0 = i0();
            if (m0() <= jI0) {
                return false;
            }
            int i10 = BufferedChannelKt.f15110b;
            long j10 = jI0 / ((long) i10);
            if (iVarX.f18602c == j10 || (iVarX = X(j10, iVarX)) != null) {
                iVarX.c();
                if (s0(iVarX, (int) (jI0 % ((long) i10)), jI0)) {
                    return true;
                }
                f15095i.compareAndSet(this, jI0, 1 + jI0);
            } else if (((i) f15099m.get(this)).f18602c < j10) {
                return false;
            }
        }
    }

    @Override // kotlinx.coroutines.channels.p
    public Object r(e8.c cVar) {
        return S0(this, cVar);
    }

    @Override // kotlinx.coroutines.channels.q
    public Object t(Object obj) {
        i iVar;
        if (b1(f15094h.get(this))) {
            return h.f15139b.b();
        }
        Object obj2 = BufferedChannelKt.f15118j;
        i iVar2 = (i) k0().get(this);
        while (true) {
            long andIncrement = l0().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zW0 = w0(andIncrement);
            int i10 = BufferedChannelKt.f15110b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (iVar2.f18602c != j11) {
                i iVarY = Y(j11, iVar2);
                if (iVarY != null) {
                    iVar = iVarY;
                } else if (zW0) {
                    return h.f15139b.a(j0());
                }
            } else {
                iVar = iVar2;
            }
            int iJ1 = j1(iVar, i11, obj, j10, obj2, zW0);
            iVar2 = iVar;
            if (iJ1 == 0) {
                iVar2.c();
                return h.f15139b.c(z7.m.f18844a);
            }
            if (iJ1 == 1) {
                return h.f15139b.c(z7.m.f18844a);
            }
            if (iJ1 == 2) {
                if (zW0) {
                    iVar2.t();
                    return h.f15139b.a(j0());
                }
                w2 w2Var = obj2 instanceof w2 ? (w2) obj2 : null;
                if (w2Var != null) {
                    Q0(w2Var, iVar2, i11);
                }
                iVar2.t();
                return h.f15139b.b();
            }
            if (iJ1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iJ1 == 4) {
                if (j10 < i0()) {
                    iVar2.c();
                }
                return h.f15139b.a(j0());
            }
            if (iJ1 == 5) {
                iVar2.c();
            }
            obj = obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i10 = (int) (f15094h.get(this) >> 60);
        if (i10 == 2) {
            sb.append("closed,");
        } else if (i10 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f15103a + ',');
        sb.append("data=[");
        int i11 = 0;
        boolean z10 = true;
        List listO = kotlin.collections.k.o(f15099m.get(this), f15098l.get(this), f15100n.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((i) obj) != BufferedChannelKt.f15109a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((i) next).f18602c;
            do {
                Object next2 = it.next();
                long j11 = ((i) next2).f18602c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        i iVar = (i) next;
        long jI0 = i0();
        long jM0 = m0();
        loop2: while (true) {
            int i12 = BufferedChannelKt.f15110b;
            int i13 = i11;
            while (i13 < i12) {
                long j12 = (iVar.f18602c * ((long) BufferedChannelKt.f15110b)) + ((long) i13);
                if (j12 >= jM0 && j12 >= jI0) {
                    break loop2;
                }
                Object objB = iVar.B(i13);
                Object objA = iVar.A(i13);
                boolean z11 = z10;
                if (objB instanceof kotlinx.coroutines.l) {
                    string = (j12 >= jI0 || j12 < jM0) ? (j12 >= jM0 || j12 < jI0) ? "cont" : "send" : "receive";
                } else if (objB instanceof o) {
                    string = "receiveCatching";
                } else if (objB instanceof r) {
                    string = "EB(" + objB + ')';
                } else if (kotlin.jvm.internal.j.a(objB, BufferedChannelKt.f15114f) || kotlin.jvm.internal.j.a(objB, BufferedChannelKt.f15115g)) {
                    string = "resuming_sender";
                } else {
                    if (objB != null && !kotlin.jvm.internal.j.a(objB, BufferedChannelKt.f15113e) && !kotlin.jvm.internal.j.a(objB, BufferedChannelKt.f15117i) && !kotlin.jvm.internal.j.a(objB, BufferedChannelKt.f15116h) && !kotlin.jvm.internal.j.a(objB, BufferedChannelKt.f15119k) && !kotlin.jvm.internal.j.a(objB, BufferedChannelKt.f15118j) && !kotlin.jvm.internal.j.a(objB, BufferedChannelKt.z())) {
                        string = objB.toString();
                    }
                    i13++;
                    z10 = z11;
                }
                if (objA != null) {
                    sb.append('(' + string + ',' + objA + "),");
                } else {
                    sb.append(string + ',');
                }
                i13++;
                z10 = z11;
            }
            boolean z12 = z10;
            iVar = (i) iVar.f();
            if (iVar == null) {
                break;
            }
            z10 = z12;
            i11 = 0;
        }
        if (kotlin.text.f.O0(sb) == ',') {
            kotlin.jvm.internal.j.e(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // kotlinx.coroutines.channels.q
    public void u(m8.l lVar) {
        if (androidx.concurrent.futures.a.a(f15102p, this, null, lVar)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15102p;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != BufferedChannelKt.f15125q) {
                if (obj == BufferedChannelKt.f15126r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!androidx.concurrent.futures.a.a(f15102p, this, BufferedChannelKt.f15125q, BufferedChannelKt.f15126r));
        lVar.invoke(c0());
    }

    public boolean u0() {
        return v0(f15094h.get(this));
    }

    @Override // kotlinx.coroutines.channels.q
    public boolean v() {
        return w0(f15094h.get(this));
    }

    protected boolean x0() {
        return false;
    }

    protected void G0() {
    }

    protected void L0() {
    }

    protected void M0() {
    }
}

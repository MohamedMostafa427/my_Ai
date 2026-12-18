package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class n extends v0 implements l, kotlin.coroutines.jvm.internal.c, w2 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15264j = AtomicIntegerFieldUpdater.newUpdater(n.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15265k = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15266l = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e8.c f15267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final kotlin.coroutines.d f15268i;

    public n(e8.c cVar, int i10) {
        super(i10);
        this.f15267h = cVar;
        this.f15268i = cVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = d.f15133a;
    }

    private final String A() {
        Object objZ = z();
        if (objZ instanceof g2) {
            return "Active";
        }
        return objZ instanceof q ? "Cancelled" : "Completed";
    }

    private final a1 F() {
        u1 u1Var = (u1) getContext().a(u1.f15345f);
        if (u1Var == null) {
            return null;
        }
        a1 a1VarI = JobKt__JobKt.i(u1Var, false, new r(this), 1, null);
        androidx.concurrent.futures.a.a(f15266l, this, null, a1VarI);
        return a1VarI;
    }

    private final void G(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15265k;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof d) {
                if (androidx.concurrent.futures.a.a(f15265k, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof k) || (obj2 instanceof x8.x)) {
                K(obj, obj2);
            } else {
                if (obj2 instanceof a0) {
                    a0 a0Var = (a0) obj2;
                    if (!a0Var.c()) {
                        K(obj, obj2);
                    }
                    if (obj2 instanceof q) {
                        Throwable th = a0Var.f15068a;
                        if (obj instanceof k) {
                            n((k) obj, th);
                            return;
                        } else {
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            p((x8.x) obj, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof z) {
                    z zVar = (z) obj2;
                    if (zVar.f15370b != null) {
                        K(obj, obj2);
                    }
                    if (obj instanceof x8.x) {
                        return;
                    }
                    kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    k kVar = (k) obj;
                    if (zVar.c()) {
                        n(kVar, zVar.f15373e);
                        return;
                    } else {
                        if (androidx.concurrent.futures.a.a(f15265k, this, obj2, z.b(zVar, null, kVar, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof x8.x) {
                        return;
                    }
                    kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (androidx.concurrent.futures.a.a(f15265k, this, obj2, new z(obj2, (k) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    private final boolean J() {
        if (!w0.c(this.f15348e)) {
            return false;
        }
        e8.c cVar = this.f15267h;
        kotlin.jvm.internal.k.d(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((x8.h) cVar).q();
    }

    private final void K(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m Q(m8.l lVar, Throwable th, Object obj, kotlin.coroutines.d dVar) {
        lVar.invoke(th);
        return z7.m.f18828a;
    }

    public static /* synthetic */ void S(n nVar, Object obj, int i10, m8.q qVar, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i11 & 4) != 0) {
            qVar = null;
        }
        nVar.R(obj, i10, qVar);
    }

    private final Object T(g2 g2Var, Object obj, int i10, m8.q qVar, Object obj2) {
        if (obj instanceof a0) {
            return obj;
        }
        if ((w0.b(i10) || obj2 != null) && !(qVar == null && !(g2Var instanceof k) && obj2 == null)) {
            return new z(obj, g2Var instanceof k ? (k) g2Var : null, qVar, obj2, null, 16, null);
        }
        return obj;
    }

    private final boolean U() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15264j;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f15264j.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
        return true;
    }

    private final x8.a0 V(Object obj, Object obj2, m8.q qVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15265k;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof g2)) {
                Object obj4 = obj2;
                if ((obj3 instanceof z) && obj4 != null && ((z) obj3).f15372d == obj4) {
                    return o.f15269a;
                }
                return null;
            }
            Object obj5 = obj;
            Object obj6 = obj2;
            m8.q qVar2 = qVar;
            if (androidx.concurrent.futures.a.a(f15265k, this, obj3, T((g2) obj3, obj5, this.f15348e, qVar2, obj6))) {
                t();
                return o.f15269a;
            }
            obj = obj5;
            qVar = qVar2;
            obj2 = obj6;
        }
    }

    private final boolean W() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15264j;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f15264j.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    private final Void k(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void p(x8.x xVar, Throwable th) {
        int i10 = f15264j.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            xVar.s(i10, th, getContext());
        } catch (Throwable th2) {
            j0.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean q(Throwable th) {
        if (!J()) {
            return false;
        }
        e8.c cVar = this.f15267h;
        kotlin.jvm.internal.k.d(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((x8.h) cVar).r(th);
    }

    private final void t() {
        if (J()) {
            return;
        }
        r();
    }

    private final void u(int i10) {
        if (U()) {
            return;
        }
        w0.a(this, i10);
    }

    private final a1 x() {
        return (a1) f15266l.get(this);
    }

    public void E() {
        a1 a1VarF = F();
        if (a1VarF != null && I()) {
            a1VarF.d();
            f15266l.set(this, f2.f15153a);
        }
    }

    public final void H(k kVar) {
        G(kVar);
    }

    public boolean I() {
        return !(z() instanceof g2);
    }

    protected String L() {
        return "CancellableContinuation";
    }

    public final void M(Throwable th) {
        if (q(th)) {
            return;
        }
        s(th);
        t();
    }

    public final void N() {
        Throwable thU;
        e8.c cVar = this.f15267h;
        x8.h hVar = cVar instanceof x8.h ? (x8.h) cVar : null;
        if (hVar == null || (thU = hVar.u(this)) == null) {
            return;
        }
        r();
        s(thU);
    }

    public final boolean O() {
        Object obj = f15265k.get(this);
        if ((obj instanceof z) && ((z) obj).f15372d != null) {
            r();
            return false;
        }
        f15264j.set(this, 536870911);
        f15265k.set(this, d.f15133a);
        return true;
    }

    public void P(Object obj, final m8.l lVar) {
        R(obj, this.f15348e, lVar != null ? new m8.q() { // from class: kotlinx.coroutines.m
            @Override // m8.q
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return n.Q(lVar, (Throwable) obj2, obj3, (kotlin.coroutines.d) obj4);
            }
        } : null);
    }

    public final void R(Object obj, int i10, m8.q qVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15265k;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof g2)) {
                Object obj3 = obj;
                m8.q qVar2 = qVar;
                if (obj2 instanceof q) {
                    q qVar3 = (q) obj2;
                    if (qVar3.e()) {
                        if (qVar2 != null) {
                            o(qVar2, qVar3.f15068a, obj3);
                            return;
                        }
                        return;
                    }
                }
                k(obj3);
                throw new KotlinNothingValueException();
            }
            Object obj4 = obj;
            int i11 = i10;
            m8.q qVar4 = qVar;
            if (androidx.concurrent.futures.a.a(f15265k, this, obj2, T((g2) obj2, obj4, i11, qVar4, null))) {
                t();
                u(i11);
                return;
            } else {
                obj = obj4;
                i10 = i11;
                qVar = qVar4;
            }
        }
    }

    @Override // kotlinx.coroutines.v0
    public void a(Object obj, Throwable th) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15265k;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof g2) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof a0) {
                return;
            }
            if (obj2 instanceof z) {
                z zVar = (z) obj2;
                if (zVar.c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th3 = th;
                th2 = th3;
                if (androidx.concurrent.futures.a.a(f15265k, this, obj2, z.b(zVar, null, null, null, null, th3, 15, null))) {
                    zVar.d(this, th2);
                    return;
                }
            } else {
                th2 = th;
                if (androidx.concurrent.futures.a.a(f15265k, this, obj2, new z(obj2, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            th = th2;
        }
    }

    @Override // kotlinx.coroutines.w2
    public void b(x8.x xVar, int i10) {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15264j;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        G(xVar);
    }

    @Override // kotlinx.coroutines.l
    public Object c(Object obj, Object obj2, m8.q qVar) {
        return V(obj, obj2, qVar);
    }

    @Override // kotlinx.coroutines.v0
    public final e8.c d() {
        return this.f15267h;
    }

    @Override // kotlinx.coroutines.v0
    public Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    @Override // kotlinx.coroutines.v0
    public Object f(Object obj) {
        return obj instanceof z ? ((z) obj).f15369a : obj;
    }

    @Override // kotlinx.coroutines.l
    public void g(Object obj, m8.q qVar) {
        R(obj, this.f15348e, qVar);
    }

    @Override // kotlin.coroutines.jvm.internal.c
    public kotlin.coroutines.jvm.internal.c getCallerFrame() {
        e8.c cVar = this.f15267h;
        if (cVar instanceof kotlin.coroutines.jvm.internal.c) {
            return (kotlin.coroutines.jvm.internal.c) cVar;
        }
        return null;
    }

    @Override // e8.c
    public kotlin.coroutines.d getContext() {
        return this.f15268i;
    }

    @Override // kotlinx.coroutines.v0
    public Object i() {
        return z();
    }

    @Override // kotlinx.coroutines.l
    public void l(m8.l lVar) {
        p.c(this, new k.a(lVar));
    }

    @Override // kotlinx.coroutines.l
    public void m(h0 h0Var, Object obj) {
        e8.c cVar = this.f15267h;
        x8.h hVar = cVar instanceof x8.h ? (x8.h) cVar : null;
        S(this, obj, (hVar != null ? hVar.f18540h : null) == h0Var ? 4 : this.f15348e, null, 4, null);
    }

    public final void n(k kVar, Throwable th) {
        try {
            kVar.a(th);
        } catch (Throwable th2) {
            j0.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void o(m8.q qVar, Throwable th, Object obj) {
        try {
            qVar.invoke(th, obj, getContext());
        } catch (Throwable th2) {
            j0.a(getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void r() {
        a1 a1VarX = x();
        if (a1VarX == null) {
            return;
        }
        a1VarX.d();
        f15266l.set(this, f2.f15153a);
    }

    @Override // e8.c
    public void resumeWith(Object obj) {
        S(this, b0.c(obj, this), this.f15348e, null, 4, null);
    }

    @Override // kotlinx.coroutines.l
    public boolean s(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15265k;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof g2)) {
                return false;
            }
        } while (!androidx.concurrent.futures.a.a(f15265k, this, obj, new q(this, th, (obj instanceof k) || (obj instanceof x8.x))));
        g2 g2Var = (g2) obj;
        if (g2Var instanceof k) {
            n((k) obj, th);
        } else if (g2Var instanceof x8.x) {
            p((x8.x) obj, th);
        }
        t();
        u(this.f15348e);
        return true;
    }

    public String toString() {
        return L() + '(' + n0.c(this.f15267h) + "){" + A() + "}@" + n0.b(this);
    }

    public Throwable v(u1 u1Var) {
        return u1Var.p();
    }

    @Override // kotlinx.coroutines.l
    public void w(Object obj) {
        u(this.f15348e);
    }

    public final Object y() {
        u1 u1Var;
        boolean zJ = J();
        if (W()) {
            if (x() == null) {
                F();
            }
            if (zJ) {
                N();
            }
            return kotlin.coroutines.intrinsics.a.f();
        }
        if (zJ) {
            N();
        }
        Object objZ = z();
        if (objZ instanceof a0) {
            throw ((a0) objZ).f15068a;
        }
        if (!w0.b(this.f15348e) || (u1Var = (u1) getContext().a(u1.f15345f)) == null || u1Var.b()) {
            return f(objZ);
        }
        CancellationException cancellationExceptionP = u1Var.p();
        a(objZ, cancellationExceptionP);
        throw cancellationExceptionP;
    }

    public final Object z() {
        return f15265k.get(this);
    }
}

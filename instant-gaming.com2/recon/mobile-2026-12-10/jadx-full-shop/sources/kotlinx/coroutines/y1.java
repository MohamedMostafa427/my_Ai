package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class y1 implements u1, u, h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15374a = AtomicReferenceFieldUpdater.newUpdater(y1.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15375c = AtomicReferenceFieldUpdater.newUpdater(y1.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a extends n {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final y1 f15376m;

        public a(e8.c cVar, y1 y1Var) {
            super(cVar, 1);
            this.f15376m = y1Var;
        }

        @Override // kotlinx.coroutines.n
        protected String L() {
            return "AwaitContinuation";
        }

        @Override // kotlinx.coroutines.n
        public Throwable v(u1 u1Var) {
            Throwable thF;
            Object objG0 = this.f15376m.g0();
            if (!(objG0 instanceof c) || (thF = ((c) objG0).f()) == null) {
                return objG0 instanceof a0 ? ((a0) objG0).f15084a : u1Var.p();
            }
            return thF;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b extends x1 {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final y1 f15377i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final c f15378j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final t f15379k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final Object f15380l;

        public b(y1 y1Var, c cVar, t tVar, Object obj) {
            this.f15377i = y1Var;
            this.f15378j = cVar;
            this.f15379k = tVar;
            this.f15380l = obj;
        }

        @Override // kotlinx.coroutines.x1
        public boolean w() {
            return false;
        }

        @Override // kotlinx.coroutines.x1
        public void x(Throwable th) {
            this.f15377i.Q(this.f15378j, this.f15379k, this.f15380l);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c implements q1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f15381c = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f15382e = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f15383h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d2 f15384a;

        public c(d2 d2Var, boolean z10, Throwable th) {
            this.f15384a = d2Var;
            this._isCompleting$volatile = z10 ? 1 : 0;
            this._rootCause$volatile = th;
        }

        private final ArrayList d() {
            return new ArrayList(4);
        }

        private final Object e() {
            return f15383h.get(this);
        }

        private final void o(Object obj) {
            f15383h.set(this, obj);
        }

        public final void a(Throwable th) {
            Throwable thF = f();
            if (thF == null) {
                p(th);
                return;
            }
            if (th == thF) {
                return;
            }
            Object objE = e();
            if (objE == null) {
                o(th);
                return;
            }
            if (objE instanceof Throwable) {
                if (th == objE) {
                    return;
                }
                ArrayList arrayListD = d();
                arrayListD.add(objE);
                arrayListD.add(th);
                o(arrayListD);
                return;
            }
            if (objE instanceof ArrayList) {
                ((ArrayList) objE).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objE).toString());
        }

        @Override // kotlinx.coroutines.q1
        public boolean b() {
            return f() == null;
        }

        @Override // kotlinx.coroutines.q1
        public d2 c() {
            return this.f15384a;
        }

        public final Throwable f() {
            return (Throwable) f15382e.get(this);
        }

        public final boolean j() {
            return f() != null;
        }

        public final boolean k() {
            return f15381c.get(this) == 1;
        }

        public final boolean l() {
            return e() == z1.f15395e;
        }

        public final List m(Throwable th) {
            ArrayList arrayListD;
            Object objE = e();
            if (objE == null) {
                arrayListD = d();
            } else if (objE instanceof Throwable) {
                ArrayList arrayListD2 = d();
                arrayListD2.add(objE);
                arrayListD = arrayListD2;
            } else {
                if (!(objE instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objE).toString());
                }
                arrayListD = (ArrayList) objE;
            }
            Throwable thF = f();
            if (thF != null) {
                arrayListD.add(0, thF);
            }
            if (th != null && !kotlin.jvm.internal.j.a(th, thF)) {
                arrayListD.add(th);
            }
            o(z1.f15395e);
            return arrayListD;
        }

        public final void n(boolean z10) {
            f15381c.set(this, z10 ? 1 : 0);
        }

        public final void p(Throwable th) {
            f15382e.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + j() + ", completing=" + k() + ", rootCause=" + f() + ", exceptions=" + e() + ", list=" + c() + ']';
        }
    }

    public y1(boolean z10) {
        this._state$volatile = z10 ? z1.f15397g : z1.f15396f;
    }

    private final void C(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                z7.a.a(th, th2);
            }
        }
    }

    private final void D0(d1 d1Var) {
        d2 d2Var = new d2();
        Object p1Var = d2Var;
        if (!d1Var.b()) {
            p1Var = new p1(d2Var);
        }
        androidx.concurrent.futures.a.a(f15374a, this, d1Var, p1Var);
    }

    private final void E0(x1 x1Var) {
        x1Var.g(new d2());
        androidx.concurrent.futures.a.a(f15374a, this, x1Var, x1Var.m());
    }

    private final Object H(e8.c cVar) {
        a aVar = new a(kotlin.coroutines.intrinsics.a.d(cVar), this);
        aVar.E();
        p.a(aVar, JobKt__JobKt.i(this, false, new i2(aVar), 1, null));
        Object objY = aVar.y();
        if (objY == kotlin.coroutines.intrinsics.a.f()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objY;
    }

    private final int H0(Object obj) {
        if (obj instanceof d1) {
            if (((d1) obj).b()) {
                return 0;
            }
            if (!androidx.concurrent.futures.a.a(f15374a, this, obj, z1.f15397g)) {
                return -1;
            }
            C0();
            return 1;
        }
        if (!(obj instanceof p1)) {
            return 0;
        }
        if (!androidx.concurrent.futures.a.a(f15374a, this, obj, ((p1) obj).c())) {
            return -1;
        }
        C0();
        return 1;
    }

    private final String I0(Object obj) {
        if (!(obj instanceof c)) {
            if (obj instanceof q1) {
                return ((q1) obj).b() ? "Active" : "New";
            }
            return obj instanceof a0 ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        if (cVar.j()) {
            return "Cancelling";
        }
        return cVar.k() ? "Completing" : "Active";
    }

    public static /* synthetic */ CancellationException K0(y1 y1Var, Throwable th, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return y1Var.J0(th, str);
    }

    private final Object L(Object obj) {
        Object objO0;
        do {
            Object objG0 = g0();
            if (!(objG0 instanceof q1) || ((objG0 instanceof c) && ((c) objG0).k())) {
                return z1.f15391a;
            }
            objO0 = O0(objG0, new a0(R(obj), false, 2, null));
        } while (objO0 == z1.f15393c);
        return objO0;
    }

    private final boolean M(Throwable th) {
        if (p0()) {
            return true;
        }
        boolean z10 = th instanceof CancellationException;
        s sVarE0 = e0();
        if (sVarE0 == null || sVarE0 == f2.f15169a) {
            return z10;
        }
        return sVarE0.a(th) || z10;
    }

    private final boolean M0(q1 q1Var, Object obj) throws Throwable {
        if (!androidx.concurrent.futures.a.a(f15374a, this, q1Var, z1.g(obj))) {
            return false;
        }
        A0(null);
        B0(obj);
        P(q1Var, obj);
        return true;
    }

    private final boolean N0(q1 q1Var, Throwable th) throws Throwable {
        d2 d2VarA0 = a0(q1Var);
        if (d2VarA0 == null) {
            return false;
        }
        if (!androidx.concurrent.futures.a.a(f15374a, this, q1Var, new c(d2VarA0, false, th))) {
            return false;
        }
        y0(d2VarA0, th);
        return true;
    }

    private final Object O0(Object obj, Object obj2) {
        if (!(obj instanceof q1)) {
            return z1.f15391a;
        }
        if ((!(obj instanceof d1) && !(obj instanceof x1)) || (obj instanceof t) || (obj2 instanceof a0)) {
            return P0((q1) obj, obj2);
        }
        return M0((q1) obj, obj2) ? obj2 : z1.f15393c;
    }

    private final void P(q1 q1Var, Object obj) throws Throwable {
        s sVarE0 = e0();
        if (sVarE0 != null) {
            sVarE0.d();
            G0(f2.f15169a);
        }
        a0 a0Var = obj instanceof a0 ? (a0) obj : null;
        Throwable th = a0Var != null ? a0Var.f15084a : null;
        if (!(q1Var instanceof x1)) {
            d2 d2VarC = q1Var.c();
            if (d2VarC != null) {
                z0(d2VarC, th);
                return;
            }
            return;
        }
        try {
            ((x1) q1Var).x(th);
        } catch (Throwable th2) {
            m0(new CompletionHandlerException("Exception in completion handler " + q1Var + " for " + this, th2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    private final Object P0(q1 q1Var, Object obj) throws Throwable {
        d2 d2VarA0 = a0(q1Var);
        if (d2VarA0 == null) {
            return z1.f15393c;
        }
        c cVar = q1Var instanceof c ? (c) q1Var : null;
        if (cVar == null) {
            cVar = new c(d2VarA0, false, null);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        synchronized (cVar) {
            if (cVar.k()) {
                return z1.f15391a;
            }
            cVar.n(true);
            if (cVar != q1Var && !androidx.concurrent.futures.a.a(f15374a, this, q1Var, cVar)) {
                return z1.f15393c;
            }
            boolean zJ = cVar.j();
            a0 a0Var = obj instanceof a0 ? (a0) obj : null;
            if (a0Var != null) {
                cVar.a(a0Var.f15084a);
            }
            ?? F = zJ ? 0 : cVar.f();
            ref$ObjectRef.element = F;
            z7.m mVar = z7.m.f18844a;
            if (F != 0) {
                y0(d2VarA0, F);
            }
            t tVarX0 = x0(d2VarA0);
            if (tVarX0 != null && Q0(cVar, tVarX0, obj)) {
                return z1.f15392b;
            }
            d2VarA0.h(2);
            t tVarX1 = x0(d2VarA0);
            return (tVarX1 == null || !Q0(cVar, tVarX1, obj)) ? S(cVar, obj) : z1.f15392b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(c cVar, t tVar, Object obj) {
        t tVarX0 = x0(tVar);
        if (tVarX0 == null || !Q0(cVar, tVarX0, obj)) {
            cVar.c().h(2);
            t tVarX1 = x0(tVar);
            if (tVarX1 == null || !Q0(cVar, tVarX1, obj)) {
                D(S(cVar, obj));
            }
        }
    }

    private final boolean Q0(c cVar, t tVar, Object obj) {
        while (w1.h(tVar.f15357i, false, new b(this, cVar, tVar, obj)) == f2.f15169a) {
            tVar = x0(tVar);
            if (tVar == null) {
                return false;
            }
        }
        return true;
    }

    private final Throwable R(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(N(), null, this) : th;
        }
        kotlin.jvm.internal.j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((h2) obj).f0();
    }

    private final Object S(c cVar, Object obj) throws Throwable {
        boolean zJ;
        Throwable thW;
        a0 a0Var = obj instanceof a0 ? (a0) obj : null;
        Throwable th = a0Var != null ? a0Var.f15084a : null;
        synchronized (cVar) {
            zJ = cVar.j();
            List listM = cVar.m(th);
            thW = W(cVar, listM);
            if (thW != null) {
                C(thW, listM);
            }
        }
        if (thW != null && thW != th) {
            obj = new a0(thW, false, 2, null);
        }
        if (thW != null && (M(thW) || l0(thW))) {
            kotlin.jvm.internal.j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((a0) obj).c();
        }
        if (!zJ) {
            A0(thW);
        }
        B0(obj);
        androidx.concurrent.futures.a.a(f15374a, this, cVar, z1.g(obj));
        P(cVar, obj);
        return obj;
    }

    private final Throwable U(Object obj) {
        a0 a0Var = obj instanceof a0 ? (a0) obj : null;
        if (a0Var != null) {
            return a0Var.f15084a;
        }
        return null;
    }

    private final Throwable W(c cVar, List list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.j()) {
                return new JobCancellationException(N(), null, this);
            }
            return null;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) list.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            for (Object obj2 : list) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final d2 a0(q1 q1Var) {
        d2 d2VarC = q1Var.c();
        if (d2VarC != null) {
            return d2VarC;
        }
        if (q1Var instanceof d1) {
            return new d2();
        }
        if (q1Var instanceof x1) {
            E0((x1) q1Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + q1Var).toString());
    }

    private final Object r0(Object obj) throws Throwable {
        Throwable thR = null;
        while (true) {
            Object objG0 = g0();
            if (objG0 instanceof c) {
                synchronized (objG0) {
                    if (((c) objG0).l()) {
                        return z1.f15394d;
                    }
                    boolean zJ = ((c) objG0).j();
                    if (obj != null || !zJ) {
                        if (thR == null) {
                            thR = R(obj);
                        }
                        ((c) objG0).a(thR);
                    }
                    Throwable thF = zJ ? null : ((c) objG0).f();
                    if (thF != null) {
                        y0(((c) objG0).c(), thF);
                    }
                    return z1.f15391a;
                }
            }
            if (!(objG0 instanceof q1)) {
                return z1.f15394d;
            }
            if (thR == null) {
                thR = R(obj);
            }
            q1 q1Var = (q1) objG0;
            if (!q1Var.b()) {
                Object objO0 = O0(objG0, new a0(thR, false, 2, null));
                if (objO0 == z1.f15391a) {
                    throw new IllegalStateException(("Cannot happen in " + objG0).toString());
                }
                if (objO0 != z1.f15393c) {
                    return objO0;
                }
            } else if (N0(q1Var, thR)) {
                return z1.f15391a;
            }
        }
    }

    private final t x0(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.r()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.n();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.m();
            if (!lockFreeLinkedListNode.r()) {
                if (lockFreeLinkedListNode instanceof t) {
                    return (t) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof d2) {
                    return null;
                }
            }
        }
    }

    private final void y0(d2 d2Var, Throwable th) throws Throwable {
        A0(th);
        d2Var.h(4);
        Object objL = d2Var.l();
        kotlin.jvm.internal.j.d(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeM = (LockFreeLinkedListNode) objL; !kotlin.jvm.internal.j.a(lockFreeLinkedListNodeM, d2Var); lockFreeLinkedListNodeM = lockFreeLinkedListNodeM.m()) {
            if ((lockFreeLinkedListNodeM instanceof x1) && ((x1) lockFreeLinkedListNodeM).w()) {
                try {
                    ((x1) lockFreeLinkedListNodeM).x(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        z7.a.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + lockFreeLinkedListNodeM + " for " + this, th2);
                        z7.m mVar = z7.m.f18844a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            m0(completionHandlerException);
        }
        M(th);
    }

    private final void z0(d2 d2Var, Throwable th) throws Throwable {
        d2Var.h(1);
        Object objL = d2Var.l();
        kotlin.jvm.internal.j.d(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeM = (LockFreeLinkedListNode) objL; !kotlin.jvm.internal.j.a(lockFreeLinkedListNodeM, d2Var); lockFreeLinkedListNodeM = lockFreeLinkedListNodeM.m()) {
            if (lockFreeLinkedListNodeM instanceof x1) {
                try {
                    ((x1) lockFreeLinkedListNodeM).x(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        z7.a.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + lockFreeLinkedListNodeM + " for " + this, th2);
                        z7.m mVar = z7.m.f18844a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            m0(completionHandlerException);
        }
    }

    public final void F0(x1 x1Var) {
        Object objG0;
        do {
            objG0 = g0();
            if (!(objG0 instanceof x1)) {
                if (!(objG0 instanceof q1) || ((q1) objG0).c() == null) {
                    return;
                }
                x1Var.s();
                return;
            }
            if (objG0 != x1Var) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(f15374a, this, objG0, z1.f15397g));
    }

    protected final Object G(e8.c cVar) throws Throwable {
        Object objG0;
        do {
            objG0 = g0();
            if (!(objG0 instanceof q1)) {
                if (objG0 instanceof a0) {
                    throw ((a0) objG0).f15084a;
                }
                return z1.h(objG0);
            }
        } while (H0(objG0) < 0);
        return H(cVar);
    }

    public final void G0(s sVar) {
        f15375c.set(this, sVar);
    }

    public final boolean I(Throwable th) {
        return J(th);
    }

    public final boolean J(Object obj) throws Throwable {
        Object objR0 = z1.f15391a;
        if (Y() && (objR0 = L(obj)) == z1.f15392b) {
            return true;
        }
        if (objR0 == z1.f15391a) {
            objR0 = r0(obj);
        }
        if (objR0 == z1.f15391a || objR0 == z1.f15392b) {
            return true;
        }
        if (objR0 == z1.f15394d) {
            return false;
        }
        D(objR0);
        return true;
    }

    protected final CancellationException J0(Throwable th, String str) {
        CancellationException jobCancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = N();
            }
            jobCancellationException = new JobCancellationException(str, th, this);
        }
        return jobCancellationException;
    }

    public void K(Throwable th) throws Throwable {
        J(th);
    }

    public final String L0() {
        return w0() + '{' + I0(g0()) + '}';
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String N() {
        return "Job was cancelled";
    }

    public boolean O(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return J(th) && X();
    }

    public final Object T() throws Throwable {
        Object objG0 = g0();
        if (objG0 instanceof q1) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objG0 instanceof a0) {
            throw ((a0) objG0).f15084a;
        }
        return z1.h(objG0);
    }

    public boolean X() {
        return true;
    }

    public boolean Y() {
        return false;
    }

    @Override // kotlin.coroutines.d.b, kotlin.coroutines.d
    public kotlin.coroutines.d.b a(kotlin.coroutines.d.c cVar) {
        return u1.a.c(this, cVar);
    }

    @Override // kotlinx.coroutines.u1
    public boolean b() {
        Object objG0 = g0();
        return (objG0 instanceof q1) && ((q1) objG0).b();
    }

    public u1 b0() {
        s sVarE0 = e0();
        if (sVarE0 != null) {
            return sVarE0.getParent();
        }
        return null;
    }

    @Override // kotlinx.coroutines.u1, kotlinx.coroutines.channels.p
    public void d(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(N(), null, this);
        }
        K(cancellationException);
    }

    public final s e0() {
        return (s) f15375c.get(this);
    }

    @Override // kotlin.coroutines.d
    public kotlin.coroutines.d f(kotlin.coroutines.d dVar) {
        return u1.a.e(this, dVar);
    }

    @Override // kotlinx.coroutines.h2
    public CancellationException f0() {
        Throwable thF;
        Object objG0 = g0();
        if (objG0 instanceof c) {
            thF = ((c) objG0).f();
        } else if (objG0 instanceof a0) {
            thF = ((a0) objG0).f15084a;
        } else {
            if (objG0 instanceof q1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objG0).toString());
            }
            thF = null;
        }
        CancellationException cancellationException = thF instanceof CancellationException ? (CancellationException) thF : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new JobCancellationException("Parent job is " + I0(objG0), thF, this);
    }

    public final Object g0() {
        return f15374a.get(this);
    }

    @Override // kotlin.coroutines.d.b
    public final kotlin.coroutines.d.c getKey() {
        return u1.f15361f;
    }

    @Override // kotlinx.coroutines.u1
    public final boolean i0() {
        return !(g0() instanceof q1);
    }

    @Override // kotlinx.coroutines.u1
    public final boolean isCancelled() {
        Object objG0 = g0();
        if (objG0 instanceof a0) {
            return true;
        }
        return (objG0 instanceof c) && ((c) objG0).j();
    }

    @Override // kotlin.coroutines.d
    public Object j0(Object obj, m8.p pVar) {
        return u1.a.b(this, obj, pVar);
    }

    protected boolean l0(Throwable th) {
        return false;
    }

    @Override // kotlinx.coroutines.u1
    public final a1 n(m8.l lVar) {
        return o0(true, new t1(lVar));
    }

    protected final void n0(u1 u1Var) {
        if (u1Var == null) {
            G0(f2.f15169a);
            return;
        }
        u1Var.start();
        s sVarU0 = u1Var.u0(this);
        G0(sVarU0);
        if (i0()) {
            sVarU0.d();
            G0(f2.f15169a);
        }
    }

    public final a1 o0(boolean z10, x1 x1Var) {
        boolean z11;
        boolean zE;
        x1Var.y(this);
        while (true) {
            Object objG0 = g0();
            z11 = true;
            if (!(objG0 instanceof d1)) {
                if (!(objG0 instanceof q1)) {
                    z11 = false;
                    break;
                }
                q1 q1Var = (q1) objG0;
                d2 d2VarC = q1Var.c();
                if (d2VarC == null) {
                    kotlin.jvm.internal.j.d(objG0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    E0((x1) objG0);
                } else {
                    if (x1Var.w()) {
                        c cVar = q1Var instanceof c ? (c) q1Var : null;
                        Throwable thF = cVar != null ? cVar.f() : null;
                        if (thF != null) {
                            if (z10) {
                                x1Var.x(thF);
                            }
                            return f2.f15169a;
                        }
                        zE = d2VarC.e(x1Var, 5);
                    } else {
                        zE = d2VarC.e(x1Var, 1);
                    }
                    if (zE) {
                        break;
                    }
                }
            } else {
                d1 d1Var = (d1) objG0;
                if (!d1Var.b()) {
                    D0(d1Var);
                } else if (androidx.concurrent.futures.a.a(f15374a, this, objG0, x1Var)) {
                    break;
                }
            }
        }
        if (z11) {
            return x1Var;
        }
        if (z10) {
            Object objG1 = g0();
            a0 a0Var = objG1 instanceof a0 ? (a0) objG1 : null;
            x1Var.x(a0Var != null ? a0Var.f15084a : null);
        }
        return f2.f15169a;
    }

    @Override // kotlinx.coroutines.u1
    public final CancellationException p() {
        Object objG0 = g0();
        if (!(objG0 instanceof c)) {
            if (objG0 instanceof q1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objG0 instanceof a0) {
                return K0(this, ((a0) objG0).f15084a, null, 1, null);
            }
            return new JobCancellationException(n0.a(this) + " has completed normally", null, this);
        }
        Throwable thF = ((c) objG0).f();
        if (thF != null) {
            CancellationException cancellationExceptionJ0 = J0(thF, n0.a(this) + " is cancelling");
            if (cancellationExceptionJ0 != null) {
                return cancellationExceptionJ0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    protected boolean p0() {
        return false;
    }

    @Override // kotlinx.coroutines.u1
    public final boolean start() {
        int iH0;
        do {
            iH0 = H0(g0());
            if (iH0 == 0) {
                return false;
            }
        } while (iH0 != 1);
        return true;
    }

    public final boolean t0(Object obj) {
        Object objO0;
        do {
            objO0 = O0(g0(), obj);
            if (objO0 == z1.f15391a) {
                return false;
            }
            if (objO0 == z1.f15392b) {
                return true;
            }
        } while (objO0 == z1.f15393c);
        D(objO0);
        return true;
    }

    public String toString() {
        return L0() + '@' + n0.b(this);
    }

    @Override // kotlinx.coroutines.u1
    public final s u0(u uVar) {
        t tVar = new t(uVar);
        tVar.y(this);
        while (true) {
            Object objG0 = g0();
            if (objG0 instanceof d1) {
                d1 d1Var = (d1) objG0;
                if (!d1Var.b()) {
                    D0(d1Var);
                } else if (androidx.concurrent.futures.a.a(f15374a, this, objG0, tVar)) {
                    return tVar;
                }
            } else {
                Throwable thF = null;
                if (!(objG0 instanceof q1)) {
                    Object objG1 = g0();
                    a0 a0Var = objG1 instanceof a0 ? (a0) objG1 : null;
                    tVar.x(a0Var != null ? a0Var.f15084a : null);
                    return f2.f15169a;
                }
                d2 d2VarC = ((q1) objG0).c();
                if (d2VarC != null) {
                    if (!d2VarC.e(tVar, 7)) {
                        boolean zE = d2VarC.e(tVar, 3);
                        Object objG2 = g0();
                        if (objG2 instanceof c) {
                            thF = ((c) objG2).f();
                        } else {
                            a0 a0Var2 = objG2 instanceof a0 ? (a0) objG2 : null;
                            if (a0Var2 != null) {
                                thF = a0Var2.f15084a;
                            }
                        }
                        tVar.x(thF);
                        if (!zE) {
                            return f2.f15169a;
                        }
                    }
                    return tVar;
                }
                kotlin.jvm.internal.j.d(objG0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                E0((x1) objG0);
            }
        }
    }

    public final Object v0(Object obj) {
        Object objO0;
        do {
            objO0 = O0(g0(), obj);
            if (objO0 == z1.f15391a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, U(obj));
            }
        } while (objO0 == z1.f15393c);
        return objO0;
    }

    public String w0() {
        return n0.a(this);
    }

    @Override // kotlinx.coroutines.u
    public final void x(h2 h2Var) throws Throwable {
        J(h2Var);
    }

    @Override // kotlin.coroutines.d
    public kotlin.coroutines.d y(kotlin.coroutines.d.c cVar) {
        return u1.a.d(this, cVar);
    }

    @Override // kotlinx.coroutines.u1
    public final a1 z(boolean z10, boolean z11, m8.l lVar) {
        return o0(z11, z10 ? new s1(lVar) : new t1(lVar));
    }

    protected void C0() {
    }

    protected void A0(Throwable th) {
    }

    protected void B0(Object obj) {
    }

    protected void D(Object obj) {
    }

    public void m0(Throwable th) throws Throwable {
        throw th;
    }
}

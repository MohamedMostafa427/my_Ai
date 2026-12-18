package x8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends v0 implements kotlin.coroutines.jvm.internal.c, e8.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f18555l = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.h0 f18556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e8.c f18557i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f18558j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f18559k;

    public h(kotlinx.coroutines.h0 h0Var, e8.c cVar) {
        super(-1);
        this.f18556h = h0Var;
        this.f18557i = cVar;
        this.f18558j = i.f18564a;
        this.f18559k = h0.g(getContext());
    }

    private final kotlinx.coroutines.n o() {
        Object obj = f18555l.get(this);
        if (obj instanceof kotlinx.coroutines.n) {
            return (kotlinx.coroutines.n) obj;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.c
    public kotlin.coroutines.jvm.internal.c getCallerFrame() {
        e8.c cVar = this.f18557i;
        if (cVar instanceof kotlin.coroutines.jvm.internal.c) {
            return (kotlin.coroutines.jvm.internal.c) cVar;
        }
        return null;
    }

    @Override // e8.c
    public kotlin.coroutines.d getContext() {
        return this.f18557i.getContext();
    }

    @Override // kotlinx.coroutines.v0
    public Object i() {
        Object obj = this.f18558j;
        this.f18558j = i.f18564a;
        return obj;
    }

    public final void j() {
        while (f18555l.get(this) == i.f18565b) {
        }
    }

    public final kotlinx.coroutines.n k() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18555l;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f18555l.set(this, i.f18565b);
                return null;
            }
            if (obj instanceof kotlinx.coroutines.n) {
                if (androidx.concurrent.futures.a.a(f18555l, this, obj, i.f18565b)) {
                    return (kotlinx.coroutines.n) obj;
                }
            } else if (obj != i.f18565b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void n(kotlin.coroutines.d dVar, Object obj) {
        this.f18558j = obj;
        this.f15364e = 1;
        this.f18556h.y0(dVar, this);
    }

    public final boolean q() {
        return f18555l.get(this) != null;
    }

    public final boolean r(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18555l;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            a0 a0Var = i.f18565b;
            if (kotlin.jvm.internal.j.a(obj, a0Var)) {
                if (androidx.concurrent.futures.a.a(f18555l, this, a0Var, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.concurrent.futures.a.a(f18555l, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    @Override // e8.c
    public void resumeWith(Object obj) {
        Object objB = kotlinx.coroutines.b0.b(obj);
        if (i.d(this.f18556h, getContext())) {
            this.f18558j = objB;
            this.f15364e = 0;
            i.c(this.f18556h, getContext(), this);
            return;
        }
        e1 e1VarB = p2.f15292a.b();
        if (e1VarB.Q0()) {
            this.f18558j = objB;
            this.f15364e = 0;
            e1VarB.M0(this);
            return;
        }
        e1VarB.O0(true);
        try {
            kotlin.coroutines.d context = getContext();
            Object objI = h0.i(context, this.f18559k);
            try {
                this.f18557i.resumeWith(obj);
                z7.m mVar = z7.m.f18844a;
                h0.f(context, objI);
                while (e1VarB.T0()) {
                }
            } catch (Throwable th) {
                h0.f(context, objI);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                h(th2);
            } finally {
                e1VarB.J0(true);
            }
        }
    }

    public final void t() {
        j();
        kotlinx.coroutines.n nVarO = o();
        if (nVarO != null) {
            nVarO.r();
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f18556h + ", " + kotlinx.coroutines.n0.c(this.f18557i) + ']';
    }

    public final Throwable u(kotlinx.coroutines.l lVar) {
        a0 a0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18555l;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            a0Var = i.f18565b;
            if (obj != a0Var) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.a.a(f18555l, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.a.a(f18555l, this, a0Var, lVar));
        return null;
    }

    @Override // kotlinx.coroutines.v0
    public e8.c d() {
        return this;
    }
}

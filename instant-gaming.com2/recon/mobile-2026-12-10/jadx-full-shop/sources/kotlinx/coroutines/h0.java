package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 extends kotlin.coroutines.a implements kotlin.coroutines.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f15258c = new a(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends kotlin.coroutines.b {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final h0 d(kotlin.coroutines.d.b bVar) {
            if (bVar instanceof h0) {
                return (h0) bVar;
            }
            return null;
        }

        private a() {
            super(kotlin.coroutines.c.f14998b, new m8.l() { // from class: kotlinx.coroutines.g0
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return h0.a.d((kotlin.coroutines.d.b) obj);
                }
            });
        }
    }

    public h0() {
        super(kotlin.coroutines.c.f14998b);
    }

    public static /* synthetic */ h0 I0(h0 h0Var, int i10, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        return h0Var.H0(i10, str);
    }

    @Override // kotlin.coroutines.c
    public final void E(e8.c cVar) {
        kotlin.jvm.internal.j.d(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((x8.h) cVar).t();
    }

    public /* synthetic */ h0 G0(int i10) {
        return H0(i10, null);
    }

    public h0 H0(int i10, String str) {
        x8.l.a(i10);
        return new x8.k(this, i10, str);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.d.b, kotlin.coroutines.d
    public kotlin.coroutines.d.b a(kotlin.coroutines.d.c cVar) {
        return kotlin.coroutines.c.a.a(this, cVar);
    }

    @Override // kotlin.coroutines.c
    public final e8.c c0(e8.c cVar) {
        return new x8.h(this, cVar);
    }

    public String toString() {
        return n0.a(this) + '@' + n0.b(this);
    }

    public abstract void w0(kotlin.coroutines.d dVar, Runnable runnable);

    @Override // kotlin.coroutines.a, kotlin.coroutines.d
    public kotlin.coroutines.d y(kotlin.coroutines.d.c cVar) {
        return kotlin.coroutines.c.a.b(this, cVar);
    }

    public void y0(kotlin.coroutines.d dVar, Runnable runnable) {
        x8.i.c(this, dVar, runnable);
    }

    public boolean z0(kotlin.coroutines.d dVar) {
        return true;
    }
}

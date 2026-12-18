package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.p;
import kotlinx.coroutines.w2;
import m8.q;
import x8.x;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class c extends SemaphoreAndMutexImpl implements b9.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15345m = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "owner$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final q f15346l;
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    final class a implements l, w2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f15347a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f15348c;

        public a(n nVar, Object obj) {
            this.f15347a = nVar;
            this.f15348c = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m f(c cVar, a aVar, Throwable th) {
            cVar.e(aVar.f15348c);
            return m.f18844a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m j(c cVar, a aVar, Throwable th, m mVar, kotlin.coroutines.d dVar) {
            c.z().set(cVar, aVar.f15348c);
            cVar.e(aVar.f15348c);
            return m.f18844a;
        }

        @Override // kotlinx.coroutines.w2
        public void b(x xVar, int i10) {
            this.f15347a.b(xVar, i10);
        }

        @Override // kotlinx.coroutines.l
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void g(m mVar, q qVar) {
            c.z().set(c.this, this.f15348c);
            n nVar = this.f15347a;
            final c cVar = c.this;
            nVar.P(mVar, new m8.l() { // from class: kotlinx.coroutines.sync.b
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return c.a.f(cVar, this, (Throwable) obj);
                }
            });
        }

        @Override // e8.c
        public kotlin.coroutines.d getContext() {
            return this.f15347a.getContext();
        }

        @Override // kotlinx.coroutines.l
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void m(h0 h0Var, m mVar) {
            this.f15347a.m(h0Var, mVar);
        }

        @Override // kotlinx.coroutines.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object c(m mVar, Object obj, q qVar) {
            final c cVar = c.this;
            Object objC = this.f15347a.c(mVar, obj, new q() { // from class: kotlinx.coroutines.sync.a
                @Override // m8.q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return c.a.j(cVar, this, (Throwable) obj2, (m) obj3, (kotlin.coroutines.d) obj4);
                }
            });
            if (objC != null) {
                c.z().set(c.this, this.f15348c);
            }
            return objC;
        }

        @Override // kotlinx.coroutines.l
        public void l(m8.l lVar) {
            this.f15347a.l(lVar);
        }

        @Override // e8.c
        public void resumeWith(Object obj) {
            this.f15347a.resumeWith(obj);
        }

        @Override // kotlinx.coroutines.l
        public boolean s(Throwable th) {
            return this.f15347a.s(th);
        }

        @Override // kotlinx.coroutines.l
        public void w(Object obj) {
            this.f15347a.w(obj);
        }
    }

    public c(boolean z10) {
        super(1, z10 ? 1 : 0);
        this.owner$volatile = z10 ? null : b9.d.f6213a;
        this.f15346l = new q() { // from class: b9.b
            @Override // m8.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                kotlinx.coroutines.sync.c cVar = this.f6210a;
                android.support.v4.media.a.a(obj);
                return kotlinx.coroutines.sync.c.D(cVar, null, obj2, obj3);
            }
        };
    }

    private final int A(Object obj) {
        while (d()) {
            Object obj2 = f15345m.get(this);
            if (obj2 != b9.d.f6213a) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    static /* synthetic */ Object B(c cVar, Object obj, e8.c cVar2) {
        if (cVar.b(obj)) {
            return m.f18844a;
        }
        Object objC = cVar.C(obj, cVar2);
        return objC == kotlin.coroutines.intrinsics.a.f() ? objC : m.f18844a;
    }

    private final Object C(Object obj, e8.c cVar) {
        n nVarB = p.b(kotlin.coroutines.intrinsics.a.d(cVar));
        try {
            i(new a(nVarB, obj));
            Object objY = nVarB.y();
            if (objY == kotlin.coroutines.intrinsics.a.f()) {
                kotlin.coroutines.jvm.internal.f.c(cVar);
            }
            return objY == kotlin.coroutines.intrinsics.a.f() ? objY : m.f18844a;
        } catch (Throwable th) {
            nVarB.N();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q D(final c cVar, a9.a aVar, final Object obj, Object obj2) {
        return new q() { // from class: b9.c
            @Override // m8.q
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return kotlinx.coroutines.sync.c.E(this.f6211a, obj, (Throwable) obj3, obj4, (kotlin.coroutines.d) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m E(c cVar, Object obj, Throwable th, Object obj2, kotlin.coroutines.d dVar) {
        cVar.e(obj);
        return m.f18844a;
    }

    private final int F(Object obj) {
        while (!t()) {
            if (obj == null) {
                return 1;
            }
            int iA = A(obj);
            if (iA == 1) {
                return 2;
            }
            if (iA == 2) {
                return 1;
            }
        }
        f15345m.set(this, obj);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater z() {
        return f15345m;
    }

    @Override // b9.a
    public boolean b(Object obj) {
        int iF = F(obj);
        if (iF == 0) {
            return true;
        }
        if (iF == 1) {
            return false;
        }
        if (iF != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    @Override // b9.a
    public boolean d() {
        return a() == 0;
    }

    @Override // b9.a
    public void e(Object obj) {
        while (d()) {
            Object obj2 = f15345m.get(this);
            if (obj2 != b9.d.f6213a) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (androidx.concurrent.futures.a.a(f15345m, this, obj2, b9.d.f6213a)) {
                    release();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    @Override // b9.a
    public Object f(Object obj, e8.c cVar) {
        return B(this, obj, cVar);
    }

    public String toString() {
        return "Mutex@" + n0.b(this) + "[isLocked=" + d() + ",owner=" + f15345m.get(this) + ']';
    }
}

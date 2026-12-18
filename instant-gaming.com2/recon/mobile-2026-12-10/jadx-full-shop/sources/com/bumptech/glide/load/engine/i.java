package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class i implements DecodeJob.b, q3.a.f {
    private static final c D = new c();
    private DecodeJob A;
    private volatile boolean B;
    private boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f6884a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q3.c f6885c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m.a f6886e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p0.d f6887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f6888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final j f6889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final z2.a f6890k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final z2.a f6891l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final z2.a f6892m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final z2.a f6893n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AtomicInteger f6894o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private u2.b f6895p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6896q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6897r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6898s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f6899t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private w2.c f6900u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    DataSource f6901v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6902w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    GlideException f6903x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f6904y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    m f6905z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l3.f f6906a;

        a(l3.f fVar) {
            this.f6906a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f6906a.e()) {
                synchronized (i.this) {
                    try {
                        if (i.this.f6884a.e(this.f6906a)) {
                            i.this.f(this.f6906a);
                        }
                        i.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l3.f f6908a;

        b(l3.f fVar) {
            this.f6908a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f6908a.e()) {
                synchronized (i.this) {
                    try {
                        if (i.this.f6884a.e(this.f6908a)) {
                            i.this.f6905z.b();
                            i.this.g(this.f6908a);
                            i.this.r(this.f6908a);
                        }
                        i.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class c {
        c() {
        }

        public m a(w2.c cVar, boolean z10, u2.b bVar, m.a aVar) {
            return new m(cVar, z10, true, bVar, aVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final l3.f f6910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f6911b;

        d(l3.f fVar, Executor executor) {
            this.f6910a = fVar;
            this.f6911b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f6910a.equals(((d) obj).f6910a);
            }
            return false;
        }

        public int hashCode() {
            return this.f6910a.hashCode();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class e implements Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f6912a;

        e() {
            this(new ArrayList(2));
        }

        private static d g(l3.f fVar) {
            return new d(fVar, p3.e.a());
        }

        void c(l3.f fVar, Executor executor) {
            this.f6912a.add(new d(fVar, executor));
        }

        void clear() {
            this.f6912a.clear();
        }

        boolean e(l3.f fVar) {
            return this.f6912a.contains(g(fVar));
        }

        e f() {
            return new e(new ArrayList(this.f6912a));
        }

        void h(l3.f fVar) {
            this.f6912a.remove(g(fVar));
        }

        boolean isEmpty() {
            return this.f6912a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f6912a.iterator();
        }

        int size() {
            return this.f6912a.size();
        }

        e(List list) {
            this.f6912a = list;
        }
    }

    i(z2.a aVar, z2.a aVar2, z2.a aVar3, z2.a aVar4, j jVar, m.a aVar5, p0.d dVar) {
        this(aVar, aVar2, aVar3, aVar4, jVar, aVar5, dVar, D);
    }

    private z2.a j() {
        if (this.f6897r) {
            return this.f6892m;
        }
        return this.f6898s ? this.f6893n : this.f6891l;
    }

    private boolean m() {
        return this.f6904y || this.f6902w || this.B;
    }

    private synchronized void q() {
        if (this.f6895p == null) {
            throw new IllegalArgumentException();
        }
        this.f6884a.clear();
        this.f6895p = null;
        this.f6905z = null;
        this.f6900u = null;
        this.f6904y = false;
        this.B = false;
        this.f6902w = false;
        this.C = false;
        this.A.z(false);
        this.A = null;
        this.f6903x = null;
        this.f6901v = null;
        this.f6887h.a(this);
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void a(GlideException glideException) {
        synchronized (this) {
            this.f6903x = glideException;
        }
        n();
    }

    @Override // q3.a.f
    public q3.c b() {
        return this.f6885c;
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void c(w2.c cVar, DataSource dataSource, boolean z10) {
        synchronized (this) {
            this.f6900u = cVar;
            this.f6901v = dataSource;
            this.C = z10;
        }
        o();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void d(DecodeJob decodeJob) {
        j().execute(decodeJob);
    }

    synchronized void e(l3.f fVar, Executor executor) {
        try {
            this.f6885c.c();
            this.f6884a.c(fVar, executor);
            if (this.f6902w) {
                k(1);
                executor.execute(new b(fVar));
            } else if (this.f6904y) {
                k(1);
                executor.execute(new a(fVar));
            } else {
                p3.k.b(!this.B, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    void f(l3.f fVar) {
        try {
            fVar.a(this.f6903x);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    void g(l3.f fVar) {
        try {
            fVar.c(this.f6905z, this.f6901v, this.C);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    void h() {
        if (m()) {
            return;
        }
        this.B = true;
        this.A.g();
        this.f6889j.d(this, this.f6895p);
    }

    void i() {
        m mVar;
        synchronized (this) {
            try {
                this.f6885c.c();
                p3.k.b(m(), "Not yet complete!");
                int iDecrementAndGet = this.f6894o.decrementAndGet();
                p3.k.b(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    mVar = this.f6905z;
                    q();
                } else {
                    mVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (mVar != null) {
            mVar.g();
        }
    }

    synchronized void k(int i10) {
        m mVar;
        p3.k.b(m(), "Not yet complete!");
        if (this.f6894o.getAndAdd(i10) == 0 && (mVar = this.f6905z) != null) {
            mVar.b();
        }
    }

    synchronized i l(u2.b bVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f6895p = bVar;
        this.f6896q = z10;
        this.f6897r = z11;
        this.f6898s = z12;
        this.f6899t = z13;
        return this;
    }

    void n() {
        synchronized (this) {
            try {
                this.f6885c.c();
                if (this.B) {
                    q();
                    return;
                }
                if (this.f6884a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f6904y) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f6904y = true;
                u2.b bVar = this.f6895p;
                e<d> eVarF = this.f6884a.f();
                k(eVarF.size() + 1);
                this.f6889j.b(this, bVar, null);
                for (d dVar : eVarF) {
                    dVar.f6911b.execute(new a(dVar.f6910a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void o() {
        synchronized (this) {
            try {
                this.f6885c.c();
                if (this.B) {
                    this.f6900u.a();
                    q();
                    return;
                }
                if (this.f6884a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f6902w) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f6905z = this.f6888i.a(this.f6900u, this.f6896q, this.f6895p, this.f6886e);
                this.f6902w = true;
                e<d> eVarF = this.f6884a.f();
                k(eVarF.size() + 1);
                this.f6889j.b(this, this.f6895p, this.f6905z);
                for (d dVar : eVarF) {
                    dVar.f6911b.execute(new b(dVar.f6910a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean p() {
        return this.f6899t;
    }

    synchronized void r(l3.f fVar) {
        try {
            this.f6885c.c();
            this.f6884a.h(fVar);
            if (this.f6884a.isEmpty()) {
                h();
                if (this.f6902w || this.f6904y) {
                    if (this.f6894o.get() == 0) {
                        q();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void s(DecodeJob decodeJob) {
        try {
            this.A = decodeJob;
            (decodeJob.H() ? this.f6890k : j()).execute(decodeJob);
        } catch (Throwable th) {
            throw th;
        }
    }

    i(z2.a aVar, z2.a aVar2, z2.a aVar3, z2.a aVar4, j jVar, m.a aVar5, p0.d dVar, c cVar) {
        this.f6884a = new e();
        this.f6885c = q3.c.a();
        this.f6894o = new AtomicInteger();
        this.f6890k = aVar;
        this.f6891l = aVar2;
        this.f6892m = aVar3;
        this.f6893n = aVar4;
        this.f6889j = jVar;
        this.f6886e = aVar5;
        this.f6887h = dVar;
        this.f6888i = cVar;
    }
}

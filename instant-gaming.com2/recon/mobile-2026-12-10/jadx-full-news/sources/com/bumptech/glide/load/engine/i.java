package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class i implements DecodeJob.b, q3.a.f {
    private static final c D = new c();
    private DecodeJob A;
    private volatile boolean B;
    private boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f6871a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q3.c f6872c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m.a f6873e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p0.d f6874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f6875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final j f6876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final z2.a f6877k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final z2.a f6878l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final z2.a f6879m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final z2.a f6880n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AtomicInteger f6881o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private u2.b f6882p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6883q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6884r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6885s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f6886t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private w2.c f6887u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    DataSource f6888v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6889w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    GlideException f6890x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f6891y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    m f6892z;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l3.f f6893a;

        a(l3.f fVar) {
            this.f6893a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f6893a.e()) {
                synchronized (i.this) {
                    try {
                        if (i.this.f6871a.e(this.f6893a)) {
                            i.this.f(this.f6893a);
                        }
                        i.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l3.f f6895a;

        b(l3.f fVar) {
            this.f6895a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f6895a.e()) {
                synchronized (i.this) {
                    try {
                        if (i.this.f6871a.e(this.f6895a)) {
                            i.this.f6892z.b();
                            i.this.g(this.f6895a);
                            i.this.r(this.f6895a);
                        }
                        i.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c {
        c() {
        }

        public m a(w2.c cVar, boolean z10, u2.b bVar, m.a aVar) {
            return new m(cVar, z10, true, bVar, aVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final l3.f f6897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f6898b;

        d(l3.f fVar, Executor executor) {
            this.f6897a = fVar;
            this.f6898b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f6897a.equals(((d) obj).f6897a);
            }
            return false;
        }

        public int hashCode() {
            return this.f6897a.hashCode();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class e implements Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f6899a;

        e() {
            this(new ArrayList(2));
        }

        private static d g(l3.f fVar) {
            return new d(fVar, p3.e.a());
        }

        void c(l3.f fVar, Executor executor) {
            this.f6899a.add(new d(fVar, executor));
        }

        void clear() {
            this.f6899a.clear();
        }

        boolean e(l3.f fVar) {
            return this.f6899a.contains(g(fVar));
        }

        e f() {
            return new e(new ArrayList(this.f6899a));
        }

        void h(l3.f fVar) {
            this.f6899a.remove(g(fVar));
        }

        boolean isEmpty() {
            return this.f6899a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f6899a.iterator();
        }

        int size() {
            return this.f6899a.size();
        }

        e(List list) {
            this.f6899a = list;
        }
    }

    i(z2.a aVar, z2.a aVar2, z2.a aVar3, z2.a aVar4, j jVar, m.a aVar5, p0.d dVar) {
        this(aVar, aVar2, aVar3, aVar4, jVar, aVar5, dVar, D);
    }

    private z2.a j() {
        if (this.f6884r) {
            return this.f6879m;
        }
        return this.f6885s ? this.f6880n : this.f6878l;
    }

    private boolean m() {
        return this.f6891y || this.f6889w || this.B;
    }

    private synchronized void q() {
        if (this.f6882p == null) {
            throw new IllegalArgumentException();
        }
        this.f6871a.clear();
        this.f6882p = null;
        this.f6892z = null;
        this.f6887u = null;
        this.f6891y = false;
        this.B = false;
        this.f6889w = false;
        this.C = false;
        this.A.z(false);
        this.A = null;
        this.f6890x = null;
        this.f6888v = null;
        this.f6874h.a(this);
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void a(GlideException glideException) {
        synchronized (this) {
            this.f6890x = glideException;
        }
        n();
    }

    @Override // q3.a.f
    public q3.c b() {
        return this.f6872c;
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void c(w2.c cVar, DataSource dataSource, boolean z10) {
        synchronized (this) {
            this.f6887u = cVar;
            this.f6888v = dataSource;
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
            this.f6872c.c();
            this.f6871a.c(fVar, executor);
            if (this.f6889w) {
                k(1);
                executor.execute(new b(fVar));
            } else if (this.f6891y) {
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
            fVar.a(this.f6890x);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    void g(l3.f fVar) {
        try {
            fVar.c(this.f6892z, this.f6888v, this.C);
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
        this.f6876j.d(this, this.f6882p);
    }

    void i() {
        m mVar;
        synchronized (this) {
            try {
                this.f6872c.c();
                p3.k.b(m(), "Not yet complete!");
                int iDecrementAndGet = this.f6881o.decrementAndGet();
                p3.k.b(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    mVar = this.f6892z;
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
        if (this.f6881o.getAndAdd(i10) == 0 && (mVar = this.f6892z) != null) {
            mVar.b();
        }
    }

    synchronized i l(u2.b bVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f6882p = bVar;
        this.f6883q = z10;
        this.f6884r = z11;
        this.f6885s = z12;
        this.f6886t = z13;
        return this;
    }

    void n() {
        synchronized (this) {
            try {
                this.f6872c.c();
                if (this.B) {
                    q();
                    return;
                }
                if (this.f6871a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f6891y) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f6891y = true;
                u2.b bVar = this.f6882p;
                e<d> eVarF = this.f6871a.f();
                k(eVarF.size() + 1);
                this.f6876j.b(this, bVar, null);
                for (d dVar : eVarF) {
                    dVar.f6898b.execute(new a(dVar.f6897a));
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
                this.f6872c.c();
                if (this.B) {
                    this.f6887u.a();
                    q();
                    return;
                }
                if (this.f6871a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f6889w) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f6892z = this.f6875i.a(this.f6887u, this.f6883q, this.f6882p, this.f6873e);
                this.f6889w = true;
                e<d> eVarF = this.f6871a.f();
                k(eVarF.size() + 1);
                this.f6876j.b(this, this.f6882p, this.f6892z);
                for (d dVar : eVarF) {
                    dVar.f6898b.execute(new b(dVar.f6897a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean p() {
        return this.f6886t;
    }

    synchronized void r(l3.f fVar) {
        try {
            this.f6872c.c();
            this.f6871a.h(fVar);
            if (this.f6871a.isEmpty()) {
                h();
                if (this.f6889w || this.f6891y) {
                    if (this.f6881o.get() == 0) {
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
            (decodeJob.H() ? this.f6877k : j()).execute(decodeJob);
        } catch (Throwable th) {
            throw th;
        }
    }

    i(z2.a aVar, z2.a aVar2, z2.a aVar3, z2.a aVar4, j jVar, m.a aVar5, p0.d dVar, c cVar) {
        this.f6871a = new e();
        this.f6872c = q3.c.a();
        this.f6881o = new AtomicInteger();
        this.f6877k = aVar;
        this.f6878l = aVar2;
        this.f6879m = aVar3;
        this.f6880n = aVar4;
        this.f6876j = jVar;
        this.f6873e = aVar5;
        this.f6874h = dVar;
        this.f6875i = cVar;
    }
}

package androidx.lifecycle;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Object f3958k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f3959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p.b f3960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f3961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f3963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile Object f3964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3967i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f3968j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (t.this.f3959a) {
                obj = t.this.f3964f;
                t.this.f3964f = t.f3958k;
            }
            t.this.n(obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class b extends d {
        b(w wVar) {
            super(wVar);
        }

        @Override // androidx.lifecycle.t.d
        boolean h() {
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c extends d implements l {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final n f3971i;

        c(n nVar, w wVar) {
            super(wVar);
            this.f3971i = nVar;
        }

        @Override // androidx.lifecycle.l
        public void d(n nVar, Lifecycle.Event event) {
            Lifecycle.State stateB = this.f3971i.getLifecycle().b();
            if (stateB == Lifecycle.State.DESTROYED) {
                t.this.m(this.f3973a);
                return;
            }
            Lifecycle.State state = null;
            while (state != stateB) {
                c(h());
                state = stateB;
                stateB = this.f3971i.getLifecycle().b();
            }
        }

        @Override // androidx.lifecycle.t.d
        void f() {
            this.f3971i.getLifecycle().c(this);
        }

        @Override // androidx.lifecycle.t.d
        boolean g(n nVar) {
            return this.f3971i == nVar;
        }

        @Override // androidx.lifecycle.t.d
        boolean h() {
            return this.f3971i.getLifecycle().b().b(Lifecycle.State.STARTED);
        }
    }

    public t(Object obj) {
        this.f3959a = new Object();
        this.f3960b = new p.b();
        this.f3961c = 0;
        this.f3964f = f3958k;
        this.f3968j = new a();
        this.f3963e = obj;
        this.f3965g = 0;
    }

    static void b(String str) {
        if (o.c.g().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void d(d dVar) {
        if (dVar.f3974c) {
            if (!dVar.h()) {
                dVar.c(false);
                return;
            }
            int i10 = dVar.f3975e;
            int i11 = this.f3965g;
            if (i10 >= i11) {
                return;
            }
            dVar.f3975e = i11;
            dVar.f3973a.a(this.f3963e);
        }
    }

    void c(int i10) {
        int i11 = this.f3961c;
        this.f3961c = i10 + i11;
        if (this.f3962d) {
            return;
        }
        this.f3962d = true;
        while (true) {
            try {
                int i12 = this.f3961c;
                if (i11 == i12) {
                    this.f3962d = false;
                    return;
                }
                boolean z10 = i11 == 0 && i12 > 0;
                boolean z11 = i11 > 0 && i12 == 0;
                if (z10) {
                    j();
                } else if (z11) {
                    k();
                }
                i11 = i12;
            } catch (Throwable th) {
                this.f3962d = false;
                throw th;
            }
        }
    }

    void e(d dVar) {
        if (this.f3966h) {
            this.f3967i = true;
            return;
        }
        this.f3966h = true;
        do {
            this.f3967i = false;
            if (dVar != null) {
                d(dVar);
                dVar = null;
            } else {
                p.b.d dVarF = this.f3960b.f();
                while (dVarF.hasNext()) {
                    d((d) ((Map.Entry) dVarF.next()).getValue());
                    if (this.f3967i) {
                        break;
                    }
                }
            }
        } while (this.f3967i);
        this.f3966h = false;
    }

    public Object f() {
        Object obj = this.f3963e;
        if (obj != f3958k) {
            return obj;
        }
        return null;
    }

    public boolean g() {
        return this.f3961c > 0;
    }

    public void h(n nVar, w wVar) {
        b("observe");
        if (nVar.getLifecycle().b() == Lifecycle.State.DESTROYED) {
            return;
        }
        c cVar = new c(nVar, wVar);
        d dVar = (d) this.f3960b.i(wVar, cVar);
        if (dVar != null && !dVar.g(nVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        nVar.getLifecycle().a(cVar);
    }

    public void i(w wVar) {
        b("observeForever");
        b bVar = new b(wVar);
        d dVar = (d) this.f3960b.i(wVar, bVar);
        if (dVar instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        bVar.c(true);
    }

    protected void l(Object obj) {
        boolean z10;
        synchronized (this.f3959a) {
            z10 = this.f3964f == f3958k;
            this.f3964f = obj;
        }
        if (z10) {
            o.c.g().c(this.f3968j);
        }
    }

    public void m(w wVar) {
        b("removeObserver");
        d dVar = (d) this.f3960b.j(wVar);
        if (dVar == null) {
            return;
        }
        dVar.f();
        dVar.c(false);
    }

    protected void n(Object obj) {
        b("setValue");
        this.f3965g++;
        this.f3963e = obj;
        e(null);
    }

    public t() {
        this.f3959a = new Object();
        this.f3960b = new p.b();
        this.f3961c = 0;
        Object obj = f3958k;
        this.f3964f = obj;
        this.f3968j = new a();
        this.f3963e = obj;
        this.f3965g = -1;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final w f3973a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3974c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f3975e = -1;

        d(w wVar) {
            this.f3973a = wVar;
        }

        void c(boolean z10) {
            if (z10 == this.f3974c) {
                return;
            }
            this.f3974c = z10;
            t.this.c(z10 ? 1 : -1);
            if (this.f3974c) {
                t.this.e(this);
            }
        }

        boolean g(n nVar) {
            return false;
        }

        abstract boolean h();

        void f() {
        }
    }

    protected void j() {
    }

    protected void k() {
    }
}

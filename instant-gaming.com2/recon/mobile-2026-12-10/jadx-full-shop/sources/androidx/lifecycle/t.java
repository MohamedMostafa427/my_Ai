package androidx.lifecycle;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Object f3953k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f3954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p.b f3955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f3956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f3958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile Object f3959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3962i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f3963j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (t.this.f3954a) {
                obj = t.this.f3959f;
                t.this.f3959f = t.f3953k;
            }
            t.this.n(obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class b extends d {
        b(w wVar) {
            super(wVar);
        }

        @Override // androidx.lifecycle.t.d
        boolean h() {
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c extends d implements l {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final n f3966i;

        c(n nVar, w wVar) {
            super(wVar);
            this.f3966i = nVar;
        }

        @Override // androidx.lifecycle.l
        public void d(n nVar, Lifecycle.Event event) {
            Lifecycle.State stateB = this.f3966i.getLifecycle().b();
            if (stateB == Lifecycle.State.DESTROYED) {
                t.this.m(this.f3968a);
                return;
            }
            Lifecycle.State state = null;
            while (state != stateB) {
                c(h());
                state = stateB;
                stateB = this.f3966i.getLifecycle().b();
            }
        }

        @Override // androidx.lifecycle.t.d
        void f() {
            this.f3966i.getLifecycle().c(this);
        }

        @Override // androidx.lifecycle.t.d
        boolean g(n nVar) {
            return this.f3966i == nVar;
        }

        @Override // androidx.lifecycle.t.d
        boolean h() {
            return this.f3966i.getLifecycle().b().b(Lifecycle.State.STARTED);
        }
    }

    public t(Object obj) {
        this.f3954a = new Object();
        this.f3955b = new p.b();
        this.f3956c = 0;
        this.f3959f = f3953k;
        this.f3963j = new a();
        this.f3958e = obj;
        this.f3960g = 0;
    }

    static void b(String str) {
        if (o.c.g().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void d(d dVar) {
        if (dVar.f3969c) {
            if (!dVar.h()) {
                dVar.c(false);
                return;
            }
            int i10 = dVar.f3970e;
            int i11 = this.f3960g;
            if (i10 >= i11) {
                return;
            }
            dVar.f3970e = i11;
            dVar.f3968a.a(this.f3958e);
        }
    }

    void c(int i10) {
        int i11 = this.f3956c;
        this.f3956c = i10 + i11;
        if (this.f3957d) {
            return;
        }
        this.f3957d = true;
        while (true) {
            try {
                int i12 = this.f3956c;
                if (i11 == i12) {
                    this.f3957d = false;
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
                this.f3957d = false;
                throw th;
            }
        }
    }

    void e(d dVar) {
        if (this.f3961h) {
            this.f3962i = true;
            return;
        }
        this.f3961h = true;
        do {
            this.f3962i = false;
            if (dVar != null) {
                d(dVar);
                dVar = null;
            } else {
                p.b.d dVarF = this.f3955b.f();
                while (dVarF.hasNext()) {
                    d((d) ((Map.Entry) dVarF.next()).getValue());
                    if (this.f3962i) {
                        break;
                    }
                }
            }
        } while (this.f3962i);
        this.f3961h = false;
    }

    public Object f() {
        Object obj = this.f3958e;
        if (obj != f3953k) {
            return obj;
        }
        return null;
    }

    public boolean g() {
        return this.f3956c > 0;
    }

    public void h(n nVar, w wVar) {
        b("observe");
        if (nVar.getLifecycle().b() == Lifecycle.State.DESTROYED) {
            return;
        }
        c cVar = new c(nVar, wVar);
        d dVar = (d) this.f3955b.i(wVar, cVar);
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
        d dVar = (d) this.f3955b.i(wVar, bVar);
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
        synchronized (this.f3954a) {
            z10 = this.f3959f == f3953k;
            this.f3959f = obj;
        }
        if (z10) {
            o.c.g().c(this.f3963j);
        }
    }

    public void m(w wVar) {
        b("removeObserver");
        d dVar = (d) this.f3955b.j(wVar);
        if (dVar == null) {
            return;
        }
        dVar.f();
        dVar.c(false);
    }

    protected void n(Object obj) {
        b("setValue");
        this.f3960g++;
        this.f3958e = obj;
        e(null);
    }

    public t() {
        this.f3954a = new Object();
        this.f3955b = new p.b();
        this.f3956c = 0;
        Object obj = f3953k;
        this.f3959f = obj;
        this.f3963j = new a();
        this.f3958e = obj;
        this.f3960g = -1;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final w f3968a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3969c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f3970e = -1;

        d(w wVar) {
            this.f3968a = wVar;
        }

        void c(boolean z10) {
            if (z10 == this.f3969c) {
                return;
            }
            this.f3969c = z10;
            t.this.c(z10 ? 1 : -1);
            if (this.f3969c) {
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

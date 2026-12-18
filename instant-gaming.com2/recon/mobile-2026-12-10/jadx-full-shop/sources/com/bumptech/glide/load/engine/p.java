package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class p implements w2.c, q3.a.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final p0.d f6935i = q3.a.d(20, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q3.c f6936a = q3.c.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private w2.c f6937c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6938e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6939h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements q3.a.d {
        a() {
        }

        @Override // q3.a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public p a() {
            return new p();
        }
    }

    p() {
    }

    private void e(w2.c cVar) {
        this.f6939h = false;
        this.f6938e = true;
        this.f6937c = cVar;
    }

    static p f(w2.c cVar) {
        p pVar = (p) p3.k.e((p) f6935i.b());
        pVar.e(cVar);
        return pVar;
    }

    private void g() {
        this.f6937c = null;
        f6935i.a(this);
    }

    @Override // w2.c
    public synchronized void a() {
        this.f6936a.c();
        this.f6939h = true;
        if (!this.f6938e) {
            this.f6937c.a();
            g();
        }
    }

    @Override // q3.a.f
    public q3.c b() {
        return this.f6936a;
    }

    @Override // w2.c
    public int c() {
        return this.f6937c.c();
    }

    @Override // w2.c
    public Class d() {
        return this.f6937c.d();
    }

    @Override // w2.c
    public Object get() {
        return this.f6937c.get();
    }

    synchronized void h() {
        this.f6936a.c();
        if (!this.f6938e) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f6938e = false;
        if (this.f6939h) {
            a();
        }
    }
}

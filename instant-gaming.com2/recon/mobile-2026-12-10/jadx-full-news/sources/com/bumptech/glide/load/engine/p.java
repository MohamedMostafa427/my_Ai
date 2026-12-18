package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class p implements w2.c, q3.a.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final p0.d f6922i = q3.a.d(20, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q3.c f6923a = q3.c.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private w2.c f6924c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6925e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6926h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        this.f6926h = false;
        this.f6925e = true;
        this.f6924c = cVar;
    }

    static p f(w2.c cVar) {
        p pVar = (p) p3.k.e((p) f6922i.b());
        pVar.e(cVar);
        return pVar;
    }

    private void g() {
        this.f6924c = null;
        f6922i.a(this);
    }

    @Override // w2.c
    public synchronized void a() {
        this.f6923a.c();
        this.f6926h = true;
        if (!this.f6925e) {
            this.f6924c.a();
            g();
        }
    }

    @Override // q3.a.f
    public q3.c b() {
        return this.f6923a;
    }

    @Override // w2.c
    public int c() {
        return this.f6924c.c();
    }

    @Override // w2.c
    public Class d() {
        return this.f6924c.d();
    }

    @Override // w2.c
    public Object get() {
        return this.f6924c.get();
    }

    synchronized void h() {
        this.f6923a.c();
        if (!this.f6925e) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f6925e = false;
        if (this.f6926h) {
            a();
        }
    }
}

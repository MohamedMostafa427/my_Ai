package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class m implements w2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f6909a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f6910c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w2.c f6911e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f6912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u2.b f6913i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6914j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6915k;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface a {
        void a(u2.b bVar, m mVar);
    }

    m(w2.c cVar, boolean z10, boolean z11, u2.b bVar, a aVar) {
        this.f6911e = (w2.c) p3.k.e(cVar);
        this.f6909a = z10;
        this.f6910c = z11;
        this.f6913i = bVar;
        this.f6912h = (a) p3.k.e(aVar);
    }

    @Override // w2.c
    public synchronized void a() {
        if (this.f6914j > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f6915k) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f6915k = true;
        if (this.f6910c) {
            this.f6911e.a();
        }
    }

    synchronized void b() {
        if (this.f6915k) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f6914j++;
    }

    @Override // w2.c
    public int c() {
        return this.f6911e.c();
    }

    @Override // w2.c
    public Class d() {
        return this.f6911e.d();
    }

    w2.c e() {
        return this.f6911e;
    }

    boolean f() {
        return this.f6909a;
    }

    void g() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f6914j;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i11 = i10 - 1;
            this.f6914j = i11;
            if (i11 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            this.f6912h.a(this.f6913i, this);
        }
    }

    @Override // w2.c
    public Object get() {
        return this.f6911e.get();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f6909a + ", listener=" + this.f6912h + ", key=" + this.f6913i + ", acquired=" + this.f6914j + ", isRecycled=" + this.f6915k + ", resource=" + this.f6911e + '}';
    }
}

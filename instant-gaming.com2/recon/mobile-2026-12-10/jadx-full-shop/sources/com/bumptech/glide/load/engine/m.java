package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class m implements w2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f6922a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f6923c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w2.c f6924e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f6925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u2.b f6926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6928k;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface a {
        void a(u2.b bVar, m mVar);
    }

    m(w2.c cVar, boolean z10, boolean z11, u2.b bVar, a aVar) {
        this.f6924e = (w2.c) p3.k.e(cVar);
        this.f6922a = z10;
        this.f6923c = z11;
        this.f6926i = bVar;
        this.f6925h = (a) p3.k.e(aVar);
    }

    @Override // w2.c
    public synchronized void a() {
        if (this.f6927j > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f6928k) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f6928k = true;
        if (this.f6923c) {
            this.f6924e.a();
        }
    }

    synchronized void b() {
        if (this.f6928k) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f6927j++;
    }

    @Override // w2.c
    public int c() {
        return this.f6924e.c();
    }

    @Override // w2.c
    public Class d() {
        return this.f6924e.d();
    }

    w2.c e() {
        return this.f6924e;
    }

    boolean f() {
        return this.f6922a;
    }

    void g() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f6927j;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i11 = i10 - 1;
            this.f6927j = i11;
            if (i11 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            this.f6925h.a(this.f6926i, this);
        }
    }

    @Override // w2.c
    public Object get() {
        return this.f6924e.get();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f6922a + ", listener=" + this.f6925h + ", key=" + this.f6926i + ", acquired=" + this.f6927j + ", isRecycled=" + this.f6928k + ", resource=" + this.f6924e + '}';
    }
}

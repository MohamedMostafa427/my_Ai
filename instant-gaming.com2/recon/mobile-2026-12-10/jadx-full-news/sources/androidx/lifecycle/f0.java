package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements l, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3898a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f3899c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3900e;

    public f0(String key, d0 handle) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(handle, "handle");
        this.f3898a = key;
        this.f3899c = handle;
    }

    @Override // androidx.lifecycle.l
    public void d(n source, Lifecycle.Event event) {
        kotlin.jvm.internal.k.f(source, "source");
        kotlin.jvm.internal.k.f(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f3900e = false;
            source.getLifecycle().c(this);
        }
    }

    public final void f(w1.f registry, Lifecycle lifecycle) {
        kotlin.jvm.internal.k.f(registry, "registry");
        kotlin.jvm.internal.k.f(lifecycle, "lifecycle");
        if (this.f3900e) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f3900e = true;
        lifecycle.a(this);
        registry.c(this.f3898a, this.f3899c.a());
    }

    public final d0 k() {
        return this.f3899c;
    }

    public final boolean n() {
        return this.f3900e;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }
}

package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements l, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3893a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f3894c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3895e;

    public f0(String key, d0 handle) {
        kotlin.jvm.internal.j.f(key, "key");
        kotlin.jvm.internal.j.f(handle, "handle");
        this.f3893a = key;
        this.f3894c = handle;
    }

    @Override // androidx.lifecycle.l
    public void d(n source, Lifecycle.Event event) {
        kotlin.jvm.internal.j.f(source, "source");
        kotlin.jvm.internal.j.f(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f3895e = false;
            source.getLifecycle().c(this);
        }
    }

    public final void f(w1.f registry, Lifecycle lifecycle) {
        kotlin.jvm.internal.j.f(registry, "registry");
        kotlin.jvm.internal.j.f(lifecycle, "lifecycle");
        if (this.f3895e) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f3895e = true;
        lifecycle.a(this);
        registry.c(this.f3893a, this.f3894c.a());
    }

    public final d0 k() {
        return this.f3894c;
    }

    public final boolean n() {
        return this.f3895e;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }
}

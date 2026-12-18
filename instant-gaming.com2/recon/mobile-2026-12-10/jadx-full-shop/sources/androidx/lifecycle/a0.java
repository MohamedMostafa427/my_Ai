package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class a0 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3873a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c.a f3874c;

    a0(Object obj) {
        this.f3873a = obj;
        this.f3874c = c.f3878c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.l
    public void d(n nVar, Lifecycle.Event event) {
        this.f3874c.a(nVar, event, this.f3873a);
    }
}

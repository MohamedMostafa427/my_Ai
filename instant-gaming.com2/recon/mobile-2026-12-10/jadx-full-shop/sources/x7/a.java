package x7;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f18544c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile c f18545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f18546b = f18544c;

    private a(c cVar) {
        this.f18545a = cVar;
    }

    private synchronized Object a() {
        Object obj;
        obj = this.f18546b;
        if (obj == f18544c) {
            obj = this.f18545a.get();
            this.f18546b = c(this.f18546b, obj);
            this.f18545a = null;
        }
        return obj;
    }

    public static c b(c cVar) {
        b.b(cVar);
        return cVar instanceof a ? cVar : new a(cVar);
    }

    private static Object c(Object obj, Object obj2) {
        if (obj == f18544c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // y7.a
    public Object get() {
        Object obj = this.f18546b;
        return obj == f18544c ? a() : obj;
    }
}

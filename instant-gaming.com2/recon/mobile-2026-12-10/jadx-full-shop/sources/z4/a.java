package z4;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements y7.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f18816c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile y7.a f18817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f18818b = f18816c;

    private a(y7.a aVar) {
        this.f18817a = aVar;
    }

    public static y7.a a(y7.a aVar) {
        d.b(aVar);
        return aVar instanceof a ? aVar : new a(aVar);
    }

    private static Object b(Object obj, Object obj2) {
        if (obj == f18816c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // y7.a
    public Object get() {
        Object obj;
        Object obj2 = this.f18818b;
        Object obj3 = f18816c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f18818b;
                if (obj == obj3) {
                    obj = this.f18817a.get();
                    this.f18818b = b(this.f18818b, obj);
                    this.f18817a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}

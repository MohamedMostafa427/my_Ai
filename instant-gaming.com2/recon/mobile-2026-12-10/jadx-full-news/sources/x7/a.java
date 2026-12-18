package x7;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f18528c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile c f18529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f18530b = f18528c;

    private a(c cVar) {
        this.f18529a = cVar;
    }

    private synchronized Object a() {
        Object obj;
        obj = this.f18530b;
        if (obj == f18528c) {
            obj = this.f18529a.get();
            this.f18530b = c(this.f18530b, obj);
            this.f18529a = null;
        }
        return obj;
    }

    public static c b(c cVar) {
        b.b(cVar);
        return cVar instanceof a ? cVar : new a(cVar);
    }

    private static Object c(Object obj, Object obj2) {
        if (obj == f18528c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // y7.a
    public Object get() {
        Object obj = this.f18530b;
        return obj == f18528c ? a() : obj;
    }
}

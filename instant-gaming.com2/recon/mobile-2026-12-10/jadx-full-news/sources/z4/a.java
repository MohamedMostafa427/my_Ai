package z4;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements y7.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f18800c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile y7.a f18801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f18802b = f18800c;

    private a(y7.a aVar) {
        this.f18801a = aVar;
    }

    public static y7.a a(y7.a aVar) {
        d.b(aVar);
        return aVar instanceof a ? aVar : new a(aVar);
    }

    private static Object b(Object obj, Object obj2) {
        if (obj == f18800c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // y7.a
    public Object get() {
        Object obj;
        Object obj2 = this.f18802b;
        Object obj3 = f18800c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f18802b;
                if (obj == obj3) {
                    obj = this.f18801a.get();
                    this.f18802b = b(this.f18802b, obj);
                    this.f18801a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}

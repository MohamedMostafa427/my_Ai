package c6;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f6421c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile o f6422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f6423b = f6421c;

    private m(o oVar) {
        this.f6422a = oVar;
    }

    public static o b(o oVar) {
        return oVar instanceof m ? oVar : new m(oVar);
    }

    public static m c(o oVar) {
        return new m(oVar);
    }

    private final synchronized Object d() {
        try {
            Object obj = this.f6423b;
            Object obj2 = f6421c;
            if (obj != obj2) {
                return obj;
            }
            Object objA = this.f6422a.a();
            Object obj3 = this.f6423b;
            if (obj3 != obj2 && obj3 != objA) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
            }
            this.f6423b = objA;
            this.f6422a = null;
            return objA;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // c6.r
    public final Object a() {
        Object obj = this.f6423b;
        return obj == f6421c ? d() : obj;
    }
}

package c6;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class m implements o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f6408c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile o f6409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f6410b = f6408c;

    private m(o oVar) {
        this.f6409a = oVar;
    }

    public static o b(o oVar) {
        return oVar instanceof m ? oVar : new m(oVar);
    }

    public static m c(o oVar) {
        return new m(oVar);
    }

    private final synchronized Object d() {
        try {
            Object obj = this.f6410b;
            Object obj2 = f6408c;
            if (obj != obj2) {
                return obj;
            }
            Object objA = this.f6409a.a();
            Object obj3 = this.f6410b;
            if (obj3 != obj2 && obj3 != objA) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
            }
            this.f6410b = objA;
            this.f6409a = null;
            return objA;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // c6.r
    public final Object a() {
        Object obj = this.f6410b;
        return obj == f6408c ? d() : obj;
    }
}

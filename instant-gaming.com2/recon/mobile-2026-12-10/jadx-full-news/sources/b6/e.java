package b6;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f6156c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile g f6157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f6158b = f6156c;

    private e(g gVar) {
        this.f6157a = gVar;
    }

    public static g a(g gVar) {
        gVar.getClass();
        return gVar instanceof e ? gVar : new e(gVar);
    }

    @Override // b6.g
    public final Object zza() {
        Object objZza;
        Object obj = this.f6158b;
        Object obj2 = f6156c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.f6158b;
                if (objZza == obj2) {
                    objZza = this.f6157a.zza();
                    Object obj3 = this.f6158b;
                    if (obj3 != obj2 && obj3 != objZza) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZza + ". This is likely due to a circular dependency.");
                    }
                    this.f6158b = objZza;
                    this.f6157a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objZza;
    }
}

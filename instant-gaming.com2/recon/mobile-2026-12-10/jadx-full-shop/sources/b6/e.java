package b6;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f6151c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile g f6152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f6153b = f6151c;

    private e(g gVar) {
        this.f6152a = gVar;
    }

    public static g a(g gVar) {
        gVar.getClass();
        return gVar instanceof e ? gVar : new e(gVar);
    }

    @Override // b6.g
    public final Object zza() {
        Object objZza;
        Object obj = this.f6153b;
        Object obj2 = f6151c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.f6153b;
                if (objZza == obj2) {
                    objZza = this.f6152a.zza();
                    Object obj3 = this.f6153b;
                    if (obj3 != obj2 && obj3 != objZza) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZza + ". This is likely due to a circular dependency.");
                    }
                    this.f6153b = objZza;
                    this.f6152a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objZza;
    }
}

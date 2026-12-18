package ca;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
class a implements Runnable, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f6514a = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f6515c;

    a(c cVar) {
        this.f6515c = cVar;
    }

    @Override // ca.k
    public void a(p pVar, Object obj) {
        this.f6514a.a(i.a(pVar, obj));
        this.f6515c.d().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVarB = this.f6514a.b();
        if (iVarB == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f6515c.h(iVarB);
    }
}

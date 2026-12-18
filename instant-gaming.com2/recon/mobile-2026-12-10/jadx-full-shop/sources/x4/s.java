package x4;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class s implements v4.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f18269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v4.c f18271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v4.g f18272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f18273e;

    s(p pVar, String str, v4.c cVar, v4.g gVar, t tVar) {
        this.f18269a = pVar;
        this.f18270b = str;
        this.f18271c = cVar;
        this.f18272d = gVar;
        this.f18273e = tVar;
    }

    @Override // v4.h
    public void a(v4.d dVar) {
        b(dVar, new v4.j() { // from class: x4.r
            @Override // v4.j
            public final void a(Exception exc) {
                s.c(exc);
            }
        });
    }

    @Override // v4.h
    public void b(v4.d dVar, v4.j jVar) {
        this.f18273e.a(o.a().e(this.f18269a).c(dVar).f(this.f18270b).d(this.f18272d).b(this.f18271c).a(), jVar);
    }

    p d() {
        return this.f18269a;
    }

    public static /* synthetic */ void c(Exception exc) {
    }
}

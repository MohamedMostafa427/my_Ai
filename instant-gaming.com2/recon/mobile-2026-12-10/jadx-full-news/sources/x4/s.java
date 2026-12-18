package x4;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class s implements v4.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f18253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v4.c f18255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v4.g f18256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f18257e;

    s(p pVar, String str, v4.c cVar, v4.g gVar, t tVar) {
        this.f18253a = pVar;
        this.f18254b = str;
        this.f18255c = cVar;
        this.f18256d = gVar;
        this.f18257e = tVar;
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
        this.f18257e.a(o.a().e(this.f18253a).c(dVar).f(this.f18254b).d(this.f18256d).b(this.f18255c).a(), jVar);
    }

    p d() {
        return this.f18253a;
    }

    public static /* synthetic */ void c(Exception exc) {
    }
}

package ca;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
class a implements Runnable, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f6501a = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f6502c;

    a(c cVar) {
        this.f6502c = cVar;
    }

    @Override // ca.k
    public void a(p pVar, Object obj) {
        this.f6501a.a(i.a(pVar, obj));
        this.f6502c.d().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVarB = this.f6501a.b();
        if (iVarB == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f6502c.h(iVarB);
    }
}

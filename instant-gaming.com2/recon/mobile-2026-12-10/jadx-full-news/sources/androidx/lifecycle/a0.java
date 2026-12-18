package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class a0 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3878a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c.a f3879c;

    a0(Object obj) {
        this.f3878a = obj;
        this.f3879c = c.f3883c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.l
    public void d(n nVar, Lifecycle.Event event) {
        this.f3879c.a(nVar, event, this.f3878a);
    }
}

package x5;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f18350a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f18351c;

    public l(g gVar, float f10) {
        this.f18350a = gVar;
        this.f18351c = f10;
    }

    @Override // x5.g
    boolean d() {
        return this.f18350a.d();
    }

    @Override // x5.g
    public void e(float f10, float f11, float f12, q qVar) {
        this.f18350a.e(f10, f11 - this.f18351c, f12, qVar);
    }
}

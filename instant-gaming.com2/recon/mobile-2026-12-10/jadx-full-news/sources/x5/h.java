package x5;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f18273a;

    public h(float f10) {
        this.f18273a = f10 - 0.001f;
    }

    @Override // x5.g
    boolean d() {
        return true;
    }

    @Override // x5.g
    public void e(float f10, float f11, float f12, q qVar) {
        float fSqrt = (float) ((((double) this.f18273a) * Math.sqrt(2.0d)) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(this.f18273a, 2.0d) - Math.pow(fSqrt, 2.0d));
        qVar.n(f11 - fSqrt, ((float) (-((((double) this.f18273a) * Math.sqrt(2.0d)) - ((double) this.f18273a)))) + fSqrt2);
        qVar.m(f11, (float) (-((((double) this.f18273a) * Math.sqrt(2.0d)) - ((double) this.f18273a))));
        qVar.m(f11 + fSqrt, ((float) (-((((double) this.f18273a) * Math.sqrt(2.0d)) - ((double) this.f18273a)))) + fSqrt2);
    }
}

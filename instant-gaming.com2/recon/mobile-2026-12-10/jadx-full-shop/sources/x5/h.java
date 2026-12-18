package x5;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f18289a;

    public h(float f10) {
        this.f18289a = f10 - 0.001f;
    }

    @Override // x5.g
    boolean d() {
        return true;
    }

    @Override // x5.g
    public void e(float f10, float f11, float f12, q qVar) {
        float fSqrt = (float) ((((double) this.f18289a) * Math.sqrt(2.0d)) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(this.f18289a, 2.0d) - Math.pow(fSqrt, 2.0d));
        qVar.n(f11 - fSqrt, ((float) (-((((double) this.f18289a) * Math.sqrt(2.0d)) - ((double) this.f18289a)))) + fSqrt2);
        qVar.m(f11, (float) (-((((double) this.f18289a) * Math.sqrt(2.0d)) - ((double) this.f18289a))));
        qVar.m(f11 + fSqrt, ((float) (-((((double) this.f18289a) * Math.sqrt(2.0d)) - ((double) this.f18289a)))) + fSqrt2);
    }
}

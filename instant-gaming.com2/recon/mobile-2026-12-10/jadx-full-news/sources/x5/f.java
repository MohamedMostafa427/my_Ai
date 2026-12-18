package x5;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class f extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f18272a = -1.0f;

    @Override // x5.e
    public void a(q qVar, float f10, float f11, float f12) {
        float f13 = f12 * f11;
        qVar.o(0.0f, f13, 180.0f, 180.0f - f10);
        double d10 = f13;
        qVar.m((float) (Math.sin(Math.toRadians(f10)) * d10), (float) (Math.sin(Math.toRadians(90.0f - f10)) * d10));
    }
}

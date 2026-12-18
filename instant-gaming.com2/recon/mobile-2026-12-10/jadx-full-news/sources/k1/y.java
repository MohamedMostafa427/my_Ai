package k1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f14292a = androidx.collection.g.b(0.0f, 0.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f14293b = 3.1415927f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f14294c = 6.2831855f;

    public static final float a(float f10, float f11) {
        float fAtan2 = (float) Math.atan2(f11, f10);
        float f12 = f14294c;
        return (fAtan2 + f12) % f12;
    }

    public static final long b(float f10) {
        double d10 = f10;
        return androidx.collection.g.b((float) Math.cos(d10), (float) Math.sin(d10));
    }

    public static final long c(float f10, float f11) {
        float fD = d(f10, f11);
        if (fD > 0.0f) {
            return androidx.collection.g.b(f10 / fD, f11 / fD);
        }
        throw new IllegalArgumentException("Required distance greater than zero");
    }

    public static final float d(float f10, float f11) {
        return (float) Math.sqrt((f10 * f10) + (f11 * f11));
    }

    public static final float e(float f10, float f11) {
        return (f10 * f10) + (f11 * f11);
    }

    public static final float f(float f10, float f11, float f12, i f13) {
        kotlin.jvm.internal.k.f(f13, "f");
        while (f11 - f10 > f12) {
            float f14 = 2;
            float f15 = 3;
            float f16 = ((f14 * f10) + f11) / f15;
            float f17 = ((f14 * f11) + f10) / f15;
            if (f13.a(f16) < f13.a(f17)) {
                f11 = f17;
            } else {
                f10 = f16;
            }
        }
        return (f10 + f11) / 2;
    }

    public static final float g() {
        return f14293b;
    }

    public static final float h() {
        return f14294c;
    }

    public static final float i(float f10, float f11, float f12) {
        return ((1 - f12) * f10) + (f12 * f11);
    }

    public static final float j(float f10, float f11) {
        return ((f10 % f11) + f11) % f11;
    }

    public static final long k(float f10, float f11, long j10) {
        return p.k(p.l(b(f11), f10), j10);
    }

    public static /* synthetic */ long l(float f10, float f11, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = f14292a;
        }
        return k(f10, f11, j10);
    }

    public static final long m(long j10) {
        return androidx.collection.g.b(-p.h(j10), p.g(j10));
    }

    public static final float n(float f10) {
        return f10 * f10;
    }
}

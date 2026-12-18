package androidx.appcompat.app;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static u f721d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f724c;

    u() {
    }

    static u b() {
        if (f721d == null) {
            f721d = new u();
        }
        return f721d;
    }

    public void a(long j10, double d10, double d11) {
        float f10 = (j10 - 946728000000L) / 8.64E7f;
        float f11 = (0.01720197f * f10) + 6.24006f;
        double d12 = f11;
        double dSin = (Math.sin(d12) * 0.03341960161924362d) + d12 + (Math.sin(2.0f * f11) * 3.4906598739326E-4d) + (Math.sin(f11 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double d13 = (-d11) / 360.0d;
        double dRound = ((double) (Math.round(((double) (f10 - 9.0E-4f)) - d13) + 9.0E-4f)) + d13 + (Math.sin(d12) * 0.0053d) + (Math.sin(2.0d * dSin) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin) * Math.sin(0.4092797040939331d));
        double d14 = 0.01745329238474369d * d10;
        double dSin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d14) * Math.sin(dAsin))) / (Math.cos(d14) * Math.cos(dAsin));
        if (dSin2 >= 1.0d) {
            this.f724c = 1;
            this.f722a = -1L;
            this.f723b = -1L;
        } else {
            if (dSin2 <= -1.0d) {
                this.f724c = 0;
                this.f722a = -1L;
                this.f723b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin2) / 6.283185307179586d);
            this.f722a = Math.round((dRound + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dRound - dAcos) * 8.64E7d) + 946728000000L;
            this.f723b = jRound;
            if (jRound >= j10 || this.f722a <= j10) {
                this.f724c = 1;
            } else {
                this.f724c = 0;
            }
        }
    }
}

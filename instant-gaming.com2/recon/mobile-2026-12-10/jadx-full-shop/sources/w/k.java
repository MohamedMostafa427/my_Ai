package w;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class k implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f17867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f17868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f17869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f17870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f17871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f17872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f17873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f17874j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f17865a = 0.5d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17866b = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f17875k = 0;

    private void c(double d10) {
        if (d10 <= 0.0d) {
            return;
        }
        double d11 = this.f17867c;
        double d12 = this.f17865a;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d11 / ((double) this.f17873i)) * d10) * 4.0d)) + 1.0d);
        double d13 = d10 / ((double) iSqrt);
        int i10 = 0;
        while (i10 < iSqrt) {
            float f10 = this.f17871g;
            double d14 = this.f17868d;
            float f11 = this.f17872h;
            double d15 = d11;
            double d16 = ((-d11) * (((double) f10) - d14)) - (((double) f11) * d12);
            float f12 = this.f17873i;
            double d17 = d12;
            double d18 = ((double) f11) + (((d16 / ((double) f12)) * d13) / 2.0d);
            double d19 = ((((-((((double) f10) + ((d13 * d18) / 2.0d)) - d14)) * d15) - (d18 * d17)) / ((double) f12)) * d13;
            double d20 = ((double) f11) + (d19 / 2.0d);
            float f13 = f11 + ((float) d19);
            this.f17872h = f13;
            float f14 = f10 + ((float) (d20 * d13));
            this.f17871g = f14;
            int i11 = this.f17875k;
            if (i11 > 0) {
                if (f14 < 0.0f && (i11 & 1) == 1) {
                    this.f17871g = -f14;
                    this.f17872h = -f13;
                }
                float f15 = this.f17871g;
                if (f15 > 1.0f && (i11 & 2) == 2) {
                    this.f17871g = 2.0f - f15;
                    this.f17872h = -this.f17872h;
                }
            }
            i10++;
            d11 = d15;
            d12 = d17;
        }
    }

    @Override // w.m
    public boolean a() {
        double d10 = ((double) this.f17871g) - this.f17868d;
        double d11 = this.f17867c;
        double d12 = this.f17872h;
        return Math.sqrt((((d12 * d12) * ((double) this.f17873i)) + ((d11 * d10) * d10)) / d11) <= ((double) this.f17874j);
    }

    @Override // w.m
    public float b() {
        return 0.0f;
    }

    public void d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i10) {
        this.f17868d = f11;
        this.f17865a = f15;
        this.f17866b = false;
        this.f17871g = f10;
        this.f17869e = f12;
        this.f17867c = f14;
        this.f17873i = f13;
        this.f17874j = f16;
        this.f17875k = i10;
        this.f17870f = 0.0f;
    }

    @Override // w.m
    public float getInterpolation(float f10) {
        c(f10 - this.f17870f);
        this.f17870f = f10;
        if (a()) {
            this.f17871g = (float) this.f17868d;
        }
        return this.f17871g;
    }
}

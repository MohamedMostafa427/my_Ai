package w;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f17862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f17863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f17864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f17865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f17866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f17867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f17868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f17869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f17870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f17871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f17872k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f17874m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f17875n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f17876o;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f17873l = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f17877p = false;

    private float c(float f10) {
        this.f17877p = false;
        float f11 = this.f17865d;
        if (f10 <= f11) {
            float f12 = this.f17862a;
            return (f12 * f10) + ((((this.f17863b - f12) * f10) * f10) / (f11 * 2.0f));
        }
        int i10 = this.f17871j;
        if (i10 == 1) {
            return this.f17868g;
        }
        float f13 = f10 - f11;
        float f14 = this.f17866e;
        if (f13 < f14) {
            float f15 = this.f17868g;
            float f16 = this.f17863b;
            return f15 + (f16 * f13) + ((((this.f17864c - f16) * f13) * f13) / (f14 * 2.0f));
        }
        if (i10 == 2) {
            return this.f17869h;
        }
        float f17 = f13 - f14;
        float f18 = this.f17867f;
        if (f17 > f18) {
            this.f17877p = true;
            return this.f17870i;
        }
        float f19 = this.f17869h;
        float f20 = this.f17864c;
        return (f19 + (f20 * f17)) - (((f20 * f17) * f17) / (f18 * 2.0f));
    }

    private void f(float f10, float f11, float f12, float f13, float f14) {
        this.f17877p = false;
        this.f17870i = f11;
        if (f10 == 0.0f) {
            f10 = 1.0E-4f;
        }
        float f15 = f10 / f12;
        float f16 = (f15 * f10) / 2.0f;
        if (f10 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f11 - ((((-f10) / f12) * f10) / 2.0f)) * f12);
            if (fSqrt < f13) {
                this.f17872k = "backward accelerate, decelerate";
                this.f17871j = 2;
                this.f17862a = f10;
                this.f17863b = fSqrt;
                this.f17864c = 0.0f;
                float f17 = (fSqrt - f10) / f12;
                this.f17865d = f17;
                this.f17866e = fSqrt / f12;
                this.f17868g = ((f10 + fSqrt) * f17) / 2.0f;
                this.f17869h = f11;
                this.f17870i = f11;
                return;
            }
            this.f17872k = "backward accelerate cruse decelerate";
            this.f17871j = 3;
            this.f17862a = f10;
            this.f17863b = f13;
            this.f17864c = f13;
            float f18 = (f13 - f10) / f12;
            this.f17865d = f18;
            float f19 = f13 / f12;
            this.f17867f = f19;
            float f20 = ((f10 + f13) * f18) / 2.0f;
            float f21 = (f19 * f13) / 2.0f;
            this.f17866e = ((f11 - f20) - f21) / f13;
            this.f17868g = f20;
            this.f17869h = f11 - f21;
            this.f17870i = f11;
            return;
        }
        if (f16 >= f11) {
            this.f17872k = "hard stop";
            this.f17871j = 1;
            this.f17862a = f10;
            this.f17863b = 0.0f;
            this.f17868g = f11;
            this.f17865d = (2.0f * f11) / f10;
            return;
        }
        float f22 = f11 - f16;
        float f23 = f22 / f10;
        if (f23 + f15 < f14) {
            this.f17872k = "cruse decelerate";
            this.f17871j = 2;
            this.f17862a = f10;
            this.f17863b = f10;
            this.f17864c = 0.0f;
            this.f17868g = f22;
            this.f17869h = f11;
            this.f17865d = f23;
            this.f17866e = f15;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f12 * f11) + ((f10 * f10) / 2.0f));
        float f24 = (fSqrt2 - f10) / f12;
        this.f17865d = f24;
        float f25 = fSqrt2 / f12;
        this.f17866e = f25;
        if (fSqrt2 < f13) {
            this.f17872k = "accelerate decelerate";
            this.f17871j = 2;
            this.f17862a = f10;
            this.f17863b = fSqrt2;
            this.f17864c = 0.0f;
            this.f17865d = f24;
            this.f17866e = f25;
            this.f17868g = ((f10 + fSqrt2) * f24) / 2.0f;
            this.f17869h = f11;
            return;
        }
        this.f17872k = "accelerate cruse decelerate";
        this.f17871j = 3;
        this.f17862a = f10;
        this.f17863b = f13;
        this.f17864c = f13;
        float f26 = (f13 - f10) / f12;
        this.f17865d = f26;
        float f27 = f13 / f12;
        this.f17867f = f27;
        float f28 = ((f10 + f13) * f26) / 2.0f;
        float f29 = (f27 * f13) / 2.0f;
        this.f17866e = ((f11 - f28) - f29) / f13;
        this.f17868g = f28;
        this.f17869h = f11 - f29;
        this.f17870i = f11;
    }

    @Override // w.m
    public boolean a() {
        return b() < 1.0E-5f && Math.abs(this.f17870i - this.f17875n) < 1.0E-5f;
    }

    @Override // w.m
    public float b() {
        return this.f17873l ? -e(this.f17876o) : e(this.f17876o);
    }

    public void d(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f17877p = false;
        this.f17874m = f10;
        boolean z10 = f10 > f11;
        this.f17873l = z10;
        if (z10) {
            f(-f12, f10 - f11, f14, f15, f13);
        } else {
            f(f12, f11 - f10, f14, f15, f13);
        }
    }

    public float e(float f10) {
        float f11 = this.f17865d;
        if (f10 <= f11) {
            float f12 = this.f17862a;
            return f12 + (((this.f17863b - f12) * f10) / f11);
        }
        int i10 = this.f17871j;
        if (i10 == 1) {
            return 0.0f;
        }
        float f13 = f10 - f11;
        float f14 = this.f17866e;
        if (f13 < f14) {
            float f15 = this.f17863b;
            return f15 + (((this.f17864c - f15) * f13) / f14);
        }
        if (i10 == 2) {
            return 0.0f;
        }
        float f16 = f13 - f14;
        float f17 = this.f17867f;
        if (f16 >= f17) {
            return 0.0f;
        }
        float f18 = this.f17864c;
        return f18 - ((f16 * f18) / f17);
    }

    @Override // w.m
    public float getInterpolation(float f10) {
        float fC = c(f10);
        this.f17875n = fC;
        this.f17876o = f10;
        return this.f17873l ? this.f17874m - fC : this.f17874m + fC;
    }
}

package w;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f17877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f17878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f17879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f17880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f17881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f17882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f17883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f17884h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f17885i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f17886j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f17887k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f17889m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f17890n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f17891o;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f17888l = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f17892p = false;

    private float c(float f10) {
        this.f17892p = false;
        float f11 = this.f17880d;
        if (f10 <= f11) {
            float f12 = this.f17877a;
            return (f12 * f10) + ((((this.f17878b - f12) * f10) * f10) / (f11 * 2.0f));
        }
        int i10 = this.f17886j;
        if (i10 == 1) {
            return this.f17883g;
        }
        float f13 = f10 - f11;
        float f14 = this.f17881e;
        if (f13 < f14) {
            float f15 = this.f17883g;
            float f16 = this.f17878b;
            return f15 + (f16 * f13) + ((((this.f17879c - f16) * f13) * f13) / (f14 * 2.0f));
        }
        if (i10 == 2) {
            return this.f17884h;
        }
        float f17 = f13 - f14;
        float f18 = this.f17882f;
        if (f17 > f18) {
            this.f17892p = true;
            return this.f17885i;
        }
        float f19 = this.f17884h;
        float f20 = this.f17879c;
        return (f19 + (f20 * f17)) - (((f20 * f17) * f17) / (f18 * 2.0f));
    }

    private void f(float f10, float f11, float f12, float f13, float f14) {
        this.f17892p = false;
        this.f17885i = f11;
        if (f10 == 0.0f) {
            f10 = 1.0E-4f;
        }
        float f15 = f10 / f12;
        float f16 = (f15 * f10) / 2.0f;
        if (f10 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f11 - ((((-f10) / f12) * f10) / 2.0f)) * f12);
            if (fSqrt < f13) {
                this.f17887k = "backward accelerate, decelerate";
                this.f17886j = 2;
                this.f17877a = f10;
                this.f17878b = fSqrt;
                this.f17879c = 0.0f;
                float f17 = (fSqrt - f10) / f12;
                this.f17880d = f17;
                this.f17881e = fSqrt / f12;
                this.f17883g = ((f10 + fSqrt) * f17) / 2.0f;
                this.f17884h = f11;
                this.f17885i = f11;
                return;
            }
            this.f17887k = "backward accelerate cruse decelerate";
            this.f17886j = 3;
            this.f17877a = f10;
            this.f17878b = f13;
            this.f17879c = f13;
            float f18 = (f13 - f10) / f12;
            this.f17880d = f18;
            float f19 = f13 / f12;
            this.f17882f = f19;
            float f20 = ((f10 + f13) * f18) / 2.0f;
            float f21 = (f19 * f13) / 2.0f;
            this.f17881e = ((f11 - f20) - f21) / f13;
            this.f17883g = f20;
            this.f17884h = f11 - f21;
            this.f17885i = f11;
            return;
        }
        if (f16 >= f11) {
            this.f17887k = "hard stop";
            this.f17886j = 1;
            this.f17877a = f10;
            this.f17878b = 0.0f;
            this.f17883g = f11;
            this.f17880d = (2.0f * f11) / f10;
            return;
        }
        float f22 = f11 - f16;
        float f23 = f22 / f10;
        if (f23 + f15 < f14) {
            this.f17887k = "cruse decelerate";
            this.f17886j = 2;
            this.f17877a = f10;
            this.f17878b = f10;
            this.f17879c = 0.0f;
            this.f17883g = f22;
            this.f17884h = f11;
            this.f17880d = f23;
            this.f17881e = f15;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f12 * f11) + ((f10 * f10) / 2.0f));
        float f24 = (fSqrt2 - f10) / f12;
        this.f17880d = f24;
        float f25 = fSqrt2 / f12;
        this.f17881e = f25;
        if (fSqrt2 < f13) {
            this.f17887k = "accelerate decelerate";
            this.f17886j = 2;
            this.f17877a = f10;
            this.f17878b = fSqrt2;
            this.f17879c = 0.0f;
            this.f17880d = f24;
            this.f17881e = f25;
            this.f17883g = ((f10 + fSqrt2) * f24) / 2.0f;
            this.f17884h = f11;
            return;
        }
        this.f17887k = "accelerate cruse decelerate";
        this.f17886j = 3;
        this.f17877a = f10;
        this.f17878b = f13;
        this.f17879c = f13;
        float f26 = (f13 - f10) / f12;
        this.f17880d = f26;
        float f27 = f13 / f12;
        this.f17882f = f27;
        float f28 = ((f10 + f13) * f26) / 2.0f;
        float f29 = (f27 * f13) / 2.0f;
        this.f17881e = ((f11 - f28) - f29) / f13;
        this.f17883g = f28;
        this.f17884h = f11 - f29;
        this.f17885i = f11;
    }

    @Override // w.m
    public boolean a() {
        return b() < 1.0E-5f && Math.abs(this.f17885i - this.f17890n) < 1.0E-5f;
    }

    @Override // w.m
    public float b() {
        return this.f17888l ? -e(this.f17891o) : e(this.f17891o);
    }

    public void d(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f17892p = false;
        this.f17889m = f10;
        boolean z10 = f10 > f11;
        this.f17888l = z10;
        if (z10) {
            f(-f12, f10 - f11, f14, f15, f13);
        } else {
            f(f12, f11 - f10, f14, f15, f13);
        }
    }

    public float e(float f10) {
        float f11 = this.f17880d;
        if (f10 <= f11) {
            float f12 = this.f17877a;
            return f12 + (((this.f17878b - f12) * f10) / f11);
        }
        int i10 = this.f17886j;
        if (i10 == 1) {
            return 0.0f;
        }
        float f13 = f10 - f11;
        float f14 = this.f17881e;
        if (f13 < f14) {
            float f15 = this.f17878b;
            return f15 + (((this.f17879c - f15) * f13) / f14);
        }
        if (i10 == 2) {
            return 0.0f;
        }
        float f16 = f13 - f14;
        float f17 = this.f17882f;
        if (f16 >= f17) {
            return 0.0f;
        }
        float f18 = this.f17879c;
        return f18 - ((f16 * f18) / f17);
    }

    @Override // w.m
    public float getInterpolation(float f10) {
        float fC = c(f10);
        this.f17890n = fC;
        this.f17891o = f10;
        return this.f17888l ? this.f17889m - fC : this.f17889m + fC;
    }
}

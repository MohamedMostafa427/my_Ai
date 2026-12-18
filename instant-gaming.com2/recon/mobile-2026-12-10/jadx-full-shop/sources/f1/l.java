package f1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f13299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double f13300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f13302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f13303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f13304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f13305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f13306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f13307i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final h.o f13308j;

    public l() {
        this.f13299a = Math.sqrt(1500.0d);
        this.f13300b = 0.5d;
        this.f13301c = false;
        this.f13307i = Double.MAX_VALUE;
        this.f13308j = new h.o();
    }

    private void d() {
        if (this.f13301c) {
            return;
        }
        if (this.f13307i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d10 = this.f13300b;
        if (d10 > 1.0d) {
            double d11 = this.f13299a;
            this.f13304f = ((-d10) * d11) + (d11 * Math.sqrt((d10 * d10) - 1.0d));
            double d12 = this.f13300b;
            double d13 = this.f13299a;
            this.f13305g = ((-d12) * d13) - (d13 * Math.sqrt((d12 * d12) - 1.0d));
        } else if (d10 >= 0.0d && d10 < 1.0d) {
            this.f13306h = this.f13299a * Math.sqrt(1.0d - (d10 * d10));
        }
        this.f13301c = true;
    }

    public float a() {
        return (float) this.f13300b;
    }

    public float b() {
        return (float) this.f13307i;
    }

    public float c() {
        double d10 = this.f13299a;
        return (float) (d10 * d10);
    }

    public boolean e(float f10, float f11) {
        return ((double) Math.abs(f11)) < this.f13303e && ((double) Math.abs(f10 - b())) < this.f13302d;
    }

    public l f(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f13300b = f10;
        this.f13301c = false;
        return this;
    }

    public l g(float f10) {
        this.f13307i = f10;
        return this;
    }

    public l h(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f13299a = Math.sqrt(f10);
        this.f13301c = false;
        return this;
    }

    void i(double d10) {
        double dAbs = Math.abs(d10);
        this.f13302d = dAbs;
        this.f13303e = dAbs * 62.5d;
    }

    h.o j(double d10, double d11, long j10) {
        double dPow;
        double dCos;
        d();
        double d12 = j10 / 1000.0d;
        double d13 = d10 - this.f13307i;
        double d14 = this.f13300b;
        if (d14 > 1.0d) {
            double d15 = this.f13305g;
            double d16 = this.f13304f;
            double d17 = d13 - (((d15 * d13) - d11) / (d15 - d16));
            double d18 = ((d13 * d15) - d11) / (d15 - d16);
            dPow = (Math.pow(2.718281828459045d, d15 * d12) * d17) + (Math.pow(2.718281828459045d, this.f13304f * d12) * d18);
            double d19 = this.f13305g;
            double dPow2 = d17 * d19 * Math.pow(2.718281828459045d, d19 * d12);
            double d20 = this.f13304f;
            dCos = dPow2 + (d18 * d20 * Math.pow(2.718281828459045d, d20 * d12));
        } else if (d14 == 1.0d) {
            double d21 = this.f13299a;
            double d22 = d11 + (d21 * d13);
            double d23 = d13 + (d22 * d12);
            dPow = Math.pow(2.718281828459045d, (-d21) * d12) * d23;
            double dPow3 = d23 * Math.pow(2.718281828459045d, (-this.f13299a) * d12);
            double d24 = this.f13299a;
            dCos = (d22 * Math.pow(2.718281828459045d, (-d24) * d12)) + (dPow3 * (-d24));
        } else {
            double d25 = 1.0d / this.f13306h;
            double d26 = this.f13299a;
            double d27 = d25 * ((d14 * d26 * d13) + d11);
            dPow = Math.pow(2.718281828459045d, (-d14) * d26 * d12) * ((Math.cos(this.f13306h * d12) * d13) + (Math.sin(this.f13306h * d12) * d27));
            double d28 = this.f13299a;
            double d29 = this.f13300b;
            double dPow4 = Math.pow(2.718281828459045d, (-d29) * d28 * d12);
            double d30 = this.f13306h;
            double dSin = (-d30) * d13 * Math.sin(d30 * d12);
            double d31 = this.f13306h;
            dCos = ((-d28) * dPow * d29) + (dPow4 * (dSin + (d27 * d31 * Math.cos(d31 * d12))));
        }
        h.o oVar = this.f13308j;
        oVar.f13296a = (float) (dPow + this.f13307i);
        oVar.f13297b = (float) dCos;
        return oVar;
    }

    public l(float f10) {
        this.f13299a = Math.sqrt(1500.0d);
        this.f13300b = 0.5d;
        this.f13301c = false;
        this.f13307i = Double.MAX_VALUE;
        this.f13308j = new h.o();
        this.f13307i = f10;
    }
}

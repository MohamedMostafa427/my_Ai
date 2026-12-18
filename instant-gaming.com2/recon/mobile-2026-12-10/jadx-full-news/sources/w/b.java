package w;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double f17784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double[] f17785b;

        a(double d10, double[] dArr) {
            this.f17784a = d10;
            this.f17785b = dArr;
        }

        @Override // w.b
        public double c(double d10, int i10) {
            return this.f17785b[i10];
        }

        @Override // w.b
        public void d(double d10, double[] dArr) {
            double[] dArr2 = this.f17785b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // w.b
        public void e(double d10, float[] fArr) {
            int i10 = 0;
            while (true) {
                double[] dArr = this.f17785b;
                if (i10 >= dArr.length) {
                    return;
                }
                fArr[i10] = (float) dArr[i10];
                i10++;
            }
        }

        @Override // w.b
        public double f(double d10, int i10) {
            return 0.0d;
        }

        @Override // w.b
        public void g(double d10, double[] dArr) {
            for (int i10 = 0; i10 < this.f17785b.length; i10++) {
                dArr[i10] = 0.0d;
            }
        }

        @Override // w.b
        public double[] h() {
            return new double[]{this.f17784a};
        }
    }

    public static b a(int i10, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i10 = 2;
        }
        if (i10 != 0) {
            return i10 != 2 ? new f(dArr, dArr2) : new a(dArr[0], dArr2[0]);
        }
        return new g(dArr, dArr2);
    }

    public static b b(int[] iArr, double[] dArr, double[][] dArr2) {
        return new w.a(iArr, dArr, dArr2);
    }

    public abstract double c(double d10, int i10);

    public abstract void d(double d10, double[] dArr);

    public abstract void e(double d10, float[] fArr);

    public abstract double f(double d10, int i10);

    public abstract void g(double d10, double[] dArr);

    public abstract double[] h();
}

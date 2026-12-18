package w;

import com.karumi.dexter.R;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double[] f17762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    C0259a[] f17763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17764c = true;

    /* JADX INFO: renamed from: w.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class C0259a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static double[] f17765s = new double[91];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double[] f17766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f17767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        double f17768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        double f17769d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        double f17770e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        double f17771f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double f17772g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        double f17773h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        double f17774i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        double f17775j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        double f17776k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        double f17777l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        double f17778m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double f17779n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double f17780o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        double f17781p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f17782q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f17783r;

        C0259a(int i10, double d10, double d11, double d12, double d13, double d14, double d15) {
            this.f17783r = false;
            double d16 = d14 - d12;
            double d17 = d15 - d13;
            if (i10 == 1) {
                this.f17782q = true;
            } else if (i10 == 4) {
                this.f17782q = d17 > 0.0d;
            } else if (i10 != 5) {
                this.f17782q = false;
            } else {
                this.f17782q = d17 < 0.0d;
            }
            this.f17768c = d10;
            this.f17769d = d11;
            this.f17774i = 1.0d / (d11 - d10);
            if (3 == i10) {
                this.f17783r = true;
            }
            if (!this.f17783r && Math.abs(d16) >= 0.001d && Math.abs(d17) >= 0.001d) {
                this.f17766a = new double[R.styleable.AppCompatTheme_switchStyle];
                boolean z10 = this.f17782q;
                this.f17775j = d16 * ((double) (z10 ? -1 : 1));
                this.f17776k = d17 * ((double) (z10 ? 1 : -1));
                this.f17777l = z10 ? d14 : d12;
                this.f17778m = z10 ? d13 : d15;
                a(d12, d13, d14, d15);
                this.f17779n = this.f17767b * this.f17774i;
                return;
            }
            this.f17783r = true;
            this.f17770e = d12;
            this.f17771f = d14;
            this.f17772g = d13;
            this.f17773h = d15;
            double dHypot = Math.hypot(d17, d16);
            this.f17767b = dHypot;
            this.f17779n = dHypot * this.f17774i;
            double d18 = this.f17769d;
            double d19 = this.f17768c;
            this.f17777l = d16 / (d18 - d19);
            this.f17778m = d17 / (d18 - d19);
        }

        private void a(double d10, double d11, double d12, double d13) {
            double d14 = d12 - d10;
            double d15 = d11 - d13;
            int i10 = 0;
            double dHypot = 0.0d;
            double d16 = 0.0d;
            double d17 = 0.0d;
            while (true) {
                double[] dArr = f17765s;
                if (i10 >= dArr.length) {
                    break;
                }
                int i11 = i10;
                double radians = Math.toRadians((((double) i10) * 90.0d) / ((double) (dArr.length - 1)));
                double dSin = Math.sin(radians) * d14;
                double dCos = Math.cos(radians) * d15;
                if (i11 > 0) {
                    dHypot += Math.hypot(dSin - d16, dCos - d17);
                    f17765s[i11] = dHypot;
                }
                i10 = i11 + 1;
                d16 = dSin;
                d17 = dCos;
            }
            this.f17767b = dHypot;
            int i12 = 0;
            while (true) {
                double[] dArr2 = f17765s;
                if (i12 >= dArr2.length) {
                    break;
                }
                dArr2[i12] = dArr2[i12] / dHypot;
                i12++;
            }
            int i13 = 0;
            while (true) {
                double[] dArr3 = this.f17766a;
                if (i13 >= dArr3.length) {
                    return;
                }
                double length = ((double) i13) / ((double) (dArr3.length - 1));
                int iBinarySearch = Arrays.binarySearch(f17765s, length);
                if (iBinarySearch >= 0) {
                    this.f17766a[i13] = ((double) iBinarySearch) / ((double) (f17765s.length - 1));
                } else if (iBinarySearch == -1) {
                    this.f17766a[i13] = 0.0d;
                } else {
                    int i14 = -iBinarySearch;
                    int i15 = i14 - 2;
                    double[] dArr4 = f17765s;
                    double d18 = dArr4[i15];
                    this.f17766a[i13] = (((double) i15) + ((length - d18) / (dArr4[i14 - 1] - d18))) / ((double) (dArr4.length - 1));
                }
                i13++;
            }
        }

        double b() {
            double d10 = this.f17775j * this.f17781p;
            double dHypot = this.f17779n / Math.hypot(d10, (-this.f17776k) * this.f17780o);
            return this.f17782q ? (-d10) * dHypot : d10 * dHypot;
        }

        double c() {
            double d10 = this.f17775j * this.f17781p;
            double d11 = (-this.f17776k) * this.f17780o;
            double dHypot = this.f17779n / Math.hypot(d10, d11);
            return this.f17782q ? (-d11) * dHypot : d11 * dHypot;
        }

        public double d(double d10) {
            return this.f17777l;
        }

        public double e(double d10) {
            return this.f17778m;
        }

        public double f(double d10) {
            double d11 = (d10 - this.f17768c) * this.f17774i;
            double d12 = this.f17770e;
            return d12 + (d11 * (this.f17771f - d12));
        }

        public double g(double d10) {
            double d11 = (d10 - this.f17768c) * this.f17774i;
            double d12 = this.f17772g;
            return d12 + (d11 * (this.f17773h - d12));
        }

        double h() {
            return this.f17777l + (this.f17775j * this.f17780o);
        }

        double i() {
            return this.f17778m + (this.f17776k * this.f17781p);
        }

        double j(double d10) {
            if (d10 <= 0.0d) {
                return 0.0d;
            }
            if (d10 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f17766a;
            double length = d10 * ((double) (dArr.length - 1));
            int i10 = (int) length;
            double d11 = length - ((double) i10);
            double d12 = dArr[i10];
            return d12 + (d11 * (dArr[i10 + 1] - d12));
        }

        void k(double d10) {
            double dJ = j((this.f17782q ? this.f17769d - d10 : d10 - this.f17768c) * this.f17774i) * 1.5707963267948966d;
            this.f17780o = Math.sin(dJ);
            this.f17781p = Math.cos(dJ);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    public a(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f17762a = dArr;
        this.f17763b = new C0259a[dArr.length - 1];
        int i10 = 1;
        int i11 = 1;
        int i12 = 0;
        while (true) {
            C0259a[] c0259aArr = this.f17763b;
            if (i12 >= c0259aArr.length) {
                return;
            }
            int i13 = iArr[i12];
            int i14 = 3;
            if (i13 != 0) {
                if (i13 == 1) {
                    i10 = 1;
                    i14 = i10;
                } else {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            i14 = 4;
                            if (i13 != 4) {
                                i14 = 5;
                                if (i13 != 5) {
                                    i14 = i11;
                                }
                            }
                        } else {
                            if (i10 != 1) {
                                i10 = 1;
                            }
                            i14 = i10;
                        }
                    }
                    i10 = 2;
                    i14 = i10;
                }
            }
            double d10 = dArr[i12];
            int i15 = i12 + 1;
            double d11 = dArr[i15];
            double[] dArr3 = dArr2[i12];
            double d12 = dArr3[0];
            double d13 = dArr3[1];
            double[] dArr4 = dArr2[i15];
            c0259aArr[i12] = new C0259a(i14, d10, d11, d12, d13, dArr4[0], dArr4[1]);
            i12 = i15;
            i11 = i14;
        }
    }

    @Override // w.b
    public double c(double d10, int i10) {
        double dG;
        double dE;
        double dI;
        double dC;
        double dG2;
        double dE2;
        int i11 = 0;
        if (this.f17764c) {
            C0259a[] c0259aArr = this.f17763b;
            C0259a c0259a = c0259aArr[0];
            double d11 = c0259a.f17768c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c0259a.f17783r) {
                    if (i10 == 0) {
                        dG2 = c0259a.f(d11);
                        dE2 = this.f17763b[0].d(d11);
                    } else {
                        dG2 = c0259a.g(d11);
                        dE2 = this.f17763b[0].e(d11);
                    }
                    return dG2 + (d12 * dE2);
                }
                c0259a.k(d11);
                if (i10 == 0) {
                    dI = this.f17763b[0].h();
                    dC = this.f17763b[0].b();
                } else {
                    dI = this.f17763b[0].i();
                    dC = this.f17763b[0].c();
                }
                return dI + (d12 * dC);
            }
            if (d10 > c0259aArr[c0259aArr.length - 1].f17769d) {
                double d13 = c0259aArr[c0259aArr.length - 1].f17769d;
                double d14 = d10 - d13;
                int length = c0259aArr.length - 1;
                if (i10 == 0) {
                    dG = c0259aArr[length].f(d13);
                    dE = this.f17763b[length].d(d13);
                } else {
                    dG = c0259aArr[length].g(d13);
                    dE = this.f17763b[length].e(d13);
                }
                return dG + (d14 * dE);
            }
        } else {
            C0259a[] c0259aArr2 = this.f17763b;
            double d15 = c0259aArr2[0].f17768c;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > c0259aArr2[c0259aArr2.length - 1].f17769d) {
                d10 = c0259aArr2[c0259aArr2.length - 1].f17769d;
            }
        }
        while (true) {
            C0259a[] c0259aArr3 = this.f17763b;
            if (i11 >= c0259aArr3.length) {
                return Double.NaN;
            }
            C0259a c0259a2 = c0259aArr3[i11];
            if (d10 <= c0259a2.f17769d) {
                if (c0259a2.f17783r) {
                    return i10 == 0 ? c0259a2.f(d10) : c0259a2.g(d10);
                }
                c0259a2.k(d10);
                return i10 == 0 ? this.f17763b[i11].h() : this.f17763b[i11].i();
            }
            i11++;
        }
    }

    @Override // w.b
    public void d(double d10, double[] dArr) {
        if (this.f17764c) {
            C0259a[] c0259aArr = this.f17763b;
            C0259a c0259a = c0259aArr[0];
            double d11 = c0259a.f17768c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c0259a.f17783r) {
                    dArr[0] = c0259a.f(d11) + (this.f17763b[0].d(d11) * d12);
                    dArr[1] = this.f17763b[0].g(d11) + (d12 * this.f17763b[0].e(d11));
                    return;
                } else {
                    c0259a.k(d11);
                    dArr[0] = this.f17763b[0].h() + (this.f17763b[0].b() * d12);
                    dArr[1] = this.f17763b[0].i() + (d12 * this.f17763b[0].c());
                    return;
                }
            }
            if (d10 > c0259aArr[c0259aArr.length - 1].f17769d) {
                double d13 = c0259aArr[c0259aArr.length - 1].f17769d;
                double d14 = d10 - d13;
                int length = c0259aArr.length - 1;
                C0259a c0259a2 = c0259aArr[length];
                if (c0259a2.f17783r) {
                    dArr[0] = c0259a2.f(d13) + (this.f17763b[length].d(d13) * d14);
                    dArr[1] = this.f17763b[length].g(d13) + (d14 * this.f17763b[length].e(d13));
                    return;
                } else {
                    c0259a2.k(d10);
                    dArr[0] = this.f17763b[length].h() + (this.f17763b[length].b() * d14);
                    dArr[1] = this.f17763b[length].i() + (d14 * this.f17763b[length].c());
                    return;
                }
            }
        } else {
            C0259a[] c0259aArr2 = this.f17763b;
            double d15 = c0259aArr2[0].f17768c;
            if (d10 < d15) {
                d10 = d15;
            }
            if (d10 > c0259aArr2[c0259aArr2.length - 1].f17769d) {
                d10 = c0259aArr2[c0259aArr2.length - 1].f17769d;
            }
        }
        int i10 = 0;
        while (true) {
            C0259a[] c0259aArr3 = this.f17763b;
            if (i10 >= c0259aArr3.length) {
                return;
            }
            C0259a c0259a3 = c0259aArr3[i10];
            if (d10 <= c0259a3.f17769d) {
                if (c0259a3.f17783r) {
                    dArr[0] = c0259a3.f(d10);
                    dArr[1] = this.f17763b[i10].g(d10);
                    return;
                } else {
                    c0259a3.k(d10);
                    dArr[0] = this.f17763b[i10].h();
                    dArr[1] = this.f17763b[i10].i();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // w.b
    public void e(double d10, float[] fArr) {
        if (this.f17764c) {
            C0259a[] c0259aArr = this.f17763b;
            C0259a c0259a = c0259aArr[0];
            double d11 = c0259a.f17768c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c0259a.f17783r) {
                    fArr[0] = (float) (c0259a.f(d11) + (this.f17763b[0].d(d11) * d12));
                    fArr[1] = (float) (this.f17763b[0].g(d11) + (d12 * this.f17763b[0].e(d11)));
                    return;
                } else {
                    c0259a.k(d11);
                    fArr[0] = (float) (this.f17763b[0].h() + (this.f17763b[0].b() * d12));
                    fArr[1] = (float) (this.f17763b[0].i() + (d12 * this.f17763b[0].c()));
                    return;
                }
            }
            if (d10 > c0259aArr[c0259aArr.length - 1].f17769d) {
                double d13 = c0259aArr[c0259aArr.length - 1].f17769d;
                double d14 = d10 - d13;
                int length = c0259aArr.length - 1;
                C0259a c0259a2 = c0259aArr[length];
                if (c0259a2.f17783r) {
                    fArr[0] = (float) (c0259a2.f(d13) + (this.f17763b[length].d(d13) * d14));
                    fArr[1] = (float) (this.f17763b[length].g(d13) + (d14 * this.f17763b[length].e(d13)));
                    return;
                } else {
                    c0259a2.k(d10);
                    fArr[0] = (float) this.f17763b[length].h();
                    fArr[1] = (float) this.f17763b[length].i();
                    return;
                }
            }
        } else {
            C0259a[] c0259aArr2 = this.f17763b;
            double d15 = c0259aArr2[0].f17768c;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > c0259aArr2[c0259aArr2.length - 1].f17769d) {
                d10 = c0259aArr2[c0259aArr2.length - 1].f17769d;
            }
        }
        int i10 = 0;
        while (true) {
            C0259a[] c0259aArr3 = this.f17763b;
            if (i10 >= c0259aArr3.length) {
                return;
            }
            C0259a c0259a3 = c0259aArr3[i10];
            if (d10 <= c0259a3.f17769d) {
                if (c0259a3.f17783r) {
                    fArr[0] = (float) c0259a3.f(d10);
                    fArr[1] = (float) this.f17763b[i10].g(d10);
                    return;
                } else {
                    c0259a3.k(d10);
                    fArr[0] = (float) this.f17763b[i10].h();
                    fArr[1] = (float) this.f17763b[i10].i();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // w.b
    public double f(double d10, int i10) {
        C0259a[] c0259aArr = this.f17763b;
        int i11 = 0;
        double d11 = c0259aArr[0].f17768c;
        if (d10 < d11) {
            d10 = d11;
        }
        if (d10 > c0259aArr[c0259aArr.length - 1].f17769d) {
            d10 = c0259aArr[c0259aArr.length - 1].f17769d;
        }
        while (true) {
            C0259a[] c0259aArr2 = this.f17763b;
            if (i11 >= c0259aArr2.length) {
                return Double.NaN;
            }
            C0259a c0259a = c0259aArr2[i11];
            if (d10 <= c0259a.f17769d) {
                if (c0259a.f17783r) {
                    return i10 == 0 ? c0259a.d(d10) : c0259a.e(d10);
                }
                c0259a.k(d10);
                return i10 == 0 ? this.f17763b[i11].b() : this.f17763b[i11].c();
            }
            i11++;
        }
    }

    @Override // w.b
    public void g(double d10, double[] dArr) {
        C0259a[] c0259aArr = this.f17763b;
        double d11 = c0259aArr[0].f17768c;
        if (d10 < d11) {
            d10 = d11;
        } else if (d10 > c0259aArr[c0259aArr.length - 1].f17769d) {
            d10 = c0259aArr[c0259aArr.length - 1].f17769d;
        }
        int i10 = 0;
        while (true) {
            C0259a[] c0259aArr2 = this.f17763b;
            if (i10 >= c0259aArr2.length) {
                return;
            }
            C0259a c0259a = c0259aArr2[i10];
            if (d10 <= c0259a.f17769d) {
                if (c0259a.f17783r) {
                    dArr[0] = c0259a.d(d10);
                    dArr[1] = this.f17763b[i10].e(d10);
                    return;
                } else {
                    c0259a.k(d10);
                    dArr[0] = this.f17763b[i10].b();
                    dArr[1] = this.f17763b[i10].c();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // w.b
    public double[] h() {
        return this.f17762a;
    }
}

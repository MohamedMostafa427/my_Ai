package w;

import com.karumi.dexter.R;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double[] f17777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    C0260a[] f17778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17779c = true;

    /* JADX INFO: renamed from: w.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class C0260a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static double[] f17780s = new double[91];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double[] f17781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f17782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        double f17783c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        double f17784d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        double f17785e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        double f17786f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double f17787g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        double f17788h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        double f17789i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        double f17790j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        double f17791k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        double f17792l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        double f17793m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double f17794n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double f17795o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        double f17796p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f17797q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f17798r;

        C0260a(int i10, double d10, double d11, double d12, double d13, double d14, double d15) {
            this.f17798r = false;
            double d16 = d14 - d12;
            double d17 = d15 - d13;
            if (i10 == 1) {
                this.f17797q = true;
            } else if (i10 == 4) {
                this.f17797q = d17 > 0.0d;
            } else if (i10 != 5) {
                this.f17797q = false;
            } else {
                this.f17797q = d17 < 0.0d;
            }
            this.f17783c = d10;
            this.f17784d = d11;
            this.f17789i = 1.0d / (d11 - d10);
            if (3 == i10) {
                this.f17798r = true;
            }
            if (!this.f17798r && Math.abs(d16) >= 0.001d && Math.abs(d17) >= 0.001d) {
                this.f17781a = new double[R.styleable.AppCompatTheme_switchStyle];
                boolean z10 = this.f17797q;
                this.f17790j = d16 * ((double) (z10 ? -1 : 1));
                this.f17791k = d17 * ((double) (z10 ? 1 : -1));
                this.f17792l = z10 ? d14 : d12;
                this.f17793m = z10 ? d13 : d15;
                a(d12, d13, d14, d15);
                this.f17794n = this.f17782b * this.f17789i;
                return;
            }
            this.f17798r = true;
            this.f17785e = d12;
            this.f17786f = d14;
            this.f17787g = d13;
            this.f17788h = d15;
            double dHypot = Math.hypot(d17, d16);
            this.f17782b = dHypot;
            this.f17794n = dHypot * this.f17789i;
            double d18 = this.f17784d;
            double d19 = this.f17783c;
            this.f17792l = d16 / (d18 - d19);
            this.f17793m = d17 / (d18 - d19);
        }

        private void a(double d10, double d11, double d12, double d13) {
            double d14 = d12 - d10;
            double d15 = d11 - d13;
            int i10 = 0;
            double dHypot = 0.0d;
            double d16 = 0.0d;
            double d17 = 0.0d;
            while (true) {
                double[] dArr = f17780s;
                if (i10 >= dArr.length) {
                    break;
                }
                int i11 = i10;
                double radians = Math.toRadians((((double) i10) * 90.0d) / ((double) (dArr.length - 1)));
                double dSin = Math.sin(radians) * d14;
                double dCos = Math.cos(radians) * d15;
                if (i11 > 0) {
                    dHypot += Math.hypot(dSin - d16, dCos - d17);
                    f17780s[i11] = dHypot;
                }
                i10 = i11 + 1;
                d16 = dSin;
                d17 = dCos;
            }
            this.f17782b = dHypot;
            int i12 = 0;
            while (true) {
                double[] dArr2 = f17780s;
                if (i12 >= dArr2.length) {
                    break;
                }
                dArr2[i12] = dArr2[i12] / dHypot;
                i12++;
            }
            int i13 = 0;
            while (true) {
                double[] dArr3 = this.f17781a;
                if (i13 >= dArr3.length) {
                    return;
                }
                double length = ((double) i13) / ((double) (dArr3.length - 1));
                int iBinarySearch = Arrays.binarySearch(f17780s, length);
                if (iBinarySearch >= 0) {
                    this.f17781a[i13] = ((double) iBinarySearch) / ((double) (f17780s.length - 1));
                } else if (iBinarySearch == -1) {
                    this.f17781a[i13] = 0.0d;
                } else {
                    int i14 = -iBinarySearch;
                    int i15 = i14 - 2;
                    double[] dArr4 = f17780s;
                    double d18 = dArr4[i15];
                    this.f17781a[i13] = (((double) i15) + ((length - d18) / (dArr4[i14 - 1] - d18))) / ((double) (dArr4.length - 1));
                }
                i13++;
            }
        }

        double b() {
            double d10 = this.f17790j * this.f17796p;
            double dHypot = this.f17794n / Math.hypot(d10, (-this.f17791k) * this.f17795o);
            return this.f17797q ? (-d10) * dHypot : d10 * dHypot;
        }

        double c() {
            double d10 = this.f17790j * this.f17796p;
            double d11 = (-this.f17791k) * this.f17795o;
            double dHypot = this.f17794n / Math.hypot(d10, d11);
            return this.f17797q ? (-d11) * dHypot : d11 * dHypot;
        }

        public double d(double d10) {
            return this.f17792l;
        }

        public double e(double d10) {
            return this.f17793m;
        }

        public double f(double d10) {
            double d11 = (d10 - this.f17783c) * this.f17789i;
            double d12 = this.f17785e;
            return d12 + (d11 * (this.f17786f - d12));
        }

        public double g(double d10) {
            double d11 = (d10 - this.f17783c) * this.f17789i;
            double d12 = this.f17787g;
            return d12 + (d11 * (this.f17788h - d12));
        }

        double h() {
            return this.f17792l + (this.f17790j * this.f17795o);
        }

        double i() {
            return this.f17793m + (this.f17791k * this.f17796p);
        }

        double j(double d10) {
            if (d10 <= 0.0d) {
                return 0.0d;
            }
            if (d10 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f17781a;
            double length = d10 * ((double) (dArr.length - 1));
            int i10 = (int) length;
            double d11 = length - ((double) i10);
            double d12 = dArr[i10];
            return d12 + (d11 * (dArr[i10 + 1] - d12));
        }

        void k(double d10) {
            double dJ = j((this.f17797q ? this.f17784d - d10 : d10 - this.f17783c) * this.f17789i) * 1.5707963267948966d;
            this.f17795o = Math.sin(dJ);
            this.f17796p = Math.cos(dJ);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    public a(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f17777a = dArr;
        this.f17778b = new C0260a[dArr.length - 1];
        int i10 = 1;
        int i11 = 1;
        int i12 = 0;
        while (true) {
            C0260a[] c0260aArr = this.f17778b;
            if (i12 >= c0260aArr.length) {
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
            c0260aArr[i12] = new C0260a(i14, d10, d11, d12, d13, dArr4[0], dArr4[1]);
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
        if (this.f17779c) {
            C0260a[] c0260aArr = this.f17778b;
            C0260a c0260a = c0260aArr[0];
            double d11 = c0260a.f17783c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c0260a.f17798r) {
                    if (i10 == 0) {
                        dG2 = c0260a.f(d11);
                        dE2 = this.f17778b[0].d(d11);
                    } else {
                        dG2 = c0260a.g(d11);
                        dE2 = this.f17778b[0].e(d11);
                    }
                    return dG2 + (d12 * dE2);
                }
                c0260a.k(d11);
                if (i10 == 0) {
                    dI = this.f17778b[0].h();
                    dC = this.f17778b[0].b();
                } else {
                    dI = this.f17778b[0].i();
                    dC = this.f17778b[0].c();
                }
                return dI + (d12 * dC);
            }
            if (d10 > c0260aArr[c0260aArr.length - 1].f17784d) {
                double d13 = c0260aArr[c0260aArr.length - 1].f17784d;
                double d14 = d10 - d13;
                int length = c0260aArr.length - 1;
                if (i10 == 0) {
                    dG = c0260aArr[length].f(d13);
                    dE = this.f17778b[length].d(d13);
                } else {
                    dG = c0260aArr[length].g(d13);
                    dE = this.f17778b[length].e(d13);
                }
                return dG + (d14 * dE);
            }
        } else {
            C0260a[] c0260aArr2 = this.f17778b;
            double d15 = c0260aArr2[0].f17783c;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > c0260aArr2[c0260aArr2.length - 1].f17784d) {
                d10 = c0260aArr2[c0260aArr2.length - 1].f17784d;
            }
        }
        while (true) {
            C0260a[] c0260aArr3 = this.f17778b;
            if (i11 >= c0260aArr3.length) {
                return Double.NaN;
            }
            C0260a c0260a2 = c0260aArr3[i11];
            if (d10 <= c0260a2.f17784d) {
                if (c0260a2.f17798r) {
                    return i10 == 0 ? c0260a2.f(d10) : c0260a2.g(d10);
                }
                c0260a2.k(d10);
                return i10 == 0 ? this.f17778b[i11].h() : this.f17778b[i11].i();
            }
            i11++;
        }
    }

    @Override // w.b
    public void d(double d10, double[] dArr) {
        if (this.f17779c) {
            C0260a[] c0260aArr = this.f17778b;
            C0260a c0260a = c0260aArr[0];
            double d11 = c0260a.f17783c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c0260a.f17798r) {
                    dArr[0] = c0260a.f(d11) + (this.f17778b[0].d(d11) * d12);
                    dArr[1] = this.f17778b[0].g(d11) + (d12 * this.f17778b[0].e(d11));
                    return;
                } else {
                    c0260a.k(d11);
                    dArr[0] = this.f17778b[0].h() + (this.f17778b[0].b() * d12);
                    dArr[1] = this.f17778b[0].i() + (d12 * this.f17778b[0].c());
                    return;
                }
            }
            if (d10 > c0260aArr[c0260aArr.length - 1].f17784d) {
                double d13 = c0260aArr[c0260aArr.length - 1].f17784d;
                double d14 = d10 - d13;
                int length = c0260aArr.length - 1;
                C0260a c0260a2 = c0260aArr[length];
                if (c0260a2.f17798r) {
                    dArr[0] = c0260a2.f(d13) + (this.f17778b[length].d(d13) * d14);
                    dArr[1] = this.f17778b[length].g(d13) + (d14 * this.f17778b[length].e(d13));
                    return;
                } else {
                    c0260a2.k(d10);
                    dArr[0] = this.f17778b[length].h() + (this.f17778b[length].b() * d14);
                    dArr[1] = this.f17778b[length].i() + (d14 * this.f17778b[length].c());
                    return;
                }
            }
        } else {
            C0260a[] c0260aArr2 = this.f17778b;
            double d15 = c0260aArr2[0].f17783c;
            if (d10 < d15) {
                d10 = d15;
            }
            if (d10 > c0260aArr2[c0260aArr2.length - 1].f17784d) {
                d10 = c0260aArr2[c0260aArr2.length - 1].f17784d;
            }
        }
        int i10 = 0;
        while (true) {
            C0260a[] c0260aArr3 = this.f17778b;
            if (i10 >= c0260aArr3.length) {
                return;
            }
            C0260a c0260a3 = c0260aArr3[i10];
            if (d10 <= c0260a3.f17784d) {
                if (c0260a3.f17798r) {
                    dArr[0] = c0260a3.f(d10);
                    dArr[1] = this.f17778b[i10].g(d10);
                    return;
                } else {
                    c0260a3.k(d10);
                    dArr[0] = this.f17778b[i10].h();
                    dArr[1] = this.f17778b[i10].i();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // w.b
    public void e(double d10, float[] fArr) {
        if (this.f17779c) {
            C0260a[] c0260aArr = this.f17778b;
            C0260a c0260a = c0260aArr[0];
            double d11 = c0260a.f17783c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c0260a.f17798r) {
                    fArr[0] = (float) (c0260a.f(d11) + (this.f17778b[0].d(d11) * d12));
                    fArr[1] = (float) (this.f17778b[0].g(d11) + (d12 * this.f17778b[0].e(d11)));
                    return;
                } else {
                    c0260a.k(d11);
                    fArr[0] = (float) (this.f17778b[0].h() + (this.f17778b[0].b() * d12));
                    fArr[1] = (float) (this.f17778b[0].i() + (d12 * this.f17778b[0].c()));
                    return;
                }
            }
            if (d10 > c0260aArr[c0260aArr.length - 1].f17784d) {
                double d13 = c0260aArr[c0260aArr.length - 1].f17784d;
                double d14 = d10 - d13;
                int length = c0260aArr.length - 1;
                C0260a c0260a2 = c0260aArr[length];
                if (c0260a2.f17798r) {
                    fArr[0] = (float) (c0260a2.f(d13) + (this.f17778b[length].d(d13) * d14));
                    fArr[1] = (float) (this.f17778b[length].g(d13) + (d14 * this.f17778b[length].e(d13)));
                    return;
                } else {
                    c0260a2.k(d10);
                    fArr[0] = (float) this.f17778b[length].h();
                    fArr[1] = (float) this.f17778b[length].i();
                    return;
                }
            }
        } else {
            C0260a[] c0260aArr2 = this.f17778b;
            double d15 = c0260aArr2[0].f17783c;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > c0260aArr2[c0260aArr2.length - 1].f17784d) {
                d10 = c0260aArr2[c0260aArr2.length - 1].f17784d;
            }
        }
        int i10 = 0;
        while (true) {
            C0260a[] c0260aArr3 = this.f17778b;
            if (i10 >= c0260aArr3.length) {
                return;
            }
            C0260a c0260a3 = c0260aArr3[i10];
            if (d10 <= c0260a3.f17784d) {
                if (c0260a3.f17798r) {
                    fArr[0] = (float) c0260a3.f(d10);
                    fArr[1] = (float) this.f17778b[i10].g(d10);
                    return;
                } else {
                    c0260a3.k(d10);
                    fArr[0] = (float) this.f17778b[i10].h();
                    fArr[1] = (float) this.f17778b[i10].i();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // w.b
    public double f(double d10, int i10) {
        C0260a[] c0260aArr = this.f17778b;
        int i11 = 0;
        double d11 = c0260aArr[0].f17783c;
        if (d10 < d11) {
            d10 = d11;
        }
        if (d10 > c0260aArr[c0260aArr.length - 1].f17784d) {
            d10 = c0260aArr[c0260aArr.length - 1].f17784d;
        }
        while (true) {
            C0260a[] c0260aArr2 = this.f17778b;
            if (i11 >= c0260aArr2.length) {
                return Double.NaN;
            }
            C0260a c0260a = c0260aArr2[i11];
            if (d10 <= c0260a.f17784d) {
                if (c0260a.f17798r) {
                    return i10 == 0 ? c0260a.d(d10) : c0260a.e(d10);
                }
                c0260a.k(d10);
                return i10 == 0 ? this.f17778b[i11].b() : this.f17778b[i11].c();
            }
            i11++;
        }
    }

    @Override // w.b
    public void g(double d10, double[] dArr) {
        C0260a[] c0260aArr = this.f17778b;
        double d11 = c0260aArr[0].f17783c;
        if (d10 < d11) {
            d10 = d11;
        } else if (d10 > c0260aArr[c0260aArr.length - 1].f17784d) {
            d10 = c0260aArr[c0260aArr.length - 1].f17784d;
        }
        int i10 = 0;
        while (true) {
            C0260a[] c0260aArr2 = this.f17778b;
            if (i10 >= c0260aArr2.length) {
                return;
            }
            C0260a c0260a = c0260aArr2[i10];
            if (d10 <= c0260a.f17784d) {
                if (c0260a.f17798r) {
                    dArr[0] = c0260a.d(d10);
                    dArr[1] = this.f17778b[i10].e(d10);
                    return;
                } else {
                    c0260a.k(d10);
                    dArr[0] = this.f17778b[i10].b();
                    dArr[1] = this.f17778b[i10].c();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // w.b
    public double[] h() {
        return this.f17777a;
    }
}

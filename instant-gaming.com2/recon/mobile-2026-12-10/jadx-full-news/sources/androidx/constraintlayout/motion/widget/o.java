package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class o implements Comparable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static String[] f2007x = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    w.c f2008a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f2010e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f2011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f2012i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f2013j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f2014k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f2015l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f2018o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f2019p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f2020q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    m f2021r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinkedHashMap f2022s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f2023t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f2024u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    double[] f2025v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    double[] f2026w;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f2009c = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f2016m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f2017n = Float.NaN;

    o() {
        int i10 = d.f1857f;
        this.f2018o = i10;
        this.f2019p = i10;
        this.f2020q = Float.NaN;
        this.f2021r = null;
        this.f2022s = new LinkedHashMap();
        this.f2023t = 0;
        this.f2025v = new double[18];
        this.f2026w = new double[18];
    }

    private boolean c(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    public void a(androidx.constraintlayout.widget.b.a aVar) {
        this.f2008a = w.c.c(aVar.f2274d.f2339d);
        androidx.constraintlayout.widget.b.c cVar = aVar.f2274d;
        this.f2018o = cVar.f2340e;
        this.f2019p = cVar.f2337b;
        this.f2016m = cVar.f2344i;
        this.f2009c = cVar.f2341f;
        this.f2024u = cVar.f2338c;
        this.f2017n = aVar.f2273c.f2354e;
        this.f2020q = aVar.f2275e.D;
        for (String str : aVar.f2277g.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) aVar.f2277g.get(str);
            if (constraintAttribute != null && constraintAttribute.g()) {
                this.f2022s.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(o oVar) {
        return Float.compare(this.f2011h, oVar.f2011h);
    }

    void d(o oVar, boolean[] zArr, String[] strArr, boolean z10) {
        boolean zC = c(this.f2012i, oVar.f2012i);
        boolean zC2 = c(this.f2013j, oVar.f2013j);
        zArr[0] = zArr[0] | c(this.f2011h, oVar.f2011h);
        boolean z11 = zC | zC2 | z10;
        zArr[1] = zArr[1] | z11;
        zArr[2] = z11 | zArr[2];
        zArr[3] = zArr[3] | c(this.f2014k, oVar.f2014k);
        zArr[4] = c(this.f2015l, oVar.f2015l) | zArr[4];
    }

    void g(double[] dArr, int[] iArr) {
        float[] fArr = {this.f2011h, this.f2012i, this.f2013j, this.f2014k, this.f2015l, this.f2016m};
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 < 6) {
                dArr[i10] = fArr[i11];
                i10++;
            }
        }
    }

    void h(double d10, int[] iArr, double[] dArr, float[] fArr, int i10) {
        float fSin = this.f2012i;
        float fCos = this.f2013j;
        float f10 = this.f2014k;
        float f11 = this.f2015l;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f12 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                fSin = f12;
            } else if (i12 == 2) {
                fCos = f12;
            } else if (i12 == 3) {
                f10 = f12;
            } else if (i12 == 4) {
                f11 = f12;
            }
        }
        m mVar = this.f2021r;
        if (mVar != null) {
            float[] fArr2 = new float[2];
            mVar.i(d10, fArr2, new float[2]);
            float f13 = fArr2[0];
            float f14 = fArr2[1];
            double d11 = f13;
            double d12 = fSin;
            double d13 = fCos;
            fSin = (float) ((d11 + (Math.sin(d13) * d12)) - ((double) (f10 / 2.0f)));
            fCos = (float) ((((double) f14) - (d12 * Math.cos(d13))) - ((double) (f11 / 2.0f)));
        }
        fArr[i10] = fSin + (f10 / 2.0f) + 0.0f;
        fArr[i10 + 1] = fCos + (f11 / 2.0f) + 0.0f;
    }

    void i(double d10, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f10;
        float fSin = this.f2012i;
        float fCos = this.f2013j;
        float f11 = this.f2014k;
        float f12 = this.f2015l;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f17 = (float) dArr[i10];
            float f18 = (float) dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                fSin = f17;
                f13 = f18;
            } else if (i11 == 2) {
                fCos = f17;
                f15 = f18;
            } else if (i11 == 3) {
                f11 = f17;
                f14 = f18;
            } else if (i11 == 4) {
                f12 = f17;
                f16 = f18;
            }
        }
        float f19 = (f14 / 2.0f) + f13;
        float fCos2 = (f16 / 2.0f) + f15;
        m mVar = this.f2021r;
        if (mVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            mVar.i(d10, fArr3, fArr4);
            float f20 = fArr3[0];
            float f21 = fArr3[1];
            float f22 = fArr4[0];
            float f23 = fArr4[1];
            f10 = 2.0f;
            double d11 = fSin;
            double d12 = fCos;
            fSin = (float) ((((double) f20) + (Math.sin(d12) * d11)) - ((double) (f11 / 2.0f)));
            fCos = (float) ((((double) f21) - (Math.cos(d12) * d11)) - ((double) (f12 / 2.0f)));
            double d13 = f13;
            double dSin = ((double) f22) + (Math.sin(d12) * d13);
            double d14 = f15;
            float fCos3 = (float) (dSin + (Math.cos(d12) * d14));
            fCos2 = (float) ((((double) f23) - (d13 * Math.cos(d12))) + (Math.sin(d12) * d14));
            f19 = fCos3;
        } else {
            f10 = 2.0f;
        }
        fArr[0] = fSin + (f11 / f10) + 0.0f;
        fArr[1] = fCos + (f12 / f10) + 0.0f;
        fArr2[0] = f19;
        fArr2[1] = fCos2;
    }

    int j(String str, double[] dArr, int i10) {
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f2022s.get(str);
        int i11 = 0;
        if (constraintAttribute == null) {
            return 0;
        }
        if (constraintAttribute.h() == 1) {
            dArr[i10] = constraintAttribute.e();
            return 1;
        }
        int iH = constraintAttribute.h();
        float[] fArr = new float[iH];
        constraintAttribute.f(fArr);
        while (i11 < iH) {
            dArr[i10] = fArr[i11];
            i11++;
            i10++;
        }
        return iH;
    }

    int k(String str) {
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f2022s.get(str);
        if (constraintAttribute == null) {
            return 0;
        }
        return constraintAttribute.h();
    }

    void l(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f2012i;
        float fCos = this.f2013j;
        float f11 = this.f2014k;
        float f12 = this.f2015l;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f13 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                f10 = f13;
            } else if (i12 == 2) {
                fCos = f13;
            } else if (i12 == 3) {
                f11 = f13;
            } else if (i12 == 4) {
                f12 = f13;
            }
        }
        m mVar = this.f2021r;
        if (mVar != null) {
            float fJ = mVar.j();
            float fK = this.f2021r.k();
            double d10 = f10;
            double d11 = fCos;
            float fSin = (float) ((((double) fJ) + (Math.sin(d11) * d10)) - ((double) (f11 / 2.0f)));
            fCos = (float) ((((double) fK) - (d10 * Math.cos(d11))) - ((double) (f12 / 2.0f)));
            f10 = fSin;
        }
        float f14 = f11 + f10;
        float f15 = f12 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i10] = f10 + 0.0f;
        fArr[i10 + 1] = fCos + 0.0f;
        fArr[i10 + 2] = f14 + 0.0f;
        fArr[i10 + 3] = fCos + 0.0f;
        fArr[i10 + 4] = f14 + 0.0f;
        fArr[i10 + 5] = f15 + 0.0f;
        fArr[i10 + 6] = f10 + 0.0f;
        fArr[i10 + 7] = f15 + 0.0f;
    }

    boolean m(String str) {
        return this.f2022s.containsKey(str);
    }

    void n(h hVar, o oVar, o oVar2) {
        float f10 = hVar.f1858a / 100.0f;
        this.f2010e = f10;
        this.f2009c = hVar.f1906j;
        float f11 = Float.isNaN(hVar.f1907k) ? f10 : hVar.f1907k;
        float f12 = Float.isNaN(hVar.f1908l) ? f10 : hVar.f1908l;
        float f13 = oVar2.f2014k;
        float f14 = oVar.f2014k;
        float f15 = f13 - f14;
        float f16 = oVar2.f2015l;
        float f17 = oVar.f2015l;
        float f18 = f16 - f17;
        this.f2011h = this.f2010e;
        float f19 = oVar.f2012i;
        float f20 = (f14 / 2.0f) + f19;
        float f21 = oVar.f2013j;
        float f22 = f21 + (f17 / 2.0f);
        float f23 = f10;
        float f24 = oVar2.f2012i + (f13 / 2.0f);
        float f25 = oVar2.f2013j + (f16 / 2.0f);
        if (f20 > f24) {
            f20 = f24;
            f24 = f20;
        }
        if (f22 <= f25) {
            f22 = f25;
            f25 = f22;
        }
        float f26 = f24 - f20;
        float f27 = f22 - f25;
        float f28 = f15 * f11;
        float f29 = f28 / 2.0f;
        this.f2012i = (int) ((f19 + (f26 * f23)) - f29);
        float f30 = f18 * f12;
        float f31 = f30 / 2.0f;
        this.f2013j = (int) ((f21 + (f27 * f23)) - f31);
        this.f2014k = (int) (f14 + f28);
        this.f2015l = (int) (f17 + f30);
        float f32 = Float.isNaN(hVar.f1909m) ? f23 : hVar.f1909m;
        float f33 = Float.isNaN(hVar.f1912p) ? 0.0f : hVar.f1912p;
        if (!Float.isNaN(hVar.f1910n)) {
            f23 = hVar.f1910n;
        }
        float f34 = Float.isNaN(hVar.f1911o) ? 0.0f : hVar.f1911o;
        this.f2023t = 0;
        this.f2012i = (int) (((oVar.f2012i + (f32 * f26)) + (f34 * f27)) - f29);
        this.f2013j = (int) (((oVar.f2013j + (f26 * f33)) + (f27 * f23)) - f31);
        this.f2008a = w.c.c(hVar.f1904h);
        this.f2018o = hVar.f1905i;
    }

    void o(h hVar, o oVar, o oVar2) {
        float f10 = hVar.f1858a / 100.0f;
        this.f2010e = f10;
        this.f2009c = hVar.f1906j;
        float f11 = Float.isNaN(hVar.f1907k) ? f10 : hVar.f1907k;
        float f12 = Float.isNaN(hVar.f1908l) ? f10 : hVar.f1908l;
        float f13 = oVar2.f2014k;
        float f14 = oVar.f2014k;
        float f15 = oVar2.f2015l;
        float f16 = oVar.f2015l;
        this.f2011h = this.f2010e;
        float f17 = oVar.f2012i;
        float f18 = oVar.f2013j;
        float f19 = f10;
        float f20 = (oVar2.f2012i + (f13 / 2.0f)) - ((f14 / 2.0f) + f17);
        float f21 = (oVar2.f2013j + (f15 / 2.0f)) - (f18 + (f16 / 2.0f));
        float f22 = (f13 - f14) * f11;
        float f23 = f22 / 2.0f;
        this.f2012i = (int) ((f17 + (f20 * f19)) - f23);
        float f24 = (f15 - f16) * f12;
        float f25 = f24 / 2.0f;
        this.f2013j = (int) ((f18 + (f21 * f19)) - f25);
        this.f2014k = (int) (f14 + f22);
        this.f2015l = (int) (f16 + f24);
        float f26 = Float.isNaN(hVar.f1909m) ? f19 : hVar.f1909m;
        float f27 = Float.isNaN(hVar.f1912p) ? 0.0f : hVar.f1912p;
        if (!Float.isNaN(hVar.f1910n)) {
            f19 = hVar.f1910n;
        }
        float f28 = Float.isNaN(hVar.f1911o) ? 0.0f : hVar.f1911o;
        this.f2023t = 0;
        this.f2012i = (int) (((oVar.f2012i + (f26 * f20)) + (f28 * f21)) - f23);
        this.f2013j = (int) (((oVar.f2013j + (f20 * f27)) + (f21 * f19)) - f25);
        this.f2008a = w.c.c(hVar.f1904h);
        this.f2018o = hVar.f1905i;
    }

    void q(h hVar, o oVar, o oVar2) {
        float f10 = hVar.f1858a / 100.0f;
        this.f2010e = f10;
        this.f2009c = hVar.f1906j;
        float f11 = Float.isNaN(hVar.f1907k) ? f10 : hVar.f1907k;
        float f12 = Float.isNaN(hVar.f1908l) ? f10 : hVar.f1908l;
        float f13 = oVar2.f2014k - oVar.f2014k;
        float f14 = oVar2.f2015l - oVar.f2015l;
        this.f2011h = this.f2010e;
        if (!Float.isNaN(hVar.f1909m)) {
            f10 = hVar.f1909m;
        }
        float f15 = oVar.f2012i;
        float f16 = oVar.f2014k;
        float f17 = oVar.f2013j;
        float f18 = oVar.f2015l;
        float f19 = f10;
        float f20 = (oVar2.f2012i + (oVar2.f2014k / 2.0f)) - ((f16 / 2.0f) + f15);
        float f21 = (oVar2.f2013j + (oVar2.f2015l / 2.0f)) - ((f18 / 2.0f) + f17);
        float f22 = f20 * f19;
        float f23 = f13 * f11;
        float f24 = f23 / 2.0f;
        this.f2012i = (int) ((f15 + f22) - f24);
        float f25 = f21 * f19;
        float f26 = f14 * f12;
        float f27 = f26 / 2.0f;
        this.f2013j = (int) ((f17 + f25) - f27);
        this.f2014k = (int) (f16 + f23);
        this.f2015l = (int) (f18 + f26);
        float f28 = Float.isNaN(hVar.f1910n) ? 0.0f : hVar.f1910n;
        this.f2023t = 1;
        float f29 = (int) ((oVar.f2012i + f22) - f24);
        float f30 = (int) ((oVar.f2013j + f25) - f27);
        this.f2012i = f29 + ((-f21) * f28);
        this.f2013j = f30 + (f20 * f28);
        this.f2019p = this.f2019p;
        this.f2008a = w.c.c(hVar.f1904h);
        this.f2018o = hVar.f1905i;
    }

    void r(int i10, int i11, h hVar, o oVar, o oVar2) {
        float fMin;
        float f10;
        float f11 = hVar.f1858a / 100.0f;
        this.f2010e = f11;
        this.f2009c = hVar.f1906j;
        this.f2023t = hVar.f1913q;
        float f12 = Float.isNaN(hVar.f1907k) ? f11 : hVar.f1907k;
        float f13 = Float.isNaN(hVar.f1908l) ? f11 : hVar.f1908l;
        float f14 = oVar2.f2014k;
        float f15 = oVar.f2014k;
        float f16 = oVar2.f2015l;
        float f17 = oVar.f2015l;
        this.f2011h = this.f2010e;
        this.f2014k = (int) (f15 + ((f14 - f15) * f12));
        this.f2015l = (int) (f17 + ((f16 - f17) * f13));
        if (hVar.f1913q != 2) {
            float f18 = Float.isNaN(hVar.f1909m) ? f11 : hVar.f1909m;
            float f19 = oVar2.f2012i;
            float f20 = oVar.f2012i;
            this.f2012i = (f18 * (f19 - f20)) + f20;
            if (!Float.isNaN(hVar.f1910n)) {
                f11 = hVar.f1910n;
            }
            float f21 = oVar2.f2013j;
            float f22 = oVar.f2013j;
            this.f2013j = (f11 * (f21 - f22)) + f22;
        } else {
            if (Float.isNaN(hVar.f1909m)) {
                float f23 = oVar2.f2012i;
                float f24 = oVar.f2012i;
                fMin = ((f23 - f24) * f11) + f24;
            } else {
                fMin = Math.min(f13, f12) * hVar.f1909m;
            }
            this.f2012i = fMin;
            if (Float.isNaN(hVar.f1910n)) {
                float f25 = oVar2.f2013j;
                float f26 = oVar.f2013j;
                f10 = (f11 * (f25 - f26)) + f26;
            } else {
                f10 = hVar.f1910n;
            }
            this.f2013j = f10;
        }
        this.f2019p = oVar.f2019p;
        this.f2008a = w.c.c(hVar.f1904h);
        this.f2018o = hVar.f1905i;
    }

    void s(int i10, int i11, h hVar, o oVar, o oVar2) {
        float f10 = hVar.f1858a / 100.0f;
        this.f2010e = f10;
        this.f2009c = hVar.f1906j;
        float f11 = Float.isNaN(hVar.f1907k) ? f10 : hVar.f1907k;
        float f12 = Float.isNaN(hVar.f1908l) ? f10 : hVar.f1908l;
        float f13 = oVar2.f2014k;
        float f14 = oVar.f2014k;
        float f15 = oVar2.f2015l;
        float f16 = oVar.f2015l;
        this.f2011h = this.f2010e;
        float f17 = oVar.f2012i;
        float f18 = oVar.f2013j;
        float f19 = oVar2.f2012i + (f13 / 2.0f);
        float f20 = oVar2.f2013j + (f15 / 2.0f);
        float f21 = (f13 - f14) * f11;
        this.f2012i = (int) ((f17 + ((f19 - ((f14 / 2.0f) + f17)) * f10)) - (f21 / 2.0f));
        float f22 = (f15 - f16) * f12;
        this.f2013j = (int) ((f18 + ((f20 - (f18 + (f16 / 2.0f))) * f10)) - (f22 / 2.0f));
        this.f2014k = (int) (f14 + f21);
        this.f2015l = (int) (f16 + f22);
        this.f2023t = 2;
        if (!Float.isNaN(hVar.f1909m)) {
            this.f2012i = (int) (hVar.f1909m * (i10 - ((int) this.f2014k)));
        }
        if (!Float.isNaN(hVar.f1910n)) {
            this.f2013j = (int) (hVar.f1910n * (i11 - ((int) this.f2015l)));
        }
        this.f2019p = this.f2019p;
        this.f2008a = w.c.c(hVar.f1904h);
        this.f2018o = hVar.f1905i;
    }

    void t(float f10, float f11, float f12, float f13) {
        this.f2012i = f10;
        this.f2013j = f11;
        this.f2014k = f12;
        this.f2015l = f13;
    }

    void u(float f10, float f11, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f16 = (float) dArr[i10];
            double d10 = dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                f12 = f16;
            } else if (i11 == 2) {
                f14 = f16;
            } else if (i11 == 3) {
                f13 = f16;
            } else if (i11 == 4) {
                f15 = f16;
            }
        }
        float f17 = f12 - ((0.0f * f13) / 2.0f);
        float f18 = f14 - ((0.0f * f15) / 2.0f);
        fArr[0] = (f17 * (1.0f - f10)) + (((f13 * 1.0f) + f17) * f10) + 0.0f;
        fArr[1] = (f18 * (1.0f - f11)) + (((f15 * 1.0f) + f18) * f11) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void v(float f10, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z10) {
        float f11;
        float fSin = this.f2012i;
        float fCos = this.f2013j;
        float f12 = this.f2014k;
        float f13 = this.f2015l;
        if (iArr.length != 0 && this.f2025v.length <= iArr[iArr.length - 1]) {
            int i10 = iArr[iArr.length - 1] + 1;
            this.f2025v = new double[i10];
            this.f2026w = new double[i10];
        }
        Arrays.fill(this.f2025v, Double.NaN);
        for (int i11 = 0; i11 < iArr.length; i11++) {
            double[] dArr4 = this.f2025v;
            int i12 = iArr[i11];
            dArr4[i12] = dArr[i11];
            this.f2026w[i12] = dArr2[i11];
        }
        float f14 = Float.NaN;
        int i13 = 0;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        while (true) {
            double[] dArr5 = this.f2025v;
            if (i13 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i13]) && (dArr3 == null || dArr3[i13] == 0.0d)) {
                f11 = f14;
            } else {
                double d10 = dArr3 != null ? dArr3[i13] : 0.0d;
                if (!Double.isNaN(this.f2025v[i13])) {
                    d10 = this.f2025v[i13] + d10;
                }
                f11 = f14;
                float f19 = (float) d10;
                float f20 = (float) this.f2026w[i13];
                if (i13 == 1) {
                    f14 = f11;
                    f15 = f20;
                    fSin = f19;
                } else if (i13 == 2) {
                    f14 = f11;
                    f16 = f20;
                    fCos = f19;
                } else if (i13 == 3) {
                    f14 = f11;
                    f17 = f20;
                    f12 = f19;
                } else if (i13 == 4) {
                    f14 = f11;
                    f18 = f20;
                    f13 = f19;
                } else if (i13 == 5) {
                    f14 = f19;
                }
                i13++;
            }
            f14 = f11;
            i13++;
        }
        float f21 = f14;
        m mVar = this.f2021r;
        if (mVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            mVar.i(f10, fArr, fArr2);
            float f22 = fArr[0];
            float f23 = fArr[1];
            float f24 = fArr2[0];
            float f25 = fArr2[1];
            double d11 = f22;
            double d12 = fSin;
            double d13 = fCos;
            fSin = (float) ((d11 + (Math.sin(d13) * d12)) - ((double) (f12 / 2.0f)));
            fCos = (float) ((((double) f23) - (Math.cos(d13) * d12)) - ((double) (f13 / 2.0f)));
            double d14 = f24;
            double d15 = f15;
            double dSin = d14 + (Math.sin(d13) * d15);
            double dCos = Math.cos(d13) * d12;
            double d16 = f16;
            float f26 = (float) (dSin + (dCos * d16));
            float fCos2 = (float) ((((double) f25) - (d15 * Math.cos(d13))) + (Math.sin(d13) * d12 * d16));
            if (dArr2.length >= 2) {
                dArr2[0] = f26;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f21)) {
                view.setRotation((float) (((double) f21) + Math.toDegrees(Math.atan2(fCos2, f26))));
            }
        } else if (!Float.isNaN(f21)) {
            view.setRotation(f21 + ((float) Math.toDegrees(Math.atan2(f16 + (f18 / 2.0f), f15 + (f17 / 2.0f)))) + 0.0f);
        }
        if (view instanceof c) {
            ((c) view).layout(fSin, fCos, f12 + fSin, f13 + fCos);
            return;
        }
        float f27 = fSin + 0.5f;
        int i14 = (int) f27;
        float f28 = fCos + 0.5f;
        int i15 = (int) f28;
        int i16 = (int) (f27 + f12);
        int i17 = (int) (f28 + f13);
        int i18 = i16 - i14;
        int i19 = i17 - i15;
        if (i18 != view.getMeasuredWidth() || i19 != view.getMeasuredHeight() || z10) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i18, 1073741824), View.MeasureSpec.makeMeasureSpec(i19, 1073741824));
        }
        view.layout(i14, i15, i16, i17);
    }

    public void w(m mVar, o oVar) {
        double d10 = ((this.f2012i + (this.f2014k / 2.0f)) - oVar.f2012i) - (oVar.f2014k / 2.0f);
        double d11 = ((this.f2013j + (this.f2015l / 2.0f)) - oVar.f2013j) - (oVar.f2015l / 2.0f);
        this.f2021r = mVar;
        this.f2012i = (float) Math.hypot(d11, d10);
        if (Float.isNaN(this.f2020q)) {
            this.f2013j = (float) (Math.atan2(d11, d10) + 1.5707963267948966d);
        } else {
            this.f2013j = (float) Math.toRadians(this.f2020q);
        }
    }

    o(int i10, int i11, h hVar, o oVar, o oVar2) {
        int i12 = d.f1857f;
        this.f2018o = i12;
        this.f2019p = i12;
        this.f2020q = Float.NaN;
        this.f2021r = null;
        this.f2022s = new LinkedHashMap();
        this.f2023t = 0;
        this.f2025v = new double[18];
        this.f2026w = new double[18];
        if (oVar.f2019p != d.f1857f) {
            r(i10, i11, hVar, oVar, oVar2);
            return;
        }
        int i13 = hVar.f1913q;
        if (i13 == 1) {
            q(hVar, oVar, oVar2);
            return;
        }
        if (i13 == 2) {
            s(i10, i11, hVar, oVar, oVar2);
        } else if (i13 != 3) {
            o(hVar, oVar, oVar2);
        } else {
            n(hVar, oVar, oVar2);
        }
    }
}

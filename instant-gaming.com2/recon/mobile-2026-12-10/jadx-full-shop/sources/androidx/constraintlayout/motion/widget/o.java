package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class o implements Comparable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static String[] f2002x = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    w.c f2003a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f2005e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f2006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f2007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f2008j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f2009k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f2010l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f2013o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f2014p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f2015q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    m f2016r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinkedHashMap f2017s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f2018t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f2019u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    double[] f2020v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    double[] f2021w;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f2004c = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f2011m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f2012n = Float.NaN;

    o() {
        int i10 = d.f1852f;
        this.f2013o = i10;
        this.f2014p = i10;
        this.f2015q = Float.NaN;
        this.f2016r = null;
        this.f2017s = new LinkedHashMap();
        this.f2018t = 0;
        this.f2020v = new double[18];
        this.f2021w = new double[18];
    }

    private boolean c(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    public void a(androidx.constraintlayout.widget.b.a aVar) {
        this.f2003a = w.c.c(aVar.f2269d.f2334d);
        androidx.constraintlayout.widget.b.c cVar = aVar.f2269d;
        this.f2013o = cVar.f2335e;
        this.f2014p = cVar.f2332b;
        this.f2011m = cVar.f2339i;
        this.f2004c = cVar.f2336f;
        this.f2019u = cVar.f2333c;
        this.f2012n = aVar.f2268c.f2349e;
        this.f2015q = aVar.f2270e.D;
        for (String str : aVar.f2272g.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) aVar.f2272g.get(str);
            if (constraintAttribute != null && constraintAttribute.g()) {
                this.f2017s.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(o oVar) {
        return Float.compare(this.f2006h, oVar.f2006h);
    }

    void d(o oVar, boolean[] zArr, String[] strArr, boolean z10) {
        boolean zC = c(this.f2007i, oVar.f2007i);
        boolean zC2 = c(this.f2008j, oVar.f2008j);
        zArr[0] = zArr[0] | c(this.f2006h, oVar.f2006h);
        boolean z11 = zC | zC2 | z10;
        zArr[1] = zArr[1] | z11;
        zArr[2] = z11 | zArr[2];
        zArr[3] = zArr[3] | c(this.f2009k, oVar.f2009k);
        zArr[4] = c(this.f2010l, oVar.f2010l) | zArr[4];
    }

    void g(double[] dArr, int[] iArr) {
        float[] fArr = {this.f2006h, this.f2007i, this.f2008j, this.f2009k, this.f2010l, this.f2011m};
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 < 6) {
                dArr[i10] = fArr[i11];
                i10++;
            }
        }
    }

    void h(double d10, int[] iArr, double[] dArr, float[] fArr, int i10) {
        float fSin = this.f2007i;
        float fCos = this.f2008j;
        float f10 = this.f2009k;
        float f11 = this.f2010l;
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
        m mVar = this.f2016r;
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
        float fSin = this.f2007i;
        float fCos = this.f2008j;
        float f11 = this.f2009k;
        float f12 = this.f2010l;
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
        m mVar = this.f2016r;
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
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f2017s.get(str);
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
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f2017s.get(str);
        if (constraintAttribute == null) {
            return 0;
        }
        return constraintAttribute.h();
    }

    void l(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f2007i;
        float fCos = this.f2008j;
        float f11 = this.f2009k;
        float f12 = this.f2010l;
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
        m mVar = this.f2016r;
        if (mVar != null) {
            float fJ = mVar.j();
            float fK = this.f2016r.k();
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
        return this.f2017s.containsKey(str);
    }

    void n(h hVar, o oVar, o oVar2) {
        float f10 = hVar.f1853a / 100.0f;
        this.f2005e = f10;
        this.f2004c = hVar.f1901j;
        float f11 = Float.isNaN(hVar.f1902k) ? f10 : hVar.f1902k;
        float f12 = Float.isNaN(hVar.f1903l) ? f10 : hVar.f1903l;
        float f13 = oVar2.f2009k;
        float f14 = oVar.f2009k;
        float f15 = f13 - f14;
        float f16 = oVar2.f2010l;
        float f17 = oVar.f2010l;
        float f18 = f16 - f17;
        this.f2006h = this.f2005e;
        float f19 = oVar.f2007i;
        float f20 = (f14 / 2.0f) + f19;
        float f21 = oVar.f2008j;
        float f22 = f21 + (f17 / 2.0f);
        float f23 = f10;
        float f24 = oVar2.f2007i + (f13 / 2.0f);
        float f25 = oVar2.f2008j + (f16 / 2.0f);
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
        this.f2007i = (int) ((f19 + (f26 * f23)) - f29);
        float f30 = f18 * f12;
        float f31 = f30 / 2.0f;
        this.f2008j = (int) ((f21 + (f27 * f23)) - f31);
        this.f2009k = (int) (f14 + f28);
        this.f2010l = (int) (f17 + f30);
        float f32 = Float.isNaN(hVar.f1904m) ? f23 : hVar.f1904m;
        float f33 = Float.isNaN(hVar.f1907p) ? 0.0f : hVar.f1907p;
        if (!Float.isNaN(hVar.f1905n)) {
            f23 = hVar.f1905n;
        }
        float f34 = Float.isNaN(hVar.f1906o) ? 0.0f : hVar.f1906o;
        this.f2018t = 0;
        this.f2007i = (int) (((oVar.f2007i + (f32 * f26)) + (f34 * f27)) - f29);
        this.f2008j = (int) (((oVar.f2008j + (f26 * f33)) + (f27 * f23)) - f31);
        this.f2003a = w.c.c(hVar.f1899h);
        this.f2013o = hVar.f1900i;
    }

    void o(h hVar, o oVar, o oVar2) {
        float f10 = hVar.f1853a / 100.0f;
        this.f2005e = f10;
        this.f2004c = hVar.f1901j;
        float f11 = Float.isNaN(hVar.f1902k) ? f10 : hVar.f1902k;
        float f12 = Float.isNaN(hVar.f1903l) ? f10 : hVar.f1903l;
        float f13 = oVar2.f2009k;
        float f14 = oVar.f2009k;
        float f15 = oVar2.f2010l;
        float f16 = oVar.f2010l;
        this.f2006h = this.f2005e;
        float f17 = oVar.f2007i;
        float f18 = oVar.f2008j;
        float f19 = f10;
        float f20 = (oVar2.f2007i + (f13 / 2.0f)) - ((f14 / 2.0f) + f17);
        float f21 = (oVar2.f2008j + (f15 / 2.0f)) - (f18 + (f16 / 2.0f));
        float f22 = (f13 - f14) * f11;
        float f23 = f22 / 2.0f;
        this.f2007i = (int) ((f17 + (f20 * f19)) - f23);
        float f24 = (f15 - f16) * f12;
        float f25 = f24 / 2.0f;
        this.f2008j = (int) ((f18 + (f21 * f19)) - f25);
        this.f2009k = (int) (f14 + f22);
        this.f2010l = (int) (f16 + f24);
        float f26 = Float.isNaN(hVar.f1904m) ? f19 : hVar.f1904m;
        float f27 = Float.isNaN(hVar.f1907p) ? 0.0f : hVar.f1907p;
        if (!Float.isNaN(hVar.f1905n)) {
            f19 = hVar.f1905n;
        }
        float f28 = Float.isNaN(hVar.f1906o) ? 0.0f : hVar.f1906o;
        this.f2018t = 0;
        this.f2007i = (int) (((oVar.f2007i + (f26 * f20)) + (f28 * f21)) - f23);
        this.f2008j = (int) (((oVar.f2008j + (f20 * f27)) + (f21 * f19)) - f25);
        this.f2003a = w.c.c(hVar.f1899h);
        this.f2013o = hVar.f1900i;
    }

    void q(h hVar, o oVar, o oVar2) {
        float f10 = hVar.f1853a / 100.0f;
        this.f2005e = f10;
        this.f2004c = hVar.f1901j;
        float f11 = Float.isNaN(hVar.f1902k) ? f10 : hVar.f1902k;
        float f12 = Float.isNaN(hVar.f1903l) ? f10 : hVar.f1903l;
        float f13 = oVar2.f2009k - oVar.f2009k;
        float f14 = oVar2.f2010l - oVar.f2010l;
        this.f2006h = this.f2005e;
        if (!Float.isNaN(hVar.f1904m)) {
            f10 = hVar.f1904m;
        }
        float f15 = oVar.f2007i;
        float f16 = oVar.f2009k;
        float f17 = oVar.f2008j;
        float f18 = oVar.f2010l;
        float f19 = f10;
        float f20 = (oVar2.f2007i + (oVar2.f2009k / 2.0f)) - ((f16 / 2.0f) + f15);
        float f21 = (oVar2.f2008j + (oVar2.f2010l / 2.0f)) - ((f18 / 2.0f) + f17);
        float f22 = f20 * f19;
        float f23 = f13 * f11;
        float f24 = f23 / 2.0f;
        this.f2007i = (int) ((f15 + f22) - f24);
        float f25 = f21 * f19;
        float f26 = f14 * f12;
        float f27 = f26 / 2.0f;
        this.f2008j = (int) ((f17 + f25) - f27);
        this.f2009k = (int) (f16 + f23);
        this.f2010l = (int) (f18 + f26);
        float f28 = Float.isNaN(hVar.f1905n) ? 0.0f : hVar.f1905n;
        this.f2018t = 1;
        float f29 = (int) ((oVar.f2007i + f22) - f24);
        float f30 = (int) ((oVar.f2008j + f25) - f27);
        this.f2007i = f29 + ((-f21) * f28);
        this.f2008j = f30 + (f20 * f28);
        this.f2014p = this.f2014p;
        this.f2003a = w.c.c(hVar.f1899h);
        this.f2013o = hVar.f1900i;
    }

    void r(int i10, int i11, h hVar, o oVar, o oVar2) {
        float fMin;
        float f10;
        float f11 = hVar.f1853a / 100.0f;
        this.f2005e = f11;
        this.f2004c = hVar.f1901j;
        this.f2018t = hVar.f1908q;
        float f12 = Float.isNaN(hVar.f1902k) ? f11 : hVar.f1902k;
        float f13 = Float.isNaN(hVar.f1903l) ? f11 : hVar.f1903l;
        float f14 = oVar2.f2009k;
        float f15 = oVar.f2009k;
        float f16 = oVar2.f2010l;
        float f17 = oVar.f2010l;
        this.f2006h = this.f2005e;
        this.f2009k = (int) (f15 + ((f14 - f15) * f12));
        this.f2010l = (int) (f17 + ((f16 - f17) * f13));
        if (hVar.f1908q != 2) {
            float f18 = Float.isNaN(hVar.f1904m) ? f11 : hVar.f1904m;
            float f19 = oVar2.f2007i;
            float f20 = oVar.f2007i;
            this.f2007i = (f18 * (f19 - f20)) + f20;
            if (!Float.isNaN(hVar.f1905n)) {
                f11 = hVar.f1905n;
            }
            float f21 = oVar2.f2008j;
            float f22 = oVar.f2008j;
            this.f2008j = (f11 * (f21 - f22)) + f22;
        } else {
            if (Float.isNaN(hVar.f1904m)) {
                float f23 = oVar2.f2007i;
                float f24 = oVar.f2007i;
                fMin = ((f23 - f24) * f11) + f24;
            } else {
                fMin = Math.min(f13, f12) * hVar.f1904m;
            }
            this.f2007i = fMin;
            if (Float.isNaN(hVar.f1905n)) {
                float f25 = oVar2.f2008j;
                float f26 = oVar.f2008j;
                f10 = (f11 * (f25 - f26)) + f26;
            } else {
                f10 = hVar.f1905n;
            }
            this.f2008j = f10;
        }
        this.f2014p = oVar.f2014p;
        this.f2003a = w.c.c(hVar.f1899h);
        this.f2013o = hVar.f1900i;
    }

    void s(int i10, int i11, h hVar, o oVar, o oVar2) {
        float f10 = hVar.f1853a / 100.0f;
        this.f2005e = f10;
        this.f2004c = hVar.f1901j;
        float f11 = Float.isNaN(hVar.f1902k) ? f10 : hVar.f1902k;
        float f12 = Float.isNaN(hVar.f1903l) ? f10 : hVar.f1903l;
        float f13 = oVar2.f2009k;
        float f14 = oVar.f2009k;
        float f15 = oVar2.f2010l;
        float f16 = oVar.f2010l;
        this.f2006h = this.f2005e;
        float f17 = oVar.f2007i;
        float f18 = oVar.f2008j;
        float f19 = oVar2.f2007i + (f13 / 2.0f);
        float f20 = oVar2.f2008j + (f15 / 2.0f);
        float f21 = (f13 - f14) * f11;
        this.f2007i = (int) ((f17 + ((f19 - ((f14 / 2.0f) + f17)) * f10)) - (f21 / 2.0f));
        float f22 = (f15 - f16) * f12;
        this.f2008j = (int) ((f18 + ((f20 - (f18 + (f16 / 2.0f))) * f10)) - (f22 / 2.0f));
        this.f2009k = (int) (f14 + f21);
        this.f2010l = (int) (f16 + f22);
        this.f2018t = 2;
        if (!Float.isNaN(hVar.f1904m)) {
            this.f2007i = (int) (hVar.f1904m * (i10 - ((int) this.f2009k)));
        }
        if (!Float.isNaN(hVar.f1905n)) {
            this.f2008j = (int) (hVar.f1905n * (i11 - ((int) this.f2010l)));
        }
        this.f2014p = this.f2014p;
        this.f2003a = w.c.c(hVar.f1899h);
        this.f2013o = hVar.f1900i;
    }

    void t(float f10, float f11, float f12, float f13) {
        this.f2007i = f10;
        this.f2008j = f11;
        this.f2009k = f12;
        this.f2010l = f13;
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
        float fSin = this.f2007i;
        float fCos = this.f2008j;
        float f12 = this.f2009k;
        float f13 = this.f2010l;
        if (iArr.length != 0 && this.f2020v.length <= iArr[iArr.length - 1]) {
            int i10 = iArr[iArr.length - 1] + 1;
            this.f2020v = new double[i10];
            this.f2021w = new double[i10];
        }
        Arrays.fill(this.f2020v, Double.NaN);
        for (int i11 = 0; i11 < iArr.length; i11++) {
            double[] dArr4 = this.f2020v;
            int i12 = iArr[i11];
            dArr4[i12] = dArr[i11];
            this.f2021w[i12] = dArr2[i11];
        }
        float f14 = Float.NaN;
        int i13 = 0;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        while (true) {
            double[] dArr5 = this.f2020v;
            if (i13 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i13]) && (dArr3 == null || dArr3[i13] == 0.0d)) {
                f11 = f14;
            } else {
                double d10 = dArr3 != null ? dArr3[i13] : 0.0d;
                if (!Double.isNaN(this.f2020v[i13])) {
                    d10 = this.f2020v[i13] + d10;
                }
                f11 = f14;
                float f19 = (float) d10;
                float f20 = (float) this.f2021w[i13];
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
        m mVar = this.f2016r;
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
        double d10 = ((this.f2007i + (this.f2009k / 2.0f)) - oVar.f2007i) - (oVar.f2009k / 2.0f);
        double d11 = ((this.f2008j + (this.f2010l / 2.0f)) - oVar.f2008j) - (oVar.f2010l / 2.0f);
        this.f2016r = mVar;
        this.f2007i = (float) Math.hypot(d11, d10);
        if (Float.isNaN(this.f2015q)) {
            this.f2008j = (float) (Math.atan2(d11, d10) + 1.5707963267948966d);
        } else {
            this.f2008j = (float) Math.toRadians(this.f2015q);
        }
    }

    o(int i10, int i11, h hVar, o oVar, o oVar2) {
        int i12 = d.f1852f;
        this.f2013o = i12;
        this.f2014p = i12;
        this.f2015q = Float.NaN;
        this.f2016r = null;
        this.f2017s = new LinkedHashMap();
        this.f2018t = 0;
        this.f2020v = new double[18];
        this.f2021w = new double[18];
        if (oVar.f2014p != d.f1852f) {
            r(i10, i11, hVar, oVar, oVar2);
            return;
        }
        int i13 = hVar.f1908q;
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

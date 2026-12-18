package w;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private w.b f17796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f17797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17799d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f17800e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17801f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList f17802g = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            return Integer.compare(cVar.f17820a, cVar2.f17820a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f17804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f17805b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f17806c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f17807d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f17808e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float[] f17809f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double[] f17810g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float[] f17811h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float[] f17812i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float[] f17813j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float[] f17814k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f17815l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        w.b f17816m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double[] f17817n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double[] f17818o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f17819p;

        b(int i10, String str, int i11, int i12) {
            h hVar = new h();
            this.f17805b = hVar;
            this.f17806c = 0;
            this.f17807d = 1;
            this.f17808e = 2;
            this.f17815l = i10;
            this.f17804a = i11;
            hVar.g(i10, str);
            this.f17809f = new float[i12];
            this.f17810g = new double[i12];
            this.f17811h = new float[i12];
            this.f17812i = new float[i12];
            this.f17813j = new float[i12];
            this.f17814k = new float[i12];
        }

        public double a(float f10) {
            w.b bVar = this.f17816m;
            if (bVar != null) {
                double d10 = f10;
                bVar.g(d10, this.f17818o);
                this.f17816m.d(d10, this.f17817n);
            } else {
                double[] dArr = this.f17818o;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
                dArr[2] = 0.0d;
            }
            double d11 = f10;
            double dE = this.f17805b.e(d11, this.f17817n[1]);
            double d12 = this.f17805b.d(d11, this.f17817n[1], this.f17818o[1]);
            double[] dArr2 = this.f17818o;
            return dArr2[0] + (dE * dArr2[2]) + (d12 * this.f17817n[2]);
        }

        public double b(float f10) {
            w.b bVar = this.f17816m;
            if (bVar != null) {
                bVar.d(f10, this.f17817n);
            } else {
                double[] dArr = this.f17817n;
                dArr[0] = this.f17812i[0];
                dArr[1] = this.f17813j[0];
                dArr[2] = this.f17809f[0];
            }
            double[] dArr2 = this.f17817n;
            return dArr2[0] + (this.f17805b.e(f10, dArr2[1]) * this.f17817n[2]);
        }

        public void c(int i10, int i11, float f10, float f11, float f12, float f13) {
            this.f17810g[i10] = ((double) i11) / 100.0d;
            this.f17811h[i10] = f10;
            this.f17812i[i10] = f11;
            this.f17813j[i10] = f12;
            this.f17809f[i10] = f13;
        }

        public void d(float f10) {
            this.f17819p = f10;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f17810g.length, 3);
            float[] fArr = this.f17809f;
            this.f17817n = new double[fArr.length + 2];
            this.f17818o = new double[fArr.length + 2];
            if (this.f17810g[0] > 0.0d) {
                this.f17805b.a(0.0d, this.f17811h[0]);
            }
            double[] dArr2 = this.f17810g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f17805b.a(1.0d, this.f17811h[length]);
            }
            for (int i10 = 0; i10 < dArr.length; i10++) {
                double[] dArr3 = dArr[i10];
                dArr3[0] = this.f17812i[i10];
                dArr3[1] = this.f17813j[i10];
                dArr3[2] = this.f17809f[i10];
                this.f17805b.a(this.f17810g[i10], this.f17811h[i10]);
            }
            this.f17805b.f();
            double[] dArr4 = this.f17810g;
            if (dArr4.length > 1) {
                this.f17816m = w.b.a(0, dArr4, dArr);
            } else {
                this.f17816m = null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f17821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f17822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f17823d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f17824e;

        c(int i10, float f10, float f11, float f12, float f13) {
            this.f17820a = i10;
            this.f17821b = f13;
            this.f17822c = f11;
            this.f17823d = f10;
            this.f17824e = f12;
        }
    }

    public float a(float f10) {
        return (float) this.f17797b.b(f10);
    }

    public float b(float f10) {
        return (float) this.f17797b.a(f10);
    }

    public void d(int i10, int i11, String str, int i12, float f10, float f11, float f12, float f13) {
        this.f17802g.add(new c(i10, f10, f11, f12, f13));
        if (i12 != -1) {
            this.f17801f = i12;
        }
        this.f17799d = i11;
        this.f17800e = str;
    }

    public void e(int i10, int i11, String str, int i12, float f10, float f11, float f12, float f13, Object obj) {
        this.f17802g.add(new c(i10, f10, f11, f12, f13));
        if (i12 != -1) {
            this.f17801f = i12;
        }
        this.f17799d = i11;
        c(obj);
        this.f17800e = str;
    }

    public void f(String str) {
        this.f17798c = str;
    }

    public void g(float f10) {
        int size = this.f17802g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f17802g, new a());
        double[] dArr = new double[size];
        char c10 = 2;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.f17797b = new b(this.f17799d, this.f17800e, this.f17801f, size);
        ArrayList arrayList = this.f17802g;
        int size2 = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size2) {
            int i12 = i10 + 1;
            c cVar = (c) arrayList.get(i10);
            float f11 = cVar.f17823d;
            dArr[i11] = ((double) f11) * 0.01d;
            double[] dArr3 = dArr2[i11];
            float f12 = cVar.f17821b;
            dArr3[0] = f12;
            float f13 = cVar.f17822c;
            char c11 = c10;
            dArr3[1] = f13;
            float f14 = cVar.f17824e;
            dArr3[c11] = f14;
            this.f17797b.c(i11, cVar.f17820a, f11, f13, f14, f12);
            i11++;
            i10 = i12;
            c10 = c11;
            dArr2 = dArr2;
        }
        this.f17797b.d(f10);
        this.f17796a = w.b.a(0, dArr, dArr2);
    }

    public boolean h() {
        return this.f17801f == 1;
    }

    public String toString() {
        String str = this.f17798c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        ArrayList arrayList = this.f17802g;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            c cVar = (c) obj;
            str = str + "[" + cVar.f17820a + " , " + decimalFormat.format(cVar.f17821b) + "] ";
        }
        return str;
    }

    protected void c(Object obj) {
    }
}

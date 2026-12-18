package w;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private w.b f17811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f17812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17814d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f17815e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17816f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList f17817g = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            return Integer.compare(cVar.f17835a, cVar2.f17835a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f17819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f17820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f17821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f17822d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f17823e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float[] f17824f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double[] f17825g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float[] f17826h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float[] f17827i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float[] f17828j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float[] f17829k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f17830l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        w.b f17831m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double[] f17832n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double[] f17833o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f17834p;

        b(int i10, String str, int i11, int i12) {
            h hVar = new h();
            this.f17820b = hVar;
            this.f17821c = 0;
            this.f17822d = 1;
            this.f17823e = 2;
            this.f17830l = i10;
            this.f17819a = i11;
            hVar.g(i10, str);
            this.f17824f = new float[i12];
            this.f17825g = new double[i12];
            this.f17826h = new float[i12];
            this.f17827i = new float[i12];
            this.f17828j = new float[i12];
            this.f17829k = new float[i12];
        }

        public double a(float f10) {
            w.b bVar = this.f17831m;
            if (bVar != null) {
                double d10 = f10;
                bVar.g(d10, this.f17833o);
                this.f17831m.d(d10, this.f17832n);
            } else {
                double[] dArr = this.f17833o;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
                dArr[2] = 0.0d;
            }
            double d11 = f10;
            double dE = this.f17820b.e(d11, this.f17832n[1]);
            double d12 = this.f17820b.d(d11, this.f17832n[1], this.f17833o[1]);
            double[] dArr2 = this.f17833o;
            return dArr2[0] + (dE * dArr2[2]) + (d12 * this.f17832n[2]);
        }

        public double b(float f10) {
            w.b bVar = this.f17831m;
            if (bVar != null) {
                bVar.d(f10, this.f17832n);
            } else {
                double[] dArr = this.f17832n;
                dArr[0] = this.f17827i[0];
                dArr[1] = this.f17828j[0];
                dArr[2] = this.f17824f[0];
            }
            double[] dArr2 = this.f17832n;
            return dArr2[0] + (this.f17820b.e(f10, dArr2[1]) * this.f17832n[2]);
        }

        public void c(int i10, int i11, float f10, float f11, float f12, float f13) {
            this.f17825g[i10] = ((double) i11) / 100.0d;
            this.f17826h[i10] = f10;
            this.f17827i[i10] = f11;
            this.f17828j[i10] = f12;
            this.f17824f[i10] = f13;
        }

        public void d(float f10) {
            this.f17834p = f10;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f17825g.length, 3);
            float[] fArr = this.f17824f;
            this.f17832n = new double[fArr.length + 2];
            this.f17833o = new double[fArr.length + 2];
            if (this.f17825g[0] > 0.0d) {
                this.f17820b.a(0.0d, this.f17826h[0]);
            }
            double[] dArr2 = this.f17825g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f17820b.a(1.0d, this.f17826h[length]);
            }
            for (int i10 = 0; i10 < dArr.length; i10++) {
                double[] dArr3 = dArr[i10];
                dArr3[0] = this.f17827i[i10];
                dArr3[1] = this.f17828j[i10];
                dArr3[2] = this.f17824f[i10];
                this.f17820b.a(this.f17825g[i10], this.f17826h[i10]);
            }
            this.f17820b.f();
            double[] dArr4 = this.f17825g;
            if (dArr4.length > 1) {
                this.f17831m = w.b.a(0, dArr4, dArr);
            } else {
                this.f17831m = null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f17836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f17837c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f17838d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f17839e;

        c(int i10, float f10, float f11, float f12, float f13) {
            this.f17835a = i10;
            this.f17836b = f13;
            this.f17837c = f11;
            this.f17838d = f10;
            this.f17839e = f12;
        }
    }

    public float a(float f10) {
        return (float) this.f17812b.b(f10);
    }

    public float b(float f10) {
        return (float) this.f17812b.a(f10);
    }

    public void d(int i10, int i11, String str, int i12, float f10, float f11, float f12, float f13) {
        this.f17817g.add(new c(i10, f10, f11, f12, f13));
        if (i12 != -1) {
            this.f17816f = i12;
        }
        this.f17814d = i11;
        this.f17815e = str;
    }

    public void e(int i10, int i11, String str, int i12, float f10, float f11, float f12, float f13, Object obj) {
        this.f17817g.add(new c(i10, f10, f11, f12, f13));
        if (i12 != -1) {
            this.f17816f = i12;
        }
        this.f17814d = i11;
        c(obj);
        this.f17815e = str;
    }

    public void f(String str) {
        this.f17813c = str;
    }

    public void g(float f10) {
        int size = this.f17817g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f17817g, new a());
        double[] dArr = new double[size];
        char c10 = 2;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.f17812b = new b(this.f17814d, this.f17815e, this.f17816f, size);
        ArrayList arrayList = this.f17817g;
        int size2 = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size2) {
            int i12 = i10 + 1;
            c cVar = (c) arrayList.get(i10);
            float f11 = cVar.f17838d;
            dArr[i11] = ((double) f11) * 0.01d;
            double[] dArr3 = dArr2[i11];
            float f12 = cVar.f17836b;
            dArr3[0] = f12;
            float f13 = cVar.f17837c;
            char c11 = c10;
            dArr3[1] = f13;
            float f14 = cVar.f17839e;
            dArr3[c11] = f14;
            this.f17812b.c(i11, cVar.f17835a, f11, f13, f14, f12);
            i11++;
            i10 = i12;
            c10 = c11;
            dArr2 = dArr2;
        }
        this.f17812b.d(f10);
        this.f17811a = w.b.a(0, dArr, dArr2);
    }

    public boolean h() {
        return this.f17816f == 1;
    }

    public String toString() {
        String str = this.f17813c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        ArrayList arrayList = this.f17817g;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            c cVar = (c) obj;
            str = str + "[" + cVar.f17835a + " , " + decimalFormat.format(cVar.f17836b) + "] ";
        }
        return str;
    }

    protected void c(Object obj) {
    }
}

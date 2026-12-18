package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.R;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f2255i = {0, 4, 8};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static SparseIntArray f2256j = new SparseIntArray();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static SparseIntArray f2257k = new SparseIntArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2260c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String[] f2261d = new String[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2262e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HashMap f2263f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2264g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HashMap f2265h = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f2267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f2268c = new d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f2269d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C0029b f2270e = new C0029b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final e f2271f = new e();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public HashMap f2272g = new HashMap();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        C0028a f2273h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        static class C0028a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int[] f2274a = new int[10];

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int[] f2275b = new int[10];

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f2276c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int[] f2277d = new int[10];

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            float[] f2278e = new float[10];

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f2279f = 0;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int[] f2280g = new int[5];

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            String[] f2281h = new String[5];

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f2282i = 0;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int[] f2283j = new int[4];

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            boolean[] f2284k = new boolean[4];

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f2285l = 0;

            C0028a() {
            }

            void a(int i10, float f10) {
                int i11 = this.f2279f;
                int[] iArr = this.f2277d;
                if (i11 >= iArr.length) {
                    this.f2277d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f2278e;
                    this.f2278e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f2277d;
                int i12 = this.f2279f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f2278e;
                this.f2279f = i12 + 1;
                fArr2[i12] = f10;
            }

            void b(int i10, int i11) {
                int i12 = this.f2276c;
                int[] iArr = this.f2274a;
                if (i12 >= iArr.length) {
                    this.f2274a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f2275b;
                    this.f2275b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f2274a;
                int i13 = this.f2276c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f2275b;
                this.f2276c = i13 + 1;
                iArr4[i13] = i11;
            }

            void c(int i10, String str) {
                int i11 = this.f2282i;
                int[] iArr = this.f2280g;
                if (i11 >= iArr.length) {
                    this.f2280g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f2281h;
                    this.f2281h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f2280g;
                int i12 = this.f2282i;
                iArr2[i12] = i10;
                String[] strArr2 = this.f2281h;
                this.f2282i = i12 + 1;
                strArr2[i12] = str;
            }

            void d(int i10, boolean z10) {
                int i11 = this.f2285l;
                int[] iArr = this.f2283j;
                if (i11 >= iArr.length) {
                    this.f2283j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f2284k;
                    this.f2284k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f2283j;
                int i12 = this.f2285l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f2284k;
                this.f2285l = i12 + 1;
                zArr2[i12] = z10;
            }

            void e(a aVar) {
                for (int i10 = 0; i10 < this.f2276c; i10++) {
                    b.Q(aVar, this.f2274a[i10], this.f2275b[i10]);
                }
                for (int i11 = 0; i11 < this.f2279f; i11++) {
                    b.P(aVar, this.f2277d[i11], this.f2278e[i11]);
                }
                for (int i12 = 0; i12 < this.f2282i; i12++) {
                    b.R(aVar, this.f2280g[i12], this.f2281h[i12]);
                }
                for (int i13 = 0; i13 < this.f2285l; i13++) {
                    b.S(aVar, this.f2283j[i13], this.f2284k[i13]);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i10, ConstraintLayout.b bVar) {
            this.f2266a = i10;
            C0029b c0029b = this.f2270e;
            c0029b.f2305j = bVar.f2186e;
            c0029b.f2307k = bVar.f2188f;
            c0029b.f2309l = bVar.f2190g;
            c0029b.f2311m = bVar.f2192h;
            c0029b.f2313n = bVar.f2194i;
            c0029b.f2315o = bVar.f2196j;
            c0029b.f2317p = bVar.f2198k;
            c0029b.f2319q = bVar.f2200l;
            c0029b.f2321r = bVar.f2202m;
            c0029b.f2322s = bVar.f2204n;
            c0029b.f2323t = bVar.f2206o;
            c0029b.f2324u = bVar.f2214s;
            c0029b.f2325v = bVar.f2216t;
            c0029b.f2326w = bVar.f2218u;
            c0029b.f2327x = bVar.f2220v;
            c0029b.f2328y = bVar.G;
            c0029b.f2329z = bVar.H;
            c0029b.A = bVar.I;
            c0029b.B = bVar.f2208p;
            c0029b.C = bVar.f2210q;
            c0029b.D = bVar.f2212r;
            c0029b.E = bVar.X;
            c0029b.F = bVar.Y;
            c0029b.G = bVar.Z;
            c0029b.f2301h = bVar.f2182c;
            c0029b.f2297f = bVar.f2178a;
            c0029b.f2299g = bVar.f2180b;
            c0029b.f2293d = ((ViewGroup.MarginLayoutParams) bVar).width;
            c0029b.f2295e = ((ViewGroup.MarginLayoutParams) bVar).height;
            c0029b.H = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            c0029b.I = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            c0029b.J = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            c0029b.K = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            c0029b.N = bVar.D;
            c0029b.V = bVar.M;
            c0029b.W = bVar.L;
            c0029b.Y = bVar.O;
            c0029b.X = bVar.N;
            c0029b.f2314n0 = bVar.f2179a0;
            c0029b.f2316o0 = bVar.f2181b0;
            c0029b.Z = bVar.P;
            c0029b.f2288a0 = bVar.Q;
            c0029b.f2290b0 = bVar.T;
            c0029b.f2292c0 = bVar.U;
            c0029b.f2294d0 = bVar.R;
            c0029b.f2296e0 = bVar.S;
            c0029b.f2298f0 = bVar.V;
            c0029b.f2300g0 = bVar.W;
            c0029b.f2312m0 = bVar.f2183c0;
            c0029b.P = bVar.f2224x;
            c0029b.R = bVar.f2226z;
            c0029b.O = bVar.f2222w;
            c0029b.Q = bVar.f2225y;
            c0029b.T = bVar.A;
            c0029b.S = bVar.B;
            c0029b.U = bVar.C;
            c0029b.f2320q0 = bVar.f2185d0;
            c0029b.L = bVar.getMarginEnd();
            this.f2270e.M = bVar.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(int i10, Constraints.a aVar) {
            g(i10, aVar);
            this.f2268c.f2348d = aVar.f2236x0;
            e eVar = this.f2271f;
            eVar.f2352b = aVar.A0;
            eVar.f2353c = aVar.B0;
            eVar.f2354d = aVar.C0;
            eVar.f2355e = aVar.D0;
            eVar.f2356f = aVar.E0;
            eVar.f2357g = aVar.F0;
            eVar.f2358h = aVar.G0;
            eVar.f2360j = aVar.H0;
            eVar.f2361k = aVar.I0;
            eVar.f2362l = aVar.J0;
            eVar.f2364n = aVar.f2238z0;
            eVar.f2363m = aVar.f2237y0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(ConstraintHelper constraintHelper, int i10, Constraints.a aVar) {
            h(i10, aVar);
            if (constraintHelper instanceof Barrier) {
                C0029b c0029b = this.f2270e;
                c0029b.f2306j0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                c0029b.f2302h0 = barrier.getType();
                this.f2270e.f2308k0 = barrier.getReferencedIds();
                this.f2270e.f2304i0 = barrier.getMargin();
            }
        }

        public void d(a aVar) {
            C0028a c0028a = this.f2273h;
            if (c0028a != null) {
                c0028a.e(aVar);
            }
        }

        public void e(ConstraintLayout.b bVar) {
            C0029b c0029b = this.f2270e;
            bVar.f2186e = c0029b.f2305j;
            bVar.f2188f = c0029b.f2307k;
            bVar.f2190g = c0029b.f2309l;
            bVar.f2192h = c0029b.f2311m;
            bVar.f2194i = c0029b.f2313n;
            bVar.f2196j = c0029b.f2315o;
            bVar.f2198k = c0029b.f2317p;
            bVar.f2200l = c0029b.f2319q;
            bVar.f2202m = c0029b.f2321r;
            bVar.f2204n = c0029b.f2322s;
            bVar.f2206o = c0029b.f2323t;
            bVar.f2214s = c0029b.f2324u;
            bVar.f2216t = c0029b.f2325v;
            bVar.f2218u = c0029b.f2326w;
            bVar.f2220v = c0029b.f2327x;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = c0029b.H;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = c0029b.I;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = c0029b.J;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = c0029b.K;
            bVar.A = c0029b.T;
            bVar.B = c0029b.S;
            bVar.f2224x = c0029b.P;
            bVar.f2226z = c0029b.R;
            bVar.G = c0029b.f2328y;
            bVar.H = c0029b.f2329z;
            bVar.f2208p = c0029b.B;
            bVar.f2210q = c0029b.C;
            bVar.f2212r = c0029b.D;
            bVar.I = c0029b.A;
            bVar.X = c0029b.E;
            bVar.Y = c0029b.F;
            bVar.M = c0029b.V;
            bVar.L = c0029b.W;
            bVar.O = c0029b.Y;
            bVar.N = c0029b.X;
            bVar.f2179a0 = c0029b.f2314n0;
            bVar.f2181b0 = c0029b.f2316o0;
            bVar.P = c0029b.Z;
            bVar.Q = c0029b.f2288a0;
            bVar.T = c0029b.f2290b0;
            bVar.U = c0029b.f2292c0;
            bVar.R = c0029b.f2294d0;
            bVar.S = c0029b.f2296e0;
            bVar.V = c0029b.f2298f0;
            bVar.W = c0029b.f2300g0;
            bVar.Z = c0029b.G;
            bVar.f2182c = c0029b.f2301h;
            bVar.f2178a = c0029b.f2297f;
            bVar.f2180b = c0029b.f2299g;
            ((ViewGroup.MarginLayoutParams) bVar).width = c0029b.f2293d;
            ((ViewGroup.MarginLayoutParams) bVar).height = c0029b.f2295e;
            String str = c0029b.f2312m0;
            if (str != null) {
                bVar.f2183c0 = str;
            }
            bVar.f2185d0 = c0029b.f2320q0;
            bVar.setMarginStart(c0029b.M);
            bVar.setMarginEnd(this.f2270e.L);
            bVar.c();
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f2270e.a(this.f2270e);
            aVar.f2269d.a(this.f2269d);
            aVar.f2268c.a(this.f2268c);
            aVar.f2271f.a(this.f2271f);
            aVar.f2266a = this.f2266a;
            aVar.f2273h = this.f2273h;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class C0029b {

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private static SparseIntArray f2286r0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2293d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2295e;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int[] f2308k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public String f2310l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public String f2312m0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2287a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2289b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2291c = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2297f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f2299g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f2301h = -1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f2303i = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f2305j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f2307k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f2309l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f2311m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f2313n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f2315o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f2317p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f2319q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f2321r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f2322s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f2323t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f2324u = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f2325v = -1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f2326w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f2327x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f2328y = 0.5f;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f2329z = 0.5f;
        public String A = null;
        public int B = -1;
        public int C = 0;
        public float D = 0.0f;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public int N = 0;
        public int O = RecyclerView.UNDEFINED_DURATION;
        public int P = RecyclerView.UNDEFINED_DURATION;
        public int Q = RecyclerView.UNDEFINED_DURATION;
        public int R = RecyclerView.UNDEFINED_DURATION;
        public int S = RecyclerView.UNDEFINED_DURATION;
        public int T = RecyclerView.UNDEFINED_DURATION;
        public int U = RecyclerView.UNDEFINED_DURATION;
        public float V = -1.0f;
        public float W = -1.0f;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public int f2288a0 = 0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f2290b0 = 0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f2292c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f2294d0 = 0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f2296e0 = 0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public float f2298f0 = 1.0f;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public float f2300g0 = 1.0f;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f2302h0 = -1;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f2304i0 = 0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f2306j0 = -1;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public boolean f2314n0 = false;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public boolean f2316o0 = false;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public boolean f2318p0 = true;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public int f2320q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2286r0 = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.f2514m8, 24);
            f2286r0.append(androidx.constraintlayout.widget.e.f2525n8, 25);
            f2286r0.append(androidx.constraintlayout.widget.e.f2547p8, 28);
            f2286r0.append(androidx.constraintlayout.widget.e.f2558q8, 29);
            f2286r0.append(androidx.constraintlayout.widget.e.f2613v8, 35);
            f2286r0.append(androidx.constraintlayout.widget.e.f2602u8, 34);
            f2286r0.append(androidx.constraintlayout.widget.e.V7, 4);
            f2286r0.append(androidx.constraintlayout.widget.e.U7, 3);
            f2286r0.append(androidx.constraintlayout.widget.e.S7, 1);
            f2286r0.append(androidx.constraintlayout.widget.e.D8, 6);
            f2286r0.append(androidx.constraintlayout.widget.e.E8, 7);
            f2286r0.append(androidx.constraintlayout.widget.e.f2400c8, 17);
            f2286r0.append(androidx.constraintlayout.widget.e.f2412d8, 18);
            f2286r0.append(androidx.constraintlayout.widget.e.f2424e8, 19);
            SparseIntArray sparseIntArray2 = f2286r0;
            int i10 = androidx.constraintlayout.widget.e.O7;
            sparseIntArray2.append(i10, 90);
            f2286r0.append(androidx.constraintlayout.widget.e.A7, 26);
            f2286r0.append(androidx.constraintlayout.widget.e.f2569r8, 31);
            f2286r0.append(androidx.constraintlayout.widget.e.f2580s8, 32);
            f2286r0.append(androidx.constraintlayout.widget.e.f2388b8, 10);
            f2286r0.append(androidx.constraintlayout.widget.e.f2376a8, 9);
            f2286r0.append(androidx.constraintlayout.widget.e.H8, 13);
            f2286r0.append(androidx.constraintlayout.widget.e.K8, 16);
            f2286r0.append(androidx.constraintlayout.widget.e.I8, 14);
            f2286r0.append(androidx.constraintlayout.widget.e.F8, 11);
            f2286r0.append(androidx.constraintlayout.widget.e.J8, 15);
            f2286r0.append(androidx.constraintlayout.widget.e.G8, 12);
            f2286r0.append(androidx.constraintlayout.widget.e.f2646y8, 38);
            f2286r0.append(androidx.constraintlayout.widget.e.f2492k8, 37);
            f2286r0.append(androidx.constraintlayout.widget.e.f2481j8, 39);
            f2286r0.append(androidx.constraintlayout.widget.e.f2635x8, 40);
            f2286r0.append(androidx.constraintlayout.widget.e.f2470i8, 20);
            f2286r0.append(androidx.constraintlayout.widget.e.f2624w8, 36);
            f2286r0.append(androidx.constraintlayout.widget.e.Z7, 5);
            f2286r0.append(androidx.constraintlayout.widget.e.f2503l8, 91);
            f2286r0.append(androidx.constraintlayout.widget.e.f2591t8, 91);
            f2286r0.append(androidx.constraintlayout.widget.e.f2536o8, 91);
            f2286r0.append(androidx.constraintlayout.widget.e.T7, 91);
            f2286r0.append(androidx.constraintlayout.widget.e.R7, 91);
            f2286r0.append(androidx.constraintlayout.widget.e.D7, 23);
            f2286r0.append(androidx.constraintlayout.widget.e.F7, 27);
            f2286r0.append(androidx.constraintlayout.widget.e.H7, 30);
            f2286r0.append(androidx.constraintlayout.widget.e.I7, 8);
            f2286r0.append(androidx.constraintlayout.widget.e.E7, 33);
            f2286r0.append(androidx.constraintlayout.widget.e.G7, 2);
            f2286r0.append(androidx.constraintlayout.widget.e.B7, 22);
            f2286r0.append(androidx.constraintlayout.widget.e.C7, 21);
            SparseIntArray sparseIntArray3 = f2286r0;
            int i11 = androidx.constraintlayout.widget.e.f2657z8;
            sparseIntArray3.append(i11, 41);
            SparseIntArray sparseIntArray4 = f2286r0;
            int i12 = androidx.constraintlayout.widget.e.f2436f8;
            sparseIntArray4.append(i12, 42);
            f2286r0.append(androidx.constraintlayout.widget.e.Q7, 87);
            f2286r0.append(androidx.constraintlayout.widget.e.P7, 88);
            f2286r0.append(androidx.constraintlayout.widget.e.L8, 76);
            f2286r0.append(androidx.constraintlayout.widget.e.W7, 61);
            f2286r0.append(androidx.constraintlayout.widget.e.Y7, 62);
            f2286r0.append(androidx.constraintlayout.widget.e.X7, 63);
            f2286r0.append(androidx.constraintlayout.widget.e.C8, 69);
            f2286r0.append(androidx.constraintlayout.widget.e.f2459h8, 70);
            f2286r0.append(androidx.constraintlayout.widget.e.M7, 71);
            f2286r0.append(androidx.constraintlayout.widget.e.K7, 72);
            f2286r0.append(androidx.constraintlayout.widget.e.L7, 73);
            f2286r0.append(androidx.constraintlayout.widget.e.N7, 74);
            f2286r0.append(androidx.constraintlayout.widget.e.J7, 75);
            SparseIntArray sparseIntArray5 = f2286r0;
            int i13 = androidx.constraintlayout.widget.e.A8;
            sparseIntArray5.append(i13, 84);
            f2286r0.append(androidx.constraintlayout.widget.e.B8, 86);
            f2286r0.append(i13, 83);
            f2286r0.append(androidx.constraintlayout.widget.e.f2448g8, 85);
            f2286r0.append(i11, 87);
            f2286r0.append(i12, 88);
            f2286r0.append(androidx.constraintlayout.widget.e.H2, 89);
            f2286r0.append(i10, 90);
        }

        public void a(C0029b c0029b) {
            this.f2287a = c0029b.f2287a;
            this.f2293d = c0029b.f2293d;
            this.f2289b = c0029b.f2289b;
            this.f2295e = c0029b.f2295e;
            this.f2297f = c0029b.f2297f;
            this.f2299g = c0029b.f2299g;
            this.f2301h = c0029b.f2301h;
            this.f2303i = c0029b.f2303i;
            this.f2305j = c0029b.f2305j;
            this.f2307k = c0029b.f2307k;
            this.f2309l = c0029b.f2309l;
            this.f2311m = c0029b.f2311m;
            this.f2313n = c0029b.f2313n;
            this.f2315o = c0029b.f2315o;
            this.f2317p = c0029b.f2317p;
            this.f2319q = c0029b.f2319q;
            this.f2321r = c0029b.f2321r;
            this.f2322s = c0029b.f2322s;
            this.f2323t = c0029b.f2323t;
            this.f2324u = c0029b.f2324u;
            this.f2325v = c0029b.f2325v;
            this.f2326w = c0029b.f2326w;
            this.f2327x = c0029b.f2327x;
            this.f2328y = c0029b.f2328y;
            this.f2329z = c0029b.f2329z;
            this.A = c0029b.A;
            this.B = c0029b.B;
            this.C = c0029b.C;
            this.D = c0029b.D;
            this.E = c0029b.E;
            this.F = c0029b.F;
            this.G = c0029b.G;
            this.H = c0029b.H;
            this.I = c0029b.I;
            this.J = c0029b.J;
            this.K = c0029b.K;
            this.L = c0029b.L;
            this.M = c0029b.M;
            this.N = c0029b.N;
            this.O = c0029b.O;
            this.P = c0029b.P;
            this.Q = c0029b.Q;
            this.R = c0029b.R;
            this.S = c0029b.S;
            this.T = c0029b.T;
            this.U = c0029b.U;
            this.V = c0029b.V;
            this.W = c0029b.W;
            this.X = c0029b.X;
            this.Y = c0029b.Y;
            this.Z = c0029b.Z;
            this.f2288a0 = c0029b.f2288a0;
            this.f2290b0 = c0029b.f2290b0;
            this.f2292c0 = c0029b.f2292c0;
            this.f2294d0 = c0029b.f2294d0;
            this.f2296e0 = c0029b.f2296e0;
            this.f2298f0 = c0029b.f2298f0;
            this.f2300g0 = c0029b.f2300g0;
            this.f2302h0 = c0029b.f2302h0;
            this.f2304i0 = c0029b.f2304i0;
            this.f2306j0 = c0029b.f2306j0;
            this.f2312m0 = c0029b.f2312m0;
            int[] iArr = c0029b.f2308k0;
            if (iArr == null || c0029b.f2310l0 != null) {
                this.f2308k0 = null;
            } else {
                this.f2308k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f2310l0 = c0029b.f2310l0;
            this.f2314n0 = c0029b.f2314n0;
            this.f2316o0 = c0029b.f2316o0;
            this.f2318p0 = c0029b.f2318p0;
            this.f2320q0 = c0029b.f2320q0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.f2656z7);
            this.f2289b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = f2286r0.get(index);
                switch (i11) {
                    case 1:
                        this.f2321r = b.G(typedArrayObtainStyledAttributes, index, this.f2321r);
                        break;
                    case 2:
                        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.f2319q = b.G(typedArrayObtainStyledAttributes, index, this.f2319q);
                        break;
                    case 4:
                        this.f2317p = b.G(typedArrayObtainStyledAttributes, index, this.f2317p);
                        break;
                    case 5:
                        this.A = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                        break;
                    case 7:
                        this.F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                        break;
                    case 8:
                        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        break;
                    case 9:
                        this.f2327x = b.G(typedArrayObtainStyledAttributes, index, this.f2327x);
                        break;
                    case 10:
                        this.f2326w = b.G(typedArrayObtainStyledAttributes, index, this.f2326w);
                        break;
                    case 11:
                        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 12:
                        this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        break;
                    case 13:
                        this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 14:
                        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 15:
                        this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        break;
                    case 16:
                        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 17:
                        this.f2297f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2297f);
                        break;
                    case 18:
                        this.f2299g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2299g);
                        break;
                    case 19:
                        this.f2301h = typedArrayObtainStyledAttributes.getFloat(index, this.f2301h);
                        break;
                    case 20:
                        this.f2328y = typedArrayObtainStyledAttributes.getFloat(index, this.f2328y);
                        break;
                    case 21:
                        this.f2295e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f2295e);
                        break;
                    case 22:
                        this.f2293d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f2293d);
                        break;
                    case 23:
                        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.f2305j = b.G(typedArrayObtainStyledAttributes, index, this.f2305j);
                        break;
                    case 25:
                        this.f2307k = b.G(typedArrayObtainStyledAttributes, index, this.f2307k);
                        break;
                    case 26:
                        this.G = typedArrayObtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.f2309l = b.G(typedArrayObtainStyledAttributes, index, this.f2309l);
                        break;
                    case 29:
                        this.f2311m = b.G(typedArrayObtainStyledAttributes, index, this.f2311m);
                        break;
                    case 30:
                        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.f2324u = b.G(typedArrayObtainStyledAttributes, index, this.f2324u);
                        break;
                    case 32:
                        this.f2325v = b.G(typedArrayObtainStyledAttributes, index, this.f2325v);
                        break;
                    case 33:
                        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 34:
                        this.f2315o = b.G(typedArrayObtainStyledAttributes, index, this.f2315o);
                        break;
                    case 35:
                        this.f2313n = b.G(typedArrayObtainStyledAttributes, index, this.f2313n);
                        break;
                    case 36:
                        this.f2329z = typedArrayObtainStyledAttributes.getFloat(index, this.f2329z);
                        break;
                    case 37:
                        this.W = typedArrayObtainStyledAttributes.getFloat(index, this.W);
                        break;
                    case 38:
                        this.V = typedArrayObtainStyledAttributes.getFloat(index, this.V);
                        break;
                    case 39:
                        this.X = typedArrayObtainStyledAttributes.getInt(index, this.X);
                        break;
                    case 40:
                        this.Y = typedArrayObtainStyledAttributes.getInt(index, this.Y);
                        break;
                    case 41:
                        b.I(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        b.I(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i11) {
                            case 61:
                                this.B = b.G(typedArrayObtainStyledAttributes, index, this.B);
                                break;
                            case 62:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            case 63:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            default:
                                switch (i11) {
                                    case 69:
                                        this.f2298f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f2300g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        break;
                                    case 72:
                                        this.f2302h0 = typedArrayObtainStyledAttributes.getInt(index, this.f2302h0);
                                        break;
                                    case 73:
                                        this.f2304i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2304i0);
                                        break;
                                    case 74:
                                        this.f2310l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
                                        this.f2318p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f2318p0);
                                        break;
                                    case R.styleable.AppCompatTheme_listDividerAlertDialog /* 76 */:
                                        this.f2320q0 = typedArrayObtainStyledAttributes.getInt(index, this.f2320q0);
                                        break;
                                    case R.styleable.AppCompatTheme_listMenuViewStyle /* 77 */:
                                        this.f2322s = b.G(typedArrayObtainStyledAttributes, index, this.f2322s);
                                        break;
                                    case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
                                        this.f2323t = b.G(typedArrayObtainStyledAttributes, index, this.f2323t);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemHeight /* 79 */:
                                        this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                        break;
                                    case 80:
                                        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemHeightSmall /* 81 */:
                                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
                                        this.f2288a0 = typedArrayObtainStyledAttributes.getInt(index, this.f2288a0);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                                        this.f2292c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2292c0);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                                        this.f2290b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2290b0);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
                                        this.f2296e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2296e0);
                                        break;
                                    case R.styleable.AppCompatTheme_panelBackground /* 86 */:
                                        this.f2294d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2294d0);
                                        break;
                                    case R.styleable.AppCompatTheme_panelMenuListTheme /* 87 */:
                                        this.f2314n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f2314n0);
                                        break;
                                    case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
                                        this.f2316o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f2316o0);
                                        break;
                                    case R.styleable.AppCompatTheme_popupMenuStyle /* 89 */:
                                        this.f2312m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case R.styleable.AppCompatTheme_popupWindowStyle /* 90 */:
                                        this.f2303i = typedArrayObtainStyledAttributes.getBoolean(index, this.f2303i);
                                        break;
                                    case R.styleable.AppCompatTheme_radioButtonStyle /* 91 */:
                                        Integer.toHexString(index);
                                        f2286r0.get(index);
                                        break;
                                    default:
                                        Integer.toHexString(index);
                                        f2286r0.get(index);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class c {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f2330o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2331a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2332b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2333c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f2334d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2335e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2336f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f2337g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2338h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f2339i = Float.NaN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f2340j = Float.NaN;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f2341k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f2342l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f2343m = -3;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f2344n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2330o = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.X8, 1);
            f2330o.append(androidx.constraintlayout.widget.e.Z8, 2);
            f2330o.append(androidx.constraintlayout.widget.e.f2413d9, 3);
            f2330o.append(androidx.constraintlayout.widget.e.W8, 4);
            f2330o.append(androidx.constraintlayout.widget.e.V8, 5);
            f2330o.append(androidx.constraintlayout.widget.e.U8, 6);
            f2330o.append(androidx.constraintlayout.widget.e.Y8, 7);
            f2330o.append(androidx.constraintlayout.widget.e.f2401c9, 8);
            f2330o.append(androidx.constraintlayout.widget.e.f2389b9, 9);
            f2330o.append(androidx.constraintlayout.widget.e.f2377a9, 10);
        }

        public void a(c cVar) {
            this.f2331a = cVar.f2331a;
            this.f2332b = cVar.f2332b;
            this.f2334d = cVar.f2334d;
            this.f2335e = cVar.f2335e;
            this.f2336f = cVar.f2336f;
            this.f2339i = cVar.f2339i;
            this.f2337g = cVar.f2337g;
            this.f2338h = cVar.f2338h;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.T8);
            this.f2331a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f2330o.get(index)) {
                    case 1:
                        this.f2339i = typedArrayObtainStyledAttributes.getFloat(index, this.f2339i);
                        break;
                    case 2:
                        this.f2335e = typedArrayObtainStyledAttributes.getInt(index, this.f2335e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f2334d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f2334d = w.c.f17802c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f2336f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f2332b = b.G(typedArrayObtainStyledAttributes, index, this.f2332b);
                        break;
                    case 6:
                        this.f2333c = typedArrayObtainStyledAttributes.getInteger(index, this.f2333c);
                        break;
                    case 7:
                        this.f2337g = typedArrayObtainStyledAttributes.getFloat(index, this.f2337g);
                        break;
                    case 8:
                        this.f2341k = typedArrayObtainStyledAttributes.getInteger(index, this.f2341k);
                        break;
                    case 9:
                        this.f2340j = typedArrayObtainStyledAttributes.getFloat(index, this.f2340j);
                        break;
                    case 10:
                        int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i11 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f2344n = resourceId;
                            if (resourceId != -1) {
                                this.f2343m = -2;
                            }
                        } else if (i11 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f2342l = string;
                            if (string.indexOf("/") > 0) {
                                this.f2344n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f2343m = -2;
                            } else {
                                this.f2343m = -1;
                            }
                        } else {
                            this.f2343m = typedArrayObtainStyledAttributes.getInteger(index, this.f2344n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2345a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2346b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2347c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f2348d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f2349e = Float.NaN;

        public void a(d dVar) {
            this.f2345a = dVar.f2345a;
            this.f2346b = dVar.f2346b;
            this.f2348d = dVar.f2348d;
            this.f2349e = dVar.f2349e;
            this.f2347c = dVar.f2347c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.za);
            this.f2345a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == androidx.constraintlayout.widget.e.Ba) {
                    this.f2348d = typedArrayObtainStyledAttributes.getFloat(index, this.f2348d);
                } else if (index == androidx.constraintlayout.widget.e.Aa) {
                    this.f2346b = typedArrayObtainStyledAttributes.getInt(index, this.f2346b);
                    this.f2346b = b.f2255i[this.f2346b];
                } else if (index == androidx.constraintlayout.widget.e.Da) {
                    this.f2347c = typedArrayObtainStyledAttributes.getInt(index, this.f2347c);
                } else if (index == androidx.constraintlayout.widget.e.Ca) {
                    this.f2349e = typedArrayObtainStyledAttributes.getFloat(index, this.f2349e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class e {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f2350o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2351a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2352b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2353c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f2354d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f2355e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f2356f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f2357g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f2358h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f2359i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f2360j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f2361k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f2362l = 0.0f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f2363m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f2364n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2350o = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.Ra, 1);
            f2350o.append(androidx.constraintlayout.widget.e.Sa, 2);
            f2350o.append(androidx.constraintlayout.widget.e.Ta, 3);
            f2350o.append(androidx.constraintlayout.widget.e.Pa, 4);
            f2350o.append(androidx.constraintlayout.widget.e.Qa, 5);
            f2350o.append(androidx.constraintlayout.widget.e.La, 6);
            f2350o.append(androidx.constraintlayout.widget.e.Ma, 7);
            f2350o.append(androidx.constraintlayout.widget.e.Na, 8);
            f2350o.append(androidx.constraintlayout.widget.e.Oa, 9);
            f2350o.append(androidx.constraintlayout.widget.e.Ua, 10);
            f2350o.append(androidx.constraintlayout.widget.e.Va, 11);
            f2350o.append(androidx.constraintlayout.widget.e.Wa, 12);
        }

        public void a(e eVar) {
            this.f2351a = eVar.f2351a;
            this.f2352b = eVar.f2352b;
            this.f2353c = eVar.f2353c;
            this.f2354d = eVar.f2354d;
            this.f2355e = eVar.f2355e;
            this.f2356f = eVar.f2356f;
            this.f2357g = eVar.f2357g;
            this.f2358h = eVar.f2358h;
            this.f2359i = eVar.f2359i;
            this.f2360j = eVar.f2360j;
            this.f2361k = eVar.f2361k;
            this.f2362l = eVar.f2362l;
            this.f2363m = eVar.f2363m;
            this.f2364n = eVar.f2364n;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.Ka);
            this.f2351a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f2350o.get(index)) {
                    case 1:
                        this.f2352b = typedArrayObtainStyledAttributes.getFloat(index, this.f2352b);
                        break;
                    case 2:
                        this.f2353c = typedArrayObtainStyledAttributes.getFloat(index, this.f2353c);
                        break;
                    case 3:
                        this.f2354d = typedArrayObtainStyledAttributes.getFloat(index, this.f2354d);
                        break;
                    case 4:
                        this.f2355e = typedArrayObtainStyledAttributes.getFloat(index, this.f2355e);
                        break;
                    case 5:
                        this.f2356f = typedArrayObtainStyledAttributes.getFloat(index, this.f2356f);
                        break;
                    case 6:
                        this.f2357g = typedArrayObtainStyledAttributes.getDimension(index, this.f2357g);
                        break;
                    case 7:
                        this.f2358h = typedArrayObtainStyledAttributes.getDimension(index, this.f2358h);
                        break;
                    case 8:
                        this.f2360j = typedArrayObtainStyledAttributes.getDimension(index, this.f2360j);
                        break;
                    case 9:
                        this.f2361k = typedArrayObtainStyledAttributes.getDimension(index, this.f2361k);
                        break;
                    case 10:
                        this.f2362l = typedArrayObtainStyledAttributes.getDimension(index, this.f2362l);
                        break;
                    case 11:
                        this.f2363m = true;
                        this.f2364n = typedArrayObtainStyledAttributes.getDimension(index, this.f2364n);
                        break;
                    case 12:
                        this.f2359i = b.G(typedArrayObtainStyledAttributes, index, this.f2359i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f2256j.append(androidx.constraintlayout.widget.e.f2572s0, 25);
        f2256j.append(androidx.constraintlayout.widget.e.f2583t0, 26);
        f2256j.append(androidx.constraintlayout.widget.e.f2605v0, 29);
        f2256j.append(androidx.constraintlayout.widget.e.f2616w0, 30);
        f2256j.append(androidx.constraintlayout.widget.e.C0, 36);
        f2256j.append(androidx.constraintlayout.widget.e.B0, 35);
        f2256j.append(androidx.constraintlayout.widget.e.Z, 4);
        f2256j.append(androidx.constraintlayout.widget.e.Y, 3);
        f2256j.append(androidx.constraintlayout.widget.e.U, 1);
        f2256j.append(androidx.constraintlayout.widget.e.W, 91);
        f2256j.append(androidx.constraintlayout.widget.e.V, 92);
        f2256j.append(androidx.constraintlayout.widget.e.L0, 6);
        f2256j.append(androidx.constraintlayout.widget.e.M0, 7);
        f2256j.append(androidx.constraintlayout.widget.e.f2440g0, 17);
        f2256j.append(androidx.constraintlayout.widget.e.f2451h0, 18);
        f2256j.append(androidx.constraintlayout.widget.e.f2462i0, 19);
        f2256j.append(androidx.constraintlayout.widget.e.Q, 99);
        f2256j.append(androidx.constraintlayout.widget.e.f2505m, 27);
        f2256j.append(androidx.constraintlayout.widget.e.f2627x0, 32);
        f2256j.append(androidx.constraintlayout.widget.e.f2638y0, 33);
        f2256j.append(androidx.constraintlayout.widget.e.f2428f0, 10);
        f2256j.append(androidx.constraintlayout.widget.e.f2416e0, 9);
        f2256j.append(androidx.constraintlayout.widget.e.P0, 13);
        f2256j.append(androidx.constraintlayout.widget.e.S0, 16);
        f2256j.append(androidx.constraintlayout.widget.e.Q0, 14);
        f2256j.append(androidx.constraintlayout.widget.e.N0, 11);
        f2256j.append(androidx.constraintlayout.widget.e.R0, 15);
        f2256j.append(androidx.constraintlayout.widget.e.O0, 12);
        f2256j.append(androidx.constraintlayout.widget.e.F0, 40);
        f2256j.append(androidx.constraintlayout.widget.e.f2550q0, 39);
        f2256j.append(androidx.constraintlayout.widget.e.f2539p0, 41);
        f2256j.append(androidx.constraintlayout.widget.e.E0, 42);
        f2256j.append(androidx.constraintlayout.widget.e.f2528o0, 20);
        f2256j.append(androidx.constraintlayout.widget.e.D0, 37);
        f2256j.append(androidx.constraintlayout.widget.e.f2404d0, 5);
        f2256j.append(androidx.constraintlayout.widget.e.f2561r0, 87);
        f2256j.append(androidx.constraintlayout.widget.e.A0, 87);
        f2256j.append(androidx.constraintlayout.widget.e.f2594u0, 87);
        f2256j.append(androidx.constraintlayout.widget.e.X, 87);
        f2256j.append(androidx.constraintlayout.widget.e.T, 87);
        f2256j.append(androidx.constraintlayout.widget.e.f2560r, 24);
        f2256j.append(androidx.constraintlayout.widget.e.f2582t, 28);
        f2256j.append(androidx.constraintlayout.widget.e.F, 31);
        f2256j.append(androidx.constraintlayout.widget.e.G, 8);
        f2256j.append(androidx.constraintlayout.widget.e.f2571s, 34);
        f2256j.append(androidx.constraintlayout.widget.e.f2593u, 2);
        f2256j.append(androidx.constraintlayout.widget.e.f2538p, 23);
        f2256j.append(androidx.constraintlayout.widget.e.f2549q, 21);
        f2256j.append(androidx.constraintlayout.widget.e.G0, 95);
        f2256j.append(androidx.constraintlayout.widget.e.f2473j0, 96);
        f2256j.append(androidx.constraintlayout.widget.e.f2527o, 22);
        f2256j.append(androidx.constraintlayout.widget.e.f2604v, 43);
        f2256j.append(androidx.constraintlayout.widget.e.I, 44);
        f2256j.append(androidx.constraintlayout.widget.e.D, 45);
        f2256j.append(androidx.constraintlayout.widget.e.E, 46);
        f2256j.append(androidx.constraintlayout.widget.e.C, 60);
        f2256j.append(androidx.constraintlayout.widget.e.A, 47);
        f2256j.append(androidx.constraintlayout.widget.e.B, 48);
        f2256j.append(androidx.constraintlayout.widget.e.f2615w, 49);
        f2256j.append(androidx.constraintlayout.widget.e.f2626x, 50);
        f2256j.append(androidx.constraintlayout.widget.e.f2637y, 51);
        f2256j.append(androidx.constraintlayout.widget.e.f2648z, 52);
        f2256j.append(androidx.constraintlayout.widget.e.H, 53);
        f2256j.append(androidx.constraintlayout.widget.e.H0, 54);
        f2256j.append(androidx.constraintlayout.widget.e.f2484k0, 55);
        f2256j.append(androidx.constraintlayout.widget.e.I0, 56);
        f2256j.append(androidx.constraintlayout.widget.e.f2495l0, 57);
        f2256j.append(androidx.constraintlayout.widget.e.J0, 58);
        f2256j.append(androidx.constraintlayout.widget.e.f2506m0, 59);
        f2256j.append(androidx.constraintlayout.widget.e.f2368a0, 61);
        f2256j.append(androidx.constraintlayout.widget.e.f2392c0, 62);
        f2256j.append(androidx.constraintlayout.widget.e.f2380b0, 63);
        f2256j.append(androidx.constraintlayout.widget.e.J, 64);
        f2256j.append(androidx.constraintlayout.widget.e.f2393c1, 65);
        f2256j.append(androidx.constraintlayout.widget.e.P, 66);
        f2256j.append(androidx.constraintlayout.widget.e.f2405d1, 67);
        f2256j.append(androidx.constraintlayout.widget.e.V0, 79);
        f2256j.append(androidx.constraintlayout.widget.e.f2516n, 38);
        f2256j.append(androidx.constraintlayout.widget.e.U0, 68);
        f2256j.append(androidx.constraintlayout.widget.e.K0, 69);
        f2256j.append(androidx.constraintlayout.widget.e.f2517n0, 70);
        f2256j.append(androidx.constraintlayout.widget.e.T0, 97);
        f2256j.append(androidx.constraintlayout.widget.e.N, 71);
        f2256j.append(androidx.constraintlayout.widget.e.L, 72);
        f2256j.append(androidx.constraintlayout.widget.e.M, 73);
        f2256j.append(androidx.constraintlayout.widget.e.O, 74);
        f2256j.append(androidx.constraintlayout.widget.e.K, 75);
        f2256j.append(androidx.constraintlayout.widget.e.W0, 76);
        f2256j.append(androidx.constraintlayout.widget.e.f2649z0, 77);
        f2256j.append(androidx.constraintlayout.widget.e.f2417e1, 78);
        f2256j.append(androidx.constraintlayout.widget.e.S, 80);
        f2256j.append(androidx.constraintlayout.widget.e.R, 81);
        f2256j.append(androidx.constraintlayout.widget.e.X0, 82);
        f2256j.append(androidx.constraintlayout.widget.e.f2381b1, 83);
        f2256j.append(androidx.constraintlayout.widget.e.f2369a1, 84);
        f2256j.append(androidx.constraintlayout.widget.e.Z0, 85);
        f2256j.append(androidx.constraintlayout.widget.e.Y0, 86);
        SparseIntArray sparseIntArray = f2257k;
        int i10 = androidx.constraintlayout.widget.e.f2587t4;
        sparseIntArray.append(i10, 6);
        f2257k.append(i10, 7);
        f2257k.append(androidx.constraintlayout.widget.e.f2531o3, 27);
        f2257k.append(androidx.constraintlayout.widget.e.f2620w4, 13);
        f2257k.append(androidx.constraintlayout.widget.e.f2653z4, 16);
        f2257k.append(androidx.constraintlayout.widget.e.f2631x4, 14);
        f2257k.append(androidx.constraintlayout.widget.e.f2598u4, 11);
        f2257k.append(androidx.constraintlayout.widget.e.f2642y4, 15);
        f2257k.append(androidx.constraintlayout.widget.e.f2609v4, 12);
        f2257k.append(androidx.constraintlayout.widget.e.f2521n4, 40);
        f2257k.append(androidx.constraintlayout.widget.e.f2444g4, 39);
        f2257k.append(androidx.constraintlayout.widget.e.f2432f4, 41);
        f2257k.append(androidx.constraintlayout.widget.e.f2510m4, 42);
        f2257k.append(androidx.constraintlayout.widget.e.f2420e4, 20);
        f2257k.append(androidx.constraintlayout.widget.e.f2499l4, 37);
        f2257k.append(androidx.constraintlayout.widget.e.Y3, 5);
        f2257k.append(androidx.constraintlayout.widget.e.f2455h4, 87);
        f2257k.append(androidx.constraintlayout.widget.e.f2488k4, 87);
        f2257k.append(androidx.constraintlayout.widget.e.f2466i4, 87);
        f2257k.append(androidx.constraintlayout.widget.e.V3, 87);
        f2257k.append(androidx.constraintlayout.widget.e.U3, 87);
        f2257k.append(androidx.constraintlayout.widget.e.f2586t3, 24);
        f2257k.append(androidx.constraintlayout.widget.e.f2608v3, 28);
        f2257k.append(androidx.constraintlayout.widget.e.H3, 31);
        f2257k.append(androidx.constraintlayout.widget.e.I3, 8);
        f2257k.append(androidx.constraintlayout.widget.e.f2597u3, 34);
        f2257k.append(androidx.constraintlayout.widget.e.f2619w3, 2);
        f2257k.append(androidx.constraintlayout.widget.e.f2564r3, 23);
        f2257k.append(androidx.constraintlayout.widget.e.f2575s3, 21);
        f2257k.append(androidx.constraintlayout.widget.e.f2532o4, 95);
        f2257k.append(androidx.constraintlayout.widget.e.Z3, 96);
        f2257k.append(androidx.constraintlayout.widget.e.f2553q3, 22);
        f2257k.append(androidx.constraintlayout.widget.e.f2630x3, 43);
        f2257k.append(androidx.constraintlayout.widget.e.K3, 44);
        f2257k.append(androidx.constraintlayout.widget.e.F3, 45);
        f2257k.append(androidx.constraintlayout.widget.e.G3, 46);
        f2257k.append(androidx.constraintlayout.widget.e.E3, 60);
        f2257k.append(androidx.constraintlayout.widget.e.C3, 47);
        f2257k.append(androidx.constraintlayout.widget.e.D3, 48);
        f2257k.append(androidx.constraintlayout.widget.e.f2641y3, 49);
        f2257k.append(androidx.constraintlayout.widget.e.f2652z3, 50);
        f2257k.append(androidx.constraintlayout.widget.e.A3, 51);
        f2257k.append(androidx.constraintlayout.widget.e.B3, 52);
        f2257k.append(androidx.constraintlayout.widget.e.J3, 53);
        f2257k.append(androidx.constraintlayout.widget.e.f2543p4, 54);
        f2257k.append(androidx.constraintlayout.widget.e.f2372a4, 55);
        f2257k.append(androidx.constraintlayout.widget.e.f2554q4, 56);
        f2257k.append(androidx.constraintlayout.widget.e.f2384b4, 57);
        f2257k.append(androidx.constraintlayout.widget.e.f2565r4, 58);
        f2257k.append(androidx.constraintlayout.widget.e.f2396c4, 59);
        f2257k.append(androidx.constraintlayout.widget.e.X3, 62);
        f2257k.append(androidx.constraintlayout.widget.e.W3, 63);
        f2257k.append(androidx.constraintlayout.widget.e.L3, 64);
        f2257k.append(androidx.constraintlayout.widget.e.K4, 65);
        f2257k.append(androidx.constraintlayout.widget.e.R3, 66);
        f2257k.append(androidx.constraintlayout.widget.e.L4, 67);
        f2257k.append(androidx.constraintlayout.widget.e.C4, 79);
        f2257k.append(androidx.constraintlayout.widget.e.f2542p3, 38);
        f2257k.append(androidx.constraintlayout.widget.e.D4, 98);
        f2257k.append(androidx.constraintlayout.widget.e.B4, 68);
        f2257k.append(androidx.constraintlayout.widget.e.f2576s4, 69);
        f2257k.append(androidx.constraintlayout.widget.e.f2408d4, 70);
        f2257k.append(androidx.constraintlayout.widget.e.P3, 71);
        f2257k.append(androidx.constraintlayout.widget.e.N3, 72);
        f2257k.append(androidx.constraintlayout.widget.e.O3, 73);
        f2257k.append(androidx.constraintlayout.widget.e.Q3, 74);
        f2257k.append(androidx.constraintlayout.widget.e.M3, 75);
        f2257k.append(androidx.constraintlayout.widget.e.E4, 76);
        f2257k.append(androidx.constraintlayout.widget.e.f2477j4, 77);
        f2257k.append(androidx.constraintlayout.widget.e.M4, 78);
        f2257k.append(androidx.constraintlayout.widget.e.T3, 80);
        f2257k.append(androidx.constraintlayout.widget.e.S3, 81);
        f2257k.append(androidx.constraintlayout.widget.e.F4, 82);
        f2257k.append(androidx.constraintlayout.widget.e.J4, 83);
        f2257k.append(androidx.constraintlayout.widget.e.I4, 84);
        f2257k.append(androidx.constraintlayout.widget.e.H4, 85);
        f2257k.append(androidx.constraintlayout.widget.e.G4, 86);
        f2257k.append(androidx.constraintlayout.widget.e.A4, 97);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int G(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0042  */
    /* JADX WARN: Code duplicated, block: B:29:0x0046  */
    /* JADX WARN: Code duplicated, block: B:31:0x004a  */
    /* JADX WARN: Code duplicated, block: B:33:0x004f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x0058  */
    /* JADX WARN: Code duplicated, block: B:39:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    static void I(Object obj, TypedArray typedArray, int i10, int i11) {
        int dimensionPixelSize;
        boolean z10;
        a.C0028a c0028a;
        C0029b c0029b;
        ConstraintLayout.b bVar;
        if (obj == null) {
            return;
        }
        int i12 = typedArray.peekValue(i10).type;
        if (i12 == 3) {
            J(obj, typedArray.getString(i10), i11);
            return;
        }
        int i13 = 0;
        if (i12 != 5) {
            dimensionPixelSize = typedArray.getInt(i10, 0);
            if (dimensionPixelSize == -4) {
                z10 = true;
                i13 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z10 = false;
            }
            if (obj instanceof ConstraintLayout.b) {
                bVar = (ConstraintLayout.b) obj;
                if (i11 == 0) {
                    ((ViewGroup.MarginLayoutParams) bVar).width = i13;
                    bVar.f2179a0 = z10;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) bVar).height = i13;
                    bVar.f2181b0 = z10;
                    return;
                }
            }
            if (obj instanceof C0029b) {
                c0029b = (C0029b) obj;
                if (i11 == 0) {
                    c0029b.f2293d = i13;
                    c0029b.f2314n0 = z10;
                    return;
                } else {
                    c0029b.f2295e = i13;
                    c0029b.f2316o0 = z10;
                    return;
                }
            }
            if (obj instanceof a.C0028a) {
                c0028a = (a.C0028a) obj;
                if (i11 == 0) {
                    c0028a.b(23, i13);
                    c0028a.d(80, z10);
                } else {
                    c0028a.b(21, i13);
                    c0028a.d(81, z10);
                }
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i10, 0);
        i13 = dimensionPixelSize;
        z10 = false;
        if (obj instanceof ConstraintLayout.b) {
            bVar = (ConstraintLayout.b) obj;
            if (i11 == 0) {
                ((ViewGroup.MarginLayoutParams) bVar).width = i13;
                bVar.f2179a0 = z10;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) bVar).height = i13;
                bVar.f2181b0 = z10;
                return;
            }
        }
        if (obj instanceof C0029b) {
            c0029b = (C0029b) obj;
            if (i11 == 0) {
                c0029b.f2293d = i13;
                c0029b.f2314n0 = z10;
                return;
            } else {
                c0029b.f2295e = i13;
                c0029b.f2316o0 = z10;
                return;
            }
        }
        if (obj instanceof a.C0028a) {
            c0028a = (a.C0028a) obj;
            if (i11 == 0) {
                c0028a.b(23, i13);
                c0028a.d(80, z10);
            } else {
                c0028a.b(21, i13);
                c0028a.d(81, z10);
            }
        }
    }

    static void J(Object obj, String str, int i10) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.b) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) bVar).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) bVar).height = 0;
                    }
                    K(bVar, strTrim2);
                    return;
                }
                if (obj instanceof C0029b) {
                    ((C0029b) obj).A = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C0028a) {
                        ((a.C0028a) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f10 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar2).width = 0;
                            bVar2.L = f10;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar2).height = 0;
                            bVar2.M = f10;
                            return;
                        }
                    }
                    if (obj instanceof C0029b) {
                        C0029b c0029b = (C0029b) obj;
                        if (i10 == 0) {
                            c0029b.f2293d = 0;
                            c0029b.W = f10;
                            return;
                        } else {
                            c0029b.f2295e = 0;
                            c0029b.V = f10;
                            return;
                        }
                    }
                    if (obj instanceof a.C0028a) {
                        a.C0028a c0028a = (a.C0028a) obj;
                        if (i10 == 0) {
                            c0028a.b(23, 0);
                            c0028a.a(39, f10);
                            return;
                        } else {
                            c0028a.b(21, 0);
                            c0028a.a(40, f10);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar3 = (ConstraintLayout.b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar3).width = 0;
                            bVar3.V = fMax;
                            bVar3.P = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar3).height = 0;
                            bVar3.W = fMax;
                            bVar3.Q = 2;
                            return;
                        }
                    }
                    if (obj instanceof C0029b) {
                        C0029b c0029b2 = (C0029b) obj;
                        if (i10 == 0) {
                            c0029b2.f2293d = 0;
                            c0029b2.f2298f0 = fMax;
                            c0029b2.Z = 2;
                            return;
                        } else {
                            c0029b2.f2295e = 0;
                            c0029b2.f2300g0 = fMax;
                            c0029b2.f2288a0 = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C0028a) {
                        a.C0028a c0028a2 = (a.C0028a) obj;
                        if (i10 == 0) {
                            c0028a2.b(23, 0);
                            c0028a2.b(54, 2);
                        } else {
                            c0028a2.b(21, 0);
                            c0028a2.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    static void K(ConstraintLayout.b bVar, String str) {
        float fAbs = Float.NaN;
        int i10 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i11 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i10 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i10 = 1;
                }
                i11 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i11);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i11, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f10 = Float.parseFloat(strSubstring3);
                        float f11 = Float.parseFloat(strSubstring4);
                        if (f10 > 0.0f && f11 > 0.0f) {
                            fAbs = i10 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        bVar.I = str;
        bVar.J = fAbs;
        bVar.K = i10;
    }

    private void L(a aVar, TypedArray typedArray, boolean z10) {
        if (z10) {
            M(aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != androidx.constraintlayout.widget.e.f2516n && androidx.constraintlayout.widget.e.F != index && androidx.constraintlayout.widget.e.G != index) {
                aVar.f2269d.f2331a = true;
                aVar.f2270e.f2289b = true;
                aVar.f2268c.f2345a = true;
                aVar.f2271f.f2351a = true;
            }
            switch (f2256j.get(index)) {
                case 1:
                    C0029b c0029b = aVar.f2270e;
                    c0029b.f2321r = G(typedArray, index, c0029b.f2321r);
                    break;
                case 2:
                    C0029b c0029b2 = aVar.f2270e;
                    c0029b2.K = typedArray.getDimensionPixelSize(index, c0029b2.K);
                    break;
                case 3:
                    C0029b c0029b3 = aVar.f2270e;
                    c0029b3.f2319q = G(typedArray, index, c0029b3.f2319q);
                    break;
                case 4:
                    C0029b c0029b4 = aVar.f2270e;
                    c0029b4.f2317p = G(typedArray, index, c0029b4.f2317p);
                    break;
                case 5:
                    aVar.f2270e.A = typedArray.getString(index);
                    break;
                case 6:
                    C0029b c0029b5 = aVar.f2270e;
                    c0029b5.E = typedArray.getDimensionPixelOffset(index, c0029b5.E);
                    break;
                case 7:
                    C0029b c0029b6 = aVar.f2270e;
                    c0029b6.F = typedArray.getDimensionPixelOffset(index, c0029b6.F);
                    break;
                case 8:
                    C0029b c0029b7 = aVar.f2270e;
                    c0029b7.L = typedArray.getDimensionPixelSize(index, c0029b7.L);
                    break;
                case 9:
                    C0029b c0029b8 = aVar.f2270e;
                    c0029b8.f2327x = G(typedArray, index, c0029b8.f2327x);
                    break;
                case 10:
                    C0029b c0029b9 = aVar.f2270e;
                    c0029b9.f2326w = G(typedArray, index, c0029b9.f2326w);
                    break;
                case 11:
                    C0029b c0029b10 = aVar.f2270e;
                    c0029b10.R = typedArray.getDimensionPixelSize(index, c0029b10.R);
                    break;
                case 12:
                    C0029b c0029b11 = aVar.f2270e;
                    c0029b11.S = typedArray.getDimensionPixelSize(index, c0029b11.S);
                    break;
                case 13:
                    C0029b c0029b12 = aVar.f2270e;
                    c0029b12.O = typedArray.getDimensionPixelSize(index, c0029b12.O);
                    break;
                case 14:
                    C0029b c0029b13 = aVar.f2270e;
                    c0029b13.Q = typedArray.getDimensionPixelSize(index, c0029b13.Q);
                    break;
                case 15:
                    C0029b c0029b14 = aVar.f2270e;
                    c0029b14.T = typedArray.getDimensionPixelSize(index, c0029b14.T);
                    break;
                case 16:
                    C0029b c0029b15 = aVar.f2270e;
                    c0029b15.P = typedArray.getDimensionPixelSize(index, c0029b15.P);
                    break;
                case 17:
                    C0029b c0029b16 = aVar.f2270e;
                    c0029b16.f2297f = typedArray.getDimensionPixelOffset(index, c0029b16.f2297f);
                    break;
                case 18:
                    C0029b c0029b17 = aVar.f2270e;
                    c0029b17.f2299g = typedArray.getDimensionPixelOffset(index, c0029b17.f2299g);
                    break;
                case 19:
                    C0029b c0029b18 = aVar.f2270e;
                    c0029b18.f2301h = typedArray.getFloat(index, c0029b18.f2301h);
                    break;
                case 20:
                    C0029b c0029b19 = aVar.f2270e;
                    c0029b19.f2328y = typedArray.getFloat(index, c0029b19.f2328y);
                    break;
                case 21:
                    C0029b c0029b20 = aVar.f2270e;
                    c0029b20.f2295e = typedArray.getLayoutDimension(index, c0029b20.f2295e);
                    break;
                case 22:
                    d dVar = aVar.f2268c;
                    dVar.f2346b = typedArray.getInt(index, dVar.f2346b);
                    d dVar2 = aVar.f2268c;
                    dVar2.f2346b = f2255i[dVar2.f2346b];
                    break;
                case 23:
                    C0029b c0029b21 = aVar.f2270e;
                    c0029b21.f2293d = typedArray.getLayoutDimension(index, c0029b21.f2293d);
                    break;
                case 24:
                    C0029b c0029b22 = aVar.f2270e;
                    c0029b22.H = typedArray.getDimensionPixelSize(index, c0029b22.H);
                    break;
                case 25:
                    C0029b c0029b23 = aVar.f2270e;
                    c0029b23.f2305j = G(typedArray, index, c0029b23.f2305j);
                    break;
                case 26:
                    C0029b c0029b24 = aVar.f2270e;
                    c0029b24.f2307k = G(typedArray, index, c0029b24.f2307k);
                    break;
                case 27:
                    C0029b c0029b25 = aVar.f2270e;
                    c0029b25.G = typedArray.getInt(index, c0029b25.G);
                    break;
                case 28:
                    C0029b c0029b26 = aVar.f2270e;
                    c0029b26.I = typedArray.getDimensionPixelSize(index, c0029b26.I);
                    break;
                case 29:
                    C0029b c0029b27 = aVar.f2270e;
                    c0029b27.f2309l = G(typedArray, index, c0029b27.f2309l);
                    break;
                case 30:
                    C0029b c0029b28 = aVar.f2270e;
                    c0029b28.f2311m = G(typedArray, index, c0029b28.f2311m);
                    break;
                case 31:
                    C0029b c0029b29 = aVar.f2270e;
                    c0029b29.M = typedArray.getDimensionPixelSize(index, c0029b29.M);
                    break;
                case 32:
                    C0029b c0029b30 = aVar.f2270e;
                    c0029b30.f2324u = G(typedArray, index, c0029b30.f2324u);
                    break;
                case 33:
                    C0029b c0029b31 = aVar.f2270e;
                    c0029b31.f2325v = G(typedArray, index, c0029b31.f2325v);
                    break;
                case 34:
                    C0029b c0029b32 = aVar.f2270e;
                    c0029b32.J = typedArray.getDimensionPixelSize(index, c0029b32.J);
                    break;
                case 35:
                    C0029b c0029b33 = aVar.f2270e;
                    c0029b33.f2315o = G(typedArray, index, c0029b33.f2315o);
                    break;
                case 36:
                    C0029b c0029b34 = aVar.f2270e;
                    c0029b34.f2313n = G(typedArray, index, c0029b34.f2313n);
                    break;
                case 37:
                    C0029b c0029b35 = aVar.f2270e;
                    c0029b35.f2329z = typedArray.getFloat(index, c0029b35.f2329z);
                    break;
                case 38:
                    aVar.f2266a = typedArray.getResourceId(index, aVar.f2266a);
                    break;
                case 39:
                    C0029b c0029b36 = aVar.f2270e;
                    c0029b36.W = typedArray.getFloat(index, c0029b36.W);
                    break;
                case 40:
                    C0029b c0029b37 = aVar.f2270e;
                    c0029b37.V = typedArray.getFloat(index, c0029b37.V);
                    break;
                case 41:
                    C0029b c0029b38 = aVar.f2270e;
                    c0029b38.X = typedArray.getInt(index, c0029b38.X);
                    break;
                case 42:
                    C0029b c0029b39 = aVar.f2270e;
                    c0029b39.Y = typedArray.getInt(index, c0029b39.Y);
                    break;
                case 43:
                    d dVar3 = aVar.f2268c;
                    dVar3.f2348d = typedArray.getFloat(index, dVar3.f2348d);
                    break;
                case 44:
                    e eVar = aVar.f2271f;
                    eVar.f2363m = true;
                    eVar.f2364n = typedArray.getDimension(index, eVar.f2364n);
                    break;
                case 45:
                    e eVar2 = aVar.f2271f;
                    eVar2.f2353c = typedArray.getFloat(index, eVar2.f2353c);
                    break;
                case 46:
                    e eVar3 = aVar.f2271f;
                    eVar3.f2354d = typedArray.getFloat(index, eVar3.f2354d);
                    break;
                case 47:
                    e eVar4 = aVar.f2271f;
                    eVar4.f2355e = typedArray.getFloat(index, eVar4.f2355e);
                    break;
                case 48:
                    e eVar5 = aVar.f2271f;
                    eVar5.f2356f = typedArray.getFloat(index, eVar5.f2356f);
                    break;
                case 49:
                    e eVar6 = aVar.f2271f;
                    eVar6.f2357g = typedArray.getDimension(index, eVar6.f2357g);
                    break;
                case 50:
                    e eVar7 = aVar.f2271f;
                    eVar7.f2358h = typedArray.getDimension(index, eVar7.f2358h);
                    break;
                case 51:
                    e eVar8 = aVar.f2271f;
                    eVar8.f2360j = typedArray.getDimension(index, eVar8.f2360j);
                    break;
                case 52:
                    e eVar9 = aVar.f2271f;
                    eVar9.f2361k = typedArray.getDimension(index, eVar9.f2361k);
                    break;
                case 53:
                    e eVar10 = aVar.f2271f;
                    eVar10.f2362l = typedArray.getDimension(index, eVar10.f2362l);
                    break;
                case 54:
                    C0029b c0029b40 = aVar.f2270e;
                    c0029b40.Z = typedArray.getInt(index, c0029b40.Z);
                    break;
                case 55:
                    C0029b c0029b41 = aVar.f2270e;
                    c0029b41.f2288a0 = typedArray.getInt(index, c0029b41.f2288a0);
                    break;
                case 56:
                    C0029b c0029b42 = aVar.f2270e;
                    c0029b42.f2290b0 = typedArray.getDimensionPixelSize(index, c0029b42.f2290b0);
                    break;
                case 57:
                    C0029b c0029b43 = aVar.f2270e;
                    c0029b43.f2292c0 = typedArray.getDimensionPixelSize(index, c0029b43.f2292c0);
                    break;
                case 58:
                    C0029b c0029b44 = aVar.f2270e;
                    c0029b44.f2294d0 = typedArray.getDimensionPixelSize(index, c0029b44.f2294d0);
                    break;
                case 59:
                    C0029b c0029b45 = aVar.f2270e;
                    c0029b45.f2296e0 = typedArray.getDimensionPixelSize(index, c0029b45.f2296e0);
                    break;
                case 60:
                    e eVar11 = aVar.f2271f;
                    eVar11.f2352b = typedArray.getFloat(index, eVar11.f2352b);
                    break;
                case 61:
                    C0029b c0029b46 = aVar.f2270e;
                    c0029b46.B = G(typedArray, index, c0029b46.B);
                    break;
                case 62:
                    C0029b c0029b47 = aVar.f2270e;
                    c0029b47.C = typedArray.getDimensionPixelSize(index, c0029b47.C);
                    break;
                case 63:
                    C0029b c0029b48 = aVar.f2270e;
                    c0029b48.D = typedArray.getFloat(index, c0029b48.D);
                    break;
                case 64:
                    c cVar = aVar.f2269d;
                    cVar.f2332b = G(typedArray, index, cVar.f2332b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f2269d.f2334d = typedArray.getString(index);
                    } else {
                        aVar.f2269d.f2334d = w.c.f17802c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f2269d.f2336f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f2269d;
                    cVar2.f2339i = typedArray.getFloat(index, cVar2.f2339i);
                    break;
                case 68:
                    d dVar4 = aVar.f2268c;
                    dVar4.f2349e = typedArray.getFloat(index, dVar4.f2349e);
                    break;
                case 69:
                    aVar.f2270e.f2298f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f2270e.f2300g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    break;
                case 72:
                    C0029b c0029b49 = aVar.f2270e;
                    c0029b49.f2302h0 = typedArray.getInt(index, c0029b49.f2302h0);
                    break;
                case 73:
                    C0029b c0029b50 = aVar.f2270e;
                    c0029b50.f2304i0 = typedArray.getDimensionPixelSize(index, c0029b50.f2304i0);
                    break;
                case 74:
                    aVar.f2270e.f2310l0 = typedArray.getString(index);
                    break;
                case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
                    C0029b c0029b51 = aVar.f2270e;
                    c0029b51.f2318p0 = typedArray.getBoolean(index, c0029b51.f2318p0);
                    break;
                case R.styleable.AppCompatTheme_listDividerAlertDialog /* 76 */:
                    c cVar3 = aVar.f2269d;
                    cVar3.f2335e = typedArray.getInt(index, cVar3.f2335e);
                    break;
                case R.styleable.AppCompatTheme_listMenuViewStyle /* 77 */:
                    aVar.f2270e.f2312m0 = typedArray.getString(index);
                    break;
                case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
                    d dVar5 = aVar.f2268c;
                    dVar5.f2347c = typedArray.getInt(index, dVar5.f2347c);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeight /* 79 */:
                    c cVar4 = aVar.f2269d;
                    cVar4.f2337g = typedArray.getFloat(index, cVar4.f2337g);
                    break;
                case 80:
                    C0029b c0029b52 = aVar.f2270e;
                    c0029b52.f2314n0 = typedArray.getBoolean(index, c0029b52.f2314n0);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeightSmall /* 81 */:
                    C0029b c0029b53 = aVar.f2270e;
                    c0029b53.f2316o0 = typedArray.getBoolean(index, c0029b53.f2316o0);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
                    c cVar5 = aVar.f2269d;
                    cVar5.f2333c = typedArray.getInteger(index, cVar5.f2333c);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                    e eVar12 = aVar.f2271f;
                    eVar12.f2359i = G(typedArray, index, eVar12.f2359i);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                    c cVar6 = aVar.f2269d;
                    cVar6.f2341k = typedArray.getInteger(index, cVar6.f2341k);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
                    c cVar7 = aVar.f2269d;
                    cVar7.f2340j = typedArray.getFloat(index, cVar7.f2340j);
                    break;
                case R.styleable.AppCompatTheme_panelBackground /* 86 */:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f2269d.f2344n = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.f2269d;
                        if (cVar8.f2344n != -1) {
                            cVar8.f2343m = -2;
                        }
                    } else if (i11 == 3) {
                        aVar.f2269d.f2342l = typedArray.getString(index);
                        if (aVar.f2269d.f2342l.indexOf("/") > 0) {
                            aVar.f2269d.f2344n = typedArray.getResourceId(index, -1);
                            aVar.f2269d.f2343m = -2;
                        } else {
                            aVar.f2269d.f2343m = -1;
                        }
                    } else {
                        c cVar9 = aVar.f2269d;
                        cVar9.f2343m = typedArray.getInteger(index, cVar9.f2344n);
                    }
                    break;
                case R.styleable.AppCompatTheme_panelMenuListTheme /* 87 */:
                    Integer.toHexString(index);
                    f2256j.get(index);
                    break;
                case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
                case R.styleable.AppCompatTheme_popupMenuStyle /* 89 */:
                case R.styleable.AppCompatTheme_popupWindowStyle /* 90 */:
                default:
                    Integer.toHexString(index);
                    f2256j.get(index);
                    break;
                case R.styleable.AppCompatTheme_radioButtonStyle /* 91 */:
                    C0029b c0029b54 = aVar.f2270e;
                    c0029b54.f2322s = G(typedArray, index, c0029b54.f2322s);
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyle /* 92 */:
                    C0029b c0029b55 = aVar.f2270e;
                    c0029b55.f2323t = G(typedArray, index, c0029b55.f2323t);
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
                    C0029b c0029b56 = aVar.f2270e;
                    c0029b56.N = typedArray.getDimensionPixelSize(index, c0029b56.N);
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyleSmall /* 94 */:
                    C0029b c0029b57 = aVar.f2270e;
                    c0029b57.U = typedArray.getDimensionPixelSize(index, c0029b57.U);
                    break;
                case R.styleable.AppCompatTheme_searchViewStyle /* 95 */:
                    I(aVar.f2270e, typedArray, index, 0);
                    break;
                case R.styleable.AppCompatTheme_seekBarStyle /* 96 */:
                    I(aVar.f2270e, typedArray, index, 1);
                    break;
                case R.styleable.AppCompatTheme_selectableItemBackground /* 97 */:
                    C0029b c0029b58 = aVar.f2270e;
                    c0029b58.f2320q0 = typedArray.getInt(index, c0029b58.f2320q0);
                    break;
            }
        }
        C0029b c0029b59 = aVar.f2270e;
        if (c0029b59.f2310l0 != null) {
            c0029b59.f2308k0 = null;
        }
    }

    private static void M(a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0028a c0028a = new a.C0028a();
        aVar.f2273h = c0028a;
        aVar.f2269d.f2331a = false;
        aVar.f2270e.f2289b = false;
        aVar.f2268c.f2345a = false;
        aVar.f2271f.f2351a = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            switch (f2257k.get(index)) {
                case 2:
                    c0028a.b(2, typedArray.getDimensionPixelSize(index, aVar.f2270e.K));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
                case R.styleable.AppCompatTheme_popupMenuStyle /* 89 */:
                case R.styleable.AppCompatTheme_popupWindowStyle /* 90 */:
                case R.styleable.AppCompatTheme_radioButtonStyle /* 91 */:
                case R.styleable.AppCompatTheme_ratingBarStyle /* 92 */:
                default:
                    Integer.toHexString(index);
                    f2256j.get(index);
                    break;
                case 5:
                    c0028a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    c0028a.b(6, typedArray.getDimensionPixelOffset(index, aVar.f2270e.E));
                    break;
                case 7:
                    c0028a.b(7, typedArray.getDimensionPixelOffset(index, aVar.f2270e.F));
                    break;
                case 8:
                    c0028a.b(8, typedArray.getDimensionPixelSize(index, aVar.f2270e.L));
                    break;
                case 11:
                    c0028a.b(11, typedArray.getDimensionPixelSize(index, aVar.f2270e.R));
                    break;
                case 12:
                    c0028a.b(12, typedArray.getDimensionPixelSize(index, aVar.f2270e.S));
                    break;
                case 13:
                    c0028a.b(13, typedArray.getDimensionPixelSize(index, aVar.f2270e.O));
                    break;
                case 14:
                    c0028a.b(14, typedArray.getDimensionPixelSize(index, aVar.f2270e.Q));
                    break;
                case 15:
                    c0028a.b(15, typedArray.getDimensionPixelSize(index, aVar.f2270e.T));
                    break;
                case 16:
                    c0028a.b(16, typedArray.getDimensionPixelSize(index, aVar.f2270e.P));
                    break;
                case 17:
                    c0028a.b(17, typedArray.getDimensionPixelOffset(index, aVar.f2270e.f2297f));
                    break;
                case 18:
                    c0028a.b(18, typedArray.getDimensionPixelOffset(index, aVar.f2270e.f2299g));
                    break;
                case 19:
                    c0028a.a(19, typedArray.getFloat(index, aVar.f2270e.f2301h));
                    break;
                case 20:
                    c0028a.a(20, typedArray.getFloat(index, aVar.f2270e.f2328y));
                    break;
                case 21:
                    c0028a.b(21, typedArray.getLayoutDimension(index, aVar.f2270e.f2295e));
                    break;
                case 22:
                    c0028a.b(22, f2255i[typedArray.getInt(index, aVar.f2268c.f2346b)]);
                    break;
                case 23:
                    c0028a.b(23, typedArray.getLayoutDimension(index, aVar.f2270e.f2293d));
                    break;
                case 24:
                    c0028a.b(24, typedArray.getDimensionPixelSize(index, aVar.f2270e.H));
                    break;
                case 27:
                    c0028a.b(27, typedArray.getInt(index, aVar.f2270e.G));
                    break;
                case 28:
                    c0028a.b(28, typedArray.getDimensionPixelSize(index, aVar.f2270e.I));
                    break;
                case 31:
                    c0028a.b(31, typedArray.getDimensionPixelSize(index, aVar.f2270e.M));
                    break;
                case 34:
                    c0028a.b(34, typedArray.getDimensionPixelSize(index, aVar.f2270e.J));
                    break;
                case 37:
                    c0028a.a(37, typedArray.getFloat(index, aVar.f2270e.f2329z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f2266a);
                    aVar.f2266a = resourceId;
                    c0028a.b(38, resourceId);
                    break;
                case 39:
                    c0028a.a(39, typedArray.getFloat(index, aVar.f2270e.W));
                    break;
                case 40:
                    c0028a.a(40, typedArray.getFloat(index, aVar.f2270e.V));
                    break;
                case 41:
                    c0028a.b(41, typedArray.getInt(index, aVar.f2270e.X));
                    break;
                case 42:
                    c0028a.b(42, typedArray.getInt(index, aVar.f2270e.Y));
                    break;
                case 43:
                    c0028a.a(43, typedArray.getFloat(index, aVar.f2268c.f2348d));
                    break;
                case 44:
                    c0028a.d(44, true);
                    c0028a.a(44, typedArray.getDimension(index, aVar.f2271f.f2364n));
                    break;
                case 45:
                    c0028a.a(45, typedArray.getFloat(index, aVar.f2271f.f2353c));
                    break;
                case 46:
                    c0028a.a(46, typedArray.getFloat(index, aVar.f2271f.f2354d));
                    break;
                case 47:
                    c0028a.a(47, typedArray.getFloat(index, aVar.f2271f.f2355e));
                    break;
                case 48:
                    c0028a.a(48, typedArray.getFloat(index, aVar.f2271f.f2356f));
                    break;
                case 49:
                    c0028a.a(49, typedArray.getDimension(index, aVar.f2271f.f2357g));
                    break;
                case 50:
                    c0028a.a(50, typedArray.getDimension(index, aVar.f2271f.f2358h));
                    break;
                case 51:
                    c0028a.a(51, typedArray.getDimension(index, aVar.f2271f.f2360j));
                    break;
                case 52:
                    c0028a.a(52, typedArray.getDimension(index, aVar.f2271f.f2361k));
                    break;
                case 53:
                    c0028a.a(53, typedArray.getDimension(index, aVar.f2271f.f2362l));
                    break;
                case 54:
                    c0028a.b(54, typedArray.getInt(index, aVar.f2270e.Z));
                    break;
                case 55:
                    c0028a.b(55, typedArray.getInt(index, aVar.f2270e.f2288a0));
                    break;
                case 56:
                    c0028a.b(56, typedArray.getDimensionPixelSize(index, aVar.f2270e.f2290b0));
                    break;
                case 57:
                    c0028a.b(57, typedArray.getDimensionPixelSize(index, aVar.f2270e.f2292c0));
                    break;
                case 58:
                    c0028a.b(58, typedArray.getDimensionPixelSize(index, aVar.f2270e.f2294d0));
                    break;
                case 59:
                    c0028a.b(59, typedArray.getDimensionPixelSize(index, aVar.f2270e.f2296e0));
                    break;
                case 60:
                    c0028a.a(60, typedArray.getFloat(index, aVar.f2271f.f2352b));
                    break;
                case 62:
                    c0028a.b(62, typedArray.getDimensionPixelSize(index, aVar.f2270e.C));
                    break;
                case 63:
                    c0028a.a(63, typedArray.getFloat(index, aVar.f2270e.D));
                    break;
                case 64:
                    c0028a.b(64, G(typedArray, index, aVar.f2269d.f2332b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0028a.c(65, typedArray.getString(index));
                    } else {
                        c0028a.c(65, w.c.f17802c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c0028a.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c0028a.a(67, typedArray.getFloat(index, aVar.f2269d.f2339i));
                    break;
                case 68:
                    c0028a.a(68, typedArray.getFloat(index, aVar.f2268c.f2349e));
                    break;
                case 69:
                    c0028a.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c0028a.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    break;
                case 72:
                    c0028a.b(72, typedArray.getInt(index, aVar.f2270e.f2302h0));
                    break;
                case 73:
                    c0028a.b(73, typedArray.getDimensionPixelSize(index, aVar.f2270e.f2304i0));
                    break;
                case 74:
                    c0028a.c(74, typedArray.getString(index));
                    break;
                case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
                    c0028a.d(75, typedArray.getBoolean(index, aVar.f2270e.f2318p0));
                    break;
                case R.styleable.AppCompatTheme_listDividerAlertDialog /* 76 */:
                    c0028a.b(76, typedArray.getInt(index, aVar.f2269d.f2335e));
                    break;
                case R.styleable.AppCompatTheme_listMenuViewStyle /* 77 */:
                    c0028a.c(77, typedArray.getString(index));
                    break;
                case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
                    c0028a.b(78, typedArray.getInt(index, aVar.f2268c.f2347c));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeight /* 79 */:
                    c0028a.a(79, typedArray.getFloat(index, aVar.f2269d.f2337g));
                    break;
                case 80:
                    c0028a.d(80, typedArray.getBoolean(index, aVar.f2270e.f2314n0));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeightSmall /* 81 */:
                    c0028a.d(81, typedArray.getBoolean(index, aVar.f2270e.f2316o0));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
                    c0028a.b(82, typedArray.getInteger(index, aVar.f2269d.f2333c));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                    c0028a.b(83, G(typedArray, index, aVar.f2271f.f2359i));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                    c0028a.b(84, typedArray.getInteger(index, aVar.f2269d.f2341k));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
                    c0028a.a(85, typedArray.getFloat(index, aVar.f2269d.f2340j));
                    break;
                case R.styleable.AppCompatTheme_panelBackground /* 86 */:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f2269d.f2344n = typedArray.getResourceId(index, -1);
                        c0028a.b(89, aVar.f2269d.f2344n);
                        c cVar = aVar.f2269d;
                        if (cVar.f2344n != -1) {
                            cVar.f2343m = -2;
                            c0028a.b(88, -2);
                        }
                    } else if (i11 == 3) {
                        aVar.f2269d.f2342l = typedArray.getString(index);
                        c0028a.c(90, aVar.f2269d.f2342l);
                        if (aVar.f2269d.f2342l.indexOf("/") > 0) {
                            aVar.f2269d.f2344n = typedArray.getResourceId(index, -1);
                            c0028a.b(89, aVar.f2269d.f2344n);
                            aVar.f2269d.f2343m = -2;
                            c0028a.b(88, -2);
                        } else {
                            aVar.f2269d.f2343m = -1;
                            c0028a.b(88, -1);
                        }
                    } else {
                        c cVar2 = aVar.f2269d;
                        cVar2.f2343m = typedArray.getInteger(index, cVar2.f2344n);
                        c0028a.b(88, aVar.f2269d.f2343m);
                    }
                    break;
                case R.styleable.AppCompatTheme_panelMenuListTheme /* 87 */:
                    Integer.toHexString(index);
                    f2256j.get(index);
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
                    c0028a.b(93, typedArray.getDimensionPixelSize(index, aVar.f2270e.N));
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyleSmall /* 94 */:
                    c0028a.b(94, typedArray.getDimensionPixelSize(index, aVar.f2270e.U));
                    break;
                case R.styleable.AppCompatTheme_searchViewStyle /* 95 */:
                    I(c0028a, typedArray, index, 0);
                    break;
                case R.styleable.AppCompatTheme_seekBarStyle /* 96 */:
                    I(c0028a, typedArray, index, 1);
                    break;
                case R.styleable.AppCompatTheme_selectableItemBackground /* 97 */:
                    c0028a.b(97, typedArray.getInt(index, aVar.f2270e.f2320q0));
                    break;
                case R.styleable.AppCompatTheme_selectableItemBackgroundBorderless /* 98 */:
                    if (MotionLayout.IS_IN_EDIT_MODE) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f2266a);
                        aVar.f2266a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f2267b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f2267b = typedArray.getString(index);
                    } else {
                        aVar.f2266a = typedArray.getResourceId(index, aVar.f2266a);
                    }
                    break;
                case R.styleable.AppCompatTheme_spinnerDropDownItemStyle /* 99 */:
                    c0028a.d(99, typedArray.getBoolean(index, aVar.f2270e.f2303i));
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void P(a aVar, int i10, float f10) {
        if (i10 == 19) {
            aVar.f2270e.f2301h = f10;
            return;
        }
        if (i10 == 20) {
            aVar.f2270e.f2328y = f10;
            return;
        }
        if (i10 == 37) {
            aVar.f2270e.f2329z = f10;
            return;
        }
        if (i10 == 60) {
            aVar.f2271f.f2352b = f10;
            return;
        }
        if (i10 == 63) {
            aVar.f2270e.D = f10;
            return;
        }
        if (i10 == 79) {
            aVar.f2269d.f2337g = f10;
            return;
        }
        if (i10 == 85) {
            aVar.f2269d.f2340j = f10;
            return;
        }
        if (i10 == 39) {
            aVar.f2270e.W = f10;
            return;
        }
        if (i10 == 40) {
            aVar.f2270e.V = f10;
            return;
        }
        switch (i10) {
            case 43:
                aVar.f2268c.f2348d = f10;
                break;
            case 44:
                e eVar = aVar.f2271f;
                eVar.f2364n = f10;
                eVar.f2363m = true;
                break;
            case 45:
                aVar.f2271f.f2353c = f10;
                break;
            case 46:
                aVar.f2271f.f2354d = f10;
                break;
            case 47:
                aVar.f2271f.f2355e = f10;
                break;
            case 48:
                aVar.f2271f.f2356f = f10;
                break;
            case 49:
                aVar.f2271f.f2357g = f10;
                break;
            case 50:
                aVar.f2271f.f2358h = f10;
                break;
            case 51:
                aVar.f2271f.f2360j = f10;
                break;
            case 52:
                aVar.f2271f.f2361k = f10;
                break;
            case 53:
                aVar.f2271f.f2362l = f10;
                break;
            default:
                switch (i10) {
                    case 67:
                        aVar.f2269d.f2339i = f10;
                        break;
                    case 68:
                        aVar.f2268c.f2349e = f10;
                        break;
                    case 69:
                        aVar.f2270e.f2298f0 = f10;
                        break;
                    case 70:
                        aVar.f2270e.f2300g0 = f10;
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Q(a aVar, int i10, int i11) {
        if (i10 == 6) {
            aVar.f2270e.E = i11;
            return;
        }
        if (i10 == 7) {
            aVar.f2270e.F = i11;
            return;
        }
        if (i10 == 8) {
            aVar.f2270e.L = i11;
            return;
        }
        if (i10 == 27) {
            aVar.f2270e.G = i11;
            return;
        }
        if (i10 == 28) {
            aVar.f2270e.I = i11;
            return;
        }
        if (i10 == 41) {
            aVar.f2270e.X = i11;
            return;
        }
        if (i10 == 42) {
            aVar.f2270e.Y = i11;
            return;
        }
        if (i10 == 61) {
            aVar.f2270e.B = i11;
            return;
        }
        if (i10 == 62) {
            aVar.f2270e.C = i11;
            return;
        }
        if (i10 == 72) {
            aVar.f2270e.f2302h0 = i11;
            return;
        }
        if (i10 == 73) {
            aVar.f2270e.f2304i0 = i11;
            return;
        }
        if (i10 == 88) {
            aVar.f2269d.f2343m = i11;
            return;
        }
        if (i10 == 89) {
            aVar.f2269d.f2344n = i11;
            return;
        }
        switch (i10) {
            case 2:
                aVar.f2270e.K = i11;
                break;
            case 11:
                aVar.f2270e.R = i11;
                break;
            case 12:
                aVar.f2270e.S = i11;
                break;
            case 13:
                aVar.f2270e.O = i11;
                break;
            case 14:
                aVar.f2270e.Q = i11;
                break;
            case 15:
                aVar.f2270e.T = i11;
                break;
            case 16:
                aVar.f2270e.P = i11;
                break;
            case 17:
                aVar.f2270e.f2297f = i11;
                break;
            case 18:
                aVar.f2270e.f2299g = i11;
                break;
            case 31:
                aVar.f2270e.M = i11;
                break;
            case 34:
                aVar.f2270e.J = i11;
                break;
            case 38:
                aVar.f2266a = i11;
                break;
            case 64:
                aVar.f2269d.f2332b = i11;
                break;
            case 66:
                aVar.f2269d.f2336f = i11;
                break;
            case R.styleable.AppCompatTheme_listDividerAlertDialog /* 76 */:
                aVar.f2269d.f2335e = i11;
                break;
            case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
                aVar.f2268c.f2347c = i11;
                break;
            case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
                aVar.f2270e.N = i11;
                break;
            case R.styleable.AppCompatTheme_ratingBarStyleSmall /* 94 */:
                aVar.f2270e.U = i11;
                break;
            case R.styleable.AppCompatTheme_selectableItemBackground /* 97 */:
                aVar.f2270e.f2320q0 = i11;
                break;
            default:
                switch (i10) {
                    case 21:
                        aVar.f2270e.f2295e = i11;
                        break;
                    case 22:
                        aVar.f2268c.f2346b = i11;
                        break;
                    case 23:
                        aVar.f2270e.f2293d = i11;
                        break;
                    case 24:
                        aVar.f2270e.H = i11;
                        break;
                    default:
                        switch (i10) {
                            case 54:
                                aVar.f2270e.Z = i11;
                                break;
                            case 55:
                                aVar.f2270e.f2288a0 = i11;
                                break;
                            case 56:
                                aVar.f2270e.f2290b0 = i11;
                                break;
                            case 57:
                                aVar.f2270e.f2292c0 = i11;
                                break;
                            case 58:
                                aVar.f2270e.f2294d0 = i11;
                                break;
                            case 59:
                                aVar.f2270e.f2296e0 = i11;
                                break;
                            default:
                                switch (i10) {
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
                                        aVar.f2269d.f2333c = i11;
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                                        aVar.f2271f.f2359i = i11;
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                                        aVar.f2269d.f2341k = i11;
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void R(a aVar, int i10, String str) {
        if (i10 == 5) {
            aVar.f2270e.A = str;
            return;
        }
        if (i10 == 65) {
            aVar.f2269d.f2334d = str;
            return;
        }
        if (i10 == 74) {
            C0029b c0029b = aVar.f2270e;
            c0029b.f2310l0 = str;
            c0029b.f2308k0 = null;
        } else if (i10 == 77) {
            aVar.f2270e.f2312m0 = str;
        } else {
            if (i10 != 90) {
                return;
            }
            aVar.f2269d.f2342l = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void S(a aVar, int i10, boolean z10) {
        if (i10 == 44) {
            aVar.f2271f.f2363m = z10;
            return;
        }
        if (i10 == 75) {
            aVar.f2270e.f2318p0 = z10;
        } else if (i10 == 80) {
            aVar.f2270e.f2314n0 = z10;
        } else {
            if (i10 != 81) {
                return;
            }
            aVar.f2270e.f2316o0 = z10;
        }
    }

    public static a m(Context context, XmlPullParser xmlPullParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, androidx.constraintlayout.widget.e.f2520n3);
        M(aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private int[] t(View view, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            try {
                iIntValue = androidx.constraintlayout.widget.d.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) view.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    private a u(Context context, AttributeSet attributeSet, boolean z10) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? androidx.constraintlayout.widget.e.f2520n3 : androidx.constraintlayout.widget.e.f2494l);
        L(aVar, typedArrayObtainStyledAttributes, z10);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private a v(int i10) {
        if (!this.f2265h.containsKey(Integer.valueOf(i10))) {
            this.f2265h.put(Integer.valueOf(i10), new a());
        }
        return (a) this.f2265h.get(Integer.valueOf(i10));
    }

    public String[] A() {
        String[] strArr = this.f2261d;
        return (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    public int B(int i10) {
        return v(i10).f2268c.f2346b;
    }

    public int C(int i10) {
        return v(i10).f2268c.f2347c;
    }

    public int D(int i10) {
        return v(i10).f2270e.f2293d;
    }

    public void E(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    a aVarU = u(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarU.f2270e.f2287a = true;
                    }
                    this.f2265h.put(Integer.valueOf(aVarU.f2266a), aVarU);
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void F(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            a aVarU = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -2025855158:
                            if (!name.equals("Layout")) {
                                continue;
                            } else {
                                if (aVarU == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarU.f2270e.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (aVarU == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarU.f2269d.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                continue;
                            } else {
                                aVarU = u(context, Xml.asAttributeSet(xmlPullParser), true);
                            }
                            break;
                        case -1269513683:
                            if (!name.equals("PropertySet")) {
                                continue;
                            } else {
                                if (aVarU == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarU.f2268c.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (aVarU == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarU.f2271f.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                aVarU = u(context, Xml.asAttributeSet(xmlPullParser), false);
                                C0029b c0029b = aVarU.f2270e;
                                c0029b.f2287a = true;
                                c0029b.f2289b = true;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                continue;
                            }
                            break;
                        case 1331510167:
                            if (!name.equals("Barrier")) {
                                continue;
                            } else {
                                aVarU = u(context, Xml.asAttributeSet(xmlPullParser), false);
                                aVarU.f2270e.f2306j0 = 1;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                continue;
                            }
                            break;
                        case 1803088381:
                            if (!name.equals("Constraint")) {
                                continue;
                            } else {
                                aVarU = u(context, Xml.asAttributeSet(xmlPullParser), false);
                            }
                            break;
                        default:
                            continue;
                    }
                    if (aVarU == null) {
                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                    }
                    ConstraintAttribute.i(context, xmlPullParser, aVarU.f2272g);
                } else if (eventType == 3) {
                    String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (!lowerCase.equals("guideline")) {
                                break;
                            }
                            break;
                        case -190376483:
                            if (!lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (!lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (!lowerCase.equals("constraintset")) {
                                continue;
                            } else {
                                return;
                            }
                            break;
                        default:
                            continue;
                    }
                    this.f2265h.put(Integer.valueOf(aVarU.f2266a), aVarU);
                    aVarU = null;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public boolean H(String... strArr) {
        for (String str : strArr) {
            for (String str2 : this.f2261d) {
                if (str2.equals(str)) {
                }
            }
            return false;
        }
        return true;
    }

    public void N(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f2264g && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2265h.containsKey(Integer.valueOf(id))) {
                this.f2265h.put(Integer.valueOf(id), new a());
            }
            a aVar = (a) this.f2265h.get(Integer.valueOf(id));
            if (aVar != null) {
                if (!aVar.f2270e.f2289b) {
                    aVar.g(id, bVar);
                    if (childAt instanceof ConstraintHelper) {
                        aVar.f2270e.f2308k0 = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            aVar.f2270e.f2318p0 = barrier.getAllowsGoneWidget();
                            aVar.f2270e.f2302h0 = barrier.getType();
                            aVar.f2270e.f2304i0 = barrier.getMargin();
                        }
                    }
                    aVar.f2270e.f2289b = true;
                }
                d dVar = aVar.f2268c;
                if (!dVar.f2345a) {
                    dVar.f2346b = childAt.getVisibility();
                    aVar.f2268c.f2348d = childAt.getAlpha();
                    aVar.f2268c.f2345a = true;
                }
                e eVar = aVar.f2271f;
                if (!eVar.f2351a) {
                    eVar.f2351a = true;
                    eVar.f2352b = childAt.getRotation();
                    aVar.f2271f.f2353c = childAt.getRotationX();
                    aVar.f2271f.f2354d = childAt.getRotationY();
                    aVar.f2271f.f2355e = childAt.getScaleX();
                    aVar.f2271f.f2356f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        e eVar2 = aVar.f2271f;
                        eVar2.f2357g = pivotX;
                        eVar2.f2358h = pivotY;
                    }
                    aVar.f2271f.f2360j = childAt.getTranslationX();
                    aVar.f2271f.f2361k = childAt.getTranslationY();
                    aVar.f2271f.f2362l = childAt.getTranslationZ();
                    e eVar3 = aVar.f2271f;
                    if (eVar3.f2363m) {
                        eVar3.f2364n = childAt.getElevation();
                    }
                }
            }
        }
    }

    public void O(b bVar) {
        for (Integer num : bVar.f2265h.keySet()) {
            num.intValue();
            a aVar = (a) bVar.f2265h.get(num);
            if (!this.f2265h.containsKey(num)) {
                this.f2265h.put(num, new a());
            }
            a aVar2 = (a) this.f2265h.get(num);
            if (aVar2 != null) {
                C0029b c0029b = aVar2.f2270e;
                if (!c0029b.f2289b) {
                    c0029b.a(aVar.f2270e);
                }
                d dVar = aVar2.f2268c;
                if (!dVar.f2345a) {
                    dVar.a(aVar.f2268c);
                }
                e eVar = aVar2.f2271f;
                if (!eVar.f2351a) {
                    eVar.a(aVar.f2271f);
                }
                c cVar = aVar2.f2269d;
                if (!cVar.f2331a) {
                    cVar.a(aVar.f2269d);
                }
                for (String str : aVar.f2272g.keySet()) {
                    if (!aVar2.f2272g.containsKey(str)) {
                        aVar2.f2272g.put(str, (ConstraintAttribute) aVar.f2272g.get(str));
                    }
                }
            }
        }
    }

    public void T(boolean z10) {
        this.f2264g = z10;
    }

    public void U(int i10, int i11) {
        v(i10).f2270e.f2299g = i11;
        v(i10).f2270e.f2297f = -1;
        v(i10).f2270e.f2301h = -1.0f;
    }

    public void V(String str) {
        this.f2261d = str.split(",");
        int i10 = 0;
        while (true) {
            String[] strArr = this.f2261d;
            if (i10 >= strArr.length) {
                return;
            }
            strArr[i10] = strArr[i10].trim();
            i10++;
        }
    }

    public void W(boolean z10) {
        this.f2258a = z10;
    }

    public void g(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id = childAt.getId();
            if (!this.f2265h.containsKey(Integer.valueOf(id))) {
                androidx.constraintlayout.motion.widget.a.d(childAt);
            } else {
                if (this.f2264g && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.f2265h.containsKey(Integer.valueOf(id)) && (aVar = (a) this.f2265h.get(Integer.valueOf(id))) != null) {
                    ConstraintAttribute.j(childAt, aVar.f2272g);
                }
            }
        }
    }

    public void h(b bVar) {
        for (a aVar : bVar.f2265h.values()) {
            if (aVar.f2273h != null) {
                if (aVar.f2267b == null) {
                    aVar.f2273h.e(w(aVar.f2266a));
                } else {
                    Iterator it = this.f2265h.keySet().iterator();
                    while (it.hasNext()) {
                        a aVarW = w(((Integer) it.next()).intValue());
                        String str = aVarW.f2270e.f2312m0;
                        if (str != null && aVar.f2267b.matches(str)) {
                            aVar.f2273h.e(aVarW);
                            aVarW.f2272g.putAll((HashMap) aVar.f2272g.clone());
                        }
                    }
                }
            }
        }
    }

    public void i(ConstraintLayout constraintLayout) {
        k(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public void j(ConstraintHelper constraintHelper, ConstraintWidget constraintWidget, ConstraintLayout.b bVar, SparseArray sparseArray) {
        a aVar;
        int id = constraintHelper.getId();
        if (this.f2265h.containsKey(Integer.valueOf(id)) && (aVar = (a) this.f2265h.get(Integer.valueOf(id))) != null && (constraintWidget instanceof y.b)) {
            constraintHelper.loadParameters(aVar, (y.b) constraintWidget, bVar, sparseArray);
        }
    }

    void k(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f2265h.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id = childAt.getId();
            if (!this.f2265h.containsKey(Integer.valueOf(id))) {
                androidx.constraintlayout.motion.widget.a.d(childAt);
            } else {
                if (this.f2264g && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && this.f2265h.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    a aVar = (a) this.f2265h.get(Integer.valueOf(id));
                    if (aVar != null) {
                        if (childAt instanceof Barrier) {
                            aVar.f2270e.f2306j0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(aVar.f2270e.f2302h0);
                            barrier.setMargin(aVar.f2270e.f2304i0);
                            barrier.setAllowsGoneWidget(aVar.f2270e.f2318p0);
                            C0029b c0029b = aVar.f2270e;
                            int[] iArr = c0029b.f2308k0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = c0029b.f2310l0;
                                if (str != null) {
                                    c0029b.f2308k0 = t(barrier, str);
                                    barrier.setReferencedIds(aVar.f2270e.f2308k0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar.c();
                        aVar.e(bVar);
                        if (z10) {
                            ConstraintAttribute.j(childAt, aVar.f2272g);
                        }
                        childAt.setLayoutParams(bVar);
                        d dVar = aVar.f2268c;
                        if (dVar.f2347c == 0) {
                            childAt.setVisibility(dVar.f2346b);
                        }
                        childAt.setAlpha(aVar.f2268c.f2348d);
                        childAt.setRotation(aVar.f2271f.f2352b);
                        childAt.setRotationX(aVar.f2271f.f2353c);
                        childAt.setRotationY(aVar.f2271f.f2354d);
                        childAt.setScaleX(aVar.f2271f.f2355e);
                        childAt.setScaleY(aVar.f2271f.f2356f);
                        e eVar = aVar.f2271f;
                        if (eVar.f2359i != -1) {
                            View viewFindViewById = ((View) childAt.getParent()).findViewById(aVar.f2271f.f2359i);
                            if (viewFindViewById != null) {
                                float top = (viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f;
                                float left = (viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    float left2 = left - childAt.getLeft();
                                    float top2 = top - childAt.getTop();
                                    childAt.setPivotX(left2);
                                    childAt.setPivotY(top2);
                                }
                            }
                        } else {
                            if (!Float.isNaN(eVar.f2357g)) {
                                childAt.setPivotX(aVar.f2271f.f2357g);
                            }
                            if (!Float.isNaN(aVar.f2271f.f2358h)) {
                                childAt.setPivotY(aVar.f2271f.f2358h);
                            }
                        }
                        childAt.setTranslationX(aVar.f2271f.f2360j);
                        childAt.setTranslationY(aVar.f2271f.f2361k);
                        childAt.setTranslationZ(aVar.f2271f.f2362l);
                        e eVar2 = aVar.f2271f;
                        if (eVar2.f2363m) {
                            childAt.setElevation(eVar2.f2364n);
                        }
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = (a) this.f2265h.get(num);
            if (aVar2 != null) {
                if (aVar2.f2270e.f2306j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    C0029b c0029b2 = aVar2.f2270e;
                    int[] iArr2 = c0029b2.f2308k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = c0029b2.f2310l0;
                        if (str2 != null) {
                            c0029b2.f2308k0 = t(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f2270e.f2308k0);
                        }
                    }
                    barrier2.setType(aVar2.f2270e.f2302h0);
                    barrier2.setMargin(aVar2.f2270e.f2304i0);
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.validateParams();
                    aVar2.e(bVarGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, bVarGenerateDefaultLayoutParams);
                }
                if (aVar2.f2270e.f2287a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.e(bVarGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, bVarGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).applyLayoutFeaturesInConstraintSet(constraintLayout);
            }
        }
    }

    public void l(int i10, ConstraintLayout.b bVar) {
        a aVar;
        if (!this.f2265h.containsKey(Integer.valueOf(i10)) || (aVar = (a) this.f2265h.get(Integer.valueOf(i10))) == null) {
            return;
        }
        aVar.e(bVar);
    }

    public void n(int i10, int i11) {
        a aVar;
        if (!this.f2265h.containsKey(Integer.valueOf(i10)) || (aVar = (a) this.f2265h.get(Integer.valueOf(i10))) == null) {
            return;
        }
        switch (i11) {
            case 1:
                C0029b c0029b = aVar.f2270e;
                c0029b.f2307k = -1;
                c0029b.f2305j = -1;
                c0029b.H = -1;
                c0029b.O = RecyclerView.UNDEFINED_DURATION;
                return;
            case 2:
                C0029b c0029b2 = aVar.f2270e;
                c0029b2.f2311m = -1;
                c0029b2.f2309l = -1;
                c0029b2.I = -1;
                c0029b2.Q = RecyclerView.UNDEFINED_DURATION;
                return;
            case 3:
                C0029b c0029b3 = aVar.f2270e;
                c0029b3.f2315o = -1;
                c0029b3.f2313n = -1;
                c0029b3.J = 0;
                c0029b3.P = RecyclerView.UNDEFINED_DURATION;
                return;
            case 4:
                C0029b c0029b4 = aVar.f2270e;
                c0029b4.f2317p = -1;
                c0029b4.f2319q = -1;
                c0029b4.K = 0;
                c0029b4.R = RecyclerView.UNDEFINED_DURATION;
                return;
            case 5:
                C0029b c0029b5 = aVar.f2270e;
                c0029b5.f2321r = -1;
                c0029b5.f2322s = -1;
                c0029b5.f2323t = -1;
                c0029b5.N = 0;
                c0029b5.U = RecyclerView.UNDEFINED_DURATION;
                return;
            case 6:
                C0029b c0029b6 = aVar.f2270e;
                c0029b6.f2324u = -1;
                c0029b6.f2325v = -1;
                c0029b6.M = 0;
                c0029b6.T = RecyclerView.UNDEFINED_DURATION;
                return;
            case 7:
                C0029b c0029b7 = aVar.f2270e;
                c0029b7.f2326w = -1;
                c0029b7.f2327x = -1;
                c0029b7.L = 0;
                c0029b7.S = RecyclerView.UNDEFINED_DURATION;
                return;
            case 8:
                C0029b c0029b8 = aVar.f2270e;
                c0029b8.D = -1.0f;
                c0029b8.C = -1;
                c0029b8.B = -1;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void o(Context context, int i10) {
        p((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    public void p(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f2265h.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f2264g && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2265h.containsKey(Integer.valueOf(id))) {
                this.f2265h.put(Integer.valueOf(id), new a());
            }
            a aVar = (a) this.f2265h.get(Integer.valueOf(id));
            if (aVar != null) {
                aVar.f2272g = ConstraintAttribute.b(this.f2263f, childAt);
                aVar.g(id, bVar);
                aVar.f2268c.f2346b = childAt.getVisibility();
                aVar.f2268c.f2348d = childAt.getAlpha();
                aVar.f2271f.f2352b = childAt.getRotation();
                aVar.f2271f.f2353c = childAt.getRotationX();
                aVar.f2271f.f2354d = childAt.getRotationY();
                aVar.f2271f.f2355e = childAt.getScaleX();
                aVar.f2271f.f2356f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f2271f;
                    eVar.f2357g = pivotX;
                    eVar.f2358h = pivotY;
                }
                aVar.f2271f.f2360j = childAt.getTranslationX();
                aVar.f2271f.f2361k = childAt.getTranslationY();
                aVar.f2271f.f2362l = childAt.getTranslationZ();
                e eVar2 = aVar.f2271f;
                if (eVar2.f2363m) {
                    eVar2.f2364n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f2270e.f2318p0 = barrier.getAllowsGoneWidget();
                    aVar.f2270e.f2308k0 = barrier.getReferencedIds();
                    aVar.f2270e.f2302h0 = barrier.getType();
                    aVar.f2270e.f2304i0 = barrier.getMargin();
                }
            }
        }
    }

    public void q(b bVar) {
        this.f2265h.clear();
        for (Integer num : bVar.f2265h.keySet()) {
            a aVar = (a) bVar.f2265h.get(num);
            if (aVar != null) {
                this.f2265h.put(num, aVar.clone());
            }
        }
    }

    public void r(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f2265h.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraints.getChildAt(i10);
            Constraints.a aVar = (Constraints.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f2264g && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2265h.containsKey(Integer.valueOf(id))) {
                this.f2265h.put(Integer.valueOf(id), new a());
            }
            a aVar2 = (a) this.f2265h.get(Integer.valueOf(id));
            if (aVar2 != null) {
                if (childAt instanceof ConstraintHelper) {
                    aVar2.i((ConstraintHelper) childAt, id, aVar);
                }
                aVar2.h(id, aVar);
            }
        }
    }

    public void s(int i10, int i11, int i12, float f10) {
        C0029b c0029b = v(i10).f2270e;
        c0029b.B = i11;
        c0029b.C = i12;
        c0029b.D = f10;
    }

    public a w(int i10) {
        if (this.f2265h.containsKey(Integer.valueOf(i10))) {
            return (a) this.f2265h.get(Integer.valueOf(i10));
        }
        return null;
    }

    public int x(int i10) {
        return v(i10).f2270e.f2295e;
    }

    public int[] y() {
        Integer[] numArr = (Integer[]) this.f2265h.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = numArr[i10].intValue();
        }
        return iArr;
    }

    public a z(int i10) {
        return v(i10);
    }
}

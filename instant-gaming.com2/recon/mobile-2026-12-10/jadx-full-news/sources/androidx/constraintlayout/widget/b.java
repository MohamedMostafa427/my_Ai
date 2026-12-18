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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f2260i = {0, 4, 8};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static SparseIntArray f2261j = new SparseIntArray();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static SparseIntArray f2262k = new SparseIntArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2265c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String[] f2266d = new String[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2267e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HashMap f2268f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2269g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HashMap f2270h = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f2272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f2273c = new d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f2274d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C0029b f2275e = new C0029b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final e f2276f = new e();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public HashMap f2277g = new HashMap();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        C0028a f2278h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        static class C0028a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int[] f2279a = new int[10];

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int[] f2280b = new int[10];

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f2281c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int[] f2282d = new int[10];

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            float[] f2283e = new float[10];

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f2284f = 0;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int[] f2285g = new int[5];

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            String[] f2286h = new String[5];

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f2287i = 0;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int[] f2288j = new int[4];

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            boolean[] f2289k = new boolean[4];

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f2290l = 0;

            C0028a() {
            }

            void a(int i10, float f10) {
                int i11 = this.f2284f;
                int[] iArr = this.f2282d;
                if (i11 >= iArr.length) {
                    this.f2282d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f2283e;
                    this.f2283e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f2282d;
                int i12 = this.f2284f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f2283e;
                this.f2284f = i12 + 1;
                fArr2[i12] = f10;
            }

            void b(int i10, int i11) {
                int i12 = this.f2281c;
                int[] iArr = this.f2279a;
                if (i12 >= iArr.length) {
                    this.f2279a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f2280b;
                    this.f2280b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f2279a;
                int i13 = this.f2281c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f2280b;
                this.f2281c = i13 + 1;
                iArr4[i13] = i11;
            }

            void c(int i10, String str) {
                int i11 = this.f2287i;
                int[] iArr = this.f2285g;
                if (i11 >= iArr.length) {
                    this.f2285g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f2286h;
                    this.f2286h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f2285g;
                int i12 = this.f2287i;
                iArr2[i12] = i10;
                String[] strArr2 = this.f2286h;
                this.f2287i = i12 + 1;
                strArr2[i12] = str;
            }

            void d(int i10, boolean z10) {
                int i11 = this.f2290l;
                int[] iArr = this.f2288j;
                if (i11 >= iArr.length) {
                    this.f2288j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f2289k;
                    this.f2289k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f2288j;
                int i12 = this.f2290l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f2289k;
                this.f2290l = i12 + 1;
                zArr2[i12] = z10;
            }

            void e(a aVar) {
                for (int i10 = 0; i10 < this.f2281c; i10++) {
                    b.Q(aVar, this.f2279a[i10], this.f2280b[i10]);
                }
                for (int i11 = 0; i11 < this.f2284f; i11++) {
                    b.P(aVar, this.f2282d[i11], this.f2283e[i11]);
                }
                for (int i12 = 0; i12 < this.f2287i; i12++) {
                    b.R(aVar, this.f2285g[i12], this.f2286h[i12]);
                }
                for (int i13 = 0; i13 < this.f2290l; i13++) {
                    b.S(aVar, this.f2288j[i13], this.f2289k[i13]);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i10, ConstraintLayout.b bVar) {
            this.f2271a = i10;
            C0029b c0029b = this.f2275e;
            c0029b.f2310j = bVar.f2191e;
            c0029b.f2312k = bVar.f2193f;
            c0029b.f2314l = bVar.f2195g;
            c0029b.f2316m = bVar.f2197h;
            c0029b.f2318n = bVar.f2199i;
            c0029b.f2320o = bVar.f2201j;
            c0029b.f2322p = bVar.f2203k;
            c0029b.f2324q = bVar.f2205l;
            c0029b.f2326r = bVar.f2207m;
            c0029b.f2327s = bVar.f2209n;
            c0029b.f2328t = bVar.f2211o;
            c0029b.f2329u = bVar.f2219s;
            c0029b.f2330v = bVar.f2221t;
            c0029b.f2331w = bVar.f2223u;
            c0029b.f2332x = bVar.f2225v;
            c0029b.f2333y = bVar.G;
            c0029b.f2334z = bVar.H;
            c0029b.A = bVar.I;
            c0029b.B = bVar.f2213p;
            c0029b.C = bVar.f2215q;
            c0029b.D = bVar.f2217r;
            c0029b.E = bVar.X;
            c0029b.F = bVar.Y;
            c0029b.G = bVar.Z;
            c0029b.f2306h = bVar.f2187c;
            c0029b.f2302f = bVar.f2183a;
            c0029b.f2304g = bVar.f2185b;
            c0029b.f2298d = ((ViewGroup.MarginLayoutParams) bVar).width;
            c0029b.f2300e = ((ViewGroup.MarginLayoutParams) bVar).height;
            c0029b.H = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            c0029b.I = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            c0029b.J = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            c0029b.K = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            c0029b.N = bVar.D;
            c0029b.V = bVar.M;
            c0029b.W = bVar.L;
            c0029b.Y = bVar.O;
            c0029b.X = bVar.N;
            c0029b.f2319n0 = bVar.f2184a0;
            c0029b.f2321o0 = bVar.f2186b0;
            c0029b.Z = bVar.P;
            c0029b.f2293a0 = bVar.Q;
            c0029b.f2295b0 = bVar.T;
            c0029b.f2297c0 = bVar.U;
            c0029b.f2299d0 = bVar.R;
            c0029b.f2301e0 = bVar.S;
            c0029b.f2303f0 = bVar.V;
            c0029b.f2305g0 = bVar.W;
            c0029b.f2317m0 = bVar.f2188c0;
            c0029b.P = bVar.f2229x;
            c0029b.R = bVar.f2231z;
            c0029b.O = bVar.f2227w;
            c0029b.Q = bVar.f2230y;
            c0029b.T = bVar.A;
            c0029b.S = bVar.B;
            c0029b.U = bVar.C;
            c0029b.f2325q0 = bVar.f2190d0;
            c0029b.L = bVar.getMarginEnd();
            this.f2275e.M = bVar.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(int i10, Constraints.a aVar) {
            g(i10, aVar);
            this.f2273c.f2353d = aVar.f2241x0;
            e eVar = this.f2276f;
            eVar.f2357b = aVar.A0;
            eVar.f2358c = aVar.B0;
            eVar.f2359d = aVar.C0;
            eVar.f2360e = aVar.D0;
            eVar.f2361f = aVar.E0;
            eVar.f2362g = aVar.F0;
            eVar.f2363h = aVar.G0;
            eVar.f2365j = aVar.H0;
            eVar.f2366k = aVar.I0;
            eVar.f2367l = aVar.J0;
            eVar.f2369n = aVar.f2243z0;
            eVar.f2368m = aVar.f2242y0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(ConstraintHelper constraintHelper, int i10, Constraints.a aVar) {
            h(i10, aVar);
            if (constraintHelper instanceof Barrier) {
                C0029b c0029b = this.f2275e;
                c0029b.f2311j0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                c0029b.f2307h0 = barrier.getType();
                this.f2275e.f2313k0 = barrier.getReferencedIds();
                this.f2275e.f2309i0 = barrier.getMargin();
            }
        }

        public void d(a aVar) {
            C0028a c0028a = this.f2278h;
            if (c0028a != null) {
                c0028a.e(aVar);
            }
        }

        public void e(ConstraintLayout.b bVar) {
            C0029b c0029b = this.f2275e;
            bVar.f2191e = c0029b.f2310j;
            bVar.f2193f = c0029b.f2312k;
            bVar.f2195g = c0029b.f2314l;
            bVar.f2197h = c0029b.f2316m;
            bVar.f2199i = c0029b.f2318n;
            bVar.f2201j = c0029b.f2320o;
            bVar.f2203k = c0029b.f2322p;
            bVar.f2205l = c0029b.f2324q;
            bVar.f2207m = c0029b.f2326r;
            bVar.f2209n = c0029b.f2327s;
            bVar.f2211o = c0029b.f2328t;
            bVar.f2219s = c0029b.f2329u;
            bVar.f2221t = c0029b.f2330v;
            bVar.f2223u = c0029b.f2331w;
            bVar.f2225v = c0029b.f2332x;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = c0029b.H;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = c0029b.I;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = c0029b.J;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = c0029b.K;
            bVar.A = c0029b.T;
            bVar.B = c0029b.S;
            bVar.f2229x = c0029b.P;
            bVar.f2231z = c0029b.R;
            bVar.G = c0029b.f2333y;
            bVar.H = c0029b.f2334z;
            bVar.f2213p = c0029b.B;
            bVar.f2215q = c0029b.C;
            bVar.f2217r = c0029b.D;
            bVar.I = c0029b.A;
            bVar.X = c0029b.E;
            bVar.Y = c0029b.F;
            bVar.M = c0029b.V;
            bVar.L = c0029b.W;
            bVar.O = c0029b.Y;
            bVar.N = c0029b.X;
            bVar.f2184a0 = c0029b.f2319n0;
            bVar.f2186b0 = c0029b.f2321o0;
            bVar.P = c0029b.Z;
            bVar.Q = c0029b.f2293a0;
            bVar.T = c0029b.f2295b0;
            bVar.U = c0029b.f2297c0;
            bVar.R = c0029b.f2299d0;
            bVar.S = c0029b.f2301e0;
            bVar.V = c0029b.f2303f0;
            bVar.W = c0029b.f2305g0;
            bVar.Z = c0029b.G;
            bVar.f2187c = c0029b.f2306h;
            bVar.f2183a = c0029b.f2302f;
            bVar.f2185b = c0029b.f2304g;
            ((ViewGroup.MarginLayoutParams) bVar).width = c0029b.f2298d;
            ((ViewGroup.MarginLayoutParams) bVar).height = c0029b.f2300e;
            String str = c0029b.f2317m0;
            if (str != null) {
                bVar.f2188c0 = str;
            }
            bVar.f2190d0 = c0029b.f2325q0;
            bVar.setMarginStart(c0029b.M);
            bVar.setMarginEnd(this.f2275e.L);
            bVar.c();
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f2275e.a(this.f2275e);
            aVar.f2274d.a(this.f2274d);
            aVar.f2273c.a(this.f2273c);
            aVar.f2276f.a(this.f2276f);
            aVar.f2271a = this.f2271a;
            aVar.f2278h = this.f2278h;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class C0029b {

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private static SparseIntArray f2291r0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2298d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2300e;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int[] f2313k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public String f2315l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public String f2317m0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2292a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2294b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2296c = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2302f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f2304g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f2306h = -1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f2308i = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f2310j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f2312k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f2314l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f2316m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f2318n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f2320o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f2322p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f2324q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f2326r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f2327s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f2328t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f2329u = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f2330v = -1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f2331w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f2332x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f2333y = 0.5f;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f2334z = 0.5f;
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
        public int f2293a0 = 0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f2295b0 = 0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f2297c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f2299d0 = 0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f2301e0 = 0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public float f2303f0 = 1.0f;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public float f2305g0 = 1.0f;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f2307h0 = -1;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f2309i0 = 0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f2311j0 = -1;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public boolean f2319n0 = false;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public boolean f2321o0 = false;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public boolean f2323p0 = true;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public int f2325q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2291r0 = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.f2519m8, 24);
            f2291r0.append(androidx.constraintlayout.widget.e.f2530n8, 25);
            f2291r0.append(androidx.constraintlayout.widget.e.f2552p8, 28);
            f2291r0.append(androidx.constraintlayout.widget.e.f2563q8, 29);
            f2291r0.append(androidx.constraintlayout.widget.e.f2618v8, 35);
            f2291r0.append(androidx.constraintlayout.widget.e.f2607u8, 34);
            f2291r0.append(androidx.constraintlayout.widget.e.V7, 4);
            f2291r0.append(androidx.constraintlayout.widget.e.U7, 3);
            f2291r0.append(androidx.constraintlayout.widget.e.S7, 1);
            f2291r0.append(androidx.constraintlayout.widget.e.D8, 6);
            f2291r0.append(androidx.constraintlayout.widget.e.E8, 7);
            f2291r0.append(androidx.constraintlayout.widget.e.f2405c8, 17);
            f2291r0.append(androidx.constraintlayout.widget.e.f2417d8, 18);
            f2291r0.append(androidx.constraintlayout.widget.e.f2429e8, 19);
            SparseIntArray sparseIntArray2 = f2291r0;
            int i10 = androidx.constraintlayout.widget.e.O7;
            sparseIntArray2.append(i10, 90);
            f2291r0.append(androidx.constraintlayout.widget.e.A7, 26);
            f2291r0.append(androidx.constraintlayout.widget.e.f2574r8, 31);
            f2291r0.append(androidx.constraintlayout.widget.e.f2585s8, 32);
            f2291r0.append(androidx.constraintlayout.widget.e.f2393b8, 10);
            f2291r0.append(androidx.constraintlayout.widget.e.f2381a8, 9);
            f2291r0.append(androidx.constraintlayout.widget.e.H8, 13);
            f2291r0.append(androidx.constraintlayout.widget.e.K8, 16);
            f2291r0.append(androidx.constraintlayout.widget.e.I8, 14);
            f2291r0.append(androidx.constraintlayout.widget.e.F8, 11);
            f2291r0.append(androidx.constraintlayout.widget.e.J8, 15);
            f2291r0.append(androidx.constraintlayout.widget.e.G8, 12);
            f2291r0.append(androidx.constraintlayout.widget.e.f2651y8, 38);
            f2291r0.append(androidx.constraintlayout.widget.e.f2497k8, 37);
            f2291r0.append(androidx.constraintlayout.widget.e.f2486j8, 39);
            f2291r0.append(androidx.constraintlayout.widget.e.f2640x8, 40);
            f2291r0.append(androidx.constraintlayout.widget.e.f2475i8, 20);
            f2291r0.append(androidx.constraintlayout.widget.e.f2629w8, 36);
            f2291r0.append(androidx.constraintlayout.widget.e.Z7, 5);
            f2291r0.append(androidx.constraintlayout.widget.e.f2508l8, 91);
            f2291r0.append(androidx.constraintlayout.widget.e.f2596t8, 91);
            f2291r0.append(androidx.constraintlayout.widget.e.f2541o8, 91);
            f2291r0.append(androidx.constraintlayout.widget.e.T7, 91);
            f2291r0.append(androidx.constraintlayout.widget.e.R7, 91);
            f2291r0.append(androidx.constraintlayout.widget.e.D7, 23);
            f2291r0.append(androidx.constraintlayout.widget.e.F7, 27);
            f2291r0.append(androidx.constraintlayout.widget.e.H7, 30);
            f2291r0.append(androidx.constraintlayout.widget.e.I7, 8);
            f2291r0.append(androidx.constraintlayout.widget.e.E7, 33);
            f2291r0.append(androidx.constraintlayout.widget.e.G7, 2);
            f2291r0.append(androidx.constraintlayout.widget.e.B7, 22);
            f2291r0.append(androidx.constraintlayout.widget.e.C7, 21);
            SparseIntArray sparseIntArray3 = f2291r0;
            int i11 = androidx.constraintlayout.widget.e.f2662z8;
            sparseIntArray3.append(i11, 41);
            SparseIntArray sparseIntArray4 = f2291r0;
            int i12 = androidx.constraintlayout.widget.e.f2441f8;
            sparseIntArray4.append(i12, 42);
            f2291r0.append(androidx.constraintlayout.widget.e.Q7, 87);
            f2291r0.append(androidx.constraintlayout.widget.e.P7, 88);
            f2291r0.append(androidx.constraintlayout.widget.e.L8, 76);
            f2291r0.append(androidx.constraintlayout.widget.e.W7, 61);
            f2291r0.append(androidx.constraintlayout.widget.e.Y7, 62);
            f2291r0.append(androidx.constraintlayout.widget.e.X7, 63);
            f2291r0.append(androidx.constraintlayout.widget.e.C8, 69);
            f2291r0.append(androidx.constraintlayout.widget.e.f2464h8, 70);
            f2291r0.append(androidx.constraintlayout.widget.e.M7, 71);
            f2291r0.append(androidx.constraintlayout.widget.e.K7, 72);
            f2291r0.append(androidx.constraintlayout.widget.e.L7, 73);
            f2291r0.append(androidx.constraintlayout.widget.e.N7, 74);
            f2291r0.append(androidx.constraintlayout.widget.e.J7, 75);
            SparseIntArray sparseIntArray5 = f2291r0;
            int i13 = androidx.constraintlayout.widget.e.A8;
            sparseIntArray5.append(i13, 84);
            f2291r0.append(androidx.constraintlayout.widget.e.B8, 86);
            f2291r0.append(i13, 83);
            f2291r0.append(androidx.constraintlayout.widget.e.f2453g8, 85);
            f2291r0.append(i11, 87);
            f2291r0.append(i12, 88);
            f2291r0.append(androidx.constraintlayout.widget.e.H2, 89);
            f2291r0.append(i10, 90);
        }

        public void a(C0029b c0029b) {
            this.f2292a = c0029b.f2292a;
            this.f2298d = c0029b.f2298d;
            this.f2294b = c0029b.f2294b;
            this.f2300e = c0029b.f2300e;
            this.f2302f = c0029b.f2302f;
            this.f2304g = c0029b.f2304g;
            this.f2306h = c0029b.f2306h;
            this.f2308i = c0029b.f2308i;
            this.f2310j = c0029b.f2310j;
            this.f2312k = c0029b.f2312k;
            this.f2314l = c0029b.f2314l;
            this.f2316m = c0029b.f2316m;
            this.f2318n = c0029b.f2318n;
            this.f2320o = c0029b.f2320o;
            this.f2322p = c0029b.f2322p;
            this.f2324q = c0029b.f2324q;
            this.f2326r = c0029b.f2326r;
            this.f2327s = c0029b.f2327s;
            this.f2328t = c0029b.f2328t;
            this.f2329u = c0029b.f2329u;
            this.f2330v = c0029b.f2330v;
            this.f2331w = c0029b.f2331w;
            this.f2332x = c0029b.f2332x;
            this.f2333y = c0029b.f2333y;
            this.f2334z = c0029b.f2334z;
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
            this.f2293a0 = c0029b.f2293a0;
            this.f2295b0 = c0029b.f2295b0;
            this.f2297c0 = c0029b.f2297c0;
            this.f2299d0 = c0029b.f2299d0;
            this.f2301e0 = c0029b.f2301e0;
            this.f2303f0 = c0029b.f2303f0;
            this.f2305g0 = c0029b.f2305g0;
            this.f2307h0 = c0029b.f2307h0;
            this.f2309i0 = c0029b.f2309i0;
            this.f2311j0 = c0029b.f2311j0;
            this.f2317m0 = c0029b.f2317m0;
            int[] iArr = c0029b.f2313k0;
            if (iArr == null || c0029b.f2315l0 != null) {
                this.f2313k0 = null;
            } else {
                this.f2313k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f2315l0 = c0029b.f2315l0;
            this.f2319n0 = c0029b.f2319n0;
            this.f2321o0 = c0029b.f2321o0;
            this.f2323p0 = c0029b.f2323p0;
            this.f2325q0 = c0029b.f2325q0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.f2661z7);
            this.f2294b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = f2291r0.get(index);
                switch (i11) {
                    case 1:
                        this.f2326r = b.G(typedArrayObtainStyledAttributes, index, this.f2326r);
                        break;
                    case 2:
                        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.f2324q = b.G(typedArrayObtainStyledAttributes, index, this.f2324q);
                        break;
                    case 4:
                        this.f2322p = b.G(typedArrayObtainStyledAttributes, index, this.f2322p);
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
                        this.f2332x = b.G(typedArrayObtainStyledAttributes, index, this.f2332x);
                        break;
                    case 10:
                        this.f2331w = b.G(typedArrayObtainStyledAttributes, index, this.f2331w);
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
                        this.f2302f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2302f);
                        break;
                    case 18:
                        this.f2304g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2304g);
                        break;
                    case 19:
                        this.f2306h = typedArrayObtainStyledAttributes.getFloat(index, this.f2306h);
                        break;
                    case 20:
                        this.f2333y = typedArrayObtainStyledAttributes.getFloat(index, this.f2333y);
                        break;
                    case 21:
                        this.f2300e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f2300e);
                        break;
                    case 22:
                        this.f2298d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f2298d);
                        break;
                    case 23:
                        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.f2310j = b.G(typedArrayObtainStyledAttributes, index, this.f2310j);
                        break;
                    case 25:
                        this.f2312k = b.G(typedArrayObtainStyledAttributes, index, this.f2312k);
                        break;
                    case 26:
                        this.G = typedArrayObtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.f2314l = b.G(typedArrayObtainStyledAttributes, index, this.f2314l);
                        break;
                    case 29:
                        this.f2316m = b.G(typedArrayObtainStyledAttributes, index, this.f2316m);
                        break;
                    case 30:
                        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.f2329u = b.G(typedArrayObtainStyledAttributes, index, this.f2329u);
                        break;
                    case 32:
                        this.f2330v = b.G(typedArrayObtainStyledAttributes, index, this.f2330v);
                        break;
                    case 33:
                        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 34:
                        this.f2320o = b.G(typedArrayObtainStyledAttributes, index, this.f2320o);
                        break;
                    case 35:
                        this.f2318n = b.G(typedArrayObtainStyledAttributes, index, this.f2318n);
                        break;
                    case 36:
                        this.f2334z = typedArrayObtainStyledAttributes.getFloat(index, this.f2334z);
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
                                        this.f2303f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f2305g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        break;
                                    case 72:
                                        this.f2307h0 = typedArrayObtainStyledAttributes.getInt(index, this.f2307h0);
                                        break;
                                    case 73:
                                        this.f2309i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2309i0);
                                        break;
                                    case 74:
                                        this.f2315l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
                                        this.f2323p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f2323p0);
                                        break;
                                    case R.styleable.AppCompatTheme_listDividerAlertDialog /* 76 */:
                                        this.f2325q0 = typedArrayObtainStyledAttributes.getInt(index, this.f2325q0);
                                        break;
                                    case R.styleable.AppCompatTheme_listMenuViewStyle /* 77 */:
                                        this.f2327s = b.G(typedArrayObtainStyledAttributes, index, this.f2327s);
                                        break;
                                    case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
                                        this.f2328t = b.G(typedArrayObtainStyledAttributes, index, this.f2328t);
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
                                        this.f2293a0 = typedArrayObtainStyledAttributes.getInt(index, this.f2293a0);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                                        this.f2297c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2297c0);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                                        this.f2295b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2295b0);
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
                                        this.f2301e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2301e0);
                                        break;
                                    case R.styleable.AppCompatTheme_panelBackground /* 86 */:
                                        this.f2299d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2299d0);
                                        break;
                                    case R.styleable.AppCompatTheme_panelMenuListTheme /* 87 */:
                                        this.f2319n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f2319n0);
                                        break;
                                    case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
                                        this.f2321o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f2321o0);
                                        break;
                                    case R.styleable.AppCompatTheme_popupMenuStyle /* 89 */:
                                        this.f2317m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case R.styleable.AppCompatTheme_popupWindowStyle /* 90 */:
                                        this.f2308i = typedArrayObtainStyledAttributes.getBoolean(index, this.f2308i);
                                        break;
                                    case R.styleable.AppCompatTheme_radioButtonStyle /* 91 */:
                                        Integer.toHexString(index);
                                        f2291r0.get(index);
                                        break;
                                    default:
                                        Integer.toHexString(index);
                                        f2291r0.get(index);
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class c {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f2335o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2336a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2337b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2338c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f2339d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2340e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2341f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f2342g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2343h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f2344i = Float.NaN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f2345j = Float.NaN;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f2346k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f2347l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f2348m = -3;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f2349n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2335o = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.X8, 1);
            f2335o.append(androidx.constraintlayout.widget.e.Z8, 2);
            f2335o.append(androidx.constraintlayout.widget.e.f2418d9, 3);
            f2335o.append(androidx.constraintlayout.widget.e.W8, 4);
            f2335o.append(androidx.constraintlayout.widget.e.V8, 5);
            f2335o.append(androidx.constraintlayout.widget.e.U8, 6);
            f2335o.append(androidx.constraintlayout.widget.e.Y8, 7);
            f2335o.append(androidx.constraintlayout.widget.e.f2406c9, 8);
            f2335o.append(androidx.constraintlayout.widget.e.f2394b9, 9);
            f2335o.append(androidx.constraintlayout.widget.e.f2382a9, 10);
        }

        public void a(c cVar) {
            this.f2336a = cVar.f2336a;
            this.f2337b = cVar.f2337b;
            this.f2339d = cVar.f2339d;
            this.f2340e = cVar.f2340e;
            this.f2341f = cVar.f2341f;
            this.f2344i = cVar.f2344i;
            this.f2342g = cVar.f2342g;
            this.f2343h = cVar.f2343h;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.T8);
            this.f2336a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f2335o.get(index)) {
                    case 1:
                        this.f2344i = typedArrayObtainStyledAttributes.getFloat(index, this.f2344i);
                        break;
                    case 2:
                        this.f2340e = typedArrayObtainStyledAttributes.getInt(index, this.f2340e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f2339d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f2339d = w.c.f17787c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f2341f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f2337b = b.G(typedArrayObtainStyledAttributes, index, this.f2337b);
                        break;
                    case 6:
                        this.f2338c = typedArrayObtainStyledAttributes.getInteger(index, this.f2338c);
                        break;
                    case 7:
                        this.f2342g = typedArrayObtainStyledAttributes.getFloat(index, this.f2342g);
                        break;
                    case 8:
                        this.f2346k = typedArrayObtainStyledAttributes.getInteger(index, this.f2346k);
                        break;
                    case 9:
                        this.f2345j = typedArrayObtainStyledAttributes.getFloat(index, this.f2345j);
                        break;
                    case 10:
                        int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i11 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f2349n = resourceId;
                            if (resourceId != -1) {
                                this.f2348m = -2;
                            }
                        } else if (i11 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f2347l = string;
                            if (string.indexOf("/") > 0) {
                                this.f2349n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f2348m = -2;
                            } else {
                                this.f2348m = -1;
                            }
                        } else {
                            this.f2348m = typedArrayObtainStyledAttributes.getInteger(index, this.f2349n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2350a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2351b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2352c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f2353d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f2354e = Float.NaN;

        public void a(d dVar) {
            this.f2350a = dVar.f2350a;
            this.f2351b = dVar.f2351b;
            this.f2353d = dVar.f2353d;
            this.f2354e = dVar.f2354e;
            this.f2352c = dVar.f2352c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.za);
            this.f2350a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == androidx.constraintlayout.widget.e.Ba) {
                    this.f2353d = typedArrayObtainStyledAttributes.getFloat(index, this.f2353d);
                } else if (index == androidx.constraintlayout.widget.e.Aa) {
                    this.f2351b = typedArrayObtainStyledAttributes.getInt(index, this.f2351b);
                    this.f2351b = b.f2260i[this.f2351b];
                } else if (index == androidx.constraintlayout.widget.e.Da) {
                    this.f2352c = typedArrayObtainStyledAttributes.getInt(index, this.f2352c);
                } else if (index == androidx.constraintlayout.widget.e.Ca) {
                    this.f2354e = typedArrayObtainStyledAttributes.getFloat(index, this.f2354e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class e {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f2355o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2356a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2357b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2358c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f2359d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f2360e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f2361f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f2362g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f2363h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f2364i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f2365j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f2366k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f2367l = 0.0f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f2368m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f2369n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2355o = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.e.Ra, 1);
            f2355o.append(androidx.constraintlayout.widget.e.Sa, 2);
            f2355o.append(androidx.constraintlayout.widget.e.Ta, 3);
            f2355o.append(androidx.constraintlayout.widget.e.Pa, 4);
            f2355o.append(androidx.constraintlayout.widget.e.Qa, 5);
            f2355o.append(androidx.constraintlayout.widget.e.La, 6);
            f2355o.append(androidx.constraintlayout.widget.e.Ma, 7);
            f2355o.append(androidx.constraintlayout.widget.e.Na, 8);
            f2355o.append(androidx.constraintlayout.widget.e.Oa, 9);
            f2355o.append(androidx.constraintlayout.widget.e.Ua, 10);
            f2355o.append(androidx.constraintlayout.widget.e.Va, 11);
            f2355o.append(androidx.constraintlayout.widget.e.Wa, 12);
        }

        public void a(e eVar) {
            this.f2356a = eVar.f2356a;
            this.f2357b = eVar.f2357b;
            this.f2358c = eVar.f2358c;
            this.f2359d = eVar.f2359d;
            this.f2360e = eVar.f2360e;
            this.f2361f = eVar.f2361f;
            this.f2362g = eVar.f2362g;
            this.f2363h = eVar.f2363h;
            this.f2364i = eVar.f2364i;
            this.f2365j = eVar.f2365j;
            this.f2366k = eVar.f2366k;
            this.f2367l = eVar.f2367l;
            this.f2368m = eVar.f2368m;
            this.f2369n = eVar.f2369n;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.Ka);
            this.f2356a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f2355o.get(index)) {
                    case 1:
                        this.f2357b = typedArrayObtainStyledAttributes.getFloat(index, this.f2357b);
                        break;
                    case 2:
                        this.f2358c = typedArrayObtainStyledAttributes.getFloat(index, this.f2358c);
                        break;
                    case 3:
                        this.f2359d = typedArrayObtainStyledAttributes.getFloat(index, this.f2359d);
                        break;
                    case 4:
                        this.f2360e = typedArrayObtainStyledAttributes.getFloat(index, this.f2360e);
                        break;
                    case 5:
                        this.f2361f = typedArrayObtainStyledAttributes.getFloat(index, this.f2361f);
                        break;
                    case 6:
                        this.f2362g = typedArrayObtainStyledAttributes.getDimension(index, this.f2362g);
                        break;
                    case 7:
                        this.f2363h = typedArrayObtainStyledAttributes.getDimension(index, this.f2363h);
                        break;
                    case 8:
                        this.f2365j = typedArrayObtainStyledAttributes.getDimension(index, this.f2365j);
                        break;
                    case 9:
                        this.f2366k = typedArrayObtainStyledAttributes.getDimension(index, this.f2366k);
                        break;
                    case 10:
                        this.f2367l = typedArrayObtainStyledAttributes.getDimension(index, this.f2367l);
                        break;
                    case 11:
                        this.f2368m = true;
                        this.f2369n = typedArrayObtainStyledAttributes.getDimension(index, this.f2369n);
                        break;
                    case 12:
                        this.f2364i = b.G(typedArrayObtainStyledAttributes, index, this.f2364i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f2261j.append(androidx.constraintlayout.widget.e.f2577s0, 25);
        f2261j.append(androidx.constraintlayout.widget.e.f2588t0, 26);
        f2261j.append(androidx.constraintlayout.widget.e.f2610v0, 29);
        f2261j.append(androidx.constraintlayout.widget.e.f2621w0, 30);
        f2261j.append(androidx.constraintlayout.widget.e.C0, 36);
        f2261j.append(androidx.constraintlayout.widget.e.B0, 35);
        f2261j.append(androidx.constraintlayout.widget.e.Z, 4);
        f2261j.append(androidx.constraintlayout.widget.e.Y, 3);
        f2261j.append(androidx.constraintlayout.widget.e.U, 1);
        f2261j.append(androidx.constraintlayout.widget.e.W, 91);
        f2261j.append(androidx.constraintlayout.widget.e.V, 92);
        f2261j.append(androidx.constraintlayout.widget.e.L0, 6);
        f2261j.append(androidx.constraintlayout.widget.e.M0, 7);
        f2261j.append(androidx.constraintlayout.widget.e.f2445g0, 17);
        f2261j.append(androidx.constraintlayout.widget.e.f2456h0, 18);
        f2261j.append(androidx.constraintlayout.widget.e.f2467i0, 19);
        f2261j.append(androidx.constraintlayout.widget.e.Q, 99);
        f2261j.append(androidx.constraintlayout.widget.e.f2510m, 27);
        f2261j.append(androidx.constraintlayout.widget.e.f2632x0, 32);
        f2261j.append(androidx.constraintlayout.widget.e.f2643y0, 33);
        f2261j.append(androidx.constraintlayout.widget.e.f2433f0, 10);
        f2261j.append(androidx.constraintlayout.widget.e.f2421e0, 9);
        f2261j.append(androidx.constraintlayout.widget.e.P0, 13);
        f2261j.append(androidx.constraintlayout.widget.e.S0, 16);
        f2261j.append(androidx.constraintlayout.widget.e.Q0, 14);
        f2261j.append(androidx.constraintlayout.widget.e.N0, 11);
        f2261j.append(androidx.constraintlayout.widget.e.R0, 15);
        f2261j.append(androidx.constraintlayout.widget.e.O0, 12);
        f2261j.append(androidx.constraintlayout.widget.e.F0, 40);
        f2261j.append(androidx.constraintlayout.widget.e.f2555q0, 39);
        f2261j.append(androidx.constraintlayout.widget.e.f2544p0, 41);
        f2261j.append(androidx.constraintlayout.widget.e.E0, 42);
        f2261j.append(androidx.constraintlayout.widget.e.f2533o0, 20);
        f2261j.append(androidx.constraintlayout.widget.e.D0, 37);
        f2261j.append(androidx.constraintlayout.widget.e.f2409d0, 5);
        f2261j.append(androidx.constraintlayout.widget.e.f2566r0, 87);
        f2261j.append(androidx.constraintlayout.widget.e.A0, 87);
        f2261j.append(androidx.constraintlayout.widget.e.f2599u0, 87);
        f2261j.append(androidx.constraintlayout.widget.e.X, 87);
        f2261j.append(androidx.constraintlayout.widget.e.T, 87);
        f2261j.append(androidx.constraintlayout.widget.e.f2565r, 24);
        f2261j.append(androidx.constraintlayout.widget.e.f2587t, 28);
        f2261j.append(androidx.constraintlayout.widget.e.F, 31);
        f2261j.append(androidx.constraintlayout.widget.e.G, 8);
        f2261j.append(androidx.constraintlayout.widget.e.f2576s, 34);
        f2261j.append(androidx.constraintlayout.widget.e.f2598u, 2);
        f2261j.append(androidx.constraintlayout.widget.e.f2543p, 23);
        f2261j.append(androidx.constraintlayout.widget.e.f2554q, 21);
        f2261j.append(androidx.constraintlayout.widget.e.G0, 95);
        f2261j.append(androidx.constraintlayout.widget.e.f2478j0, 96);
        f2261j.append(androidx.constraintlayout.widget.e.f2532o, 22);
        f2261j.append(androidx.constraintlayout.widget.e.f2609v, 43);
        f2261j.append(androidx.constraintlayout.widget.e.I, 44);
        f2261j.append(androidx.constraintlayout.widget.e.D, 45);
        f2261j.append(androidx.constraintlayout.widget.e.E, 46);
        f2261j.append(androidx.constraintlayout.widget.e.C, 60);
        f2261j.append(androidx.constraintlayout.widget.e.A, 47);
        f2261j.append(androidx.constraintlayout.widget.e.B, 48);
        f2261j.append(androidx.constraintlayout.widget.e.f2620w, 49);
        f2261j.append(androidx.constraintlayout.widget.e.f2631x, 50);
        f2261j.append(androidx.constraintlayout.widget.e.f2642y, 51);
        f2261j.append(androidx.constraintlayout.widget.e.f2653z, 52);
        f2261j.append(androidx.constraintlayout.widget.e.H, 53);
        f2261j.append(androidx.constraintlayout.widget.e.H0, 54);
        f2261j.append(androidx.constraintlayout.widget.e.f2489k0, 55);
        f2261j.append(androidx.constraintlayout.widget.e.I0, 56);
        f2261j.append(androidx.constraintlayout.widget.e.f2500l0, 57);
        f2261j.append(androidx.constraintlayout.widget.e.J0, 58);
        f2261j.append(androidx.constraintlayout.widget.e.f2511m0, 59);
        f2261j.append(androidx.constraintlayout.widget.e.f2373a0, 61);
        f2261j.append(androidx.constraintlayout.widget.e.f2397c0, 62);
        f2261j.append(androidx.constraintlayout.widget.e.f2385b0, 63);
        f2261j.append(androidx.constraintlayout.widget.e.J, 64);
        f2261j.append(androidx.constraintlayout.widget.e.f2398c1, 65);
        f2261j.append(androidx.constraintlayout.widget.e.P, 66);
        f2261j.append(androidx.constraintlayout.widget.e.f2410d1, 67);
        f2261j.append(androidx.constraintlayout.widget.e.V0, 79);
        f2261j.append(androidx.constraintlayout.widget.e.f2521n, 38);
        f2261j.append(androidx.constraintlayout.widget.e.U0, 68);
        f2261j.append(androidx.constraintlayout.widget.e.K0, 69);
        f2261j.append(androidx.constraintlayout.widget.e.f2522n0, 70);
        f2261j.append(androidx.constraintlayout.widget.e.T0, 97);
        f2261j.append(androidx.constraintlayout.widget.e.N, 71);
        f2261j.append(androidx.constraintlayout.widget.e.L, 72);
        f2261j.append(androidx.constraintlayout.widget.e.M, 73);
        f2261j.append(androidx.constraintlayout.widget.e.O, 74);
        f2261j.append(androidx.constraintlayout.widget.e.K, 75);
        f2261j.append(androidx.constraintlayout.widget.e.W0, 76);
        f2261j.append(androidx.constraintlayout.widget.e.f2654z0, 77);
        f2261j.append(androidx.constraintlayout.widget.e.f2422e1, 78);
        f2261j.append(androidx.constraintlayout.widget.e.S, 80);
        f2261j.append(androidx.constraintlayout.widget.e.R, 81);
        f2261j.append(androidx.constraintlayout.widget.e.X0, 82);
        f2261j.append(androidx.constraintlayout.widget.e.f2386b1, 83);
        f2261j.append(androidx.constraintlayout.widget.e.f2374a1, 84);
        f2261j.append(androidx.constraintlayout.widget.e.Z0, 85);
        f2261j.append(androidx.constraintlayout.widget.e.Y0, 86);
        SparseIntArray sparseIntArray = f2262k;
        int i10 = androidx.constraintlayout.widget.e.f2592t4;
        sparseIntArray.append(i10, 6);
        f2262k.append(i10, 7);
        f2262k.append(androidx.constraintlayout.widget.e.f2536o3, 27);
        f2262k.append(androidx.constraintlayout.widget.e.f2625w4, 13);
        f2262k.append(androidx.constraintlayout.widget.e.f2658z4, 16);
        f2262k.append(androidx.constraintlayout.widget.e.f2636x4, 14);
        f2262k.append(androidx.constraintlayout.widget.e.f2603u4, 11);
        f2262k.append(androidx.constraintlayout.widget.e.f2647y4, 15);
        f2262k.append(androidx.constraintlayout.widget.e.f2614v4, 12);
        f2262k.append(androidx.constraintlayout.widget.e.f2526n4, 40);
        f2262k.append(androidx.constraintlayout.widget.e.f2449g4, 39);
        f2262k.append(androidx.constraintlayout.widget.e.f2437f4, 41);
        f2262k.append(androidx.constraintlayout.widget.e.f2515m4, 42);
        f2262k.append(androidx.constraintlayout.widget.e.f2425e4, 20);
        f2262k.append(androidx.constraintlayout.widget.e.f2504l4, 37);
        f2262k.append(androidx.constraintlayout.widget.e.Y3, 5);
        f2262k.append(androidx.constraintlayout.widget.e.f2460h4, 87);
        f2262k.append(androidx.constraintlayout.widget.e.f2493k4, 87);
        f2262k.append(androidx.constraintlayout.widget.e.f2471i4, 87);
        f2262k.append(androidx.constraintlayout.widget.e.V3, 87);
        f2262k.append(androidx.constraintlayout.widget.e.U3, 87);
        f2262k.append(androidx.constraintlayout.widget.e.f2591t3, 24);
        f2262k.append(androidx.constraintlayout.widget.e.f2613v3, 28);
        f2262k.append(androidx.constraintlayout.widget.e.H3, 31);
        f2262k.append(androidx.constraintlayout.widget.e.I3, 8);
        f2262k.append(androidx.constraintlayout.widget.e.f2602u3, 34);
        f2262k.append(androidx.constraintlayout.widget.e.f2624w3, 2);
        f2262k.append(androidx.constraintlayout.widget.e.f2569r3, 23);
        f2262k.append(androidx.constraintlayout.widget.e.f2580s3, 21);
        f2262k.append(androidx.constraintlayout.widget.e.f2537o4, 95);
        f2262k.append(androidx.constraintlayout.widget.e.Z3, 96);
        f2262k.append(androidx.constraintlayout.widget.e.f2558q3, 22);
        f2262k.append(androidx.constraintlayout.widget.e.f2635x3, 43);
        f2262k.append(androidx.constraintlayout.widget.e.K3, 44);
        f2262k.append(androidx.constraintlayout.widget.e.F3, 45);
        f2262k.append(androidx.constraintlayout.widget.e.G3, 46);
        f2262k.append(androidx.constraintlayout.widget.e.E3, 60);
        f2262k.append(androidx.constraintlayout.widget.e.C3, 47);
        f2262k.append(androidx.constraintlayout.widget.e.D3, 48);
        f2262k.append(androidx.constraintlayout.widget.e.f2646y3, 49);
        f2262k.append(androidx.constraintlayout.widget.e.f2657z3, 50);
        f2262k.append(androidx.constraintlayout.widget.e.A3, 51);
        f2262k.append(androidx.constraintlayout.widget.e.B3, 52);
        f2262k.append(androidx.constraintlayout.widget.e.J3, 53);
        f2262k.append(androidx.constraintlayout.widget.e.f2548p4, 54);
        f2262k.append(androidx.constraintlayout.widget.e.f2377a4, 55);
        f2262k.append(androidx.constraintlayout.widget.e.f2559q4, 56);
        f2262k.append(androidx.constraintlayout.widget.e.f2389b4, 57);
        f2262k.append(androidx.constraintlayout.widget.e.f2570r4, 58);
        f2262k.append(androidx.constraintlayout.widget.e.f2401c4, 59);
        f2262k.append(androidx.constraintlayout.widget.e.X3, 62);
        f2262k.append(androidx.constraintlayout.widget.e.W3, 63);
        f2262k.append(androidx.constraintlayout.widget.e.L3, 64);
        f2262k.append(androidx.constraintlayout.widget.e.K4, 65);
        f2262k.append(androidx.constraintlayout.widget.e.R3, 66);
        f2262k.append(androidx.constraintlayout.widget.e.L4, 67);
        f2262k.append(androidx.constraintlayout.widget.e.C4, 79);
        f2262k.append(androidx.constraintlayout.widget.e.f2547p3, 38);
        f2262k.append(androidx.constraintlayout.widget.e.D4, 98);
        f2262k.append(androidx.constraintlayout.widget.e.B4, 68);
        f2262k.append(androidx.constraintlayout.widget.e.f2581s4, 69);
        f2262k.append(androidx.constraintlayout.widget.e.f2413d4, 70);
        f2262k.append(androidx.constraintlayout.widget.e.P3, 71);
        f2262k.append(androidx.constraintlayout.widget.e.N3, 72);
        f2262k.append(androidx.constraintlayout.widget.e.O3, 73);
        f2262k.append(androidx.constraintlayout.widget.e.Q3, 74);
        f2262k.append(androidx.constraintlayout.widget.e.M3, 75);
        f2262k.append(androidx.constraintlayout.widget.e.E4, 76);
        f2262k.append(androidx.constraintlayout.widget.e.f2482j4, 77);
        f2262k.append(androidx.constraintlayout.widget.e.M4, 78);
        f2262k.append(androidx.constraintlayout.widget.e.T3, 80);
        f2262k.append(androidx.constraintlayout.widget.e.S3, 81);
        f2262k.append(androidx.constraintlayout.widget.e.F4, 82);
        f2262k.append(androidx.constraintlayout.widget.e.J4, 83);
        f2262k.append(androidx.constraintlayout.widget.e.I4, 84);
        f2262k.append(androidx.constraintlayout.widget.e.H4, 85);
        f2262k.append(androidx.constraintlayout.widget.e.G4, 86);
        f2262k.append(androidx.constraintlayout.widget.e.A4, 97);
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
                    bVar.f2184a0 = z10;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) bVar).height = i13;
                    bVar.f2186b0 = z10;
                    return;
                }
            }
            if (obj instanceof C0029b) {
                c0029b = (C0029b) obj;
                if (i11 == 0) {
                    c0029b.f2298d = i13;
                    c0029b.f2319n0 = z10;
                    return;
                } else {
                    c0029b.f2300e = i13;
                    c0029b.f2321o0 = z10;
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
                bVar.f2184a0 = z10;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) bVar).height = i13;
                bVar.f2186b0 = z10;
                return;
            }
        }
        if (obj instanceof C0029b) {
            c0029b = (C0029b) obj;
            if (i11 == 0) {
                c0029b.f2298d = i13;
                c0029b.f2319n0 = z10;
                return;
            } else {
                c0029b.f2300e = i13;
                c0029b.f2321o0 = z10;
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
                            c0029b.f2298d = 0;
                            c0029b.W = f10;
                            return;
                        } else {
                            c0029b.f2300e = 0;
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
                            c0029b2.f2298d = 0;
                            c0029b2.f2303f0 = fMax;
                            c0029b2.Z = 2;
                            return;
                        } else {
                            c0029b2.f2300e = 0;
                            c0029b2.f2305g0 = fMax;
                            c0029b2.f2293a0 = 2;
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
            if (index != androidx.constraintlayout.widget.e.f2521n && androidx.constraintlayout.widget.e.F != index && androidx.constraintlayout.widget.e.G != index) {
                aVar.f2274d.f2336a = true;
                aVar.f2275e.f2294b = true;
                aVar.f2273c.f2350a = true;
                aVar.f2276f.f2356a = true;
            }
            switch (f2261j.get(index)) {
                case 1:
                    C0029b c0029b = aVar.f2275e;
                    c0029b.f2326r = G(typedArray, index, c0029b.f2326r);
                    break;
                case 2:
                    C0029b c0029b2 = aVar.f2275e;
                    c0029b2.K = typedArray.getDimensionPixelSize(index, c0029b2.K);
                    break;
                case 3:
                    C0029b c0029b3 = aVar.f2275e;
                    c0029b3.f2324q = G(typedArray, index, c0029b3.f2324q);
                    break;
                case 4:
                    C0029b c0029b4 = aVar.f2275e;
                    c0029b4.f2322p = G(typedArray, index, c0029b4.f2322p);
                    break;
                case 5:
                    aVar.f2275e.A = typedArray.getString(index);
                    break;
                case 6:
                    C0029b c0029b5 = aVar.f2275e;
                    c0029b5.E = typedArray.getDimensionPixelOffset(index, c0029b5.E);
                    break;
                case 7:
                    C0029b c0029b6 = aVar.f2275e;
                    c0029b6.F = typedArray.getDimensionPixelOffset(index, c0029b6.F);
                    break;
                case 8:
                    C0029b c0029b7 = aVar.f2275e;
                    c0029b7.L = typedArray.getDimensionPixelSize(index, c0029b7.L);
                    break;
                case 9:
                    C0029b c0029b8 = aVar.f2275e;
                    c0029b8.f2332x = G(typedArray, index, c0029b8.f2332x);
                    break;
                case 10:
                    C0029b c0029b9 = aVar.f2275e;
                    c0029b9.f2331w = G(typedArray, index, c0029b9.f2331w);
                    break;
                case 11:
                    C0029b c0029b10 = aVar.f2275e;
                    c0029b10.R = typedArray.getDimensionPixelSize(index, c0029b10.R);
                    break;
                case 12:
                    C0029b c0029b11 = aVar.f2275e;
                    c0029b11.S = typedArray.getDimensionPixelSize(index, c0029b11.S);
                    break;
                case 13:
                    C0029b c0029b12 = aVar.f2275e;
                    c0029b12.O = typedArray.getDimensionPixelSize(index, c0029b12.O);
                    break;
                case 14:
                    C0029b c0029b13 = aVar.f2275e;
                    c0029b13.Q = typedArray.getDimensionPixelSize(index, c0029b13.Q);
                    break;
                case 15:
                    C0029b c0029b14 = aVar.f2275e;
                    c0029b14.T = typedArray.getDimensionPixelSize(index, c0029b14.T);
                    break;
                case 16:
                    C0029b c0029b15 = aVar.f2275e;
                    c0029b15.P = typedArray.getDimensionPixelSize(index, c0029b15.P);
                    break;
                case 17:
                    C0029b c0029b16 = aVar.f2275e;
                    c0029b16.f2302f = typedArray.getDimensionPixelOffset(index, c0029b16.f2302f);
                    break;
                case 18:
                    C0029b c0029b17 = aVar.f2275e;
                    c0029b17.f2304g = typedArray.getDimensionPixelOffset(index, c0029b17.f2304g);
                    break;
                case 19:
                    C0029b c0029b18 = aVar.f2275e;
                    c0029b18.f2306h = typedArray.getFloat(index, c0029b18.f2306h);
                    break;
                case 20:
                    C0029b c0029b19 = aVar.f2275e;
                    c0029b19.f2333y = typedArray.getFloat(index, c0029b19.f2333y);
                    break;
                case 21:
                    C0029b c0029b20 = aVar.f2275e;
                    c0029b20.f2300e = typedArray.getLayoutDimension(index, c0029b20.f2300e);
                    break;
                case 22:
                    d dVar = aVar.f2273c;
                    dVar.f2351b = typedArray.getInt(index, dVar.f2351b);
                    d dVar2 = aVar.f2273c;
                    dVar2.f2351b = f2260i[dVar2.f2351b];
                    break;
                case 23:
                    C0029b c0029b21 = aVar.f2275e;
                    c0029b21.f2298d = typedArray.getLayoutDimension(index, c0029b21.f2298d);
                    break;
                case 24:
                    C0029b c0029b22 = aVar.f2275e;
                    c0029b22.H = typedArray.getDimensionPixelSize(index, c0029b22.H);
                    break;
                case 25:
                    C0029b c0029b23 = aVar.f2275e;
                    c0029b23.f2310j = G(typedArray, index, c0029b23.f2310j);
                    break;
                case 26:
                    C0029b c0029b24 = aVar.f2275e;
                    c0029b24.f2312k = G(typedArray, index, c0029b24.f2312k);
                    break;
                case 27:
                    C0029b c0029b25 = aVar.f2275e;
                    c0029b25.G = typedArray.getInt(index, c0029b25.G);
                    break;
                case 28:
                    C0029b c0029b26 = aVar.f2275e;
                    c0029b26.I = typedArray.getDimensionPixelSize(index, c0029b26.I);
                    break;
                case 29:
                    C0029b c0029b27 = aVar.f2275e;
                    c0029b27.f2314l = G(typedArray, index, c0029b27.f2314l);
                    break;
                case 30:
                    C0029b c0029b28 = aVar.f2275e;
                    c0029b28.f2316m = G(typedArray, index, c0029b28.f2316m);
                    break;
                case 31:
                    C0029b c0029b29 = aVar.f2275e;
                    c0029b29.M = typedArray.getDimensionPixelSize(index, c0029b29.M);
                    break;
                case 32:
                    C0029b c0029b30 = aVar.f2275e;
                    c0029b30.f2329u = G(typedArray, index, c0029b30.f2329u);
                    break;
                case 33:
                    C0029b c0029b31 = aVar.f2275e;
                    c0029b31.f2330v = G(typedArray, index, c0029b31.f2330v);
                    break;
                case 34:
                    C0029b c0029b32 = aVar.f2275e;
                    c0029b32.J = typedArray.getDimensionPixelSize(index, c0029b32.J);
                    break;
                case 35:
                    C0029b c0029b33 = aVar.f2275e;
                    c0029b33.f2320o = G(typedArray, index, c0029b33.f2320o);
                    break;
                case 36:
                    C0029b c0029b34 = aVar.f2275e;
                    c0029b34.f2318n = G(typedArray, index, c0029b34.f2318n);
                    break;
                case 37:
                    C0029b c0029b35 = aVar.f2275e;
                    c0029b35.f2334z = typedArray.getFloat(index, c0029b35.f2334z);
                    break;
                case 38:
                    aVar.f2271a = typedArray.getResourceId(index, aVar.f2271a);
                    break;
                case 39:
                    C0029b c0029b36 = aVar.f2275e;
                    c0029b36.W = typedArray.getFloat(index, c0029b36.W);
                    break;
                case 40:
                    C0029b c0029b37 = aVar.f2275e;
                    c0029b37.V = typedArray.getFloat(index, c0029b37.V);
                    break;
                case 41:
                    C0029b c0029b38 = aVar.f2275e;
                    c0029b38.X = typedArray.getInt(index, c0029b38.X);
                    break;
                case 42:
                    C0029b c0029b39 = aVar.f2275e;
                    c0029b39.Y = typedArray.getInt(index, c0029b39.Y);
                    break;
                case 43:
                    d dVar3 = aVar.f2273c;
                    dVar3.f2353d = typedArray.getFloat(index, dVar3.f2353d);
                    break;
                case 44:
                    e eVar = aVar.f2276f;
                    eVar.f2368m = true;
                    eVar.f2369n = typedArray.getDimension(index, eVar.f2369n);
                    break;
                case 45:
                    e eVar2 = aVar.f2276f;
                    eVar2.f2358c = typedArray.getFloat(index, eVar2.f2358c);
                    break;
                case 46:
                    e eVar3 = aVar.f2276f;
                    eVar3.f2359d = typedArray.getFloat(index, eVar3.f2359d);
                    break;
                case 47:
                    e eVar4 = aVar.f2276f;
                    eVar4.f2360e = typedArray.getFloat(index, eVar4.f2360e);
                    break;
                case 48:
                    e eVar5 = aVar.f2276f;
                    eVar5.f2361f = typedArray.getFloat(index, eVar5.f2361f);
                    break;
                case 49:
                    e eVar6 = aVar.f2276f;
                    eVar6.f2362g = typedArray.getDimension(index, eVar6.f2362g);
                    break;
                case 50:
                    e eVar7 = aVar.f2276f;
                    eVar7.f2363h = typedArray.getDimension(index, eVar7.f2363h);
                    break;
                case 51:
                    e eVar8 = aVar.f2276f;
                    eVar8.f2365j = typedArray.getDimension(index, eVar8.f2365j);
                    break;
                case 52:
                    e eVar9 = aVar.f2276f;
                    eVar9.f2366k = typedArray.getDimension(index, eVar9.f2366k);
                    break;
                case 53:
                    e eVar10 = aVar.f2276f;
                    eVar10.f2367l = typedArray.getDimension(index, eVar10.f2367l);
                    break;
                case 54:
                    C0029b c0029b40 = aVar.f2275e;
                    c0029b40.Z = typedArray.getInt(index, c0029b40.Z);
                    break;
                case 55:
                    C0029b c0029b41 = aVar.f2275e;
                    c0029b41.f2293a0 = typedArray.getInt(index, c0029b41.f2293a0);
                    break;
                case 56:
                    C0029b c0029b42 = aVar.f2275e;
                    c0029b42.f2295b0 = typedArray.getDimensionPixelSize(index, c0029b42.f2295b0);
                    break;
                case 57:
                    C0029b c0029b43 = aVar.f2275e;
                    c0029b43.f2297c0 = typedArray.getDimensionPixelSize(index, c0029b43.f2297c0);
                    break;
                case 58:
                    C0029b c0029b44 = aVar.f2275e;
                    c0029b44.f2299d0 = typedArray.getDimensionPixelSize(index, c0029b44.f2299d0);
                    break;
                case 59:
                    C0029b c0029b45 = aVar.f2275e;
                    c0029b45.f2301e0 = typedArray.getDimensionPixelSize(index, c0029b45.f2301e0);
                    break;
                case 60:
                    e eVar11 = aVar.f2276f;
                    eVar11.f2357b = typedArray.getFloat(index, eVar11.f2357b);
                    break;
                case 61:
                    C0029b c0029b46 = aVar.f2275e;
                    c0029b46.B = G(typedArray, index, c0029b46.B);
                    break;
                case 62:
                    C0029b c0029b47 = aVar.f2275e;
                    c0029b47.C = typedArray.getDimensionPixelSize(index, c0029b47.C);
                    break;
                case 63:
                    C0029b c0029b48 = aVar.f2275e;
                    c0029b48.D = typedArray.getFloat(index, c0029b48.D);
                    break;
                case 64:
                    c cVar = aVar.f2274d;
                    cVar.f2337b = G(typedArray, index, cVar.f2337b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f2274d.f2339d = typedArray.getString(index);
                    } else {
                        aVar.f2274d.f2339d = w.c.f17787c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f2274d.f2341f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f2274d;
                    cVar2.f2344i = typedArray.getFloat(index, cVar2.f2344i);
                    break;
                case 68:
                    d dVar4 = aVar.f2273c;
                    dVar4.f2354e = typedArray.getFloat(index, dVar4.f2354e);
                    break;
                case 69:
                    aVar.f2275e.f2303f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f2275e.f2305g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    break;
                case 72:
                    C0029b c0029b49 = aVar.f2275e;
                    c0029b49.f2307h0 = typedArray.getInt(index, c0029b49.f2307h0);
                    break;
                case 73:
                    C0029b c0029b50 = aVar.f2275e;
                    c0029b50.f2309i0 = typedArray.getDimensionPixelSize(index, c0029b50.f2309i0);
                    break;
                case 74:
                    aVar.f2275e.f2315l0 = typedArray.getString(index);
                    break;
                case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
                    C0029b c0029b51 = aVar.f2275e;
                    c0029b51.f2323p0 = typedArray.getBoolean(index, c0029b51.f2323p0);
                    break;
                case R.styleable.AppCompatTheme_listDividerAlertDialog /* 76 */:
                    c cVar3 = aVar.f2274d;
                    cVar3.f2340e = typedArray.getInt(index, cVar3.f2340e);
                    break;
                case R.styleable.AppCompatTheme_listMenuViewStyle /* 77 */:
                    aVar.f2275e.f2317m0 = typedArray.getString(index);
                    break;
                case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
                    d dVar5 = aVar.f2273c;
                    dVar5.f2352c = typedArray.getInt(index, dVar5.f2352c);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeight /* 79 */:
                    c cVar4 = aVar.f2274d;
                    cVar4.f2342g = typedArray.getFloat(index, cVar4.f2342g);
                    break;
                case 80:
                    C0029b c0029b52 = aVar.f2275e;
                    c0029b52.f2319n0 = typedArray.getBoolean(index, c0029b52.f2319n0);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeightSmall /* 81 */:
                    C0029b c0029b53 = aVar.f2275e;
                    c0029b53.f2321o0 = typedArray.getBoolean(index, c0029b53.f2321o0);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
                    c cVar5 = aVar.f2274d;
                    cVar5.f2338c = typedArray.getInteger(index, cVar5.f2338c);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                    e eVar12 = aVar.f2276f;
                    eVar12.f2364i = G(typedArray, index, eVar12.f2364i);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                    c cVar6 = aVar.f2274d;
                    cVar6.f2346k = typedArray.getInteger(index, cVar6.f2346k);
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
                    c cVar7 = aVar.f2274d;
                    cVar7.f2345j = typedArray.getFloat(index, cVar7.f2345j);
                    break;
                case R.styleable.AppCompatTheme_panelBackground /* 86 */:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f2274d.f2349n = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.f2274d;
                        if (cVar8.f2349n != -1) {
                            cVar8.f2348m = -2;
                        }
                    } else if (i11 == 3) {
                        aVar.f2274d.f2347l = typedArray.getString(index);
                        if (aVar.f2274d.f2347l.indexOf("/") > 0) {
                            aVar.f2274d.f2349n = typedArray.getResourceId(index, -1);
                            aVar.f2274d.f2348m = -2;
                        } else {
                            aVar.f2274d.f2348m = -1;
                        }
                    } else {
                        c cVar9 = aVar.f2274d;
                        cVar9.f2348m = typedArray.getInteger(index, cVar9.f2349n);
                    }
                    break;
                case R.styleable.AppCompatTheme_panelMenuListTheme /* 87 */:
                    Integer.toHexString(index);
                    f2261j.get(index);
                    break;
                case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
                case R.styleable.AppCompatTheme_popupMenuStyle /* 89 */:
                case R.styleable.AppCompatTheme_popupWindowStyle /* 90 */:
                default:
                    Integer.toHexString(index);
                    f2261j.get(index);
                    break;
                case R.styleable.AppCompatTheme_radioButtonStyle /* 91 */:
                    C0029b c0029b54 = aVar.f2275e;
                    c0029b54.f2327s = G(typedArray, index, c0029b54.f2327s);
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyle /* 92 */:
                    C0029b c0029b55 = aVar.f2275e;
                    c0029b55.f2328t = G(typedArray, index, c0029b55.f2328t);
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
                    C0029b c0029b56 = aVar.f2275e;
                    c0029b56.N = typedArray.getDimensionPixelSize(index, c0029b56.N);
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyleSmall /* 94 */:
                    C0029b c0029b57 = aVar.f2275e;
                    c0029b57.U = typedArray.getDimensionPixelSize(index, c0029b57.U);
                    break;
                case R.styleable.AppCompatTheme_searchViewStyle /* 95 */:
                    I(aVar.f2275e, typedArray, index, 0);
                    break;
                case R.styleable.AppCompatTheme_seekBarStyle /* 96 */:
                    I(aVar.f2275e, typedArray, index, 1);
                    break;
                case R.styleable.AppCompatTheme_selectableItemBackground /* 97 */:
                    C0029b c0029b58 = aVar.f2275e;
                    c0029b58.f2325q0 = typedArray.getInt(index, c0029b58.f2325q0);
                    break;
            }
        }
        C0029b c0029b59 = aVar.f2275e;
        if (c0029b59.f2315l0 != null) {
            c0029b59.f2313k0 = null;
        }
    }

    private static void M(a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0028a c0028a = new a.C0028a();
        aVar.f2278h = c0028a;
        aVar.f2274d.f2336a = false;
        aVar.f2275e.f2294b = false;
        aVar.f2273c.f2350a = false;
        aVar.f2276f.f2356a = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            switch (f2262k.get(index)) {
                case 2:
                    c0028a.b(2, typedArray.getDimensionPixelSize(index, aVar.f2275e.K));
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
                    f2261j.get(index);
                    break;
                case 5:
                    c0028a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    c0028a.b(6, typedArray.getDimensionPixelOffset(index, aVar.f2275e.E));
                    break;
                case 7:
                    c0028a.b(7, typedArray.getDimensionPixelOffset(index, aVar.f2275e.F));
                    break;
                case 8:
                    c0028a.b(8, typedArray.getDimensionPixelSize(index, aVar.f2275e.L));
                    break;
                case 11:
                    c0028a.b(11, typedArray.getDimensionPixelSize(index, aVar.f2275e.R));
                    break;
                case 12:
                    c0028a.b(12, typedArray.getDimensionPixelSize(index, aVar.f2275e.S));
                    break;
                case 13:
                    c0028a.b(13, typedArray.getDimensionPixelSize(index, aVar.f2275e.O));
                    break;
                case 14:
                    c0028a.b(14, typedArray.getDimensionPixelSize(index, aVar.f2275e.Q));
                    break;
                case 15:
                    c0028a.b(15, typedArray.getDimensionPixelSize(index, aVar.f2275e.T));
                    break;
                case 16:
                    c0028a.b(16, typedArray.getDimensionPixelSize(index, aVar.f2275e.P));
                    break;
                case 17:
                    c0028a.b(17, typedArray.getDimensionPixelOffset(index, aVar.f2275e.f2302f));
                    break;
                case 18:
                    c0028a.b(18, typedArray.getDimensionPixelOffset(index, aVar.f2275e.f2304g));
                    break;
                case 19:
                    c0028a.a(19, typedArray.getFloat(index, aVar.f2275e.f2306h));
                    break;
                case 20:
                    c0028a.a(20, typedArray.getFloat(index, aVar.f2275e.f2333y));
                    break;
                case 21:
                    c0028a.b(21, typedArray.getLayoutDimension(index, aVar.f2275e.f2300e));
                    break;
                case 22:
                    c0028a.b(22, f2260i[typedArray.getInt(index, aVar.f2273c.f2351b)]);
                    break;
                case 23:
                    c0028a.b(23, typedArray.getLayoutDimension(index, aVar.f2275e.f2298d));
                    break;
                case 24:
                    c0028a.b(24, typedArray.getDimensionPixelSize(index, aVar.f2275e.H));
                    break;
                case 27:
                    c0028a.b(27, typedArray.getInt(index, aVar.f2275e.G));
                    break;
                case 28:
                    c0028a.b(28, typedArray.getDimensionPixelSize(index, aVar.f2275e.I));
                    break;
                case 31:
                    c0028a.b(31, typedArray.getDimensionPixelSize(index, aVar.f2275e.M));
                    break;
                case 34:
                    c0028a.b(34, typedArray.getDimensionPixelSize(index, aVar.f2275e.J));
                    break;
                case 37:
                    c0028a.a(37, typedArray.getFloat(index, aVar.f2275e.f2334z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f2271a);
                    aVar.f2271a = resourceId;
                    c0028a.b(38, resourceId);
                    break;
                case 39:
                    c0028a.a(39, typedArray.getFloat(index, aVar.f2275e.W));
                    break;
                case 40:
                    c0028a.a(40, typedArray.getFloat(index, aVar.f2275e.V));
                    break;
                case 41:
                    c0028a.b(41, typedArray.getInt(index, aVar.f2275e.X));
                    break;
                case 42:
                    c0028a.b(42, typedArray.getInt(index, aVar.f2275e.Y));
                    break;
                case 43:
                    c0028a.a(43, typedArray.getFloat(index, aVar.f2273c.f2353d));
                    break;
                case 44:
                    c0028a.d(44, true);
                    c0028a.a(44, typedArray.getDimension(index, aVar.f2276f.f2369n));
                    break;
                case 45:
                    c0028a.a(45, typedArray.getFloat(index, aVar.f2276f.f2358c));
                    break;
                case 46:
                    c0028a.a(46, typedArray.getFloat(index, aVar.f2276f.f2359d));
                    break;
                case 47:
                    c0028a.a(47, typedArray.getFloat(index, aVar.f2276f.f2360e));
                    break;
                case 48:
                    c0028a.a(48, typedArray.getFloat(index, aVar.f2276f.f2361f));
                    break;
                case 49:
                    c0028a.a(49, typedArray.getDimension(index, aVar.f2276f.f2362g));
                    break;
                case 50:
                    c0028a.a(50, typedArray.getDimension(index, aVar.f2276f.f2363h));
                    break;
                case 51:
                    c0028a.a(51, typedArray.getDimension(index, aVar.f2276f.f2365j));
                    break;
                case 52:
                    c0028a.a(52, typedArray.getDimension(index, aVar.f2276f.f2366k));
                    break;
                case 53:
                    c0028a.a(53, typedArray.getDimension(index, aVar.f2276f.f2367l));
                    break;
                case 54:
                    c0028a.b(54, typedArray.getInt(index, aVar.f2275e.Z));
                    break;
                case 55:
                    c0028a.b(55, typedArray.getInt(index, aVar.f2275e.f2293a0));
                    break;
                case 56:
                    c0028a.b(56, typedArray.getDimensionPixelSize(index, aVar.f2275e.f2295b0));
                    break;
                case 57:
                    c0028a.b(57, typedArray.getDimensionPixelSize(index, aVar.f2275e.f2297c0));
                    break;
                case 58:
                    c0028a.b(58, typedArray.getDimensionPixelSize(index, aVar.f2275e.f2299d0));
                    break;
                case 59:
                    c0028a.b(59, typedArray.getDimensionPixelSize(index, aVar.f2275e.f2301e0));
                    break;
                case 60:
                    c0028a.a(60, typedArray.getFloat(index, aVar.f2276f.f2357b));
                    break;
                case 62:
                    c0028a.b(62, typedArray.getDimensionPixelSize(index, aVar.f2275e.C));
                    break;
                case 63:
                    c0028a.a(63, typedArray.getFloat(index, aVar.f2275e.D));
                    break;
                case 64:
                    c0028a.b(64, G(typedArray, index, aVar.f2274d.f2337b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0028a.c(65, typedArray.getString(index));
                    } else {
                        c0028a.c(65, w.c.f17787c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c0028a.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c0028a.a(67, typedArray.getFloat(index, aVar.f2274d.f2344i));
                    break;
                case 68:
                    c0028a.a(68, typedArray.getFloat(index, aVar.f2273c.f2354e));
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
                    c0028a.b(72, typedArray.getInt(index, aVar.f2275e.f2307h0));
                    break;
                case 73:
                    c0028a.b(73, typedArray.getDimensionPixelSize(index, aVar.f2275e.f2309i0));
                    break;
                case 74:
                    c0028a.c(74, typedArray.getString(index));
                    break;
                case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
                    c0028a.d(75, typedArray.getBoolean(index, aVar.f2275e.f2323p0));
                    break;
                case R.styleable.AppCompatTheme_listDividerAlertDialog /* 76 */:
                    c0028a.b(76, typedArray.getInt(index, aVar.f2274d.f2340e));
                    break;
                case R.styleable.AppCompatTheme_listMenuViewStyle /* 77 */:
                    c0028a.c(77, typedArray.getString(index));
                    break;
                case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
                    c0028a.b(78, typedArray.getInt(index, aVar.f2273c.f2352c));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeight /* 79 */:
                    c0028a.a(79, typedArray.getFloat(index, aVar.f2274d.f2342g));
                    break;
                case 80:
                    c0028a.d(80, typedArray.getBoolean(index, aVar.f2275e.f2319n0));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeightSmall /* 81 */:
                    c0028a.d(81, typedArray.getBoolean(index, aVar.f2275e.f2321o0));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
                    c0028a.b(82, typedArray.getInteger(index, aVar.f2274d.f2338c));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                    c0028a.b(83, G(typedArray, index, aVar.f2276f.f2364i));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                    c0028a.b(84, typedArray.getInteger(index, aVar.f2274d.f2346k));
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
                    c0028a.a(85, typedArray.getFloat(index, aVar.f2274d.f2345j));
                    break;
                case R.styleable.AppCompatTheme_panelBackground /* 86 */:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f2274d.f2349n = typedArray.getResourceId(index, -1);
                        c0028a.b(89, aVar.f2274d.f2349n);
                        c cVar = aVar.f2274d;
                        if (cVar.f2349n != -1) {
                            cVar.f2348m = -2;
                            c0028a.b(88, -2);
                        }
                    } else if (i11 == 3) {
                        aVar.f2274d.f2347l = typedArray.getString(index);
                        c0028a.c(90, aVar.f2274d.f2347l);
                        if (aVar.f2274d.f2347l.indexOf("/") > 0) {
                            aVar.f2274d.f2349n = typedArray.getResourceId(index, -1);
                            c0028a.b(89, aVar.f2274d.f2349n);
                            aVar.f2274d.f2348m = -2;
                            c0028a.b(88, -2);
                        } else {
                            aVar.f2274d.f2348m = -1;
                            c0028a.b(88, -1);
                        }
                    } else {
                        c cVar2 = aVar.f2274d;
                        cVar2.f2348m = typedArray.getInteger(index, cVar2.f2349n);
                        c0028a.b(88, aVar.f2274d.f2348m);
                    }
                    break;
                case R.styleable.AppCompatTheme_panelMenuListTheme /* 87 */:
                    Integer.toHexString(index);
                    f2261j.get(index);
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
                    c0028a.b(93, typedArray.getDimensionPixelSize(index, aVar.f2275e.N));
                    break;
                case R.styleable.AppCompatTheme_ratingBarStyleSmall /* 94 */:
                    c0028a.b(94, typedArray.getDimensionPixelSize(index, aVar.f2275e.U));
                    break;
                case R.styleable.AppCompatTheme_searchViewStyle /* 95 */:
                    I(c0028a, typedArray, index, 0);
                    break;
                case R.styleable.AppCompatTheme_seekBarStyle /* 96 */:
                    I(c0028a, typedArray, index, 1);
                    break;
                case R.styleable.AppCompatTheme_selectableItemBackground /* 97 */:
                    c0028a.b(97, typedArray.getInt(index, aVar.f2275e.f2325q0));
                    break;
                case R.styleable.AppCompatTheme_selectableItemBackgroundBorderless /* 98 */:
                    if (MotionLayout.IS_IN_EDIT_MODE) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f2271a);
                        aVar.f2271a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f2272b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f2272b = typedArray.getString(index);
                    } else {
                        aVar.f2271a = typedArray.getResourceId(index, aVar.f2271a);
                    }
                    break;
                case R.styleable.AppCompatTheme_spinnerDropDownItemStyle /* 99 */:
                    c0028a.d(99, typedArray.getBoolean(index, aVar.f2275e.f2308i));
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void P(a aVar, int i10, float f10) {
        if (i10 == 19) {
            aVar.f2275e.f2306h = f10;
            return;
        }
        if (i10 == 20) {
            aVar.f2275e.f2333y = f10;
            return;
        }
        if (i10 == 37) {
            aVar.f2275e.f2334z = f10;
            return;
        }
        if (i10 == 60) {
            aVar.f2276f.f2357b = f10;
            return;
        }
        if (i10 == 63) {
            aVar.f2275e.D = f10;
            return;
        }
        if (i10 == 79) {
            aVar.f2274d.f2342g = f10;
            return;
        }
        if (i10 == 85) {
            aVar.f2274d.f2345j = f10;
            return;
        }
        if (i10 == 39) {
            aVar.f2275e.W = f10;
            return;
        }
        if (i10 == 40) {
            aVar.f2275e.V = f10;
            return;
        }
        switch (i10) {
            case 43:
                aVar.f2273c.f2353d = f10;
                break;
            case 44:
                e eVar = aVar.f2276f;
                eVar.f2369n = f10;
                eVar.f2368m = true;
                break;
            case 45:
                aVar.f2276f.f2358c = f10;
                break;
            case 46:
                aVar.f2276f.f2359d = f10;
                break;
            case 47:
                aVar.f2276f.f2360e = f10;
                break;
            case 48:
                aVar.f2276f.f2361f = f10;
                break;
            case 49:
                aVar.f2276f.f2362g = f10;
                break;
            case 50:
                aVar.f2276f.f2363h = f10;
                break;
            case 51:
                aVar.f2276f.f2365j = f10;
                break;
            case 52:
                aVar.f2276f.f2366k = f10;
                break;
            case 53:
                aVar.f2276f.f2367l = f10;
                break;
            default:
                switch (i10) {
                    case 67:
                        aVar.f2274d.f2344i = f10;
                        break;
                    case 68:
                        aVar.f2273c.f2354e = f10;
                        break;
                    case 69:
                        aVar.f2275e.f2303f0 = f10;
                        break;
                    case 70:
                        aVar.f2275e.f2305g0 = f10;
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Q(a aVar, int i10, int i11) {
        if (i10 == 6) {
            aVar.f2275e.E = i11;
            return;
        }
        if (i10 == 7) {
            aVar.f2275e.F = i11;
            return;
        }
        if (i10 == 8) {
            aVar.f2275e.L = i11;
            return;
        }
        if (i10 == 27) {
            aVar.f2275e.G = i11;
            return;
        }
        if (i10 == 28) {
            aVar.f2275e.I = i11;
            return;
        }
        if (i10 == 41) {
            aVar.f2275e.X = i11;
            return;
        }
        if (i10 == 42) {
            aVar.f2275e.Y = i11;
            return;
        }
        if (i10 == 61) {
            aVar.f2275e.B = i11;
            return;
        }
        if (i10 == 62) {
            aVar.f2275e.C = i11;
            return;
        }
        if (i10 == 72) {
            aVar.f2275e.f2307h0 = i11;
            return;
        }
        if (i10 == 73) {
            aVar.f2275e.f2309i0 = i11;
            return;
        }
        if (i10 == 88) {
            aVar.f2274d.f2348m = i11;
            return;
        }
        if (i10 == 89) {
            aVar.f2274d.f2349n = i11;
            return;
        }
        switch (i10) {
            case 2:
                aVar.f2275e.K = i11;
                break;
            case 11:
                aVar.f2275e.R = i11;
                break;
            case 12:
                aVar.f2275e.S = i11;
                break;
            case 13:
                aVar.f2275e.O = i11;
                break;
            case 14:
                aVar.f2275e.Q = i11;
                break;
            case 15:
                aVar.f2275e.T = i11;
                break;
            case 16:
                aVar.f2275e.P = i11;
                break;
            case 17:
                aVar.f2275e.f2302f = i11;
                break;
            case 18:
                aVar.f2275e.f2304g = i11;
                break;
            case 31:
                aVar.f2275e.M = i11;
                break;
            case 34:
                aVar.f2275e.J = i11;
                break;
            case 38:
                aVar.f2271a = i11;
                break;
            case 64:
                aVar.f2274d.f2337b = i11;
                break;
            case 66:
                aVar.f2274d.f2341f = i11;
                break;
            case R.styleable.AppCompatTheme_listDividerAlertDialog /* 76 */:
                aVar.f2274d.f2340e = i11;
                break;
            case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
                aVar.f2273c.f2352c = i11;
                break;
            case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
                aVar.f2275e.N = i11;
                break;
            case R.styleable.AppCompatTheme_ratingBarStyleSmall /* 94 */:
                aVar.f2275e.U = i11;
                break;
            case R.styleable.AppCompatTheme_selectableItemBackground /* 97 */:
                aVar.f2275e.f2325q0 = i11;
                break;
            default:
                switch (i10) {
                    case 21:
                        aVar.f2275e.f2300e = i11;
                        break;
                    case 22:
                        aVar.f2273c.f2351b = i11;
                        break;
                    case 23:
                        aVar.f2275e.f2298d = i11;
                        break;
                    case 24:
                        aVar.f2275e.H = i11;
                        break;
                    default:
                        switch (i10) {
                            case 54:
                                aVar.f2275e.Z = i11;
                                break;
                            case 55:
                                aVar.f2275e.f2293a0 = i11;
                                break;
                            case 56:
                                aVar.f2275e.f2295b0 = i11;
                                break;
                            case 57:
                                aVar.f2275e.f2297c0 = i11;
                                break;
                            case 58:
                                aVar.f2275e.f2299d0 = i11;
                                break;
                            case 59:
                                aVar.f2275e.f2301e0 = i11;
                                break;
                            default:
                                switch (i10) {
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
                                        aVar.f2274d.f2338c = i11;
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                                        aVar.f2276f.f2364i = i11;
                                        break;
                                    case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                                        aVar.f2274d.f2346k = i11;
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
            aVar.f2275e.A = str;
            return;
        }
        if (i10 == 65) {
            aVar.f2274d.f2339d = str;
            return;
        }
        if (i10 == 74) {
            C0029b c0029b = aVar.f2275e;
            c0029b.f2315l0 = str;
            c0029b.f2313k0 = null;
        } else if (i10 == 77) {
            aVar.f2275e.f2317m0 = str;
        } else {
            if (i10 != 90) {
                return;
            }
            aVar.f2274d.f2347l = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void S(a aVar, int i10, boolean z10) {
        if (i10 == 44) {
            aVar.f2276f.f2368m = z10;
            return;
        }
        if (i10 == 75) {
            aVar.f2275e.f2323p0 = z10;
        } else if (i10 == 80) {
            aVar.f2275e.f2319n0 = z10;
        } else {
            if (i10 != 81) {
                return;
            }
            aVar.f2275e.f2321o0 = z10;
        }
    }

    public static a m(Context context, XmlPullParser xmlPullParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, androidx.constraintlayout.widget.e.f2525n3);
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? androidx.constraintlayout.widget.e.f2525n3 : androidx.constraintlayout.widget.e.f2499l);
        L(aVar, typedArrayObtainStyledAttributes, z10);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private a v(int i10) {
        if (!this.f2270h.containsKey(Integer.valueOf(i10))) {
            this.f2270h.put(Integer.valueOf(i10), new a());
        }
        return (a) this.f2270h.get(Integer.valueOf(i10));
    }

    public String[] A() {
        String[] strArr = this.f2266d;
        return (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    public int B(int i10) {
        return v(i10).f2273c.f2351b;
    }

    public int C(int i10) {
        return v(i10).f2273c.f2352c;
    }

    public int D(int i10) {
        return v(i10).f2275e.f2298d;
    }

    public void E(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    a aVarU = u(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarU.f2275e.f2292a = true;
                    }
                    this.f2270h.put(Integer.valueOf(aVarU.f2271a), aVarU);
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
                                aVarU.f2275e.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (aVarU == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarU.f2274d.b(context, Xml.asAttributeSet(xmlPullParser));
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
                                aVarU.f2273c.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (aVarU == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarU.f2276f.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                aVarU = u(context, Xml.asAttributeSet(xmlPullParser), false);
                                C0029b c0029b = aVarU.f2275e;
                                c0029b.f2292a = true;
                                c0029b.f2294b = true;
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
                                aVarU.f2275e.f2311j0 = 1;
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
                    ConstraintAttribute.i(context, xmlPullParser, aVarU.f2277g);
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
                    this.f2270h.put(Integer.valueOf(aVarU.f2271a), aVarU);
                    aVarU = null;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public boolean H(String... strArr) {
        for (String str : strArr) {
            for (String str2 : this.f2266d) {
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
            if (this.f2269g && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2270h.containsKey(Integer.valueOf(id))) {
                this.f2270h.put(Integer.valueOf(id), new a());
            }
            a aVar = (a) this.f2270h.get(Integer.valueOf(id));
            if (aVar != null) {
                if (!aVar.f2275e.f2294b) {
                    aVar.g(id, bVar);
                    if (childAt instanceof ConstraintHelper) {
                        aVar.f2275e.f2313k0 = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            aVar.f2275e.f2323p0 = barrier.getAllowsGoneWidget();
                            aVar.f2275e.f2307h0 = barrier.getType();
                            aVar.f2275e.f2309i0 = barrier.getMargin();
                        }
                    }
                    aVar.f2275e.f2294b = true;
                }
                d dVar = aVar.f2273c;
                if (!dVar.f2350a) {
                    dVar.f2351b = childAt.getVisibility();
                    aVar.f2273c.f2353d = childAt.getAlpha();
                    aVar.f2273c.f2350a = true;
                }
                e eVar = aVar.f2276f;
                if (!eVar.f2356a) {
                    eVar.f2356a = true;
                    eVar.f2357b = childAt.getRotation();
                    aVar.f2276f.f2358c = childAt.getRotationX();
                    aVar.f2276f.f2359d = childAt.getRotationY();
                    aVar.f2276f.f2360e = childAt.getScaleX();
                    aVar.f2276f.f2361f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        e eVar2 = aVar.f2276f;
                        eVar2.f2362g = pivotX;
                        eVar2.f2363h = pivotY;
                    }
                    aVar.f2276f.f2365j = childAt.getTranslationX();
                    aVar.f2276f.f2366k = childAt.getTranslationY();
                    aVar.f2276f.f2367l = childAt.getTranslationZ();
                    e eVar3 = aVar.f2276f;
                    if (eVar3.f2368m) {
                        eVar3.f2369n = childAt.getElevation();
                    }
                }
            }
        }
    }

    public void O(b bVar) {
        for (Integer num : bVar.f2270h.keySet()) {
            num.intValue();
            a aVar = (a) bVar.f2270h.get(num);
            if (!this.f2270h.containsKey(num)) {
                this.f2270h.put(num, new a());
            }
            a aVar2 = (a) this.f2270h.get(num);
            if (aVar2 != null) {
                C0029b c0029b = aVar2.f2275e;
                if (!c0029b.f2294b) {
                    c0029b.a(aVar.f2275e);
                }
                d dVar = aVar2.f2273c;
                if (!dVar.f2350a) {
                    dVar.a(aVar.f2273c);
                }
                e eVar = aVar2.f2276f;
                if (!eVar.f2356a) {
                    eVar.a(aVar.f2276f);
                }
                c cVar = aVar2.f2274d;
                if (!cVar.f2336a) {
                    cVar.a(aVar.f2274d);
                }
                for (String str : aVar.f2277g.keySet()) {
                    if (!aVar2.f2277g.containsKey(str)) {
                        aVar2.f2277g.put(str, (ConstraintAttribute) aVar.f2277g.get(str));
                    }
                }
            }
        }
    }

    public void T(boolean z10) {
        this.f2269g = z10;
    }

    public void U(int i10, int i11) {
        v(i10).f2275e.f2304g = i11;
        v(i10).f2275e.f2302f = -1;
        v(i10).f2275e.f2306h = -1.0f;
    }

    public void V(String str) {
        this.f2266d = str.split(",");
        int i10 = 0;
        while (true) {
            String[] strArr = this.f2266d;
            if (i10 >= strArr.length) {
                return;
            }
            strArr[i10] = strArr[i10].trim();
            i10++;
        }
    }

    public void W(boolean z10) {
        this.f2263a = z10;
    }

    public void g(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id = childAt.getId();
            if (!this.f2270h.containsKey(Integer.valueOf(id))) {
                androidx.constraintlayout.motion.widget.a.d(childAt);
            } else {
                if (this.f2269g && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.f2270h.containsKey(Integer.valueOf(id)) && (aVar = (a) this.f2270h.get(Integer.valueOf(id))) != null) {
                    ConstraintAttribute.j(childAt, aVar.f2277g);
                }
            }
        }
    }

    public void h(b bVar) {
        for (a aVar : bVar.f2270h.values()) {
            if (aVar.f2278h != null) {
                if (aVar.f2272b == null) {
                    aVar.f2278h.e(w(aVar.f2271a));
                } else {
                    Iterator it = this.f2270h.keySet().iterator();
                    while (it.hasNext()) {
                        a aVarW = w(((Integer) it.next()).intValue());
                        String str = aVarW.f2275e.f2317m0;
                        if (str != null && aVar.f2272b.matches(str)) {
                            aVar.f2278h.e(aVarW);
                            aVarW.f2277g.putAll((HashMap) aVar.f2277g.clone());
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
        if (this.f2270h.containsKey(Integer.valueOf(id)) && (aVar = (a) this.f2270h.get(Integer.valueOf(id))) != null && (constraintWidget instanceof y.b)) {
            constraintHelper.loadParameters(aVar, (y.b) constraintWidget, bVar, sparseArray);
        }
    }

    void k(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f2270h.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id = childAt.getId();
            if (!this.f2270h.containsKey(Integer.valueOf(id))) {
                androidx.constraintlayout.motion.widget.a.d(childAt);
            } else {
                if (this.f2269g && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && this.f2270h.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    a aVar = (a) this.f2270h.get(Integer.valueOf(id));
                    if (aVar != null) {
                        if (childAt instanceof Barrier) {
                            aVar.f2275e.f2311j0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(aVar.f2275e.f2307h0);
                            barrier.setMargin(aVar.f2275e.f2309i0);
                            barrier.setAllowsGoneWidget(aVar.f2275e.f2323p0);
                            C0029b c0029b = aVar.f2275e;
                            int[] iArr = c0029b.f2313k0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = c0029b.f2315l0;
                                if (str != null) {
                                    c0029b.f2313k0 = t(barrier, str);
                                    barrier.setReferencedIds(aVar.f2275e.f2313k0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar.c();
                        aVar.e(bVar);
                        if (z10) {
                            ConstraintAttribute.j(childAt, aVar.f2277g);
                        }
                        childAt.setLayoutParams(bVar);
                        d dVar = aVar.f2273c;
                        if (dVar.f2352c == 0) {
                            childAt.setVisibility(dVar.f2351b);
                        }
                        childAt.setAlpha(aVar.f2273c.f2353d);
                        childAt.setRotation(aVar.f2276f.f2357b);
                        childAt.setRotationX(aVar.f2276f.f2358c);
                        childAt.setRotationY(aVar.f2276f.f2359d);
                        childAt.setScaleX(aVar.f2276f.f2360e);
                        childAt.setScaleY(aVar.f2276f.f2361f);
                        e eVar = aVar.f2276f;
                        if (eVar.f2364i != -1) {
                            View viewFindViewById = ((View) childAt.getParent()).findViewById(aVar.f2276f.f2364i);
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
                            if (!Float.isNaN(eVar.f2362g)) {
                                childAt.setPivotX(aVar.f2276f.f2362g);
                            }
                            if (!Float.isNaN(aVar.f2276f.f2363h)) {
                                childAt.setPivotY(aVar.f2276f.f2363h);
                            }
                        }
                        childAt.setTranslationX(aVar.f2276f.f2365j);
                        childAt.setTranslationY(aVar.f2276f.f2366k);
                        childAt.setTranslationZ(aVar.f2276f.f2367l);
                        e eVar2 = aVar.f2276f;
                        if (eVar2.f2368m) {
                            childAt.setElevation(eVar2.f2369n);
                        }
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = (a) this.f2270h.get(num);
            if (aVar2 != null) {
                if (aVar2.f2275e.f2311j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    C0029b c0029b2 = aVar2.f2275e;
                    int[] iArr2 = c0029b2.f2313k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = c0029b2.f2315l0;
                        if (str2 != null) {
                            c0029b2.f2313k0 = t(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f2275e.f2313k0);
                        }
                    }
                    barrier2.setType(aVar2.f2275e.f2307h0);
                    barrier2.setMargin(aVar2.f2275e.f2309i0);
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.validateParams();
                    aVar2.e(bVarGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, bVarGenerateDefaultLayoutParams);
                }
                if (aVar2.f2275e.f2292a) {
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
        if (!this.f2270h.containsKey(Integer.valueOf(i10)) || (aVar = (a) this.f2270h.get(Integer.valueOf(i10))) == null) {
            return;
        }
        aVar.e(bVar);
    }

    public void n(int i10, int i11) {
        a aVar;
        if (!this.f2270h.containsKey(Integer.valueOf(i10)) || (aVar = (a) this.f2270h.get(Integer.valueOf(i10))) == null) {
            return;
        }
        switch (i11) {
            case 1:
                C0029b c0029b = aVar.f2275e;
                c0029b.f2312k = -1;
                c0029b.f2310j = -1;
                c0029b.H = -1;
                c0029b.O = RecyclerView.UNDEFINED_DURATION;
                return;
            case 2:
                C0029b c0029b2 = aVar.f2275e;
                c0029b2.f2316m = -1;
                c0029b2.f2314l = -1;
                c0029b2.I = -1;
                c0029b2.Q = RecyclerView.UNDEFINED_DURATION;
                return;
            case 3:
                C0029b c0029b3 = aVar.f2275e;
                c0029b3.f2320o = -1;
                c0029b3.f2318n = -1;
                c0029b3.J = 0;
                c0029b3.P = RecyclerView.UNDEFINED_DURATION;
                return;
            case 4:
                C0029b c0029b4 = aVar.f2275e;
                c0029b4.f2322p = -1;
                c0029b4.f2324q = -1;
                c0029b4.K = 0;
                c0029b4.R = RecyclerView.UNDEFINED_DURATION;
                return;
            case 5:
                C0029b c0029b5 = aVar.f2275e;
                c0029b5.f2326r = -1;
                c0029b5.f2327s = -1;
                c0029b5.f2328t = -1;
                c0029b5.N = 0;
                c0029b5.U = RecyclerView.UNDEFINED_DURATION;
                return;
            case 6:
                C0029b c0029b6 = aVar.f2275e;
                c0029b6.f2329u = -1;
                c0029b6.f2330v = -1;
                c0029b6.M = 0;
                c0029b6.T = RecyclerView.UNDEFINED_DURATION;
                return;
            case 7:
                C0029b c0029b7 = aVar.f2275e;
                c0029b7.f2331w = -1;
                c0029b7.f2332x = -1;
                c0029b7.L = 0;
                c0029b7.S = RecyclerView.UNDEFINED_DURATION;
                return;
            case 8:
                C0029b c0029b8 = aVar.f2275e;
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
        this.f2270h.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f2269g && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2270h.containsKey(Integer.valueOf(id))) {
                this.f2270h.put(Integer.valueOf(id), new a());
            }
            a aVar = (a) this.f2270h.get(Integer.valueOf(id));
            if (aVar != null) {
                aVar.f2277g = ConstraintAttribute.b(this.f2268f, childAt);
                aVar.g(id, bVar);
                aVar.f2273c.f2351b = childAt.getVisibility();
                aVar.f2273c.f2353d = childAt.getAlpha();
                aVar.f2276f.f2357b = childAt.getRotation();
                aVar.f2276f.f2358c = childAt.getRotationX();
                aVar.f2276f.f2359d = childAt.getRotationY();
                aVar.f2276f.f2360e = childAt.getScaleX();
                aVar.f2276f.f2361f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f2276f;
                    eVar.f2362g = pivotX;
                    eVar.f2363h = pivotY;
                }
                aVar.f2276f.f2365j = childAt.getTranslationX();
                aVar.f2276f.f2366k = childAt.getTranslationY();
                aVar.f2276f.f2367l = childAt.getTranslationZ();
                e eVar2 = aVar.f2276f;
                if (eVar2.f2368m) {
                    eVar2.f2369n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f2275e.f2323p0 = barrier.getAllowsGoneWidget();
                    aVar.f2275e.f2313k0 = barrier.getReferencedIds();
                    aVar.f2275e.f2307h0 = barrier.getType();
                    aVar.f2275e.f2309i0 = barrier.getMargin();
                }
            }
        }
    }

    public void q(b bVar) {
        this.f2270h.clear();
        for (Integer num : bVar.f2270h.keySet()) {
            a aVar = (a) bVar.f2270h.get(num);
            if (aVar != null) {
                this.f2270h.put(num, aVar.clone());
            }
        }
    }

    public void r(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f2270h.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraints.getChildAt(i10);
            Constraints.a aVar = (Constraints.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f2269g && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2270h.containsKey(Integer.valueOf(id))) {
                this.f2270h.put(Integer.valueOf(id), new a());
            }
            a aVar2 = (a) this.f2270h.get(Integer.valueOf(id));
            if (aVar2 != null) {
                if (childAt instanceof ConstraintHelper) {
                    aVar2.i((ConstraintHelper) childAt, id, aVar);
                }
                aVar2.h(id, aVar);
            }
        }
    }

    public void s(int i10, int i11, int i12, float f10) {
        C0029b c0029b = v(i10).f2275e;
        c0029b.B = i11;
        c0029b.C = i12;
        c0029b.D = f10;
    }

    public a w(int i10) {
        if (this.f2270h.containsKey(Integer.valueOf(i10))) {
            return (a) this.f2270h.get(Integer.valueOf(i10));
        }
        return null;
    }

    public int x(int i10) {
        return v(i10).f2275e.f2300e;
    }

    public int[] y() {
        Integer[] numArr = (Integer[]) this.f2270h.keySet().toArray(new Integer[0]);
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

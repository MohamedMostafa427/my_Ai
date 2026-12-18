package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class m {
    private HashMap B;
    private HashMap C;
    private HashMap D;
    private k[] E;
    private int F;
    private int G;
    private View H;
    private int I;
    private float J;
    private Interpolator K;
    private boolean L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    View f1976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1977c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f1979e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private w.b[] f1985k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private w.b f1986l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f1990p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f1991q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int[] f1992r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private double[] f1993s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private double[] f1994t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String[] f1995u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int[] f1996v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Rect f1975a = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f1978d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1980f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private o f1981g = new o();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private o f1982h = new o();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l f1983i = new l();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private l f1984j = new l();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f1987m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f1988n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f1989o = 1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1997w = 4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float[] f1998x = new float[4];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ArrayList f1999y = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float[] f2000z = new float[1];
    private ArrayList A = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w.c f2001a;

        a(w.c cVar) {
            this.f2001a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) this.f2001a.a(f10);
        }
    }

    m(View view) {
        int i10 = d.f1852f;
        this.F = i10;
        this.G = i10;
        this.H = null;
        this.I = i10;
        this.J = Float.NaN;
        this.K = null;
        this.L = false;
        H(view);
    }

    private float g(float f10, float[] fArr) {
        float f11 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f12 = this.f1989o;
            if (f12 != 1.0d) {
                float f13 = this.f1988n;
                if (f10 < f13) {
                    f10 = 0.0f;
                }
                if (f10 > f13 && f10 < 1.0d) {
                    f10 = Math.min((f10 - f13) * f12, 1.0f);
                }
            }
        }
        w.c cVar = this.f1981g.f2003a;
        ArrayList arrayList = this.f1999y;
        int size = arrayList.size();
        float f14 = Float.NaN;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            o oVar = (o) obj;
            w.c cVar2 = oVar.f2003a;
            if (cVar2 != null) {
                float f15 = oVar.f2005e;
                if (f15 < f10) {
                    cVar = cVar2;
                    f11 = f15;
                } else if (Float.isNaN(f14)) {
                    f14 = oVar.f2005e;
                }
            }
        }
        if (cVar != null) {
            float f16 = (Float.isNaN(f14) ? 1.0f : f14) - f11;
            double d10 = (f10 - f11) / f16;
            f10 = (((float) cVar.a(d10)) * f16) + f11;
            if (fArr != null) {
                fArr[0] = (float) cVar.b(d10);
            }
        }
        return f10;
    }

    private static Interpolator p(Context context, int i10, String str, int i11) {
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(context, i11);
        }
        if (i10 == -1) {
            return new a(w.c.c(str));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    private float s() {
        float[] fArr = new float[2];
        float f10 = 1.0f / 99;
        double d10 = 0.0d;
        double d11 = 0.0d;
        int i10 = 0;
        float fHypot = 0.0f;
        while (i10 < 100) {
            float f11 = i10 * f10;
            double dA = f11;
            w.c cVar = this.f1981g.f2003a;
            ArrayList arrayList = this.f1999y;
            int size = arrayList.size();
            float f12 = Float.NaN;
            int i11 = 0;
            float f13 = 0.0f;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                o oVar = (o) obj;
                float f14 = f10;
                w.c cVar2 = oVar.f2003a;
                if (cVar2 != null) {
                    float f15 = oVar.f2005e;
                    if (f15 < f11) {
                        f13 = f15;
                        cVar = cVar2;
                    } else if (Float.isNaN(f12)) {
                        f12 = oVar.f2005e;
                    }
                }
                f10 = f14;
            }
            float f16 = f10;
            if (cVar != null) {
                if (Float.isNaN(f12)) {
                    f12 = 1.0f;
                }
                float f17 = f12 - f13;
                dA = (((float) cVar.a((f11 - f13) / f17)) * f17) + f13;
            }
            double d12 = dA;
            this.f1985k[0].d(d12, this.f1993s);
            int i12 = i10;
            this.f1981g.h(d12, this.f1992r, this.f1993s, fArr, 0);
            if (i12 > 0) {
                fHypot += (float) Math.hypot(d11 - ((double) fArr[1]), d10 - ((double) fArr[0]));
            }
            d10 = fArr[0];
            d11 = fArr[1];
            i10 = i12 + 1;
            f10 = f16;
        }
        return fHypot;
    }

    private void w(o oVar) {
        int iBinarySearch = Collections.binarySearch(this.f1999y, oVar);
        if (iBinarySearch == 0) {
            float f10 = oVar.f2006h;
        }
        this.f1999y.add((-iBinarySearch) - 1, oVar);
    }

    private void y(o oVar) {
        oVar.t((int) this.f1976b.getX(), (int) this.f1976b.getY(), this.f1976b.getWidth(), this.f1976b.getHeight());
    }

    void A(Rect rect, Rect rect2, int i10, int i11, int i12) {
        if (i10 == 1) {
            int i13 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i12 - ((i13 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i10 == 2) {
            int i14 = rect.left + rect.right;
            rect2.left = i11 - (((rect.top + rect.bottom) + rect.width()) / 2);
            rect2.top = (i14 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i10 == 3) {
            int i15 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i15 / 2);
            rect2.top = i12 - ((i15 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i10 != 4) {
            return;
        }
        int i16 = rect.left + rect.right;
        rect2.left = i11 - (((rect.bottom + rect.top) + rect.width()) / 2);
        rect2.top = (i16 - rect.height()) / 2;
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }

    void B(View view) {
        o oVar = this.f1981g;
        oVar.f2005e = 0.0f;
        oVar.f2006h = 0.0f;
        this.L = true;
        oVar.t(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f1982h.t(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f1983i.l(view);
        this.f1984j.l(view);
    }

    void C(Rect rect, androidx.constraintlayout.widget.b bVar, int i10, int i11) {
        m mVar;
        int i12 = bVar.f2262e;
        if (i12 != 0) {
            mVar = this;
            mVar.A(rect, this.f1975a, i12, i10, i11);
            rect = mVar.f1975a;
        } else {
            mVar = this;
        }
        o oVar = mVar.f1982h;
        oVar.f2005e = 1.0f;
        oVar.f2006h = 1.0f;
        y(oVar);
        mVar.f1982h.t(rect.left, rect.top, rect.width(), rect.height());
        mVar.f1982h.a(bVar.z(mVar.f1977c));
        mVar.f1984j.k(rect, bVar, i12, mVar.f1977c);
    }

    public void D(int i10) {
        this.F = i10;
    }

    void E(View view) {
        o oVar = this.f1981g;
        oVar.f2005e = 0.0f;
        oVar.f2006h = 0.0f;
        oVar.t(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f1983i.l(view);
    }

    public void F(a0.e eVar, View view, int i10, int i11, int i12) {
        o oVar = this.f1981g;
        oVar.f2005e = 0.0f;
        oVar.f2006h = 0.0f;
        Rect rect = new Rect();
        if (i10 == 1) {
            int i13 = eVar.f90b + eVar.f92d;
            rect.left = ((eVar.f91c + eVar.f93e) - eVar.c()) / 2;
            rect.top = i11 - ((i13 + eVar.b()) / 2);
            rect.right = rect.left + eVar.c();
            rect.bottom = rect.top + eVar.b();
        } else if (i10 == 2) {
            int i14 = eVar.f90b + eVar.f92d;
            rect.left = i12 - (((eVar.f91c + eVar.f93e) + eVar.c()) / 2);
            rect.top = (i14 - eVar.b()) / 2;
            rect.right = rect.left + eVar.c();
            rect.bottom = rect.top + eVar.b();
        }
        this.f1981g.t(rect.left, rect.top, rect.width(), rect.height());
        this.f1983i.j(rect, view, i10, eVar.f89a);
    }

    void G(Rect rect, androidx.constraintlayout.widget.b bVar, int i10, int i11) {
        m mVar;
        Rect rect2;
        int i12 = bVar.f2262e;
        if (i12 != 0) {
            mVar = this;
            rect2 = rect;
            mVar.A(rect2, this.f1975a, i12, i10, i11);
        } else {
            mVar = this;
            rect2 = rect;
        }
        o oVar = mVar.f1981g;
        oVar.f2005e = 0.0f;
        oVar.f2006h = 0.0f;
        y(oVar);
        mVar.f1981g.t(rect2.left, rect2.top, rect2.width(), rect2.height());
        androidx.constraintlayout.widget.b.a aVarZ = bVar.z(mVar.f1977c);
        mVar.f1981g.a(aVarZ);
        mVar.f1987m = aVarZ.f2269d.f2337g;
        mVar.f1983i.k(rect2, bVar, i12, mVar.f1977c);
        mVar.G = aVarZ.f2271f.f2359i;
        androidx.constraintlayout.widget.b.c cVar = aVarZ.f2269d;
        mVar.I = cVar.f2341k;
        mVar.J = cVar.f2340j;
        Context context = mVar.f1976b.getContext();
        androidx.constraintlayout.widget.b.c cVar2 = aVarZ.f2269d;
        mVar.K = p(context, cVar2.f2343m, cVar2.f2342l, cVar2.f2344n);
    }

    public void H(View view) {
        this.f1976b = view;
        this.f1977c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            this.f1979e = ((ConstraintLayout.b) layoutParams).a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void I(int i10, int i11, float f10, long j10) {
        ArrayList arrayList;
        int i12;
        String[] strArr;
        int i13;
        ConstraintAttribute constraintAttribute;
        a0.f fVarH;
        ConstraintAttribute constraintAttribute2;
        Integer num;
        int i14;
        a0.d dVarG;
        ConstraintAttribute constraintAttribute3;
        new HashSet();
        HashSet<String> hashSet = new HashSet();
        HashSet<String> hashSet2 = new HashSet();
        HashSet<String> hashSet3 = new HashSet();
        HashMap map = new HashMap();
        int i15 = this.F;
        if (i15 != d.f1852f) {
            this.f1981g.f2013o = i15;
        }
        this.f1983i.h(this.f1984j, hashSet2);
        ArrayList arrayList2 = this.A;
        int i16 = 0;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i17 = 0;
            arrayList = null;
            while (i17 < size) {
                Object obj = arrayList2.get(i17);
                i17++;
                d dVar = (d) obj;
                if (dVar instanceof h) {
                    h hVar = (h) dVar;
                    w(new o(i10, i11, hVar, this.f1981g, this.f1982h));
                    int i18 = hVar.f1912g;
                    if (i18 != d.f1852f) {
                        this.f1980f = i18;
                    }
                } else if (dVar instanceof f) {
                    dVar.d(hashSet3);
                } else if (dVar instanceof j) {
                    dVar.d(hashSet);
                } else if (dVar instanceof k) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((k) dVar);
                } else {
                    dVar.h(map);
                    dVar.d(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.E = (k[]) arrayList.toArray(new k[0]);
        }
        int i19 = 1;
        if (hashSet2.isEmpty()) {
            i12 = 1;
        } else {
            this.C = new HashMap();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[i19];
                    ArrayList arrayList3 = this.A;
                    int size2 = arrayList3.size();
                    int i20 = i16;
                    while (i20 < size2) {
                        Object obj2 = arrayList3.get(i20);
                        i20++;
                        int i21 = i19;
                        d dVar2 = (d) obj2;
                        HashMap map2 = dVar2.f1857e;
                        if (map2 != null && (constraintAttribute3 = (ConstraintAttribute) map2.get(str2)) != null) {
                            sparseArray.append(dVar2.f1853a, constraintAttribute3);
                        }
                        i19 = i21;
                    }
                    i14 = i19;
                    dVarG = a0.d.f(str, sparseArray);
                } else {
                    i14 = i19;
                    dVarG = a0.d.g(str);
                }
                if (dVarG != null) {
                    dVarG.d(str);
                    this.C.put(str, dVarG);
                }
                i19 = i14;
                i16 = 0;
            }
            i12 = i19;
            ArrayList arrayList4 = this.A;
            if (arrayList4 != null) {
                int size3 = arrayList4.size();
                int i22 = 0;
                while (i22 < size3) {
                    Object obj3 = arrayList4.get(i22);
                    i22++;
                    d dVar3 = (d) obj3;
                    if (dVar3 instanceof e) {
                        dVar3.a(this.C);
                    }
                }
            }
            this.f1983i.a(this.C, 0);
            this.f1984j.a(this.C, 100);
            for (String str3 : this.C.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = (Integer) map.get(str3)) == null) ? 0 : num.intValue();
                w.j jVar = (w.j) this.C.get(str3);
                if (jVar != null) {
                    jVar.e(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.B == null) {
                this.B = new HashMap();
            }
            for (String str4 : hashSet) {
                if (!this.B.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[i12];
                        ArrayList arrayList5 = this.A;
                        int size4 = arrayList5.size();
                        int i23 = 0;
                        while (i23 < size4) {
                            Object obj4 = arrayList5.get(i23);
                            i23++;
                            d dVar4 = (d) obj4;
                            HashMap map3 = dVar4.f1857e;
                            if (map3 != null && (constraintAttribute2 = (ConstraintAttribute) map3.get(str5)) != null) {
                                sparseArray2.append(dVar4.f1853a, constraintAttribute2);
                            }
                        }
                        fVarH = a0.f.g(str4, sparseArray2);
                    } else {
                        fVarH = a0.f.h(str4, j10);
                    }
                    if (fVarH != null) {
                        fVarH.d(str4);
                        this.B.put(str4, fVarH);
                    }
                }
            }
            ArrayList arrayList6 = this.A;
            if (arrayList6 != null) {
                int size5 = arrayList6.size();
                int i24 = 0;
                while (i24 < size5) {
                    Object obj5 = arrayList6.get(i24);
                    i24++;
                    d dVar5 = (d) obj5;
                    if (dVar5 instanceof j) {
                        ((j) dVar5).U(this.B);
                    }
                }
            }
            for (String str6 : this.B.keySet()) {
                ((a0.f) this.B.get(str6)).e(map.containsKey(str6) ? ((Integer) map.get(str6)).intValue() : 0);
            }
        }
        int size6 = this.f1999y.size();
        int i25 = size6 + 2;
        o[] oVarArr = new o[i25];
        oVarArr[0] = this.f1981g;
        oVarArr[size6 + 1] = this.f1982h;
        if (this.f1999y.size() > 0 && this.f1980f == -1) {
            this.f1980f = 0;
        }
        ArrayList arrayList7 = this.f1999y;
        int size7 = arrayList7.size();
        int i26 = i12;
        int i27 = 0;
        while (i27 < size7) {
            Object obj6 = arrayList7.get(i27);
            i27++;
            oVarArr[i26] = (o) obj6;
            i26++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.f1982h.f2017s.keySet()) {
            if (this.f1981g.f2017s.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f1995u = strArr2;
        this.f1996v = new int[strArr2.length];
        int i28 = 0;
        while (true) {
            strArr = this.f1995u;
            if (i28 >= strArr.length) {
                break;
            }
            String str8 = strArr[i28];
            this.f1996v[i28] = 0;
            for (int i29 = 0; i29 < i25; i29++) {
                if (oVarArr[i29].f2017s.containsKey(str8) && (constraintAttribute = (ConstraintAttribute) oVarArr[i29].f2017s.get(str8)) != null) {
                    int[] iArr = this.f1996v;
                    iArr[i28] = iArr[i28] + constraintAttribute.h();
                    break;
                }
            }
            i28++;
        }
        boolean z10 = oVarArr[0].f2013o != d.f1852f ? i12 : 0;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i30 = i12; i30 < i25; i30++) {
            oVarArr[i30].d(oVarArr[i30 - 1], zArr, this.f1995u, z10);
        }
        int i31 = 0;
        for (int i32 = i12; i32 < length; i32++) {
            if (zArr[i32]) {
                i31++;
            }
        }
        this.f1992r = new int[i31];
        int i33 = 2;
        int iMax = Math.max(2, i31);
        this.f1993s = new double[iMax];
        this.f1994t = new double[iMax];
        int i34 = 0;
        for (int i35 = i12; i35 < length; i35++) {
            if (zArr[i35]) {
                this.f1992r[i34] = i35;
                i34++;
            }
        }
        int[] iArr2 = new int[2];
        iArr2[i12] = this.f1992r.length;
        iArr2[0] = i25;
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
        double[] dArr2 = new double[i25];
        for (int i36 = 0; i36 < i25; i36++) {
            oVarArr[i36].g(dArr[i36], this.f1992r);
            dArr2[i36] = oVarArr[i36].f2005e;
        }
        int i37 = 0;
        while (true) {
            int[] iArr3 = this.f1992r;
            if (i37 >= iArr3.length) {
                break;
            }
            if (iArr3[i37] < o.f2002x.length) {
                String str9 = o.f2002x[this.f1992r[i37]] + " [";
                for (int i38 = 0; i38 < i25; i38++) {
                    str9 = str9 + dArr[i38][i37];
                }
            }
            i37++;
        }
        this.f1985k = new w.b[this.f1995u.length + 1];
        int i39 = 0;
        while (true) {
            String[] strArr3 = this.f1995u;
            if (i39 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i39];
            int i40 = 0;
            int i41 = 0;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i40 < i25) {
                if (oVarArr[i40].m(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i25];
                        int[] iArr4 = new int[i33];
                        iArr4[i12] = oVarArr[i40].k(str10);
                        i13 = 0;
                        iArr4[0] = i25;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) cls, iArr4);
                    } else {
                        i13 = 0;
                    }
                    o oVar = oVarArr[i40];
                    dArr3[i41] = oVar.f2005e;
                    oVar.j(str10, dArr4[i41], i13);
                    i41++;
                }
                i40++;
                i39 = i39;
                i33 = 2;
            }
            int i42 = i39 + 1;
            this.f1985k[i42] = w.b.a(this.f1980f, Arrays.copyOf(dArr3, i41), (double[][]) Arrays.copyOf(dArr4, i41));
            i39 = i42;
            i33 = 2;
        }
        int i43 = 0;
        this.f1985k[0] = w.b.a(this.f1980f, dArr2, dArr);
        if (oVarArr[0].f2013o != d.f1852f) {
            int[] iArr5 = new int[i25];
            double[] dArr5 = new double[i25];
            int[] iArr6 = new int[2];
            iArr6[i12] = 2;
            iArr6[0] = i25;
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) cls, iArr6);
            for (int i44 = 0; i44 < i25; i44++) {
                o oVar2 = oVarArr[i44];
                iArr5[i44] = oVar2.f2013o;
                dArr5[i44] = oVar2.f2005e;
                double[] dArr7 = dArr6[i44];
                dArr7[0] = oVar2.f2007i;
                dArr7[i12] = oVar2.f2008j;
            }
            i43 = 0;
            this.f1986l = w.b.b(iArr5, dArr5, dArr6);
        }
        this.D = new HashMap();
        if (this.A != null) {
            float fS = Float.NaN;
            for (String str11 : hashSet3) {
                a0.c cVarI = a0.c.i(str11);
                if (cVarI != null) {
                    if (cVarI.h() && Float.isNaN(fS)) {
                        fS = s();
                    }
                    cVarI.f(str11);
                    this.D.put(str11, cVarI);
                }
            }
            ArrayList arrayList8 = this.A;
            int size8 = arrayList8.size();
            int i45 = i43;
            while (i45 < size8) {
                Object obj7 = arrayList8.get(i45);
                i45++;
                d dVar6 = (d) obj7;
                if (dVar6 instanceof f) {
                    ((f) dVar6).Y(this.D);
                }
            }
            Iterator it = this.D.values().iterator();
            while (it.hasNext()) {
                ((a0.c) it.next()).g(fS);
            }
        }
    }

    public void J(m mVar) {
        this.f1981g.w(mVar, mVar.f1981g);
        this.f1982h.w(mVar, mVar.f1982h);
    }

    public void a(d dVar) {
        this.A.add(dVar);
    }

    void b(ArrayList arrayList) {
        this.A.addAll(arrayList);
    }

    int c(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrH = this.f1985k[0].h();
        if (iArr != null) {
            ArrayList arrayList = this.f1999y;
            int size = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                iArr[i10] = ((o) obj).f2018t;
                i10++;
            }
        }
        int i12 = 0;
        for (int i13 = 0; i13 < dArrH.length; i13++) {
            this.f1985k[0].d(dArrH[i13], this.f1993s);
            this.f1981g.h(dArrH[i13], this.f1992r, this.f1993s, fArr, i12);
            i12 += 2;
        }
        return i12 / 2;
    }

    void d(float[] fArr, int i10) {
        int i11 = i10;
        float f10 = 1.0f;
        float f11 = 1.0f / (i11 - 1);
        HashMap map = this.C;
        w.j jVar = map == null ? null : (w.j) map.get("translationX");
        HashMap map2 = this.C;
        w.j jVar2 = map2 == null ? null : (w.j) map2.get("translationY");
        HashMap map3 = this.D;
        a0.c cVar = map3 == null ? null : (a0.c) map3.get("translationX");
        HashMap map4 = this.D;
        a0.c cVar2 = map4 != null ? (a0.c) map4.get("translationY") : null;
        int i12 = 0;
        while (i12 < i11) {
            float fMin = i12 * f11;
            float f12 = this.f1989o;
            float f13 = 0.0f;
            if (f12 != f10) {
                float f14 = this.f1988n;
                if (fMin < f14) {
                    fMin = 0.0f;
                }
                if (fMin > f14 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f14) * f12, f10);
                }
            }
            double dA = fMin;
            w.c cVar3 = this.f1981g.f2003a;
            ArrayList arrayList = this.f1999y;
            int size = arrayList.size();
            float f15 = Float.NaN;
            int i13 = 0;
            while (i13 < size) {
                Object obj = arrayList.get(i13);
                i13++;
                o oVar = (o) obj;
                float f16 = f11;
                w.c cVar4 = oVar.f2003a;
                if (cVar4 != null) {
                    float f17 = oVar.f2005e;
                    if (f17 < fMin) {
                        f13 = f17;
                        cVar3 = cVar4;
                    } else if (Float.isNaN(f15)) {
                        f15 = oVar.f2005e;
                    }
                }
                f11 = f16;
            }
            float f18 = f11;
            if (cVar3 != null) {
                if (Float.isNaN(f15)) {
                    f15 = 1.0f;
                }
                float f19 = f15 - f13;
                dA = (((float) cVar3.a((fMin - f13) / f19)) * f19) + f13;
            }
            this.f1985k[0].d(dA, this.f1993s);
            w.b bVar = this.f1986l;
            if (bVar != null) {
                double[] dArr = this.f1993s;
                if (dArr.length > 0) {
                    bVar.d(dA, dArr);
                }
            }
            int i14 = i12 * 2;
            this.f1981g.h(dA, this.f1992r, this.f1993s, fArr, i14);
            if (cVar != null) {
                fArr[i14] = fArr[i14] + cVar.a(fMin);
            } else if (jVar != null) {
                fArr[i14] = fArr[i14] + jVar.a(fMin);
            }
            if (cVar2 != null) {
                int i15 = i14 + 1;
                fArr[i15] = fArr[i15] + cVar2.a(fMin);
            } else if (jVar2 != null) {
                int i16 = i14 + 1;
                fArr[i16] = fArr[i16] + jVar2.a(fMin);
            }
            i12++;
            i11 = i10;
            f11 = f18;
            f10 = 1.0f;
        }
    }

    void e(float f10, float[] fArr, int i10) {
        this.f1985k[0].d(g(f10, null), this.f1993s);
        this.f1981g.l(this.f1992r, this.f1993s, fArr, i10);
    }

    void f(boolean z10) {
        if (!"button".equals(androidx.constraintlayout.motion.widget.a.d(this.f1976b)) || this.E == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            k[] kVarArr = this.E;
            if (i10 >= kVarArr.length) {
                return;
            }
            kVarArr[i10].y(z10 ? -100.0f : 100.0f, this.f1976b);
            i10++;
        }
    }

    public int h() {
        return this.f1981g.f2014p;
    }

    public void i(double d10, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f1985k[0].d(d10, dArr);
        this.f1985k[0].g(d10, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f1981g.i(d10, this.f1992r, dArr, fArr, dArr2, fArr2);
    }

    public float j() {
        return this.f1990p;
    }

    public float k() {
        return this.f1991q;
    }

    void l(float f10, float f11, float f12, float[] fArr) {
        double[] dArr;
        float fG = g(f10, this.f2000z);
        w.b[] bVarArr = this.f1985k;
        int i10 = 0;
        if (bVarArr == null) {
            o oVar = this.f1982h;
            float f13 = oVar.f2007i;
            o oVar2 = this.f1981g;
            float f14 = f13 - oVar2.f2007i;
            float f15 = oVar.f2008j - oVar2.f2008j;
            float f16 = (oVar.f2009k - oVar2.f2009k) + f14;
            float f17 = (oVar.f2010l - oVar2.f2010l) + f15;
            fArr[0] = (f14 * (1.0f - f11)) + (f16 * f11);
            fArr[1] = (f15 * (1.0f - f12)) + (f17 * f12);
            return;
        }
        double d10 = fG;
        bVarArr[0].g(d10, this.f1994t);
        this.f1985k[0].d(d10, this.f1993s);
        float f18 = this.f2000z[0];
        while (true) {
            dArr = this.f1994t;
            if (i10 >= dArr.length) {
                break;
            }
            dArr[i10] = dArr[i10] * ((double) f18);
            i10++;
        }
        w.b bVar = this.f1986l;
        if (bVar == null) {
            this.f1981g.u(f11, f12, fArr, this.f1992r, dArr, this.f1993s);
            return;
        }
        double[] dArr2 = this.f1993s;
        if (dArr2.length > 0) {
            bVar.d(d10, dArr2);
            this.f1986l.g(d10, this.f1994t);
            this.f1981g.u(f11, f12, fArr, this.f1992r, this.f1994t, this.f1993s);
        }
    }

    public int m() {
        int iMax = this.f1981g.f2004c;
        ArrayList arrayList = this.f1999y;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            iMax = Math.max(iMax, ((o) obj).f2004c);
        }
        return Math.max(iMax, this.f1982h.f2004c);
    }

    public float n() {
        return this.f1982h.f2007i;
    }

    public float o() {
        return this.f1982h.f2008j;
    }

    o q(int i10) {
        return (o) this.f1999y.get(i10);
    }

    void r(float f10, int i10, int i11, float f11, float f12, float[] fArr) {
        float fG = g(f10, this.f2000z);
        HashMap map = this.C;
        w.j jVar = map == null ? null : (w.j) map.get("translationX");
        HashMap map2 = this.C;
        w.j jVar2 = map2 == null ? null : (w.j) map2.get("translationY");
        HashMap map3 = this.C;
        w.j jVar3 = map3 == null ? null : (w.j) map3.get("rotation");
        HashMap map4 = this.C;
        w.j jVar4 = map4 == null ? null : (w.j) map4.get("scaleX");
        HashMap map5 = this.C;
        w.j jVar5 = map5 == null ? null : (w.j) map5.get("scaleY");
        HashMap map6 = this.D;
        a0.c cVar = map6 == null ? null : (a0.c) map6.get("translationX");
        HashMap map7 = this.D;
        a0.c cVar2 = map7 == null ? null : (a0.c) map7.get("translationY");
        HashMap map8 = this.D;
        a0.c cVar3 = map8 == null ? null : (a0.c) map8.get("rotation");
        HashMap map9 = this.D;
        a0.c cVar4 = map9 == null ? null : (a0.c) map9.get("scaleX");
        HashMap map10 = this.D;
        a0.c cVar5 = map10 != null ? (a0.c) map10.get("scaleY") : null;
        w.p pVar = new w.p();
        pVar.b();
        pVar.d(jVar3, fG);
        pVar.h(jVar, jVar2, fG);
        pVar.f(jVar4, jVar5, fG);
        pVar.c(cVar3, fG);
        pVar.g(cVar, cVar2, fG);
        pVar.e(cVar4, cVar5, fG);
        w.b bVar = this.f1986l;
        if (bVar != null) {
            double[] dArr = this.f1993s;
            if (dArr.length > 0) {
                double d10 = fG;
                bVar.d(d10, dArr);
                this.f1986l.g(d10, this.f1994t);
                this.f1981g.u(f11, f12, fArr, this.f1992r, this.f1994t, this.f1993s);
            }
            pVar.a(f11, f12, i10, i11, fArr);
            return;
        }
        int i12 = 0;
        if (this.f1985k == null) {
            o oVar = this.f1982h;
            float f13 = oVar.f2007i;
            o oVar2 = this.f1981g;
            float f14 = f13 - oVar2.f2007i;
            float f15 = oVar.f2008j - oVar2.f2008j;
            float f16 = (oVar.f2009k - oVar2.f2009k) + f14;
            float f17 = f15 + (oVar.f2010l - oVar2.f2010l);
            fArr[0] = (f14 * (1.0f - f11)) + (f16 * f11);
            fArr[1] = (f15 * (1.0f - f12)) + (f17 * f12);
            pVar.b();
            pVar.d(jVar3, fG);
            pVar.h(jVar, jVar2, fG);
            pVar.f(jVar4, jVar5, fG);
            pVar.c(cVar3, fG);
            pVar.g(cVar, cVar2, fG);
            pVar.e(cVar4, cVar5, fG);
            pVar.a(f11, f12, i10, i11, fArr);
            return;
        }
        double dG = g(fG, this.f2000z);
        this.f1985k[0].g(dG, this.f1994t);
        this.f1985k[0].d(dG, this.f1993s);
        float f18 = this.f2000z[0];
        while (true) {
            double[] dArr2 = this.f1994t;
            if (i12 >= dArr2.length) {
                this.f1981g.u(f11, f12, fArr, this.f1992r, dArr2, this.f1993s);
                pVar.a(f11, f12, i10, i11, fArr);
                return;
            } else {
                dArr2[i12] = dArr2[i12] * ((double) f18);
                i12++;
            }
        }
    }

    public float t() {
        return this.f1981g.f2007i;
    }

    public String toString() {
        return " start: x: " + this.f1981g.f2007i + " y: " + this.f1981g.f2008j + " end: x: " + this.f1982h.f2007i + " y: " + this.f1982h.f2008j;
    }

    public float u() {
        return this.f1981g.f2008j;
    }

    public View v() {
        return this.f1976b;
    }

    boolean x(View view, float f10, long j10, w.d dVar) {
        a0.f.d dVar2;
        boolean zJ;
        View view2;
        View view3;
        float f11;
        double d10;
        View view4 = view;
        float fG = g(f10, null);
        int i10 = this.I;
        if (i10 != d.f1852f) {
            float f12 = 1.0f / i10;
            float fFloor = ((float) Math.floor(fG / f12)) * f12;
            float f13 = (fG % f12) / f12;
            if (!Float.isNaN(this.J)) {
                f13 = (f13 + this.J) % 1.0f;
            }
            Interpolator interpolator = this.K;
            fG = ((interpolator != null ? interpolator.getInterpolation(f13) : ((double) f13) > 0.5d ? 1.0f : 0.0f) * f12) + fFloor;
        }
        HashMap map = this.C;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((a0.d) it.next()).h(view4, fG);
            }
        }
        HashMap map2 = this.B;
        if (map2 != null) {
            a0.f.d dVar3 = null;
            boolean zI = false;
            for (a0.f fVar : map2.values()) {
                if (fVar instanceof a0.f.d) {
                    dVar3 = (a0.f.d) fVar;
                } else {
                    zI |= fVar.i(view4, fG, j10, dVar);
                    view4 = view;
                }
            }
            zJ = zI;
            dVar2 = dVar3;
        } else {
            dVar2 = null;
            zJ = false;
        }
        w.b[] bVarArr = this.f1985k;
        if (bVarArr != null) {
            double d11 = fG;
            bVarArr[0].d(d11, this.f1993s);
            this.f1985k[0].g(d11, this.f1994t);
            w.b bVar = this.f1986l;
            if (bVar != null) {
                double[] dArr = this.f1993s;
                if (dArr.length > 0) {
                    bVar.d(d11, dArr);
                    this.f1986l.g(d11, this.f1994t);
                }
            }
            if (this.L) {
                view3 = view;
                f11 = 0.0f;
                d10 = d11;
            } else {
                float f14 = fG;
                d10 = d11;
                f11 = 0.0f;
                this.f1981g.v(f14, view, this.f1992r, this.f1993s, this.f1994t, null, this.f1978d);
                fG = f14;
                view3 = view;
                this.f1978d = false;
            }
            if (this.G != d.f1852f) {
                if (this.H == null) {
                    this.H = ((View) view3.getParent()).findViewById(this.G);
                }
                View view5 = this.H;
                if (view5 != null) {
                    float top = (view5.getTop() + this.H.getBottom()) / 2.0f;
                    float left = (this.H.getLeft() + this.H.getRight()) / 2.0f;
                    if (view3.getRight() - view3.getLeft() > 0 && view3.getBottom() - view3.getTop() > 0) {
                        float left2 = left - view3.getLeft();
                        float top2 = top - view3.getTop();
                        view3.setPivotX(left2);
                        view3.setPivotY(top2);
                    }
                }
            }
            HashMap map3 = this.C;
            if (map3 != null) {
                for (w.j jVar : map3.values()) {
                    if (jVar instanceof a0.d.C0002d) {
                        double[] dArr2 = this.f1994t;
                        if (dArr2.length > 1) {
                            ((a0.d.C0002d) jVar).i(view3, fG, dArr2[0], dArr2[1]);
                        }
                    }
                    view3 = view;
                }
            }
            if (dVar2 != null) {
                double[] dArr3 = this.f1994t;
                view2 = view;
                float f15 = fG;
                fG = f15;
                zJ |= dVar2.j(view2, dVar, f15, j10, dArr3[0], dArr3[1]);
            } else {
                view2 = view;
            }
            int i11 = 1;
            while (true) {
                w.b[] bVarArr2 = this.f1985k;
                if (i11 >= bVarArr2.length) {
                    break;
                }
                bVarArr2[i11].e(d10, this.f1998x);
                a0.a.b((ConstraintAttribute) this.f1981g.f2017s.get(this.f1995u[i11 - 1]), view2, this.f1998x);
                i11++;
            }
            l lVar = this.f1983i;
            if (lVar.f1954c == 0) {
                if (fG <= f11) {
                    view2.setVisibility(lVar.f1955e);
                } else if (fG >= 1065353216) {
                    view2.setVisibility(this.f1984j.f1955e);
                } else if (this.f1984j.f1955e != lVar.f1955e) {
                    view2.setVisibility(0);
                }
            }
            if (this.E != null) {
                int i12 = 0;
                while (true) {
                    k[] kVarArr = this.E;
                    if (i12 >= kVarArr.length) {
                        break;
                    }
                    kVarArr[i12].y(fG, view2);
                    i12++;
                }
            }
        } else {
            view2 = view;
            o oVar = this.f1981g;
            float f16 = oVar.f2007i;
            o oVar2 = this.f1982h;
            float f17 = f16 + ((oVar2.f2007i - f16) * fG);
            float f18 = oVar.f2008j;
            float f19 = f18 + ((oVar2.f2008j - f18) * fG);
            float f20 = oVar.f2009k;
            float f21 = oVar2.f2009k;
            float f22 = oVar.f2010l;
            float f23 = oVar2.f2010l;
            float f24 = f17 + 0.5f;
            int i13 = (int) f24;
            float f25 = f19 + 0.5f;
            int i14 = (int) f25;
            int i15 = (int) (f24 + ((f21 - f20) * fG) + f20);
            int i16 = (int) (f25 + ((f23 - f22) * fG) + f22);
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            if (f21 != f20 || f23 != f22 || this.f1978d) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i17, 1073741824), View.MeasureSpec.makeMeasureSpec(i18, 1073741824));
                this.f1978d = false;
            }
            view2.layout(i13, i14, i15, i16);
        }
        HashMap map4 = this.D;
        if (map4 != null) {
            for (a0.c cVar : map4.values()) {
                if (cVar instanceof a0.c.d) {
                    double[] dArr4 = this.f1994t;
                    ((a0.c.d) cVar).k(view2, fG, dArr4[0], dArr4[1]);
                } else {
                    cVar.j(view2, fG);
                }
            }
        }
        return zJ;
    }

    public void z() {
        this.f1978d = true;
    }
}

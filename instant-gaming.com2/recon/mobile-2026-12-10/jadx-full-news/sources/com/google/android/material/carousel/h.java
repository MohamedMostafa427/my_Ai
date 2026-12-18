package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f9502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f9503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f9504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f9505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f9506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f9507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f9508g;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9509a;

        static {
            int[] iArr = new int[CarouselStrategy.StrategyType.values().length];
            f9509a = iArr;
            try {
                iArr[CarouselStrategy.StrategyType.CONTAINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private h(g gVar, List list, List list2) {
        this.f9502a = gVar;
        this.f9503b = Collections.unmodifiableList(list);
        this.f9504c = Collections.unmodifiableList(list2);
        float f10 = ((g) list.get(list.size() - 1)).d().f9494a - gVar.d().f9494a;
        this.f9507f = f10;
        float f11 = gVar.k().f9494a - ((g) list2.get(list2.size() - 1)).k().f9494a;
        this.f9508g = f11;
        this.f9505d = m(f10, list, true);
        this.f9506e = m(f11, list2, false);
    }

    private g a(List list, float f10, float[] fArr) {
        float[] fArrO = o(list, f10, fArr);
        return fArrO[0] >= 0.5f ? (g) list.get((int) fArrO[2]) : (g) list.get((int) fArrO[1]);
    }

    private static int b(g gVar, float f10) {
        for (int iJ = gVar.j(); iJ < gVar.h().size(); iJ++) {
            if (f10 == ((g.c) gVar.h().get(iJ)).f9496c) {
                return iJ;
            }
        }
        return gVar.h().size() - 1;
    }

    private static int c(g gVar) {
        for (int i10 = 0; i10 < gVar.h().size(); i10++) {
            if (!((g.c) gVar.h().get(i10)).f9498e) {
                return i10;
            }
        }
        return -1;
    }

    private static int d(g gVar, float f10) {
        for (int iC = gVar.c() - 1; iC >= 0; iC--) {
            if (f10 == ((g.c) gVar.h().get(iC)).f9496c) {
                return iC;
            }
        }
        return 0;
    }

    private static int e(g gVar) {
        for (int size = gVar.h().size() - 1; size >= 0; size--) {
            if (!((g.c) gVar.h().get(size)).f9498e) {
                return size;
            }
        }
        return -1;
    }

    static h f(b bVar, g gVar, float f10, float f11, float f12, CarouselStrategy.StrategyType strategyType) {
        return new h(gVar, p(bVar, gVar, f10, f11, strategyType), n(bVar, gVar, f10, f12, strategyType));
    }

    private static float[] m(float f10, List list, boolean z10) {
        int size = list.size();
        float[] fArr = new float[size];
        int i10 = 1;
        while (i10 < size) {
            int i11 = i10 - 1;
            g gVar = (g) list.get(i11);
            g gVar2 = (g) list.get(i10);
            fArr[i10] = i10 == size + (-1) ? 1.0f : fArr[i11] + ((z10 ? gVar2.d().f9494a - gVar.d().f9494a : gVar.k().f9494a - gVar2.k().f9494a) / f10);
            i10++;
        }
        return fArr;
    }

    private static List n(b bVar, g gVar, float f10, float f11, CarouselStrategy.StrategyType strategyType) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(gVar);
        int iE = e(gVar);
        int iA = bVar.f() ? bVar.a() : bVar.b();
        if (!r(bVar, gVar) && iE != -1) {
            int iJ = iE - gVar.j();
            float f12 = gVar.d().f9495b - (gVar.d().f9497d / 2.0f);
            if (iJ <= 0 && gVar.i().f9499f > 0.0f) {
                arrayList.add(x(gVar, (f12 - gVar.i().f9499f) - f11, iA));
                return arrayList;
            }
            float f13 = 0.0f;
            int i10 = 0;
            while (i10 < iJ) {
                g gVar2 = (g) arrayList.get(arrayList.size() - 1);
                int i11 = iE - i10;
                float f14 = f13 + ((g.c) gVar.h().get(i11)).f9499f;
                int i12 = i11 + 1;
                int i13 = iA;
                g gVarT = t(gVar2, iE, i12 < gVar.h().size() ? d(gVar2, ((g.c) gVar.h().get(i12)).f9496c) + 1 : 0, f12 - f14, gVar.c() + i10 + 1, gVar.j() + i10 + 1, i13);
                if (i10 == iJ - 1 && f11 > 0.0f) {
                    gVarT = u(gVarT, f11, i13, false, f10, strategyType);
                    i13 = i13;
                }
                arrayList.add(gVarT);
                i10++;
                iA = i13;
                f13 = f14;
            }
        } else if (f11 > 0.0f) {
            arrayList.add(u(gVar, f11, iA, false, f10, strategyType));
        }
        return arrayList;
    }

    private static float[] o(List list, float f10, float[] fArr) {
        int size = list.size();
        float f11 = fArr[0];
        int i10 = 1;
        while (i10 < size) {
            float f12 = fArr[i10];
            if (f10 <= f12) {
                return new float[]{l5.a.b(0.0f, 1.0f, f11, f12, f10), i10 - 1, i10};
            }
            i10++;
            f11 = f12;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    private static List p(b bVar, g gVar, float f10, float f11, CarouselStrategy.StrategyType strategyType) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(gVar);
        int iC = c(gVar);
        int iA = bVar.f() ? bVar.a() : bVar.b();
        if (!q(gVar) && iC != -1) {
            int iC2 = gVar.c() - iC;
            float f12 = gVar.d().f9495b - (gVar.d().f9497d / 2.0f);
            if (iC2 <= 0 && gVar.b().f9499f > 0.0f) {
                arrayList.add(x(gVar, f12 + gVar.b().f9499f + f11, iA));
                return arrayList;
            }
            float f13 = 0.0f;
            for (int i10 = 0; i10 < iC2; i10++) {
                g gVar2 = (g) arrayList.get(arrayList.size() - 1);
                int i11 = iC + i10;
                int size = gVar.h().size() - 1;
                f13 += ((g.c) gVar.h().get(i11)).f9499f;
                int i12 = i11 - 1;
                if (i12 >= 0) {
                    size = b(gVar2, ((g.c) gVar.h().get(i12)).f9496c) - 1;
                }
                int i13 = iA;
                g gVarT = t(gVar2, iC, size, f12 + f13, (gVar.c() - i10) - 1, (gVar.j() - i10) - 1, i13);
                iA = i13;
                if (i10 == iC2 - 1 && f11 > 0.0f) {
                    gVarT = u(gVarT, f11, iA, true, f10, strategyType);
                }
                arrayList.add(gVarT);
            }
        } else if (f11 > 0.0f) {
            arrayList.add(u(gVar, f11, iA, true, f10, strategyType));
        }
        return arrayList;
    }

    private static boolean q(g gVar) {
        return gVar.b().f9495b - (gVar.b().f9497d / 2.0f) >= 0.0f && gVar.b() == gVar.e();
    }

    private static boolean r(b bVar, g gVar) {
        int iB = bVar.b();
        if (bVar.f()) {
            iB = bVar.a();
        }
        return gVar.i().f9495b + (gVar.i().f9497d / 2.0f) <= ((float) iB) && gVar.i() == gVar.l();
    }

    private static g s(List list, float f10, float[] fArr) {
        float[] fArrO = o(list, f10, fArr);
        return g.o((g) list.get((int) fArrO[1]), (g) list.get((int) fArrO[2]), fArrO[0]);
    }

    private static g t(g gVar, int i10, int i11, float f10, int i12, int i13, int i14) {
        ArrayList arrayList = new ArrayList(gVar.h());
        arrayList.add(i11, (g.c) arrayList.remove(i10));
        g.b bVar = new g.b(gVar.g(), i14);
        int i15 = 0;
        while (i15 < arrayList.size()) {
            g.c cVar = (g.c) arrayList.get(i15);
            float f11 = cVar.f9497d;
            bVar.e(f10 + (f11 / 2.0f), cVar.f9496c, f11, i15 >= i12 && i15 <= i13, cVar.f9498e, cVar.f9499f);
            f10 += cVar.f9497d;
            i15++;
        }
        return bVar.i();
    }

    private static g u(g gVar, float f10, int i10, boolean z10, float f11, CarouselStrategy.StrategyType strategyType) {
        return a.f9509a[strategyType.ordinal()] != 1 ? w(gVar, f10, i10, z10) : v(gVar, f10, i10, z10, f11);
    }

    private static g v(g gVar, float f10, int i10, boolean z10, float f11) {
        ArrayList arrayList = new ArrayList(gVar.h());
        g.b bVar = new g.b(gVar.g(), i10);
        float fM = f10 / gVar.m();
        float f12 = z10 ? f10 : 0.0f;
        int i11 = 0;
        while (i11 < arrayList.size()) {
            g.c cVar = (g.c) arrayList.get(i11);
            if (cVar.f9498e) {
                bVar.e(cVar.f9495b, cVar.f9496c, cVar.f9497d, false, true, cVar.f9499f);
            } else {
                boolean z11 = i11 >= gVar.c() && i11 <= gVar.j();
                float f13 = cVar.f9497d - fM;
                float fB = CarouselStrategy.b(f13, gVar.g(), f11);
                float f14 = (f13 / 2.0f) + f12;
                float fAbs = Math.abs(f14 - cVar.f9495b);
                bVar.f(f14, fB, f13, z11, false, cVar.f9499f, z10 ? fAbs : 0.0f, z10 ? 0.0f : fAbs);
                f12 += f13;
            }
            i11++;
        }
        return bVar.i();
    }

    private static g w(g gVar, float f10, int i10, boolean z10) {
        ArrayList arrayList = new ArrayList(gVar.h());
        g.b bVar = new g.b(gVar.g(), i10);
        boolean z11 = true;
        int size = z10 ? 0 : arrayList.size() - 1;
        int i11 = 0;
        while (i11 < arrayList.size()) {
            g.c cVar = (g.c) arrayList.get(i11);
            if (cVar.f9498e && i11 == size) {
                bVar.e(cVar.f9495b, cVar.f9496c, cVar.f9497d, false, true, cVar.f9499f);
            } else {
                float f11 = cVar.f9495b;
                float f12 = z10 ? f11 + f10 : f11 - f10;
                float f13 = z10 ? f10 : 0.0f;
                float f14 = z10 ? 0.0f : f10;
                boolean z12 = (i11 < gVar.c() || i11 > gVar.j()) ? false : z11;
                float f15 = f12;
                float f16 = cVar.f9496c;
                float f17 = cVar.f9497d;
                bVar.f(f15, f16, f17, z12, cVar.f9498e, Math.abs(z10 ? Math.max(0.0f, ((f17 / 2.0f) + f15) - i10) : Math.min(0.0f, f15 - (f17 / 2.0f))), f13, f14);
            }
            i11++;
            z11 = true;
        }
        return bVar.i();
    }

    private static g x(g gVar, float f10, int i10) {
        return t(gVar, 0, 0, f10, gVar.c(), gVar.j(), i10);
    }

    g g() {
        return this.f9502a;
    }

    g h() {
        List list = this.f9504c;
        return (g) list.get(list.size() - 1);
    }

    Map i(int i10, int i11, int i12, boolean z10) {
        float fG = this.f9502a.g();
        HashMap map = new HashMap();
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (i13 >= i10) {
                break;
            }
            int i15 = z10 ? (i10 - i13) - 1 : i13;
            if (i15 * fG * (z10 ? -1 : 1) > i12 - this.f9508g || i13 >= i10 - this.f9504c.size()) {
                Integer numValueOf = Integer.valueOf(i15);
                List list = this.f9504c;
                map.put(numValueOf, (g) list.get(j0.a.b(i14, 0, list.size() - 1)));
                i14++;
            }
            i13++;
        }
        int i16 = 0;
        for (int i17 = i10 - 1; i17 >= 0; i17--) {
            int i18 = z10 ? (i10 - i17) - 1 : i17;
            if (i18 * fG * (z10 ? -1 : 1) < i11 + this.f9507f || i17 < this.f9503b.size()) {
                Integer numValueOf2 = Integer.valueOf(i18);
                List list2 = this.f9503b;
                map.put(numValueOf2, (g) list2.get(j0.a.b(i16, 0, list2.size() - 1)));
                i16++;
            }
        }
        return map;
    }

    public g j(float f10, float f11, float f12) {
        return k(f10, f11, f12, false);
    }

    g k(float f10, float f11, float f12, boolean z10) {
        float fB;
        List list;
        float[] fArr;
        float f13 = this.f9507f + f11;
        float f14 = f12 - this.f9508g;
        float f15 = l().b().f9500g;
        float f16 = h().b().f9501h;
        if (this.f9507f == f15) {
            f13 += f15;
        }
        if (this.f9508g == f16) {
            f14 -= f16;
        }
        if (f10 < f13) {
            fB = l5.a.b(1.0f, 0.0f, f11, f13, f10);
            list = this.f9503b;
            fArr = this.f9505d;
        } else {
            if (f10 <= f14) {
                return this.f9502a;
            }
            fB = l5.a.b(0.0f, 1.0f, f14, f12, f10);
            list = this.f9504c;
            fArr = this.f9506e;
        }
        return z10 ? a(list, fB, fArr) : s(list, fB, fArr);
    }

    g l() {
        List list = this.f9503b;
        return (g) list.get(list.size() - 1);
    }
}

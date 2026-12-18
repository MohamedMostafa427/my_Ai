package androidx.constraintlayout.core;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f1489s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f1490t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f1491u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f1492v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f1493w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static long f1494x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static long f1495y;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f1500e;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final c f1510o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f1513r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1496a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1497b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1498c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f1499d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1501f = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1502g = 32;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1504i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1505j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean[] f1506k = new boolean[32];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f1507l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f1508m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1509n = 32;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SolverVariable[] f1511p = new SolverVariable[1000];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1512q = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    androidx.constraintlayout.core.b[] f1503h = new androidx.constraintlayout.core.b[32];

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface a {
        void a(a aVar);

        SolverVariable b(d dVar, boolean[] zArr);

        void c(SolverVariable solverVariable);

        void clear();

        SolverVariable getKey();

        boolean isEmpty();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b extends androidx.constraintlayout.core.b {
        b(c cVar) {
            this.f1483e = new h(this, cVar);
        }
    }

    public d() {
        D();
        c cVar = new c();
        this.f1510o = cVar;
        this.f1500e = new g(cVar);
        if (f1493w) {
            this.f1513r = new b(cVar);
        } else {
            this.f1513r = new androidx.constraintlayout.core.b(cVar);
        }
    }

    private int C(a aVar, boolean z10) {
        for (int i10 = 0; i10 < this.f1507l; i10++) {
            this.f1506k[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            if (i11 < this.f1507l * 2) {
                if (aVar.getKey() != null) {
                    this.f1506k[aVar.getKey().f1446e] = true;
                }
                SolverVariable solverVariableB = aVar.b(this, this.f1506k);
                if (solverVariableB != null) {
                    boolean[] zArr = this.f1506k;
                    int i12 = solverVariableB.f1446e;
                    if (!zArr[i12]) {
                        zArr[i12] = true;
                    }
                }
                if (solverVariableB != null) {
                    float f10 = Float.MAX_VALUE;
                    int i13 = -1;
                    for (int i14 = 0; i14 < this.f1508m; i14++) {
                        androidx.constraintlayout.core.b bVar = this.f1503h[i14];
                        if (bVar.f1479a.f1453n != SolverVariable.Type.UNRESTRICTED && !bVar.f1484f && bVar.t(solverVariableB)) {
                            float fJ = bVar.f1483e.j(solverVariableB);
                            if (fJ < 0.0f) {
                                float f11 = (-bVar.f1480b) / fJ;
                                if (f11 < f10) {
                                    i13 = i14;
                                    f10 = f11;
                                }
                            }
                        }
                    }
                    if (i13 > -1) {
                        androidx.constraintlayout.core.b bVar2 = this.f1503h[i13];
                        bVar2.f1479a.f1447h = -1;
                        bVar2.x(solverVariableB);
                        SolverVariable solverVariable = bVar2.f1479a;
                        solverVariable.f1447h = i13;
                        solverVariable.j(this, bVar2);
                    }
                } else {
                    z11 = true;
                }
            }
            return i11;
        }
        return i11;
    }

    private void D() {
        int i10 = 0;
        if (f1493w) {
            while (i10 < this.f1508m) {
                androidx.constraintlayout.core.b bVar = this.f1503h[i10];
                if (bVar != null) {
                    this.f1510o.f1485a.a(bVar);
                }
                this.f1503h[i10] = null;
                i10++;
            }
            return;
        }
        while (i10 < this.f1508m) {
            androidx.constraintlayout.core.b bVar2 = this.f1503h[i10];
            if (bVar2 != null) {
                this.f1510o.f1486b.a(bVar2);
            }
            this.f1503h[i10] = null;
            i10++;
        }
    }

    private SolverVariable a(SolverVariable.Type type, String str) {
        SolverVariable solverVariable = (SolverVariable) this.f1510o.f1487c.b();
        if (solverVariable == null) {
            solverVariable = new SolverVariable(type, str);
            solverVariable.i(type, str);
        } else {
            solverVariable.g();
            solverVariable.i(type, str);
        }
        int i10 = this.f1512q;
        int i11 = this.f1496a;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            this.f1496a = i12;
            this.f1511p = (SolverVariable[]) Arrays.copyOf(this.f1511p, i12);
        }
        SolverVariable[] solverVariableArr = this.f1511p;
        int i13 = this.f1512q;
        this.f1512q = i13 + 1;
        solverVariableArr[i13] = solverVariable;
        return solverVariable;
    }

    private void l(androidx.constraintlayout.core.b bVar) {
        int i10;
        if (f1491u && bVar.f1484f) {
            bVar.f1479a.h(this, bVar.f1480b);
        } else {
            androidx.constraintlayout.core.b[] bVarArr = this.f1503h;
            int i11 = this.f1508m;
            bVarArr[i11] = bVar;
            SolverVariable solverVariable = bVar.f1479a;
            solverVariable.f1447h = i11;
            this.f1508m = i11 + 1;
            solverVariable.j(this, bVar);
        }
        if (f1491u && this.f1497b) {
            int i12 = 0;
            while (i12 < this.f1508m) {
                if (this.f1503h[i12] == null) {
                    System.out.println("WTF");
                }
                androidx.constraintlayout.core.b bVar2 = this.f1503h[i12];
                if (bVar2 != null && bVar2.f1484f) {
                    bVar2.f1479a.h(this, bVar2.f1480b);
                    if (f1493w) {
                        this.f1510o.f1485a.a(bVar2);
                    } else {
                        this.f1510o.f1486b.a(bVar2);
                    }
                    this.f1503h[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.f1508m;
                        if (i13 >= i10) {
                            break;
                        }
                        androidx.constraintlayout.core.b[] bVarArr2 = this.f1503h;
                        int i15 = i13 - 1;
                        androidx.constraintlayout.core.b bVar3 = bVarArr2[i13];
                        bVarArr2[i15] = bVar3;
                        SolverVariable solverVariable2 = bVar3.f1479a;
                        if (solverVariable2.f1447h == i13) {
                            solverVariable2.f1447h = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.f1503h[i14] = null;
                    }
                    this.f1508m = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.f1497b = false;
        }
    }

    private void n() {
        for (int i10 = 0; i10 < this.f1508m; i10++) {
            androidx.constraintlayout.core.b bVar = this.f1503h[i10];
            bVar.f1479a.f1449j = bVar.f1480b;
        }
    }

    public static androidx.constraintlayout.core.b s(d dVar, SolverVariable solverVariable, SolverVariable solverVariable2, float f10) {
        return dVar.r().j(solverVariable, solverVariable2, f10);
    }

    private int u(a aVar) {
        float f10;
        for (int i10 = 0; i10 < this.f1508m; i10++) {
            androidx.constraintlayout.core.b bVar = this.f1503h[i10];
            if (bVar.f1479a.f1453n != SolverVariable.Type.UNRESTRICTED) {
                float f11 = 0.0f;
                if (bVar.f1480b < 0.0f) {
                    boolean z10 = false;
                    int i11 = 0;
                    while (!z10) {
                        i11++;
                        float f12 = Float.MAX_VALUE;
                        int i12 = 0;
                        int i13 = -1;
                        int i14 = -1;
                        int i15 = 0;
                        while (true) {
                            if (i12 >= this.f1508m) {
                                break;
                            }
                            androidx.constraintlayout.core.b bVar2 = this.f1503h[i12];
                            if (bVar2.f1479a.f1453n == SolverVariable.Type.UNRESTRICTED || bVar2.f1484f || bVar2.f1480b >= f11) {
                                f10 = f11;
                            } else if (f1492v) {
                                int iA = bVar2.f1483e.a();
                                int i16 = 0;
                                while (i16 < iA) {
                                    SolverVariable solverVariableE = bVar2.f1483e.e(i16);
                                    float fJ = bVar2.f1483e.j(solverVariableE);
                                    if (fJ > f11) {
                                        for (int i17 = 0; i17 < 9; i17++) {
                                            float f13 = solverVariableE.f1451l[i17] / fJ;
                                            if ((f13 < f12 && i17 == i15) || i17 > i15) {
                                                i15 = i17;
                                                i14 = solverVariableE.f1446e;
                                                i13 = i12;
                                                f12 = f13;
                                            }
                                        }
                                    }
                                    i16++;
                                    f11 = f11;
                                }
                                f10 = f11;
                            } else {
                                f10 = f11;
                                for (int i18 = 1; i18 < this.f1507l; i18++) {
                                    SolverVariable solverVariable = this.f1510o.f1488d[i18];
                                    float fJ2 = bVar2.f1483e.j(solverVariable);
                                    if (fJ2 > f10) {
                                        for (int i19 = 0; i19 < 9; i19++) {
                                            float f14 = solverVariable.f1451l[i19] / fJ2;
                                            if ((f14 < f12 && i19 == i15) || i19 > i15) {
                                                i15 = i19;
                                                i13 = i12;
                                                i14 = i18;
                                                f12 = f14;
                                            }
                                        }
                                    }
                                }
                            }
                            i12++;
                            f11 = f10;
                        }
                        float f15 = f11;
                        if (i13 != -1) {
                            androidx.constraintlayout.core.b bVar3 = this.f1503h[i13];
                            bVar3.f1479a.f1447h = -1;
                            bVar3.x(this.f1510o.f1488d[i14]);
                            SolverVariable solverVariable2 = bVar3.f1479a;
                            solverVariable2.f1447h = i13;
                            solverVariable2.j(this, bVar3);
                        } else {
                            z10 = true;
                        }
                        if (i11 > this.f1507l / 2) {
                            z10 = true;
                        }
                        f11 = f15;
                    }
                    return i11;
                }
            }
        }
        return 0;
    }

    public static v.a x() {
        return null;
    }

    private void z() {
        int i10 = this.f1501f * 2;
        this.f1501f = i10;
        this.f1503h = (androidx.constraintlayout.core.b[]) Arrays.copyOf(this.f1503h, i10);
        c cVar = this.f1510o;
        cVar.f1488d = (SolverVariable[]) Arrays.copyOf(cVar.f1488d, this.f1501f);
        int i11 = this.f1501f;
        this.f1506k = new boolean[i11];
        this.f1502g = i11;
        this.f1509n = i11;
    }

    public void A() {
        if (this.f1500e.isEmpty()) {
            n();
            return;
        }
        if (!this.f1504i && !this.f1505j) {
            B(this.f1500e);
            return;
        }
        for (int i10 = 0; i10 < this.f1508m; i10++) {
            if (!this.f1503h[i10].f1484f) {
                B(this.f1500e);
                return;
            }
        }
        n();
    }

    void B(a aVar) {
        u(aVar);
        C(aVar, false);
        n();
    }

    public void E() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f1510o;
            SolverVariable[] solverVariableArr = cVar.f1488d;
            if (i10 >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i10];
            if (solverVariable != null) {
                solverVariable.g();
            }
            i10++;
        }
        cVar.f1487c.c(this.f1511p, this.f1512q);
        this.f1512q = 0;
        Arrays.fill(this.f1510o.f1488d, (Object) null);
        HashMap map = this.f1499d;
        if (map != null) {
            map.clear();
        }
        this.f1498c = 0;
        this.f1500e.clear();
        this.f1507l = 1;
        for (int i11 = 0; i11 < this.f1508m; i11++) {
            androidx.constraintlayout.core.b bVar = this.f1503h[i11];
            if (bVar != null) {
                bVar.f1481c = false;
            }
        }
        D();
        this.f1508m = 0;
        if (f1493w) {
            this.f1513r = new b(this.f1510o);
        } else {
            this.f1513r = new androidx.constraintlayout.core.b(this.f1510o);
        }
    }

    public void b(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f10, int i10) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
        SolverVariable solverVariableQ = q(constraintWidget.q(type));
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.TOP;
        SolverVariable solverVariableQ2 = q(constraintWidget.q(type2));
        ConstraintAnchor.Type type3 = ConstraintAnchor.Type.RIGHT;
        SolverVariable solverVariableQ3 = q(constraintWidget.q(type3));
        ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
        SolverVariable solverVariableQ4 = q(constraintWidget.q(type4));
        SolverVariable solverVariableQ5 = q(constraintWidget2.q(type));
        SolverVariable solverVariableQ6 = q(constraintWidget2.q(type2));
        SolverVariable solverVariableQ7 = q(constraintWidget2.q(type3));
        SolverVariable solverVariableQ8 = q(constraintWidget2.q(type4));
        androidx.constraintlayout.core.b bVarR = r();
        double d10 = f10;
        double d11 = i10;
        bVarR.q(solverVariableQ2, solverVariableQ4, solverVariableQ6, solverVariableQ8, (float) (Math.sin(d10) * d11));
        d(bVarR);
        androidx.constraintlayout.core.b bVarR2 = r();
        bVarR2.q(solverVariableQ, solverVariableQ3, solverVariableQ5, solverVariableQ7, (float) (Math.cos(d10) * d11));
        d(bVarR2);
    }

    public void c(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, float f10, SolverVariable solverVariable3, SolverVariable solverVariable4, int i11, int i12) {
        androidx.constraintlayout.core.b bVarR = r();
        bVarR.h(solverVariable, solverVariable2, i10, f10, solverVariable3, solverVariable4, i11);
        if (i12 != 8) {
            bVarR.d(this, i12);
        }
        d(bVarR);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    public void d(androidx.constraintlayout.core.b bVar) {
        SolverVariable solverVariableV;
        if (bVar == null) {
            return;
        }
        boolean z10 = true;
        if (this.f1508m + 1 >= this.f1509n || this.f1507l + 1 >= this.f1502g) {
            z();
        }
        boolean z11 = false;
        if (!bVar.f1484f) {
            bVar.D(this);
            if (bVar.isEmpty()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                SolverVariable solverVariableP = p();
                bVar.f1479a = solverVariableP;
                int i10 = this.f1508m;
                l(bVar);
                if (this.f1508m == i10 + 1) {
                    this.f1513r.a(bVar);
                    C(this.f1513r, true);
                    if (solverVariableP.f1447h == -1) {
                        if (bVar.f1479a == solverVariableP && (solverVariableV = bVar.v(solverVariableP)) != null) {
                            bVar.x(solverVariableV);
                        }
                        if (!bVar.f1484f) {
                            bVar.f1479a.j(this, bVar);
                        }
                        if (f1493w) {
                            this.f1510o.f1485a.a(bVar);
                        } else {
                            this.f1510o.f1486b.a(bVar);
                        }
                        this.f1508m--;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!bVar.s()) {
                return;
            } else {
                z11 = z10;
            }
        }
        if (z11) {
            return;
        }
        l(bVar);
    }

    public androidx.constraintlayout.core.b e(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        if (f1490t && i11 == 8 && solverVariable2.f1450k && solverVariable.f1447h == -1) {
            solverVariable.h(this, solverVariable2.f1449j + i10);
            return null;
        }
        androidx.constraintlayout.core.b bVarR = r();
        bVarR.n(solverVariable, solverVariable2, i10);
        if (i11 != 8) {
            bVarR.d(this, i11);
        }
        d(bVarR);
        return bVarR;
    }

    public void f(SolverVariable solverVariable, int i10) {
        if (f1490t && solverVariable.f1447h == -1) {
            float f10 = i10;
            solverVariable.h(this, f10);
            for (int i11 = 0; i11 < this.f1498c + 1; i11++) {
                SolverVariable solverVariable2 = this.f1510o.f1488d[i11];
                if (solverVariable2 != null && solverVariable2.f1457r && solverVariable2.f1458s == solverVariable.f1446e) {
                    solverVariable2.h(this, solverVariable2.f1459t + f10);
                }
            }
            return;
        }
        int i12 = solverVariable.f1447h;
        if (i12 == -1) {
            androidx.constraintlayout.core.b bVarR = r();
            bVarR.i(solverVariable, i10);
            d(bVarR);
            return;
        }
        androidx.constraintlayout.core.b bVar = this.f1503h[i12];
        if (bVar.f1484f) {
            bVar.f1480b = i10;
            return;
        }
        if (bVar.f1483e.a() == 0) {
            bVar.f1484f = true;
            bVar.f1480b = i10;
        } else {
            androidx.constraintlayout.core.b bVarR2 = r();
            bVarR2.m(solverVariable, i10);
            d(bVarR2);
        }
    }

    public void g(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, boolean z10) {
        androidx.constraintlayout.core.b bVarR = r();
        SolverVariable solverVariableT = t();
        solverVariableT.f1448i = 0;
        bVarR.o(solverVariable, solverVariable2, solverVariableT, i10);
        d(bVarR);
    }

    public void h(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        androidx.constraintlayout.core.b bVarR = r();
        SolverVariable solverVariableT = t();
        solverVariableT.f1448i = 0;
        bVarR.o(solverVariable, solverVariable2, solverVariableT, i10);
        if (i11 != 8) {
            m(bVarR, (int) (bVarR.f1483e.j(solverVariableT) * (-1.0f)), i11);
        }
        d(bVarR);
    }

    public void i(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, boolean z10) {
        androidx.constraintlayout.core.b bVarR = r();
        SolverVariable solverVariableT = t();
        solverVariableT.f1448i = 0;
        bVarR.p(solverVariable, solverVariable2, solverVariableT, i10);
        d(bVarR);
    }

    public void j(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        androidx.constraintlayout.core.b bVarR = r();
        SolverVariable solverVariableT = t();
        solverVariableT.f1448i = 0;
        bVarR.p(solverVariable, solverVariable2, solverVariableT, i10);
        if (i11 != 8) {
            m(bVarR, (int) (bVarR.f1483e.j(solverVariableT) * (-1.0f)), i11);
        }
        d(bVarR);
    }

    public void k(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f10, int i10) {
        androidx.constraintlayout.core.b bVarR = r();
        bVarR.k(solverVariable, solverVariable2, solverVariable3, solverVariable4, f10);
        if (i10 != 8) {
            bVarR.d(this, i10);
        }
        d(bVarR);
    }

    void m(androidx.constraintlayout.core.b bVar, int i10, int i11) {
        bVar.e(o(i11, null), i10);
    }

    public SolverVariable o(int i10, String str) {
        if (this.f1507l + 1 >= this.f1502g) {
            z();
        }
        SolverVariable solverVariableA = a(SolverVariable.Type.ERROR, str);
        int i11 = this.f1498c + 1;
        this.f1498c = i11;
        this.f1507l++;
        solverVariableA.f1446e = i11;
        solverVariableA.f1448i = i10;
        this.f1510o.f1488d[i11] = solverVariableA;
        this.f1500e.c(solverVariableA);
        return solverVariableA;
    }

    public SolverVariable p() {
        if (this.f1507l + 1 >= this.f1502g) {
            z();
        }
        SolverVariable solverVariableA = a(SolverVariable.Type.SLACK, null);
        int i10 = this.f1498c + 1;
        this.f1498c = i10;
        this.f1507l++;
        solverVariableA.f1446e = i10;
        this.f1510o.f1488d[i10] = solverVariableA;
        return solverVariableA;
    }

    public SolverVariable q(Object obj) {
        SolverVariable solverVariableI = null;
        if (obj == null) {
            return null;
        }
        if (this.f1507l + 1 >= this.f1502g) {
            z();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariableI = constraintAnchor.i();
            if (solverVariableI == null) {
                constraintAnchor.s(this.f1510o);
                solverVariableI = constraintAnchor.i();
            }
            int i10 = solverVariableI.f1446e;
            if (i10 != -1 && i10 <= this.f1498c && this.f1510o.f1488d[i10] != null) {
                return solverVariableI;
            }
            if (i10 != -1) {
                solverVariableI.g();
            }
            int i11 = this.f1498c + 1;
            this.f1498c = i11;
            this.f1507l++;
            solverVariableI.f1446e = i11;
            solverVariableI.f1453n = SolverVariable.Type.UNRESTRICTED;
            this.f1510o.f1488d[i11] = solverVariableI;
        }
        return solverVariableI;
    }

    public androidx.constraintlayout.core.b r() {
        androidx.constraintlayout.core.b bVar;
        if (f1493w) {
            bVar = (androidx.constraintlayout.core.b) this.f1510o.f1485a.b();
            if (bVar == null) {
                bVar = new b(this.f1510o);
                f1495y++;
            } else {
                bVar.y();
            }
        } else {
            bVar = (androidx.constraintlayout.core.b) this.f1510o.f1486b.b();
            if (bVar == null) {
                bVar = new androidx.constraintlayout.core.b(this.f1510o);
                f1494x++;
            } else {
                bVar.y();
            }
        }
        SolverVariable.c();
        return bVar;
    }

    public SolverVariable t() {
        if (this.f1507l + 1 >= this.f1502g) {
            z();
        }
        SolverVariable solverVariableA = a(SolverVariable.Type.SLACK, null);
        int i10 = this.f1498c + 1;
        this.f1498c = i10;
        this.f1507l++;
        solverVariableA.f1446e = i10;
        this.f1510o.f1488d[i10] = solverVariableA;
        return solverVariableA;
    }

    public c w() {
        return this.f1510o;
    }

    public int y(Object obj) {
        SolverVariable solverVariableI = ((ConstraintAnchor) obj).i();
        if (solverVariableI != null) {
            return (int) (solverVariableI.f1449j + 0.5f);
        }
        return 0;
    }

    public void v(v.a aVar) {
    }
}

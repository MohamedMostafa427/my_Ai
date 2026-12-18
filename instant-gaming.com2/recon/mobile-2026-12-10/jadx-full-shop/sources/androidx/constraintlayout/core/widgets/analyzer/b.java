package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f1650a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f1651b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.d f1652c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static int f1653k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static int f1654l = 1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static int f1655m = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f1656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f1657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1659d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1660e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1661f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1662g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1663h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f1664i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1665j;
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface InterfaceC0026b {
        void a();

        void b(ConstraintWidget constraintWidget, a aVar);
    }

    public b(androidx.constraintlayout.core.widgets.d dVar) {
        this.f1652c = dVar;
    }

    private boolean a(InterfaceC0026b interfaceC0026b, ConstraintWidget constraintWidget, int i10) {
        this.f1651b.f1656a = constraintWidget.C();
        this.f1651b.f1657b = constraintWidget.V();
        this.f1651b.f1658c = constraintWidget.Y();
        this.f1651b.f1659d = constraintWidget.z();
        a aVar = this.f1651b;
        aVar.f1664i = false;
        aVar.f1665j = i10;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f1656a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z10 = dimensionBehaviour == dimensionBehaviour2;
        boolean z11 = aVar.f1657b == dimensionBehaviour2;
        boolean z12 = z10 && constraintWidget.f1565f0 > 0.0f;
        boolean z13 = z11 && constraintWidget.f1565f0 > 0.0f;
        if (z12 && constraintWidget.f1602y[0] == 4) {
            aVar.f1656a = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z13 && constraintWidget.f1602y[1] == 4) {
            aVar.f1657b = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        interfaceC0026b.b(constraintWidget, aVar);
        constraintWidget.p1(this.f1651b.f1660e);
        constraintWidget.Q0(this.f1651b.f1661f);
        constraintWidget.P0(this.f1651b.f1663h);
        constraintWidget.F0(this.f1651b.f1662g);
        a aVar2 = this.f1651b;
        aVar2.f1665j = a.f1653k;
        return aVar2.f1664i;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0097 A[PHI: r10
      0x0097: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0061, B:34:0x0067, B:36:0x006b, B:54:0x0094, B:52:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    private void b(androidx.constraintlayout.core.widgets.d dVar) {
        boolean z10;
        j jVar;
        l lVar;
        int size = dVar.V0.size();
        boolean zZ1 = dVar.Z1(64);
        InterfaceC0026b interfaceC0026bO1 = dVar.O1();
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) dVar.V0.get(i10);
            if (!(constraintWidget instanceof androidx.constraintlayout.core.widgets.f) && !(constraintWidget instanceof androidx.constraintlayout.core.widgets.a) && !constraintWidget.n0() && (!zZ1 || (jVar = constraintWidget.f1562e) == null || (lVar = constraintWidget.f1564f) == null || !jVar.f1638e.f1622j || !lVar.f1638e.f1622j)) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviourW = constraintWidget.w(0);
                ConstraintWidget.DimensionBehaviour dimensionBehaviourW2 = constraintWidget.w(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z11 = dimensionBehaviourW == dimensionBehaviour && constraintWidget.f1598w != 1 && dimensionBehaviourW2 == dimensionBehaviour && constraintWidget.f1600x != 1;
                if (!z11 && dVar.Z1(1) && !(constraintWidget instanceof androidx.constraintlayout.core.widgets.i)) {
                    if (dimensionBehaviourW == dimensionBehaviour && constraintWidget.f1598w == 0 && dimensionBehaviourW2 != dimensionBehaviour && !constraintWidget.k0()) {
                        z11 = true;
                    }
                    if (dimensionBehaviourW2 == dimensionBehaviour && constraintWidget.f1600x == 0 && dimensionBehaviourW != dimensionBehaviour && !constraintWidget.k0()) {
                        z11 = true;
                    }
                    z10 = (!(dimensionBehaviourW == dimensionBehaviour || dimensionBehaviourW2 == dimensionBehaviour) || constraintWidget.f1565f0 <= 0.0f) ? z11 : true;
                }
                if (!z10) {
                    a(interfaceC0026bO1, constraintWidget, a.f1653k);
                }
            }
        }
        interfaceC0026bO1.a();
    }

    private void c(androidx.constraintlayout.core.widgets.d dVar, String str, int i10, int i11, int i12) {
        dVar.getClass();
        int iK = dVar.K();
        int iJ = dVar.J();
        dVar.f1(0);
        dVar.e1(0);
        dVar.p1(i11);
        dVar.Q0(i12);
        dVar.f1(iK);
        dVar.e1(iJ);
        this.f1652c.d2(i10);
        this.f1652c.x1();
    }

    public long d(androidx.constraintlayout.core.widgets.d dVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        boolean zM1;
        int i19;
        int i20;
        int i21;
        boolean z10;
        int i22;
        boolean z11;
        b bVar = this;
        InterfaceC0026b interfaceC0026bO1 = dVar.O1();
        int size = dVar.V0.size();
        int iY = dVar.Y();
        int iZ = dVar.z();
        boolean zB = androidx.constraintlayout.core.widgets.g.b(i10, 128);
        boolean z12 = zB || androidx.constraintlayout.core.widgets.g.b(i10, 64);
        if (z12) {
            for (int i23 = 0; i23 < size; i23++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) dVar.V0.get(i23);
                ConstraintWidget.DimensionBehaviour dimensionBehaviourC = constraintWidget.C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z13 = (dimensionBehaviourC == dimensionBehaviour) && (constraintWidget.V() == dimensionBehaviour) && constraintWidget.x() > 0.0f;
                if ((constraintWidget.k0() && z13) || ((constraintWidget.m0() && z13) || (constraintWidget instanceof androidx.constraintlayout.core.widgets.i) || constraintWidget.k0() || constraintWidget.m0())) {
                    z12 = false;
                    break;
                }
            }
        }
        if (z12) {
            boolean z14 = androidx.constraintlayout.core.d.f1484s;
        }
        boolean z15 = z12 & ((i13 == 1073741824 && i15 == 1073741824) || zB);
        int i24 = 2;
        if (z15) {
            int iMin = Math.min(dVar.I(), i14);
            int iMin2 = Math.min(dVar.H(), i16);
            if (i13 == 1073741824 && dVar.Y() != iMin) {
                dVar.p1(iMin);
                dVar.S1();
            }
            if (i15 == 1073741824 && dVar.z() != iMin2) {
                dVar.Q0(iMin2);
                dVar.S1();
            }
            if (i13 == 1073741824 && i15 == 1073741824) {
                zM1 = dVar.K1(zB);
                i19 = 2;
            } else {
                boolean zL1 = dVar.L1(zB);
                if (i13 == 1073741824) {
                    zL1 &= dVar.M1(zB, 0);
                    i19 = 1;
                } else {
                    i19 = 0;
                }
                if (i15 == 1073741824) {
                    zM1 = dVar.M1(zB, 1) & zL1;
                    i19++;
                } else {
                    zM1 = zL1;
                }
            }
            if (zM1) {
                dVar.u1(i13 == 1073741824, i15 == 1073741824);
            }
        } else {
            zM1 = false;
            i19 = 0;
        }
        if (zM1 && i19 == 2) {
            return 0L;
        }
        int iP1 = dVar.P1();
        if (size > 0) {
            b(dVar);
        }
        e(dVar);
        int size2 = bVar.f1650a.size();
        if (size > 0) {
            bVar.c(dVar, "First pass", 0, iY, iZ);
            i20 = iY;
            i21 = iZ;
        } else {
            i20 = iY;
            i21 = iZ;
        }
        if (size2 > 0) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviourC2 = dVar.C();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z16 = dimensionBehaviourC2 == dimensionBehaviour2;
            boolean z17 = dVar.V() == dimensionBehaviour2;
            int iMax = Math.max(dVar.Y(), bVar.f1652c.K());
            int iMax2 = Math.max(dVar.z(), bVar.f1652c.J());
            int i25 = 0;
            boolean zK1 = false;
            while (i25 < size2) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) bVar.f1650a.get(i25);
                if (constraintWidget2 instanceof androidx.constraintlayout.core.widgets.i) {
                    int iY2 = constraintWidget2.Y();
                    int iZ2 = constraintWidget2.z();
                    boolean zA = bVar.a(interfaceC0026bO1, constraintWidget2, a.f1654l) | zK1;
                    int iY3 = constraintWidget2.Y();
                    int iZ3 = constraintWidget2.z();
                    if (iY3 != iY2) {
                        constraintWidget2.p1(iY3);
                        if (z16 && constraintWidget2.O() > iMax) {
                            iMax = Math.max(iMax, constraintWidget2.O() + constraintWidget2.q(ConstraintAnchor.Type.RIGHT).f());
                        }
                        z11 = true;
                    } else {
                        z11 = zA;
                    }
                    if (iZ3 != iZ2) {
                        constraintWidget2.Q0(iZ3);
                        if (z17 && constraintWidget2.t() > iMax2) {
                            iMax2 = Math.max(iMax2, constraintWidget2.t() + constraintWidget2.q(ConstraintAnchor.Type.BOTTOM).f());
                        }
                        z11 = true;
                    }
                    zK1 = z11 | ((androidx.constraintlayout.core.widgets.i) constraintWidget2).K1();
                }
                i25++;
                i20 = i20;
                i24 = 2;
            }
            int i26 = i20;
            int i27 = i24;
            int i28 = 0;
            while (i28 < i27) {
                int i29 = 0;
                while (i29 < size2) {
                    ConstraintWidget constraintWidget3 = (ConstraintWidget) bVar.f1650a.get(i29);
                    if (((constraintWidget3 instanceof y.a) && !(constraintWidget3 instanceof androidx.constraintlayout.core.widgets.i)) || (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.f) || constraintWidget3.X() == 8 || ((z15 && constraintWidget3.f1562e.f1638e.f1622j && constraintWidget3.f1564f.f1638e.f1622j) || (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.i))) {
                        z10 = z15;
                        i22 = size2;
                    } else {
                        int iY4 = constraintWidget3.Y();
                        int iZ4 = constraintWidget3.z();
                        z10 = z15;
                        int iR = constraintWidget3.r();
                        int i30 = a.f1654l;
                        i22 = size2;
                        if (i28 == 1) {
                            i30 = a.f1655m;
                        }
                        boolean zA2 = bVar.a(interfaceC0026bO1, constraintWidget3, i30) | zK1;
                        int iY5 = constraintWidget3.Y();
                        int iZ5 = constraintWidget3.z();
                        if (iY5 != iY4) {
                            constraintWidget3.p1(iY5);
                            if (z16 && constraintWidget3.O() > iMax) {
                                iMax = Math.max(iMax, constraintWidget3.O() + constraintWidget3.q(ConstraintAnchor.Type.RIGHT).f());
                            }
                            zA2 = true;
                        }
                        if (iZ5 != iZ4) {
                            constraintWidget3.Q0(iZ5);
                            if (z17 && constraintWidget3.t() > iMax2) {
                                iMax2 = Math.max(iMax2, constraintWidget3.t() + constraintWidget3.q(ConstraintAnchor.Type.BOTTOM).f());
                            }
                            zA2 = true;
                        }
                        zK1 = (!constraintWidget3.b0() || iR == constraintWidget3.r()) ? zA2 : true;
                    }
                    i29++;
                    bVar = this;
                    size2 = i22;
                    z15 = z10;
                }
                boolean z18 = z15;
                int i31 = size2;
                if (!zK1) {
                    break;
                }
                i28++;
                c(dVar, "intermediate pass", i28, i26, i21);
                bVar = this;
                size2 = i31;
                z15 = z18;
                i27 = 2;
                zK1 = false;
            }
        }
        dVar.c2(iP1);
        return 0L;
    }

    public void e(androidx.constraintlayout.core.widgets.d dVar) {
        this.f1650a.clear();
        int size = dVar.V0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) dVar.V0.get(i10);
            ConstraintWidget.DimensionBehaviour dimensionBehaviourC = constraintWidget.C();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviourC == dimensionBehaviour || constraintWidget.V() == dimensionBehaviour) {
                this.f1650a.add(constraintWidget);
            }
        }
        dVar.S1();
    }
}

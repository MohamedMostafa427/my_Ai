package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b.a f1683a = new b.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f1684b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f1685c = 0;

    private static boolean a(int i10, ConstraintWidget constraintWidget) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourC = constraintWidget.C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviourV = constraintWidget.V();
        androidx.constraintlayout.core.widgets.d dVar = constraintWidget.M() != null ? (androidx.constraintlayout.core.widgets.d) constraintWidget.M() : null;
        if (dVar != null) {
            dVar.C();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (dVar != null) {
            dVar.V();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.FIXED;
        boolean z10 = dimensionBehaviourC == dimensionBehaviour5 || constraintWidget.p0() || dimensionBehaviourC == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviourC == (dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.f1603w == 0 && constraintWidget.f1570f0 == 0.0f && constraintWidget.c0(0)) || (dimensionBehaviourC == dimensionBehaviour2 && constraintWidget.f1603w == 1 && constraintWidget.f0(0, constraintWidget.Y()));
        boolean z11 = dimensionBehaviourV == dimensionBehaviour5 || constraintWidget.q0() || dimensionBehaviourV == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviourV == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.f1605x == 0 && constraintWidget.f1570f0 == 0.0f && constraintWidget.c0(1)) || (dimensionBehaviourV == dimensionBehaviour && constraintWidget.f1605x == 1 && constraintWidget.f0(1, constraintWidget.z()));
        if (constraintWidget.f1570f0 <= 0.0f || !(z10 || z11)) {
            return z10 && z11;
        }
        return true;
    }

    private static void b(int i10, ConstraintWidget constraintWidget, b.InterfaceC0026b interfaceC0026b, boolean z10) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        if (constraintWidget.i0()) {
            return;
        }
        boolean z11 = true;
        f1684b++;
        if (!(constraintWidget instanceof androidx.constraintlayout.core.widgets.d) && constraintWidget.o0()) {
            int i11 = i10 + 1;
            if (a(i11, constraintWidget)) {
                androidx.constraintlayout.core.widgets.d.Y1(i11, constraintWidget, interfaceC0026b, new b.a(), b.a.f1658k);
            }
        }
        ConstraintAnchor constraintAnchorQ = constraintWidget.q(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor constraintAnchorQ2 = constraintWidget.q(ConstraintAnchor.Type.RIGHT);
        int iE = constraintAnchorQ.e();
        int iE2 = constraintAnchorQ2.e();
        if (constraintAnchorQ.d() != null && constraintAnchorQ.n()) {
            for (ConstraintAnchor constraintAnchor5 : constraintAnchorQ.d()) {
                ConstraintWidget constraintWidget2 = constraintAnchor5.f1543d;
                int i12 = i10 + 1;
                boolean zA = a(i12, constraintWidget2);
                if (constraintWidget2.o0() && zA) {
                    androidx.constraintlayout.core.widgets.d.Y1(i12, constraintWidget2, interfaceC0026b, new b.a(), b.a.f1658k);
                }
                boolean z12 = ((constraintAnchor5 == constraintWidget2.Q && (constraintAnchor4 = constraintWidget2.S.f1545f) != null && constraintAnchor4.n()) || (constraintAnchor5 == constraintWidget2.S && (constraintAnchor3 = constraintWidget2.Q.f1545f) != null && constraintAnchor3.n())) ? z11 : false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviourC = constraintWidget2.C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourC != dimensionBehaviour || zA) {
                    if (!constraintWidget2.o0()) {
                        ConstraintAnchor constraintAnchor6 = constraintWidget2.Q;
                        if (constraintAnchor5 == constraintAnchor6 && constraintWidget2.S.f1545f == null) {
                            int iF = constraintAnchor6.f() + iE;
                            constraintWidget2.K0(iF, constraintWidget2.Y() + iF);
                            b(i12, constraintWidget2, interfaceC0026b, z10);
                        } else {
                            ConstraintAnchor constraintAnchor7 = constraintWidget2.S;
                            if (constraintAnchor5 == constraintAnchor7 && constraintAnchor6.f1545f == null) {
                                int iF2 = iE - constraintAnchor7.f();
                                constraintWidget2.K0(iF2 - constraintWidget2.Y(), iF2);
                                b(i12, constraintWidget2, interfaceC0026b, z10);
                            } else if (z12 && !constraintWidget2.k0()) {
                                d(i12, interfaceC0026b, constraintWidget2, z10);
                            }
                        }
                    }
                } else if (constraintWidget2.C() == dimensionBehaviour && constraintWidget2.A >= 0 && constraintWidget2.f1609z >= 0 && ((constraintWidget2.X() == 8 || (constraintWidget2.f1603w == 0 && constraintWidget2.x() == 0.0f)) && !constraintWidget2.k0() && !constraintWidget2.n0() && z12 && !constraintWidget2.k0())) {
                    e(i12, constraintWidget, interfaceC0026b, constraintWidget2, z10);
                }
                z11 = z11;
            }
        }
        boolean z13 = z11;
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
            return;
        }
        if (constraintAnchorQ2.d() != null && constraintAnchorQ2.n()) {
            for (ConstraintAnchor constraintAnchor8 : constraintAnchorQ2.d()) {
                ConstraintWidget constraintWidget3 = constraintAnchor8.f1543d;
                int i13 = i10 + 1;
                boolean zA2 = a(i13, constraintWidget3);
                if (constraintWidget3.o0() && zA2) {
                    androidx.constraintlayout.core.widgets.d.Y1(i13, constraintWidget3, interfaceC0026b, new b.a(), b.a.f1658k);
                }
                boolean z14 = ((constraintAnchor8 == constraintWidget3.Q && (constraintAnchor2 = constraintWidget3.S.f1545f) != null && constraintAnchor2.n()) || (constraintAnchor8 == constraintWidget3.S && (constraintAnchor = constraintWidget3.Q.f1545f) != null && constraintAnchor.n())) ? z13 : false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviourC2 = constraintWidget3.C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourC2 != dimensionBehaviour2 || zA2) {
                    if (!constraintWidget3.o0()) {
                        ConstraintAnchor constraintAnchor9 = constraintWidget3.Q;
                        if (constraintAnchor8 == constraintAnchor9 && constraintWidget3.S.f1545f == null) {
                            int iF3 = constraintAnchor9.f() + iE2;
                            constraintWidget3.K0(iF3, constraintWidget3.Y() + iF3);
                            b(i13, constraintWidget3, interfaceC0026b, z10);
                        } else {
                            ConstraintAnchor constraintAnchor10 = constraintWidget3.S;
                            if (constraintAnchor8 == constraintAnchor10 && constraintAnchor9.f1545f == null) {
                                int iF4 = iE2 - constraintAnchor10.f();
                                constraintWidget3.K0(iF4 - constraintWidget3.Y(), iF4);
                                b(i13, constraintWidget3, interfaceC0026b, z10);
                            } else if (z14 && !constraintWidget3.k0()) {
                                d(i13, interfaceC0026b, constraintWidget3, z10);
                            }
                        }
                    }
                } else if (constraintWidget3.C() == dimensionBehaviour2 && constraintWidget3.A >= 0 && constraintWidget3.f1609z >= 0 && (constraintWidget3.X() == 8 || (constraintWidget3.f1603w == 0 && constraintWidget3.x() == 0.0f))) {
                    if (!constraintWidget3.k0() && !constraintWidget3.n0() && z14 && !constraintWidget3.k0()) {
                        e(i13, constraintWidget, interfaceC0026b, constraintWidget3, z10);
                    }
                }
            }
        }
        constraintWidget.s0();
    }

    private static void c(int i10, androidx.constraintlayout.core.widgets.a aVar, b.InterfaceC0026b interfaceC0026b, int i11, boolean z10) {
        if (aVar.y1()) {
            if (i11 == 0) {
                b(i10 + 1, aVar, interfaceC0026b, z10);
            } else {
                i(i10 + 1, aVar, interfaceC0026b);
            }
        }
    }

    private static void d(int i10, b.InterfaceC0026b interfaceC0026b, ConstraintWidget constraintWidget, boolean z10) {
        float fA = constraintWidget.A();
        int iE = constraintWidget.Q.f1545f.e();
        int iE2 = constraintWidget.S.f1545f.e();
        int iF = constraintWidget.Q.f() + iE;
        int iF2 = iE2 - constraintWidget.S.f();
        if (iE == iE2) {
            fA = 0.5f;
        } else {
            iE = iF;
            iE2 = iF2;
        }
        int iY = constraintWidget.Y();
        int i11 = (iE2 - iE) - iY;
        if (iE > iE2) {
            i11 = (iE - iE2) - iY;
        }
        int i12 = ((int) (i11 > 0 ? (fA * i11) + 0.5f : fA * i11)) + iE;
        int i13 = i12 + iY;
        if (iE > iE2) {
            i13 = i12 - iY;
        }
        constraintWidget.K0(i12, i13);
        b(i10 + 1, constraintWidget, interfaceC0026b, z10);
    }

    private static void e(int i10, ConstraintWidget constraintWidget, b.InterfaceC0026b interfaceC0026b, ConstraintWidget constraintWidget2, boolean z10) {
        float fA = constraintWidget2.A();
        int iE = constraintWidget2.Q.f1545f.e() + constraintWidget2.Q.f();
        int iE2 = constraintWidget2.S.f1545f.e() - constraintWidget2.S.f();
        if (iE2 >= iE) {
            int iY = constraintWidget2.Y();
            if (constraintWidget2.X() != 8) {
                int i11 = constraintWidget2.f1603w;
                if (i11 == 2) {
                    iY = (int) (constraintWidget2.A() * 0.5f * (constraintWidget instanceof androidx.constraintlayout.core.widgets.d ? constraintWidget.Y() : constraintWidget.M().Y()));
                } else if (i11 == 0) {
                    iY = iE2 - iE;
                }
                iY = Math.max(constraintWidget2.f1609z, iY);
                int i12 = constraintWidget2.A;
                if (i12 > 0) {
                    iY = Math.min(i12, iY);
                }
            }
            int i13 = iE + ((int) ((fA * ((iE2 - iE) - iY)) + 0.5f));
            constraintWidget2.K0(i13, iY + i13);
            b(i10 + 1, constraintWidget2, interfaceC0026b, z10);
        }
    }

    private static void f(int i10, b.InterfaceC0026b interfaceC0026b, ConstraintWidget constraintWidget) {
        float fT = constraintWidget.T();
        int iE = constraintWidget.R.f1545f.e();
        int iE2 = constraintWidget.T.f1545f.e();
        int iF = constraintWidget.R.f() + iE;
        int iF2 = iE2 - constraintWidget.T.f();
        if (iE == iE2) {
            fT = 0.5f;
        } else {
            iE = iF;
            iE2 = iF2;
        }
        int iZ = constraintWidget.z();
        int i11 = (iE2 - iE) - iZ;
        if (iE > iE2) {
            i11 = (iE - iE2) - iZ;
        }
        int i12 = (int) (i11 > 0 ? (fT * i11) + 0.5f : fT * i11);
        int i13 = iE + i12;
        int i14 = i13 + iZ;
        if (iE > iE2) {
            i13 = iE - i12;
            i14 = i13 - iZ;
        }
        constraintWidget.N0(i13, i14);
        i(i10 + 1, constraintWidget, interfaceC0026b);
    }

    private static void g(int i10, ConstraintWidget constraintWidget, b.InterfaceC0026b interfaceC0026b, ConstraintWidget constraintWidget2) {
        float fT = constraintWidget2.T();
        int iE = constraintWidget2.R.f1545f.e() + constraintWidget2.R.f();
        int iE2 = constraintWidget2.T.f1545f.e() - constraintWidget2.T.f();
        if (iE2 >= iE) {
            int iZ = constraintWidget2.z();
            if (constraintWidget2.X() != 8) {
                int i11 = constraintWidget2.f1605x;
                if (i11 == 2) {
                    iZ = (int) (fT * 0.5f * (constraintWidget instanceof androidx.constraintlayout.core.widgets.d ? constraintWidget.z() : constraintWidget.M().z()));
                } else if (i11 == 0) {
                    iZ = iE2 - iE;
                }
                iZ = Math.max(constraintWidget2.C, iZ);
                int i12 = constraintWidget2.D;
                if (i12 > 0) {
                    iZ = Math.min(i12, iZ);
                }
            }
            int i13 = iE + ((int) ((fT * ((iE2 - iE) - iZ)) + 0.5f));
            constraintWidget2.N0(i13, iZ + i13);
            i(i10 + 1, constraintWidget2, interfaceC0026b);
        }
    }

    public static void h(androidx.constraintlayout.core.widgets.d dVar, b.InterfaceC0026b interfaceC0026b) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviourC = dVar.C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviourV = dVar.V();
        f1684b = 0;
        f1685c = 0;
        dVar.y0();
        ArrayList arrayListW1 = dVar.w1();
        int size = arrayListW1.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((ConstraintWidget) arrayListW1.get(i10)).y0();
        }
        boolean zV1 = dVar.V1();
        if (dimensionBehaviourC == ConstraintWidget.DimensionBehaviour.FIXED) {
            dVar.K0(0, dVar.Y());
        } else {
            dVar.L0(0);
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) arrayListW1.get(i11);
            if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
                androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) constraintWidget;
                if (fVar.x1() == 1) {
                    if (fVar.y1() != -1) {
                        fVar.B1(fVar.y1());
                    } else if (fVar.z1() != -1 && dVar.p0()) {
                        fVar.B1(dVar.Y() - fVar.z1());
                    } else if (dVar.p0()) {
                        fVar.B1((int) ((fVar.A1() * dVar.Y()) + 0.5f));
                    }
                    z10 = true;
                }
            } else if ((constraintWidget instanceof androidx.constraintlayout.core.widgets.a) && ((androidx.constraintlayout.core.widgets.a) constraintWidget).C1() == 0) {
                z11 = true;
            }
        }
        if (z10) {
            for (int i12 = 0; i12 < size; i12++) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) arrayListW1.get(i12);
                if (constraintWidget2 instanceof androidx.constraintlayout.core.widgets.f) {
                    androidx.constraintlayout.core.widgets.f fVar2 = (androidx.constraintlayout.core.widgets.f) constraintWidget2;
                    if (fVar2.x1() == 1) {
                        b(0, fVar2, interfaceC0026b, zV1);
                    }
                }
            }
        }
        b(0, dVar, interfaceC0026b, zV1);
        if (z11) {
            for (int i13 = 0; i13 < size; i13++) {
                ConstraintWidget constraintWidget3 = (ConstraintWidget) arrayListW1.get(i13);
                if (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.a) {
                    androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) constraintWidget3;
                    if (aVar.C1() == 0) {
                        c(0, aVar, interfaceC0026b, 0, zV1);
                    }
                }
            }
        }
        if (dimensionBehaviourV == ConstraintWidget.DimensionBehaviour.FIXED) {
            dVar.N0(0, dVar.z());
        } else {
            dVar.M0(0);
        }
        boolean z12 = false;
        boolean z13 = false;
        for (int i14 = 0; i14 < size; i14++) {
            ConstraintWidget constraintWidget4 = (ConstraintWidget) arrayListW1.get(i14);
            if (constraintWidget4 instanceof androidx.constraintlayout.core.widgets.f) {
                androidx.constraintlayout.core.widgets.f fVar3 = (androidx.constraintlayout.core.widgets.f) constraintWidget4;
                if (fVar3.x1() == 0) {
                    if (fVar3.y1() != -1) {
                        fVar3.B1(fVar3.y1());
                    } else if (fVar3.z1() != -1 && dVar.q0()) {
                        fVar3.B1(dVar.z() - fVar3.z1());
                    } else if (dVar.q0()) {
                        fVar3.B1((int) ((fVar3.A1() * dVar.z()) + 0.5f));
                    }
                    z12 = true;
                }
            } else if ((constraintWidget4 instanceof androidx.constraintlayout.core.widgets.a) && ((androidx.constraintlayout.core.widgets.a) constraintWidget4).C1() == 1) {
                z13 = true;
            }
        }
        if (z12) {
            for (int i15 = 0; i15 < size; i15++) {
                ConstraintWidget constraintWidget5 = (ConstraintWidget) arrayListW1.get(i15);
                if (constraintWidget5 instanceof androidx.constraintlayout.core.widgets.f) {
                    androidx.constraintlayout.core.widgets.f fVar4 = (androidx.constraintlayout.core.widgets.f) constraintWidget5;
                    if (fVar4.x1() == 0) {
                        i(1, fVar4, interfaceC0026b);
                    }
                }
            }
        }
        i(0, dVar, interfaceC0026b);
        if (z13) {
            for (int i16 = 0; i16 < size; i16++) {
                ConstraintWidget constraintWidget6 = (ConstraintWidget) arrayListW1.get(i16);
                if (constraintWidget6 instanceof androidx.constraintlayout.core.widgets.a) {
                    androidx.constraintlayout.core.widgets.a aVar2 = (androidx.constraintlayout.core.widgets.a) constraintWidget6;
                    if (aVar2.C1() == 1) {
                        c(0, aVar2, interfaceC0026b, 1, zV1);
                    }
                }
            }
        }
        for (int i17 = 0; i17 < size; i17++) {
            ConstraintWidget constraintWidget7 = (ConstraintWidget) arrayListW1.get(i17);
            if (constraintWidget7.o0() && a(0, constraintWidget7)) {
                androidx.constraintlayout.core.widgets.d.Y1(0, constraintWidget7, interfaceC0026b, f1683a, b.a.f1658k);
                if (!(constraintWidget7 instanceof androidx.constraintlayout.core.widgets.f)) {
                    b(0, constraintWidget7, interfaceC0026b, zV1);
                    i(0, constraintWidget7, interfaceC0026b);
                } else if (((androidx.constraintlayout.core.widgets.f) constraintWidget7).x1() == 0) {
                    i(0, constraintWidget7, interfaceC0026b);
                } else {
                    b(0, constraintWidget7, interfaceC0026b, zV1);
                }
            }
        }
    }

    private static void i(int i10, ConstraintWidget constraintWidget, b.InterfaceC0026b interfaceC0026b) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        if (constraintWidget.r0()) {
            return;
        }
        boolean z10 = true;
        f1685c++;
        if (!(constraintWidget instanceof androidx.constraintlayout.core.widgets.d) && constraintWidget.o0()) {
            int i11 = i10 + 1;
            if (a(i11, constraintWidget)) {
                androidx.constraintlayout.core.widgets.d.Y1(i11, constraintWidget, interfaceC0026b, new b.a(), b.a.f1658k);
            }
        }
        ConstraintAnchor constraintAnchorQ = constraintWidget.q(ConstraintAnchor.Type.TOP);
        ConstraintAnchor constraintAnchorQ2 = constraintWidget.q(ConstraintAnchor.Type.BOTTOM);
        int iE = constraintAnchorQ.e();
        int iE2 = constraintAnchorQ2.e();
        if (constraintAnchorQ.d() != null && constraintAnchorQ.n()) {
            for (ConstraintAnchor constraintAnchor5 : constraintAnchorQ.d()) {
                ConstraintWidget constraintWidget2 = constraintAnchor5.f1543d;
                int i12 = i10 + 1;
                boolean zA = a(i12, constraintWidget2);
                if (constraintWidget2.o0() && zA) {
                    androidx.constraintlayout.core.widgets.d.Y1(i12, constraintWidget2, interfaceC0026b, new b.a(), b.a.f1658k);
                }
                boolean z11 = ((constraintAnchor5 == constraintWidget2.R && (constraintAnchor4 = constraintWidget2.T.f1545f) != null && constraintAnchor4.n()) || (constraintAnchor5 == constraintWidget2.T && (constraintAnchor3 = constraintWidget2.R.f1545f) != null && constraintAnchor3.n())) ? z10 : false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviourV = constraintWidget2.V();
                boolean z12 = z10;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourV != dimensionBehaviour || zA) {
                    if (!constraintWidget2.o0()) {
                        ConstraintAnchor constraintAnchor6 = constraintWidget2.R;
                        if (constraintAnchor5 == constraintAnchor6 && constraintWidget2.T.f1545f == null) {
                            int iF = constraintAnchor6.f() + iE;
                            constraintWidget2.N0(iF, constraintWidget2.z() + iF);
                            i(i12, constraintWidget2, interfaceC0026b);
                        } else {
                            ConstraintAnchor constraintAnchor7 = constraintWidget2.T;
                            if (constraintAnchor5 == constraintAnchor7 && constraintAnchor6.f1545f == null) {
                                int iF2 = iE - constraintAnchor7.f();
                                constraintWidget2.N0(iF2 - constraintWidget2.z(), iF2);
                                i(i12, constraintWidget2, interfaceC0026b);
                            } else if (z11 && !constraintWidget2.m0()) {
                                f(i12, interfaceC0026b, constraintWidget2);
                            }
                        }
                    }
                } else if (constraintWidget2.V() == dimensionBehaviour && constraintWidget2.D >= 0 && constraintWidget2.C >= 0 && ((constraintWidget2.X() == 8 || (constraintWidget2.f1605x == 0 && constraintWidget2.x() == 0.0f)) && !constraintWidget2.m0() && !constraintWidget2.n0() && z11 && !constraintWidget2.m0())) {
                    g(i12, constraintWidget, interfaceC0026b, constraintWidget2);
                }
                z10 = z12;
            }
        }
        boolean z13 = z10;
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
            return;
        }
        if (constraintAnchorQ2.d() != null && constraintAnchorQ2.n()) {
            for (ConstraintAnchor constraintAnchor8 : constraintAnchorQ2.d()) {
                ConstraintWidget constraintWidget3 = constraintAnchor8.f1543d;
                int i13 = i10 + 1;
                boolean zA2 = a(i13, constraintWidget3);
                if (constraintWidget3.o0() && zA2) {
                    androidx.constraintlayout.core.widgets.d.Y1(i13, constraintWidget3, interfaceC0026b, new b.a(), b.a.f1658k);
                }
                boolean z14 = ((constraintAnchor8 == constraintWidget3.R && (constraintAnchor2 = constraintWidget3.T.f1545f) != null && constraintAnchor2.n()) || (constraintAnchor8 == constraintWidget3.T && (constraintAnchor = constraintWidget3.R.f1545f) != null && constraintAnchor.n())) ? z13 : false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviourV2 = constraintWidget3.V();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourV2 != dimensionBehaviour2 || zA2) {
                    if (!constraintWidget3.o0()) {
                        ConstraintAnchor constraintAnchor9 = constraintWidget3.R;
                        if (constraintAnchor8 == constraintAnchor9 && constraintWidget3.T.f1545f == null) {
                            int iF3 = constraintAnchor9.f() + iE2;
                            constraintWidget3.N0(iF3, constraintWidget3.z() + iF3);
                            i(i13, constraintWidget3, interfaceC0026b);
                        } else {
                            ConstraintAnchor constraintAnchor10 = constraintWidget3.T;
                            if (constraintAnchor8 == constraintAnchor10 && constraintAnchor9.f1545f == null) {
                                int iF4 = iE2 - constraintAnchor10.f();
                                constraintWidget3.N0(iF4 - constraintWidget3.z(), iF4);
                                i(i13, constraintWidget3, interfaceC0026b);
                            } else if (z14 && !constraintWidget3.m0()) {
                                f(i13, interfaceC0026b, constraintWidget3);
                            }
                        }
                    }
                } else if (constraintWidget3.V() == dimensionBehaviour2 && constraintWidget3.D >= 0 && constraintWidget3.C >= 0 && (constraintWidget3.X() == 8 || (constraintWidget3.f1605x == 0 && constraintWidget3.x() == 0.0f))) {
                    if (!constraintWidget3.m0() && !constraintWidget3.n0() && z14 && !constraintWidget3.m0()) {
                        g(i13, constraintWidget, interfaceC0026b, constraintWidget3);
                    }
                }
            }
        }
        ConstraintAnchor constraintAnchorQ3 = constraintWidget.q(ConstraintAnchor.Type.BASELINE);
        if (constraintAnchorQ3.d() != null && constraintAnchorQ3.n()) {
            int iE3 = constraintAnchorQ3.e();
            for (ConstraintAnchor constraintAnchor11 : constraintAnchorQ3.d()) {
                ConstraintWidget constraintWidget4 = constraintAnchor11.f1543d;
                int i14 = i10 + 1;
                boolean zA3 = a(i14, constraintWidget4);
                if (constraintWidget4.o0() && zA3) {
                    androidx.constraintlayout.core.widgets.d.Y1(i14, constraintWidget4, interfaceC0026b, new b.a(), b.a.f1658k);
                }
                if (constraintWidget4.V() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || zA3) {
                    if (!constraintWidget4.o0() && constraintAnchor11 == constraintWidget4.U) {
                        constraintWidget4.J0(constraintAnchor11.f() + iE3);
                        i(i14, constraintWidget4, interfaceC0026b);
                    }
                }
            }
        }
        constraintWidget.t0();
    }
}

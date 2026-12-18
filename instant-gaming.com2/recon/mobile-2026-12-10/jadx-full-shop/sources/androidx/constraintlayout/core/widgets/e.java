package androidx.constraintlayout.core.widgets;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class e extends i {
    private ConstraintWidget[] H1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private int f1742k1 = -1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private int f1743l1 = -1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private int f1744m1 = -1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private int f1745n1 = -1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private int f1746o1 = -1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f1747p1 = -1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private float f1748q1 = 0.5f;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private float f1749r1 = 0.5f;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private float f1750s1 = 0.5f;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private float f1751t1 = 0.5f;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private float f1752u1 = 0.5f;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private float f1753v1 = 0.5f;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private int f1754w1 = 0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f1755x1 = 0;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f1756y1 = 2;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private int f1757z1 = 2;
    private int A1 = 0;
    private int B1 = -1;
    private int C1 = 0;
    private ArrayList D1 = new ArrayList();
    private ConstraintWidget[] E1 = null;
    private ConstraintWidget[] F1 = null;
    private int[] G1 = null;
    private int I1 = 0;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1758a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ConstraintAnchor f1761d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ConstraintAnchor f1762e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ConstraintAnchor f1763f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ConstraintAnchor f1764g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f1765h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f1766i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f1767j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f1768k;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f1774q;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ConstraintWidget f1759b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1760c = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f1769l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f1770m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f1771n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f1772o = 0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f1773p = 0;

        a(int i10, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i11) {
            this.f1765h = 0;
            this.f1766i = 0;
            this.f1767j = 0;
            this.f1768k = 0;
            this.f1774q = 0;
            this.f1758a = i10;
            this.f1761d = constraintAnchor;
            this.f1762e = constraintAnchor2;
            this.f1763f = constraintAnchor3;
            this.f1764g = constraintAnchor4;
            this.f1765h = e.this.E1();
            this.f1766i = e.this.G1();
            this.f1767j = e.this.F1();
            this.f1768k = e.this.D1();
            this.f1774q = i11;
        }

        private void h() {
            this.f1769l = 0;
            this.f1770m = 0;
            this.f1759b = null;
            this.f1760c = 0;
            int i10 = this.f1772o;
            for (int i11 = 0; i11 < i10 && this.f1771n + i11 < e.this.I1; i11++) {
                ConstraintWidget constraintWidget = e.this.H1[this.f1771n + i11];
                if (this.f1758a == 0) {
                    int iY = constraintWidget.Y();
                    int i12 = e.this.f1754w1;
                    if (constraintWidget.X() == 8) {
                        i12 = 0;
                    }
                    this.f1769l += iY + i12;
                    int iP2 = e.this.p2(constraintWidget, this.f1774q);
                    if (this.f1759b == null || this.f1760c < iP2) {
                        this.f1759b = constraintWidget;
                        this.f1760c = iP2;
                        this.f1770m = iP2;
                    }
                } else {
                    int iQ2 = e.this.q2(constraintWidget, this.f1774q);
                    int iP3 = e.this.p2(constraintWidget, this.f1774q);
                    int i13 = e.this.f1755x1;
                    if (constraintWidget.X() == 8) {
                        i13 = 0;
                    }
                    this.f1770m += iP3 + i13;
                    if (this.f1759b == null || this.f1760c < iQ2) {
                        this.f1759b = constraintWidget;
                        this.f1760c = iQ2;
                        this.f1769l = iQ2;
                    }
                }
            }
        }

        public void b(ConstraintWidget constraintWidget) {
            if (this.f1758a == 0) {
                int iQ2 = e.this.q2(constraintWidget, this.f1774q);
                if (constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f1773p++;
                    iQ2 = 0;
                }
                this.f1769l += iQ2 + (constraintWidget.X() != 8 ? e.this.f1754w1 : 0);
                int iP2 = e.this.p2(constraintWidget, this.f1774q);
                if (this.f1759b == null || this.f1760c < iP2) {
                    this.f1759b = constraintWidget;
                    this.f1760c = iP2;
                    this.f1770m = iP2;
                }
            } else {
                int iQ3 = e.this.q2(constraintWidget, this.f1774q);
                int iP3 = e.this.p2(constraintWidget, this.f1774q);
                if (constraintWidget.V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f1773p++;
                    iP3 = 0;
                }
                this.f1770m += iP3 + (constraintWidget.X() != 8 ? e.this.f1755x1 : 0);
                if (this.f1759b == null || this.f1760c < iQ3) {
                    this.f1759b = constraintWidget;
                    this.f1760c = iQ3;
                    this.f1769l = iQ3;
                }
            }
            this.f1772o++;
        }

        public void c() {
            this.f1760c = 0;
            this.f1759b = null;
            this.f1769l = 0;
            this.f1770m = 0;
            this.f1771n = 0;
            this.f1772o = 0;
            this.f1773p = 0;
        }

        public void d(boolean z10, int i10, boolean z11) {
            ConstraintWidget constraintWidget;
            int i11;
            char c10;
            float f10;
            float f11;
            int i12 = this.f1772o;
            for (int i13 = 0; i13 < i12 && this.f1771n + i13 < e.this.I1; i13++) {
                ConstraintWidget constraintWidget2 = e.this.H1[this.f1771n + i13];
                if (constraintWidget2 != null) {
                    constraintWidget2.x0();
                }
            }
            if (i12 == 0 || this.f1759b == null) {
                return;
            }
            boolean z12 = z11 && i10 == 0;
            int i14 = -1;
            int i15 = -1;
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = z10 ? (i12 - 1) - i16 : i16;
                if (this.f1771n + i17 >= e.this.I1) {
                    break;
                }
                ConstraintWidget constraintWidget3 = e.this.H1[this.f1771n + i17];
                if (constraintWidget3 != null && constraintWidget3.X() == 0) {
                    if (i14 == -1) {
                        i14 = i16;
                    }
                    i15 = i16;
                }
            }
            ConstraintWidget constraintWidget4 = null;
            if (this.f1758a != 0) {
                ConstraintWidget constraintWidget5 = this.f1759b;
                constraintWidget5.S0(e.this.f1742k1);
                int i18 = this.f1765h;
                if (i10 > 0) {
                    i18 += e.this.f1754w1;
                }
                if (z10) {
                    constraintWidget5.S.a(this.f1763f, i18);
                    if (z11) {
                        constraintWidget5.Q.a(this.f1761d, this.f1767j);
                    }
                    if (i10 > 0) {
                        this.f1763f.f1538d.Q.a(constraintWidget5.S, 0);
                    }
                } else {
                    constraintWidget5.Q.a(this.f1761d, i18);
                    if (z11) {
                        constraintWidget5.S.a(this.f1763f, this.f1767j);
                    }
                    if (i10 > 0) {
                        this.f1761d.f1538d.S.a(constraintWidget5.Q, 0);
                    }
                }
                for (int i19 = 0; i19 < i12 && this.f1771n + i19 < e.this.I1; i19++) {
                    ConstraintWidget constraintWidget6 = e.this.H1[this.f1771n + i19];
                    if (constraintWidget6 != null) {
                        if (i19 == 0) {
                            constraintWidget6.l(constraintWidget6.R, this.f1762e, this.f1766i);
                            int i20 = e.this.f1743l1;
                            float f12 = e.this.f1749r1;
                            if (this.f1771n == 0 && e.this.f1745n1 != -1) {
                                i20 = e.this.f1745n1;
                                f12 = e.this.f1751t1;
                            } else if (z11 && e.this.f1747p1 != -1) {
                                i20 = e.this.f1747p1;
                                f12 = e.this.f1753v1;
                            }
                            constraintWidget6.j1(i20);
                            constraintWidget6.i1(f12);
                        }
                        if (i19 == i12 - 1) {
                            constraintWidget6.l(constraintWidget6.T, this.f1764g, this.f1768k);
                        }
                        if (constraintWidget4 != null) {
                            constraintWidget6.R.a(constraintWidget4.T, e.this.f1755x1);
                            if (i19 == i14) {
                                constraintWidget6.R.u(this.f1766i);
                            }
                            constraintWidget4.T.a(constraintWidget6.R, 0);
                            if (i19 == i15 + 1) {
                                constraintWidget4.T.u(this.f1768k);
                            }
                        }
                        if (constraintWidget6 != constraintWidget5) {
                            if (z10) {
                                int i21 = e.this.f1756y1;
                                if (i21 == 0) {
                                    constraintWidget6.S.a(constraintWidget5.S, 0);
                                } else if (i21 == 1) {
                                    constraintWidget6.Q.a(constraintWidget5.Q, 0);
                                } else if (i21 == 2) {
                                    constraintWidget6.Q.a(constraintWidget5.Q, 0);
                                    constraintWidget6.S.a(constraintWidget5.S, 0);
                                }
                            } else {
                                int i22 = e.this.f1756y1;
                                if (i22 == 0) {
                                    constraintWidget6.Q.a(constraintWidget5.Q, 0);
                                } else if (i22 == 1) {
                                    constraintWidget6.S.a(constraintWidget5.S, 0);
                                } else if (i22 == 2) {
                                    if (z12) {
                                        constraintWidget6.Q.a(this.f1761d, this.f1765h);
                                        constraintWidget6.S.a(this.f1763f, this.f1767j);
                                    } else {
                                        constraintWidget6.Q.a(constraintWidget5.Q, 0);
                                        constraintWidget6.S.a(constraintWidget5.S, 0);
                                    }
                                }
                            }
                        }
                        constraintWidget4 = constraintWidget6;
                    }
                }
                return;
            }
            ConstraintWidget constraintWidget7 = this.f1759b;
            constraintWidget7.j1(e.this.f1743l1);
            int i23 = this.f1766i;
            if (i10 > 0) {
                i23 += e.this.f1755x1;
            }
            constraintWidget7.R.a(this.f1762e, i23);
            if (z11) {
                constraintWidget7.T.a(this.f1764g, this.f1768k);
            }
            if (i10 > 0) {
                this.f1762e.f1538d.T.a(constraintWidget7.R, 0);
            }
            char c11 = 3;
            if (e.this.f1757z1 != 3 || constraintWidget7.b0()) {
                constraintWidget = constraintWidget7;
                break;
            }
            int i24 = 0;
            while (true) {
                if (i24 < i12) {
                    int i25 = z10 ? (i12 - 1) - i24 : i24;
                    if (this.f1771n + i25 < e.this.I1) {
                        constraintWidget = e.this.H1[this.f1771n + i25];
                        if (constraintWidget.b0()) {
                            break;
                        } else {
                            i24++;
                        }
                    }
                }
                constraintWidget = constraintWidget7;
                break;
            }
            int i26 = 0;
            while (i26 < i12) {
                int i27 = z10 ? (i12 - 1) - i26 : i26;
                if (this.f1771n + i27 >= e.this.I1) {
                    return;
                }
                ConstraintWidget constraintWidget8 = e.this.H1[this.f1771n + i27];
                if (constraintWidget8 == null) {
                    constraintWidget8 = constraintWidget4;
                    c10 = c11;
                } else {
                    if (i26 == 0) {
                        i11 = 1;
                        constraintWidget8.l(constraintWidget8.Q, this.f1761d, this.f1765h);
                    } else {
                        i11 = 1;
                    }
                    if (i27 == 0) {
                        int i28 = e.this.f1742k1;
                        float f13 = e.this.f1748q1;
                        if (z10) {
                            f13 = 1.0f - f13;
                        }
                        if (this.f1771n == 0 && e.this.f1744m1 != -1) {
                            i28 = e.this.f1744m1;
                            if (z10) {
                                f11 = e.this.f1750s1;
                                f10 = 1.0f - f11;
                            } else {
                                f10 = e.this.f1750s1;
                            }
                            f13 = f10;
                        } else if (z11 && e.this.f1746o1 != -1) {
                            i28 = e.this.f1746o1;
                            if (z10) {
                                f11 = e.this.f1752u1;
                                f10 = 1.0f - f11;
                            } else {
                                f10 = e.this.f1752u1;
                            }
                            f13 = f10;
                        }
                        constraintWidget8.S0(i28);
                        constraintWidget8.R0(f13);
                    }
                    if (i26 == i12 - 1) {
                        constraintWidget8.l(constraintWidget8.S, this.f1763f, this.f1767j);
                    }
                    if (constraintWidget4 != null) {
                        constraintWidget8.Q.a(constraintWidget4.S, e.this.f1754w1);
                        if (i26 == i14) {
                            constraintWidget8.Q.u(this.f1765h);
                        }
                        constraintWidget4.S.a(constraintWidget8.Q, 0);
                        if (i26 == i15 + 1) {
                            constraintWidget4.S.u(this.f1767j);
                        }
                    }
                    if (constraintWidget8 != constraintWidget7) {
                        c10 = 3;
                        if (e.this.f1757z1 == 3 && constraintWidget.b0() && constraintWidget8 != constraintWidget && constraintWidget8.b0()) {
                            constraintWidget8.U.a(constraintWidget.U, 0);
                        } else {
                            int i29 = e.this.f1757z1;
                            if (i29 == 0) {
                                constraintWidget8.R.a(constraintWidget7.R, 0);
                            } else if (i29 == i11) {
                                constraintWidget8.T.a(constraintWidget7.T, 0);
                            } else if (z12) {
                                constraintWidget8.R.a(this.f1762e, this.f1766i);
                                constraintWidget8.T.a(this.f1764g, this.f1768k);
                            } else {
                                constraintWidget8.R.a(constraintWidget7.R, 0);
                                constraintWidget8.T.a(constraintWidget7.T, 0);
                            }
                        }
                    } else {
                        c10 = 3;
                    }
                }
                i26++;
                c11 = c10;
                constraintWidget4 = constraintWidget8;
            }
        }

        public int e() {
            return this.f1758a == 1 ? this.f1770m - e.this.f1755x1 : this.f1770m;
        }

        public int f() {
            return this.f1758a == 0 ? this.f1769l - e.this.f1754w1 : this.f1769l;
        }

        public void g(int i10) {
            int i11 = this.f1773p;
            if (i11 == 0) {
                return;
            }
            int i12 = this.f1772o;
            int i13 = i10 / i11;
            for (int i14 = 0; i14 < i12 && this.f1771n + i14 < e.this.I1; i14++) {
                ConstraintWidget constraintWidget = e.this.H1[this.f1771n + i14];
                if (this.f1758a == 0) {
                    if (constraintWidget != null && constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f1598w == 0) {
                        e.this.I1(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i13, constraintWidget.V(), constraintWidget.z());
                    }
                } else if (constraintWidget != null && constraintWidget.V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f1600x == 0) {
                    int i15 = i13;
                    e.this.I1(constraintWidget, constraintWidget.C(), constraintWidget.Y(), ConstraintWidget.DimensionBehaviour.FIXED, i15);
                    i13 = i15;
                }
            }
            h();
        }

        public void i(int i10) {
            this.f1771n = i10;
        }

        public void j(int i10, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i11, int i12, int i13, int i14, int i15) {
            this.f1758a = i10;
            this.f1761d = constraintAnchor;
            this.f1762e = constraintAnchor2;
            this.f1763f = constraintAnchor3;
            this.f1764g = constraintAnchor4;
            this.f1765h = i11;
            this.f1766i = i12;
            this.f1767j = i13;
            this.f1768k = i14;
            this.f1774q = i15;
        }
    }

    private void o2(boolean z10) {
        ConstraintWidget constraintWidget;
        float f10;
        int i10;
        if (this.G1 == null || this.F1 == null || this.E1 == null) {
            return;
        }
        for (int i11 = 0; i11 < this.I1; i11++) {
            this.H1[i11].x0();
        }
        int[] iArr = this.G1;
        int i12 = iArr[0];
        int i13 = iArr[1];
        float f11 = this.f1748q1;
        ConstraintWidget constraintWidget2 = null;
        int i14 = 0;
        while (i14 < i12) {
            if (z10) {
                i10 = (i12 - i14) - 1;
                f10 = 1.0f - this.f1748q1;
            } else {
                f10 = f11;
                i10 = i14;
            }
            ConstraintWidget constraintWidget3 = this.F1[i10];
            if (constraintWidget3 != null && constraintWidget3.X() != 8) {
                if (i14 == 0) {
                    constraintWidget3.l(constraintWidget3.Q, this.Q, E1());
                    constraintWidget3.S0(this.f1742k1);
                    constraintWidget3.R0(f10);
                }
                if (i14 == i12 - 1) {
                    constraintWidget3.l(constraintWidget3.S, this.S, F1());
                }
                if (i14 > 0 && constraintWidget2 != null) {
                    constraintWidget3.l(constraintWidget3.Q, constraintWidget2.S, this.f1754w1);
                    constraintWidget2.l(constraintWidget2.S, constraintWidget3.Q, 0);
                }
                constraintWidget2 = constraintWidget3;
            }
            i14++;
            f11 = f10;
        }
        for (int i15 = 0; i15 < i13; i15++) {
            ConstraintWidget constraintWidget4 = this.E1[i15];
            if (constraintWidget4 != null && constraintWidget4.X() != 8) {
                if (i15 == 0) {
                    constraintWidget4.l(constraintWidget4.R, this.R, G1());
                    constraintWidget4.j1(this.f1743l1);
                    constraintWidget4.i1(this.f1749r1);
                }
                if (i15 == i13 - 1) {
                    constraintWidget4.l(constraintWidget4.T, this.T, D1());
                }
                if (i15 > 0 && constraintWidget2 != null) {
                    constraintWidget4.l(constraintWidget4.R, constraintWidget2.T, this.f1755x1);
                    constraintWidget2.l(constraintWidget2.T, constraintWidget4.R, 0);
                }
                constraintWidget2 = constraintWidget4;
            }
        }
        for (int i16 = 0; i16 < i12; i16++) {
            for (int i17 = 0; i17 < i13; i17++) {
                int i18 = (i17 * i12) + i16;
                if (this.C1 == 1) {
                    i18 = (i16 * i13) + i17;
                }
                ConstraintWidget[] constraintWidgetArr = this.H1;
                if (i18 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i18]) != null && constraintWidget.X() != 8) {
                    ConstraintWidget constraintWidget5 = this.F1[i16];
                    ConstraintWidget constraintWidget6 = this.E1[i17];
                    if (constraintWidget != constraintWidget5) {
                        constraintWidget.l(constraintWidget.Q, constraintWidget5.Q, 0);
                        constraintWidget.l(constraintWidget.S, constraintWidget5.S, 0);
                    }
                    if (constraintWidget != constraintWidget6) {
                        constraintWidget.l(constraintWidget.R, constraintWidget6.R, 0);
                        constraintWidget.l(constraintWidget.T, constraintWidget6.T, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int p2(ConstraintWidget constraintWidget, int i10) {
        ConstraintWidget constraintWidget2;
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i11 = constraintWidget.f1600x;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (constraintWidget.E * i10);
                if (i12 != constraintWidget.z()) {
                    constraintWidget.d1(true);
                    I1(constraintWidget, constraintWidget.C(), constraintWidget.Y(), ConstraintWidget.DimensionBehaviour.FIXED, i12);
                }
                return i12;
            }
            constraintWidget2 = constraintWidget;
            if (i11 == 1) {
                return constraintWidget2.z();
            }
            if (i11 == 3) {
                return (int) ((constraintWidget2.Y() * constraintWidget2.f1565f0) + 0.5f);
            }
        } else {
            constraintWidget2 = constraintWidget;
        }
        return constraintWidget2.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int q2(ConstraintWidget constraintWidget, int i10) {
        ConstraintWidget constraintWidget2;
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i11 = constraintWidget.f1598w;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (constraintWidget.B * i10);
                if (i12 != constraintWidget.Y()) {
                    constraintWidget.d1(true);
                    I1(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i12, constraintWidget.V(), constraintWidget.z());
                }
                return i12;
            }
            constraintWidget2 = constraintWidget;
            if (i11 == 1) {
                return constraintWidget2.Y();
            }
            if (i11 == 3) {
                return (int) ((constraintWidget2.z() * constraintWidget2.f1565f0) + 0.5f);
            }
        } else {
            constraintWidget2 = constraintWidget;
        }
        return constraintWidget2.Y();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:119:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:122:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00d3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x006a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0078  */
    /* JADX WARN: Code duplicated, block: B:54:0x0080  */
    /* JADX WARN: Code duplicated, block: B:57:0x0088  */
    /* JADX WARN: Code duplicated, block: B:61:0x0090  */
    /* JADX WARN: Code duplicated, block: B:64:0x0097  */
    /* JADX WARN: Code duplicated, block: B:66:0x009a  */
    /* JADX WARN: Code duplicated, block: B:68:0x009f  */
    /* JADX WARN: Code duplicated, block: B:72:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:89:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:45:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private void r2(androidx.constraintlayout.core.widgets.ConstraintWidget[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.e.r2(androidx.constraintlayout.core.widgets.ConstraintWidget[], int, int, int, int[]):void");
    }

    private void s2(ConstraintWidget[] constraintWidgetArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        e eVar;
        int i14;
        ConstraintAnchor constraintAnchor;
        int i15;
        e eVar2 = this;
        if (i10 == 0) {
            return;
        }
        eVar2.D1.clear();
        int i16 = i12;
        a aVar = eVar2.new a(i11, eVar2.Q, eVar2.R, eVar2.S, eVar2.T, i16);
        eVar2.D1.add(aVar);
        if (i11 == 0) {
            i13 = 0;
            int i17 = 0;
            int i18 = 0;
            while (i18 < i10) {
                ConstraintWidget constraintWidget = constraintWidgetArr[i18];
                int iQ2 = eVar2.q2(constraintWidget, i16);
                if (constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i19 = i13;
                boolean z10 = (i17 == i16 || (eVar2.f1754w1 + i17) + iQ2 > i16) && aVar.f1759b != null;
                if (!z10 && i18 > 0 && (i15 = eVar2.B1) > 0 && i18 % i15 == 0) {
                    z10 = true;
                }
                if (z10) {
                    aVar = eVar2.new a(i11, eVar2.Q, eVar2.R, eVar2.S, eVar2.T, i16);
                    aVar.i(i18);
                    eVar2.D1.add(aVar);
                } else {
                    if (i18 > 0) {
                        i17 += eVar2.f1754w1 + iQ2;
                    }
                    aVar.b(constraintWidget);
                    i18++;
                    i13 = i19;
                }
                i17 = iQ2;
                aVar.b(constraintWidget);
                i18++;
                i13 = i19;
            }
        } else {
            i13 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i21 < i10) {
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i21];
                int iP2 = eVar2.p2(constraintWidget2, i16);
                if (constraintWidget2.V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i22 = i13;
                boolean z11 = (i20 == i16 || (eVar2.f1755x1 + i20) + iP2 > i16) && aVar.f1759b != null;
                if (!z11 && i21 > 0 && (i14 = eVar2.B1) > 0 && i21 % i14 == 0) {
                    z11 = true;
                }
                if (z11) {
                    aVar = eVar2.new a(i11, eVar2.Q, eVar2.R, eVar2.S, eVar2.T, i16);
                    eVar = eVar2;
                    aVar.i(i21);
                    eVar.D1.add(aVar);
                } else {
                    eVar = eVar2;
                    if (i21 > 0) {
                        i20 += eVar.f1755x1 + iP2;
                    }
                    aVar.b(constraintWidget2);
                    i21++;
                    i16 = i12;
                    i13 = i22;
                    eVar2 = eVar;
                }
                i20 = iP2;
                aVar.b(constraintWidget2);
                i21++;
                i16 = i12;
                i13 = i22;
                eVar2 = eVar;
            }
        }
        e eVar3 = eVar2;
        int size = eVar3.D1.size();
        ConstraintAnchor constraintAnchor2 = eVar3.Q;
        ConstraintAnchor constraintAnchor3 = eVar3.R;
        ConstraintAnchor constraintAnchor4 = eVar3.S;
        ConstraintAnchor constraintAnchor5 = eVar3.T;
        int iE1 = eVar3.E1();
        int iG1 = eVar3.G1();
        int iF1 = eVar3.F1();
        int iD1 = eVar3.D1();
        ConstraintWidget.DimensionBehaviour dimensionBehaviourC = eVar3.C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z12 = dimensionBehaviourC == dimensionBehaviour || eVar3.V() == dimensionBehaviour;
        if (i13 > 0 && z12) {
            for (int i23 = 0; i23 < size; i23++) {
                a aVar2 = (a) eVar3.D1.get(i23);
                if (i11 == 0) {
                    aVar2.g(i12 - aVar2.f());
                } else {
                    aVar2.g(i12 - aVar2.e());
                }
            }
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchor2;
        int iD2 = iD1;
        int i24 = 0;
        int iF2 = iF1;
        int i25 = iG1;
        int i26 = iE1;
        ConstraintAnchor constraintAnchor7 = constraintAnchor5;
        ConstraintAnchor constraintAnchor8 = constraintAnchor4;
        ConstraintAnchor constraintAnchor9 = constraintAnchor3;
        int i27 = 0;
        for (int i28 = 0; i28 < size; i28++) {
            a aVar3 = (a) eVar3.D1.get(i28);
            if (i11 == 0) {
                if (i28 < size - 1) {
                    constraintAnchor7 = ((a) eVar3.D1.get(i28 + 1)).f1759b.R;
                    iD2 = 0;
                } else {
                    constraintAnchor7 = eVar3.T;
                    iD2 = eVar3.D1();
                }
                ConstraintAnchor constraintAnchor10 = aVar3.f1759b.T;
                int i29 = i27;
                aVar3.j(i11, constraintAnchor6, constraintAnchor9, constraintAnchor8, constraintAnchor7, i26, i25, iF2, iD2, i12);
                int iMax = Math.max(i24, aVar3.f());
                int iE = aVar3.e() + i29;
                if (i28 > 0) {
                    iE += eVar3.f1755x1;
                }
                i27 = iE;
                i24 = iMax;
                constraintAnchor9 = constraintAnchor10;
                i25 = 0;
            } else {
                int i30 = i24;
                int i31 = i27;
                if (i28 < size - 1) {
                    constraintAnchor = ((a) eVar3.D1.get(i28 + 1)).f1759b.Q;
                    iF2 = 0;
                } else {
                    constraintAnchor = eVar3.S;
                    iF2 = eVar3.F1();
                }
                constraintAnchor8 = constraintAnchor;
                ConstraintAnchor constraintAnchor11 = aVar3.f1759b.S;
                aVar3.j(i11, constraintAnchor6, constraintAnchor9, constraintAnchor8, constraintAnchor7, i26, i25, iF2, iD2, i12);
                int iF = aVar3.f() + i30;
                int iMax2 = Math.max(i31, aVar3.e());
                if (i28 > 0) {
                    iF += eVar3.f1754w1;
                }
                int i32 = iF;
                i27 = iMax2;
                i24 = i32;
                i26 = 0;
                constraintAnchor6 = constraintAnchor11;
            }
        }
        iArr[0] = i24;
        iArr[1] = i27;
    }

    private void t2(ConstraintWidget[] constraintWidgetArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        e eVar;
        int i14;
        ConstraintAnchor constraintAnchor;
        int i15;
        e eVar2 = this;
        if (i10 == 0) {
            return;
        }
        eVar2.D1.clear();
        int i16 = i12;
        a aVar = eVar2.new a(i11, eVar2.Q, eVar2.R, eVar2.S, eVar2.T, i16);
        eVar2.D1.add(aVar);
        boolean z10 = true;
        if (i11 == 0) {
            int i17 = 0;
            i13 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i19 < i10) {
                i17++;
                ConstraintWidget constraintWidget = constraintWidgetArr[i19];
                int iQ2 = eVar2.q2(constraintWidget, i16);
                if (constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i20 = i13;
                boolean z11 = (i18 == i16 || (eVar2.f1754w1 + i18) + iQ2 > i16) && aVar.f1759b != null;
                if (!z11 && i19 > 0 && (i15 = eVar2.B1) > 0 && i17 > i15) {
                    z11 = true;
                }
                if (z11) {
                    aVar = eVar2.new a(i11, eVar2.Q, eVar2.R, eVar2.S, eVar2.T, i16);
                    aVar.i(i19);
                    eVar2.D1.add(aVar);
                    i17 = 1;
                } else {
                    if (i19 > 0) {
                        i18 += eVar2.f1754w1 + iQ2;
                    }
                    aVar.b(constraintWidget);
                    i19++;
                    i13 = i20;
                }
                i18 = iQ2;
                aVar.b(constraintWidget);
                i19++;
                i13 = i20;
            }
        } else {
            int i21 = 0;
            i13 = 0;
            int i22 = 0;
            int i23 = 0;
            while (i23 < i10) {
                i21++;
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i23];
                int iP2 = eVar2.p2(constraintWidget2, i16);
                if (constraintWidget2.V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i24 = i13;
                boolean z12 = (i22 == i16 || (eVar2.f1755x1 + i22) + iP2 > i16) && aVar.f1759b != null;
                if (!z12 && i23 > 0 && (i14 = eVar2.B1) > 0 && i21 > i14) {
                    z12 = true;
                }
                if (z12) {
                    aVar = eVar2.new a(i11, eVar2.Q, eVar2.R, eVar2.S, eVar2.T, i16);
                    eVar = eVar2;
                    aVar.i(i23);
                    eVar.D1.add(aVar);
                    i21 = 1;
                } else {
                    eVar = eVar2;
                    if (i23 > 0) {
                        i22 += eVar.f1755x1 + iP2;
                    }
                    aVar.b(constraintWidget2);
                    i23++;
                    i16 = i12;
                    i13 = i24;
                    eVar2 = eVar;
                }
                i22 = iP2;
                aVar.b(constraintWidget2);
                i23++;
                i16 = i12;
                i13 = i24;
                eVar2 = eVar;
            }
        }
        e eVar3 = eVar2;
        int size = eVar3.D1.size();
        ConstraintAnchor constraintAnchor2 = eVar3.Q;
        ConstraintAnchor constraintAnchor3 = eVar3.R;
        ConstraintAnchor constraintAnchor4 = eVar3.S;
        ConstraintAnchor constraintAnchor5 = eVar3.T;
        int iE1 = eVar3.E1();
        int iG1 = eVar3.G1();
        int iF1 = eVar3.F1();
        int iD1 = eVar3.D1();
        ConstraintWidget.DimensionBehaviour dimensionBehaviourC = eVar3.C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z13 = dimensionBehaviourC == dimensionBehaviour || eVar3.V() == dimensionBehaviour;
        if (i13 > 0 && z13) {
            for (int i25 = 0; i25 < size; i25++) {
                a aVar2 = (a) eVar3.D1.get(i25);
                if (i11 == 0) {
                    aVar2.g(i12 - aVar2.f());
                } else {
                    aVar2.g(i12 - aVar2.e());
                }
            }
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchor3;
        int iD2 = iD1;
        int i26 = 0;
        int i27 = 0;
        int iF2 = iF1;
        int i28 = iG1;
        int i29 = iE1;
        ConstraintAnchor constraintAnchor7 = constraintAnchor5;
        ConstraintAnchor constraintAnchor8 = constraintAnchor4;
        ConstraintAnchor constraintAnchor9 = constraintAnchor2;
        int i30 = 0;
        while (i27 < size) {
            a aVar3 = (a) eVar3.D1.get(i27);
            if (i11 == 0) {
                if (i27 < size - 1) {
                    constraintAnchor7 = ((a) eVar3.D1.get(i27 + 1)).f1759b.R;
                    iD2 = 0;
                } else {
                    constraintAnchor7 = eVar3.T;
                    iD2 = eVar3.D1();
                }
                ConstraintAnchor constraintAnchor10 = aVar3.f1759b.T;
                int i31 = i26;
                aVar3.j(i11, constraintAnchor9, constraintAnchor6, constraintAnchor8, constraintAnchor7, i29, i28, iF2, iD2, i12);
                int iMax = Math.max(i30, aVar3.f());
                int iE = aVar3.e() + i31;
                if (i27 > 0) {
                    iE += eVar3.f1755x1;
                }
                i26 = iE;
                i30 = iMax;
                constraintAnchor6 = constraintAnchor10;
                i28 = 0;
            } else {
                int i32 = i26;
                int i33 = i30;
                if (i27 < size - 1) {
                    constraintAnchor = ((a) eVar3.D1.get(i27 + 1)).f1759b.Q;
                    iF2 = 0;
                } else {
                    constraintAnchor = eVar3.S;
                    iF2 = eVar3.F1();
                }
                constraintAnchor8 = constraintAnchor;
                ConstraintAnchor constraintAnchor11 = aVar3.f1759b.S;
                aVar3.j(i11, constraintAnchor9, constraintAnchor6, constraintAnchor8, constraintAnchor7, i29, i28, iF2, iD2, i12);
                int iF = aVar3.f() + i33;
                int iMax2 = Math.max(i32, aVar3.e());
                if (i27 > 0) {
                    iF += eVar3.f1754w1;
                }
                int i34 = iF;
                i26 = iMax2;
                i30 = i34;
                i29 = 0;
                constraintAnchor9 = constraintAnchor11;
            }
            i27++;
            z10 = z10;
        }
        iArr[0] = i30;
        iArr[z10 ? 1 : 0] = i26;
    }

    private void u2(ConstraintWidget[] constraintWidgetArr, int i10, int i11, int i12, int[] iArr) {
        a aVar;
        if (i10 == 0) {
            return;
        }
        if (this.D1.size() == 0) {
            aVar = new a(i11, this.Q, this.R, this.S, this.T, i12);
            this.D1.add(aVar);
        } else {
            a aVar2 = (a) this.D1.get(0);
            aVar2.c();
            aVar2.j(i11, this.Q, this.R, this.S, this.T, E1(), G1(), F1(), D1(), i12);
            aVar = aVar2;
        }
        for (int i13 = 0; i13 < i10; i13++) {
            aVar.b(constraintWidgetArr[i13]);
        }
        iArr[0] = aVar.f();
        iArr[1] = aVar.e();
    }

    public void A2(float f10) {
        this.f1748q1 = f10;
    }

    public void B2(int i10) {
        this.f1754w1 = i10;
    }

    public void C2(int i10) {
        this.f1742k1 = i10;
    }

    public void D2(float f10) {
        this.f1752u1 = f10;
    }

    public void E2(int i10) {
        this.f1746o1 = i10;
    }

    public void F2(float f10) {
        this.f1753v1 = f10;
    }

    public void G2(int i10) {
        this.f1747p1 = i10;
    }

    @Override // androidx.constraintlayout.core.widgets.i
    public void H1(int i10, int i11, int i12, int i13) {
        int i14;
        ConstraintWidget[] constraintWidgetArr;
        if (this.W0 > 0 && !J1()) {
            M1(0, 0);
            L1(false);
            return;
        }
        int iE1 = E1();
        int iF1 = F1();
        int iG1 = G1();
        int iD1 = D1();
        int[] iArr = new int[2];
        int i15 = (i11 - iE1) - iF1;
        int i16 = this.C1;
        if (i16 == 1) {
            i15 = (i13 - iG1) - iD1;
        }
        int i17 = i15;
        if (i16 == 0) {
            if (this.f1742k1 == -1) {
                this.f1742k1 = 0;
            }
            if (this.f1743l1 == -1) {
                this.f1743l1 = 0;
            }
        } else {
            if (this.f1742k1 == -1) {
                this.f1742k1 = 0;
            }
            if (this.f1743l1 == -1) {
                this.f1743l1 = 0;
            }
        }
        ConstraintWidget[] constraintWidgetArr2 = this.V0;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            i14 = this.W0;
            if (i18 >= i14) {
                break;
            }
            if (this.V0[i18].X() == 8) {
                i19++;
            }
            i18++;
        }
        if (i19 > 0) {
            ConstraintWidget[] constraintWidgetArr3 = new ConstraintWidget[i14 - i19];
            int i20 = 0;
            i14 = 0;
            while (i20 < this.W0) {
                ConstraintWidget constraintWidget = this.V0[i20];
                ConstraintWidget[] constraintWidgetArr4 = constraintWidgetArr3;
                if (constraintWidget.X() != 8) {
                    constraintWidgetArr4[i14] = constraintWidget;
                    i14++;
                }
                i20++;
                constraintWidgetArr3 = constraintWidgetArr4;
            }
            constraintWidgetArr = constraintWidgetArr3;
        } else {
            constraintWidgetArr = constraintWidgetArr2;
        }
        int i21 = i14;
        this.H1 = constraintWidgetArr;
        this.I1 = i21;
        int i22 = this.A1;
        if (i22 == 0) {
            u2(constraintWidgetArr, i21, this.C1, i17, iArr);
        } else if (i22 == 1) {
            s2(constraintWidgetArr, i21, this.C1, i17, iArr);
        } else if (i22 == 2) {
            r2(constraintWidgetArr, i21, this.C1, i17, iArr);
        } else if (i22 == 3) {
            t2(constraintWidgetArr, i21, this.C1, i17, iArr);
        }
        int iMin = iArr[0] + iE1 + iF1;
        int iMin2 = iArr[1] + iG1 + iD1;
        if (i10 == 1073741824) {
            iMin = i11;
        } else if (i10 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i11);
        } else if (i10 != 0) {
            iMin = 0;
        }
        if (i12 == 1073741824) {
            iMin2 = i13;
        } else if (i12 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i13);
        } else if (i12 != 0) {
            iMin2 = 0;
        }
        M1(iMin, iMin2);
        p1(iMin);
        Q0(iMin2);
        L1(this.W0 > 0);
    }

    public void H2(int i10) {
        this.B1 = i10;
    }

    public void I2(int i10) {
        this.C1 = i10;
    }

    public void J2(int i10) {
        this.f1757z1 = i10;
    }

    public void K2(float f10) {
        this.f1749r1 = f10;
    }

    public void L2(int i10) {
        this.f1755x1 = i10;
    }

    public void M2(int i10) {
        this.f1743l1 = i10;
    }

    public void N2(int i10) {
        this.A1 = i10;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void g(androidx.constraintlayout.core.d dVar, boolean z10) {
        super.g(dVar, z10);
        boolean z11 = M() != null && ((d) M()).V1();
        int i10 = this.A1;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = this.D1.size();
                int i11 = 0;
                while (i11 < size) {
                    ((a) this.D1.get(i11)).d(z11, i11, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 == 2) {
                o2(z11);
            } else if (i10 == 3) {
                int size2 = this.D1.size();
                int i12 = 0;
                while (i12 < size2) {
                    ((a) this.D1.get(i12)).d(z11, i12, i12 == size2 + (-1));
                    i12++;
                }
            }
        } else if (this.D1.size() > 0) {
            ((a) this.D1.get(0)).d(z11, 0, true);
        }
        L1(false);
    }

    @Override // y.b, androidx.constraintlayout.core.widgets.ConstraintWidget
    public void n(ConstraintWidget constraintWidget, HashMap map) {
        super.n(constraintWidget, map);
        e eVar = (e) constraintWidget;
        this.f1742k1 = eVar.f1742k1;
        this.f1743l1 = eVar.f1743l1;
        this.f1744m1 = eVar.f1744m1;
        this.f1745n1 = eVar.f1745n1;
        this.f1746o1 = eVar.f1746o1;
        this.f1747p1 = eVar.f1747p1;
        this.f1748q1 = eVar.f1748q1;
        this.f1749r1 = eVar.f1749r1;
        this.f1750s1 = eVar.f1750s1;
        this.f1751t1 = eVar.f1751t1;
        this.f1752u1 = eVar.f1752u1;
        this.f1753v1 = eVar.f1753v1;
        this.f1754w1 = eVar.f1754w1;
        this.f1755x1 = eVar.f1755x1;
        this.f1756y1 = eVar.f1756y1;
        this.f1757z1 = eVar.f1757z1;
        this.A1 = eVar.A1;
        this.B1 = eVar.B1;
        this.C1 = eVar.C1;
    }

    public void v2(float f10) {
        this.f1750s1 = f10;
    }

    public void w2(int i10) {
        this.f1744m1 = i10;
    }

    public void x2(float f10) {
        this.f1751t1 = f10;
    }

    public void y2(int i10) {
        this.f1745n1 = i10;
    }

    public void z2(int i10) {
        this.f1756y1 = i10;
    }
}

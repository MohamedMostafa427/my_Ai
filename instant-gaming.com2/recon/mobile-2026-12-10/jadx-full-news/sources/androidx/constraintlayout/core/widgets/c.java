package androidx.constraintlayout.core.widgets;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ConstraintWidget f1699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ConstraintWidget f1700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ConstraintWidget f1701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ConstraintWidget f1702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ConstraintWidget f1703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected ConstraintWidget f1704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected ConstraintWidget f1705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList f1706h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f1707i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f1708j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f1709k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f1710l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f1711m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f1712n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f1713o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1714p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1715q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f1716r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f1717s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f1718t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f1719u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1720v;

    public c(ConstraintWidget constraintWidget, int i10, boolean z10) {
        this.f1699a = constraintWidget;
        this.f1714p = i10;
        this.f1715q = z10;
    }

    private void b() {
        int i10 = this.f1714p * 2;
        ConstraintWidget constraintWidget = this.f1699a;
        this.f1713o = true;
        ConstraintWidget constraintWidget2 = constraintWidget;
        boolean z10 = false;
        while (!z10) {
            this.f1707i++;
            ConstraintWidget[] constraintWidgetArr = constraintWidget.P0;
            int i11 = this.f1714p;
            ConstraintWidget constraintWidget3 = null;
            constraintWidgetArr[i11] = null;
            constraintWidget.O0[i11] = null;
            if (constraintWidget.X() != 8) {
                this.f1710l++;
                ConstraintWidget.DimensionBehaviour dimensionBehaviourW = constraintWidget.w(this.f1714p);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourW != dimensionBehaviour) {
                    this.f1711m += constraintWidget.G(this.f1714p);
                }
                int iF = this.f1711m + constraintWidget.Y[i10].f();
                this.f1711m = iF;
                int i12 = i10 + 1;
                this.f1711m = iF + constraintWidget.Y[i12].f();
                int iF2 = this.f1712n + constraintWidget.Y[i10].f();
                this.f1712n = iF2;
                this.f1712n = iF2 + constraintWidget.Y[i12].f();
                if (this.f1700b == null) {
                    this.f1700b = constraintWidget;
                }
                this.f1702d = constraintWidget;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f1562b0;
                int i13 = this.f1714p;
                if (dimensionBehaviourArr[i13] == dimensionBehaviour) {
                    int i14 = constraintWidget.f1607y[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f1708j++;
                        float f10 = constraintWidget.N0[i13];
                        if (f10 > 0.0f) {
                            this.f1709k += f10;
                        }
                        if (c(constraintWidget, i13)) {
                            if (f10 < 0.0f) {
                                this.f1716r = true;
                            } else {
                                this.f1717s = true;
                            }
                            if (this.f1706h == null) {
                                this.f1706h = new ArrayList();
                            }
                            this.f1706h.add(constraintWidget);
                        }
                        if (this.f1704f == null) {
                            this.f1704f = constraintWidget;
                        }
                        ConstraintWidget constraintWidget4 = this.f1705g;
                        if (constraintWidget4 != null) {
                            constraintWidget4.O0[this.f1714p] = constraintWidget;
                        }
                        this.f1705g = constraintWidget;
                    }
                    if (this.f1714p == 0) {
                        if (constraintWidget.f1603w != 0 || constraintWidget.f1609z != 0 || constraintWidget.A != 0) {
                            this.f1713o = false;
                        }
                    } else if (constraintWidget.f1605x != 0 || constraintWidget.C != 0 || constraintWidget.D != 0) {
                        this.f1713o = false;
                    }
                    if (constraintWidget.f1570f0 != 0.0f) {
                        this.f1713o = false;
                        this.f1719u = true;
                    }
                }
            }
            if (constraintWidget2 != constraintWidget) {
                constraintWidget2.P0[this.f1714p] = constraintWidget;
            }
            ConstraintAnchor constraintAnchor = constraintWidget.Y[i10 + 1].f1545f;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget5 = constraintAnchor.f1543d;
                ConstraintAnchor constraintAnchor2 = constraintWidget5.Y[i10].f1545f;
                if (constraintAnchor2 != null && constraintAnchor2.f1543d == constraintWidget) {
                    constraintWidget3 = constraintWidget5;
                }
            }
            if (constraintWidget3 == null) {
                constraintWidget3 = constraintWidget;
                z10 = true;
            }
            constraintWidget2 = constraintWidget;
            constraintWidget = constraintWidget3;
        }
        ConstraintWidget constraintWidget6 = this.f1700b;
        if (constraintWidget6 != null) {
            this.f1711m -= constraintWidget6.Y[i10].f();
        }
        ConstraintWidget constraintWidget7 = this.f1702d;
        if (constraintWidget7 != null) {
            this.f1711m -= constraintWidget7.Y[i10 + 1].f();
        }
        this.f1701c = constraintWidget;
        if (this.f1714p == 0 && this.f1715q) {
            this.f1703e = constraintWidget;
        } else {
            this.f1703e = this.f1699a;
        }
        this.f1718t = this.f1717s && this.f1716r;
    }

    private static boolean c(ConstraintWidget constraintWidget, int i10) {
        if (constraintWidget.X() == 8 || constraintWidget.f1562b0[i10] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            return false;
        }
        int i11 = constraintWidget.f1607y[i10];
        return i11 == 0 || i11 == 3;
    }

    public void a() {
        if (!this.f1720v) {
            b();
        }
        this.f1720v = true;
    }
}

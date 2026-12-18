package androidx.constraintlayout.core.widgets;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ConstraintWidget f1694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ConstraintWidget f1695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ConstraintWidget f1696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ConstraintWidget f1697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ConstraintWidget f1698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected ConstraintWidget f1699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected ConstraintWidget f1700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList f1701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f1702i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f1703j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f1704k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f1705l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f1706m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f1707n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f1708o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1709p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1710q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f1711r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f1712s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f1713t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f1714u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1715v;

    public c(ConstraintWidget constraintWidget, int i10, boolean z10) {
        this.f1694a = constraintWidget;
        this.f1709p = i10;
        this.f1710q = z10;
    }

    private void b() {
        int i10 = this.f1709p * 2;
        ConstraintWidget constraintWidget = this.f1694a;
        this.f1708o = true;
        ConstraintWidget constraintWidget2 = constraintWidget;
        boolean z10 = false;
        while (!z10) {
            this.f1702i++;
            ConstraintWidget[] constraintWidgetArr = constraintWidget.P0;
            int i11 = this.f1709p;
            ConstraintWidget constraintWidget3 = null;
            constraintWidgetArr[i11] = null;
            constraintWidget.O0[i11] = null;
            if (constraintWidget.X() != 8) {
                this.f1705l++;
                ConstraintWidget.DimensionBehaviour dimensionBehaviourW = constraintWidget.w(this.f1709p);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourW != dimensionBehaviour) {
                    this.f1706m += constraintWidget.G(this.f1709p);
                }
                int iF = this.f1706m + constraintWidget.Y[i10].f();
                this.f1706m = iF;
                int i12 = i10 + 1;
                this.f1706m = iF + constraintWidget.Y[i12].f();
                int iF2 = this.f1707n + constraintWidget.Y[i10].f();
                this.f1707n = iF2;
                this.f1707n = iF2 + constraintWidget.Y[i12].f();
                if (this.f1695b == null) {
                    this.f1695b = constraintWidget;
                }
                this.f1697d = constraintWidget;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f1557b0;
                int i13 = this.f1709p;
                if (dimensionBehaviourArr[i13] == dimensionBehaviour) {
                    int i14 = constraintWidget.f1602y[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f1703j++;
                        float f10 = constraintWidget.N0[i13];
                        if (f10 > 0.0f) {
                            this.f1704k += f10;
                        }
                        if (c(constraintWidget, i13)) {
                            if (f10 < 0.0f) {
                                this.f1711r = true;
                            } else {
                                this.f1712s = true;
                            }
                            if (this.f1701h == null) {
                                this.f1701h = new ArrayList();
                            }
                            this.f1701h.add(constraintWidget);
                        }
                        if (this.f1699f == null) {
                            this.f1699f = constraintWidget;
                        }
                        ConstraintWidget constraintWidget4 = this.f1700g;
                        if (constraintWidget4 != null) {
                            constraintWidget4.O0[this.f1709p] = constraintWidget;
                        }
                        this.f1700g = constraintWidget;
                    }
                    if (this.f1709p == 0) {
                        if (constraintWidget.f1598w != 0 || constraintWidget.f1604z != 0 || constraintWidget.A != 0) {
                            this.f1708o = false;
                        }
                    } else if (constraintWidget.f1600x != 0 || constraintWidget.C != 0 || constraintWidget.D != 0) {
                        this.f1708o = false;
                    }
                    if (constraintWidget.f1565f0 != 0.0f) {
                        this.f1708o = false;
                        this.f1714u = true;
                    }
                }
            }
            if (constraintWidget2 != constraintWidget) {
                constraintWidget2.P0[this.f1709p] = constraintWidget;
            }
            ConstraintAnchor constraintAnchor = constraintWidget.Y[i10 + 1].f1540f;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget5 = constraintAnchor.f1538d;
                ConstraintAnchor constraintAnchor2 = constraintWidget5.Y[i10].f1540f;
                if (constraintAnchor2 != null && constraintAnchor2.f1538d == constraintWidget) {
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
        ConstraintWidget constraintWidget6 = this.f1695b;
        if (constraintWidget6 != null) {
            this.f1706m -= constraintWidget6.Y[i10].f();
        }
        ConstraintWidget constraintWidget7 = this.f1697d;
        if (constraintWidget7 != null) {
            this.f1706m -= constraintWidget7.Y[i10 + 1].f();
        }
        this.f1696c = constraintWidget;
        if (this.f1709p == 0 && this.f1710q) {
            this.f1698e = constraintWidget;
        } else {
            this.f1698e = this.f1694a;
        }
        this.f1713t = this.f1712s && this.f1711r;
    }

    private static boolean c(ConstraintWidget constraintWidget, int i10) {
        if (constraintWidget.X() == 8 || constraintWidget.f1557b0[i10] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            return false;
        }
        int i11 = constraintWidget.f1602y[i10];
        return i11 == 0 || i11 == 3;
    }

    public void a() {
        if (!this.f1715v) {
            b();
        }
        this.f1715v = true;
    }
}

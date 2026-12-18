package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class l extends WidgetRun {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public DependencyNode f1691k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    e f1692l;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1693a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f1693a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1693a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1693a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.f1691k = dependencyNode;
        this.f1692l = null;
        this.f1641h.f1617e = DependencyNode.Type.TOP;
        this.f1642i.f1617e = DependencyNode.Type.BOTTOM;
        dependencyNode.f1617e = DependencyNode.Type.BASELINE;
        this.f1639f = 1;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, z.a
    public void a(z.a aVar) {
        float f10;
        float fX;
        float fX2;
        int i10;
        int i11 = a.f1693a[this.f1643j.ordinal()];
        if (i11 == 1) {
            p(aVar);
        } else if (i11 == 2) {
            o(aVar);
        } else if (i11 == 3) {
            ConstraintWidget constraintWidget = this.f1635b;
            n(aVar, constraintWidget.R, constraintWidget.T, 1);
            return;
        }
        e eVar = this.f1638e;
        if (eVar.f1615c && !eVar.f1622j && this.f1637d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f1635b;
            int i12 = constraintWidget2.f1600x;
            if (i12 == 2) {
                ConstraintWidget constraintWidgetM = constraintWidget2.M();
                if (constraintWidgetM != null) {
                    e eVar2 = constraintWidgetM.f1564f.f1638e;
                    if (eVar2.f1622j) {
                        this.f1638e.d((int) ((eVar2.f1619g * this.f1635b.E) + 0.5f));
                    }
                }
            } else if (i12 == 3 && constraintWidget2.f1562e.f1638e.f1622j) {
                int iY = constraintWidget2.y();
                if (iY != -1) {
                    if (iY == 0) {
                        ConstraintWidget constraintWidget3 = this.f1635b;
                        fX2 = constraintWidget3.f1562e.f1638e.f1619g * constraintWidget3.x();
                        i10 = (int) (fX2 + 0.5f);
                    } else if (iY != 1) {
                        i10 = 0;
                    } else {
                        ConstraintWidget constraintWidget4 = this.f1635b;
                        f10 = constraintWidget4.f1562e.f1638e.f1619g;
                        fX = constraintWidget4.x();
                    }
                    this.f1638e.d(i10);
                } else {
                    ConstraintWidget constraintWidget5 = this.f1635b;
                    f10 = constraintWidget5.f1562e.f1638e.f1619g;
                    fX = constraintWidget5.x();
                }
                fX2 = f10 / fX;
                i10 = (int) (fX2 + 0.5f);
                this.f1638e.d(i10);
            }
        }
        DependencyNode dependencyNode = this.f1641h;
        if (dependencyNode.f1615c) {
            DependencyNode dependencyNode2 = this.f1642i;
            if (dependencyNode2.f1615c) {
                if (dependencyNode.f1622j && dependencyNode2.f1622j && this.f1638e.f1622j) {
                    return;
                }
                if (!this.f1638e.f1622j && this.f1637d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget6 = this.f1635b;
                    if (constraintWidget6.f1598w == 0 && !constraintWidget6.m0()) {
                        DependencyNode dependencyNode3 = (DependencyNode) this.f1641h.f1624l.get(0);
                        DependencyNode dependencyNode4 = (DependencyNode) this.f1642i.f1624l.get(0);
                        int i13 = dependencyNode3.f1619g;
                        DependencyNode dependencyNode5 = this.f1641h;
                        int i14 = i13 + dependencyNode5.f1618f;
                        int i15 = dependencyNode4.f1619g + this.f1642i.f1618f;
                        dependencyNode5.d(i14);
                        this.f1642i.d(i15);
                        this.f1638e.d(i15 - i14);
                        return;
                    }
                }
                if (!this.f1638e.f1622j && this.f1637d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f1634a == 1 && this.f1641h.f1624l.size() > 0 && this.f1642i.f1624l.size() > 0) {
                    DependencyNode dependencyNode6 = (DependencyNode) this.f1641h.f1624l.get(0);
                    int i16 = (((DependencyNode) this.f1642i.f1624l.get(0)).f1619g + this.f1642i.f1618f) - (dependencyNode6.f1619g + this.f1641h.f1618f);
                    e eVar3 = this.f1638e;
                    int i17 = eVar3.f1677m;
                    if (i16 < i17) {
                        eVar3.d(i16);
                    } else {
                        eVar3.d(i17);
                    }
                }
                if (this.f1638e.f1622j && this.f1641h.f1624l.size() > 0 && this.f1642i.f1624l.size() > 0) {
                    DependencyNode dependencyNode7 = (DependencyNode) this.f1641h.f1624l.get(0);
                    DependencyNode dependencyNode8 = (DependencyNode) this.f1642i.f1624l.get(0);
                    int i18 = dependencyNode7.f1619g + this.f1641h.f1618f;
                    int i19 = dependencyNode8.f1619g + this.f1642i.f1618f;
                    float fT = this.f1635b.T();
                    if (dependencyNode7 == dependencyNode8) {
                        i18 = dependencyNode7.f1619g;
                        i19 = dependencyNode8.f1619g;
                        fT = 0.5f;
                    }
                    this.f1641h.d((int) (i18 + 0.5f + (((i19 - i18) - this.f1638e.f1619g) * fT)));
                    this.f1642i.d(this.f1641h.f1619g + this.f1638e.f1619g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void d() {
        ConstraintWidget constraintWidgetM;
        ConstraintWidget constraintWidgetM2;
        ConstraintWidget constraintWidget = this.f1635b;
        if (constraintWidget.f1554a) {
            this.f1638e.d(constraintWidget.z());
        }
        if (!this.f1638e.f1622j) {
            this.f1637d = this.f1635b.V();
            if (this.f1635b.b0()) {
                this.f1692l = new androidx.constraintlayout.core.widgets.analyzer.a(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f1637d;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidgetM2 = this.f1635b.M()) != null && constraintWidgetM2.V() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int iZ = (constraintWidgetM2.z() - this.f1635b.R.f()) - this.f1635b.T.f();
                    b(this.f1641h, constraintWidgetM2.f1564f.f1641h, this.f1635b.R.f());
                    b(this.f1642i, constraintWidgetM2.f1564f.f1642i, -this.f1635b.T.f());
                    this.f1638e.d(iZ);
                    return;
                }
                if (this.f1637d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f1638e.d(this.f1635b.z());
                }
            }
        } else if (this.f1637d == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidgetM = this.f1635b.M()) != null && constraintWidgetM.V() == ConstraintWidget.DimensionBehaviour.FIXED) {
            b(this.f1641h, constraintWidgetM.f1564f.f1641h, this.f1635b.R.f());
            b(this.f1642i, constraintWidgetM.f1564f.f1642i, -this.f1635b.T.f());
            return;
        }
        e eVar = this.f1638e;
        boolean z10 = eVar.f1622j;
        if (z10) {
            ConstraintWidget constraintWidget2 = this.f1635b;
            if (constraintWidget2.f1554a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.Y;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[2];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f1540f;
                if (constraintAnchor2 != null && constraintAnchorArr[3].f1540f != null) {
                    if (constraintWidget2.m0()) {
                        this.f1641h.f1618f = this.f1635b.Y[2].f();
                        this.f1642i.f1618f = -this.f1635b.Y[3].f();
                    } else {
                        DependencyNode dependencyNodeH = h(this.f1635b.Y[2]);
                        if (dependencyNodeH != null) {
                            b(this.f1641h, dependencyNodeH, this.f1635b.Y[2].f());
                        }
                        DependencyNode dependencyNodeH2 = h(this.f1635b.Y[3]);
                        if (dependencyNodeH2 != null) {
                            b(this.f1642i, dependencyNodeH2, -this.f1635b.Y[3].f());
                        }
                        this.f1641h.f1614b = true;
                        this.f1642i.f1614b = true;
                    }
                    if (this.f1635b.b0()) {
                        b(this.f1691k, this.f1641h, this.f1635b.r());
                        return;
                    }
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeH3 = h(constraintAnchor);
                    if (dependencyNodeH3 != null) {
                        b(this.f1641h, dependencyNodeH3, this.f1635b.Y[2].f());
                        b(this.f1642i, this.f1641h, this.f1638e.f1619g);
                        if (this.f1635b.b0()) {
                            b(this.f1691k, this.f1641h, this.f1635b.r());
                            return;
                        }
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[3];
                if (constraintAnchor3.f1540f != null) {
                    DependencyNode dependencyNodeH4 = h(constraintAnchor3);
                    if (dependencyNodeH4 != null) {
                        b(this.f1642i, dependencyNodeH4, -this.f1635b.Y[3].f());
                        b(this.f1641h, this.f1642i, -this.f1638e.f1619g);
                    }
                    if (this.f1635b.b0()) {
                        b(this.f1691k, this.f1641h, this.f1635b.r());
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor4 = constraintAnchorArr[4];
                if (constraintAnchor4.f1540f != null) {
                    DependencyNode dependencyNodeH5 = h(constraintAnchor4);
                    if (dependencyNodeH5 != null) {
                        b(this.f1691k, dependencyNodeH5, 0);
                        b(this.f1641h, this.f1691k, -this.f1635b.r());
                        b(this.f1642i, this.f1641h, this.f1638e.f1619g);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof y.a) || constraintWidget2.M() == null || this.f1635b.q(ConstraintAnchor.Type.CENTER).f1540f != null) {
                    return;
                }
                b(this.f1641h, this.f1635b.M().f1564f.f1641h, this.f1635b.a0());
                b(this.f1642i, this.f1641h, this.f1638e.f1619g);
                if (this.f1635b.b0()) {
                    b(this.f1691k, this.f1641h, this.f1635b.r());
                    return;
                }
                return;
            }
        }
        if (z10 || this.f1637d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            eVar.b(this);
        } else {
            ConstraintWidget constraintWidget3 = this.f1635b;
            int i10 = constraintWidget3.f1600x;
            if (i10 == 2) {
                ConstraintWidget constraintWidgetM3 = constraintWidget3.M();
                if (constraintWidgetM3 != null) {
                    e eVar2 = constraintWidgetM3.f1564f.f1638e;
                    this.f1638e.f1624l.add(eVar2);
                    eVar2.f1623k.add(this.f1638e);
                    e eVar3 = this.f1638e;
                    eVar3.f1614b = true;
                    eVar3.f1623k.add(this.f1641h);
                    this.f1638e.f1623k.add(this.f1642i);
                }
            } else if (i10 == 3 && !constraintWidget3.m0()) {
                ConstraintWidget constraintWidget4 = this.f1635b;
                if (constraintWidget4.f1598w != 3) {
                    e eVar4 = constraintWidget4.f1562e.f1638e;
                    this.f1638e.f1624l.add(eVar4);
                    eVar4.f1623k.add(this.f1638e);
                    e eVar5 = this.f1638e;
                    eVar5.f1614b = true;
                    eVar5.f1623k.add(this.f1641h);
                    this.f1638e.f1623k.add(this.f1642i);
                }
            }
        }
        ConstraintWidget constraintWidget5 = this.f1635b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget5.Y;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[2];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.f1540f;
        if (constraintAnchor6 != null && constraintAnchorArr2[3].f1540f != null) {
            if (constraintWidget5.m0()) {
                this.f1641h.f1618f = this.f1635b.Y[2].f();
                this.f1642i.f1618f = -this.f1635b.Y[3].f();
            } else {
                DependencyNode dependencyNodeH6 = h(this.f1635b.Y[2]);
                DependencyNode dependencyNodeH7 = h(this.f1635b.Y[3]);
                if (dependencyNodeH6 != null) {
                    dependencyNodeH6.b(this);
                }
                if (dependencyNodeH7 != null) {
                    dependencyNodeH7.b(this);
                }
                this.f1643j = WidgetRun.RunType.CENTER;
            }
            if (this.f1635b.b0()) {
                c(this.f1691k, this.f1641h, 1, this.f1692l);
            }
        } else if (constraintAnchor6 != null) {
            DependencyNode dependencyNodeH8 = h(constraintAnchor5);
            if (dependencyNodeH8 != null) {
                b(this.f1641h, dependencyNodeH8, this.f1635b.Y[2].f());
                c(this.f1642i, this.f1641h, 1, this.f1638e);
                if (this.f1635b.b0()) {
                    c(this.f1691k, this.f1641h, 1, this.f1692l);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.f1637d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour2 == dimensionBehaviour3 && this.f1635b.x() > 0.0f) {
                    j jVar = this.f1635b.f1562e;
                    if (jVar.f1637d == dimensionBehaviour3) {
                        jVar.f1638e.f1623k.add(this.f1638e);
                        this.f1638e.f1624l.add(this.f1635b.f1562e.f1638e);
                        this.f1638e.f1613a = this;
                    }
                }
            }
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[3];
            if (constraintAnchor7.f1540f != null) {
                DependencyNode dependencyNodeH9 = h(constraintAnchor7);
                if (dependencyNodeH9 != null) {
                    b(this.f1642i, dependencyNodeH9, -this.f1635b.Y[3].f());
                    c(this.f1641h, this.f1642i, -1, this.f1638e);
                    if (this.f1635b.b0()) {
                        c(this.f1691k, this.f1641h, 1, this.f1692l);
                    }
                }
            } else {
                ConstraintAnchor constraintAnchor8 = constraintAnchorArr2[4];
                if (constraintAnchor8.f1540f != null) {
                    DependencyNode dependencyNodeH10 = h(constraintAnchor8);
                    if (dependencyNodeH10 != null) {
                        b(this.f1691k, dependencyNodeH10, 0);
                        c(this.f1641h, this.f1691k, -1, this.f1692l);
                        c(this.f1642i, this.f1641h, 1, this.f1638e);
                    }
                } else if (!(constraintWidget5 instanceof y.a) && constraintWidget5.M() != null) {
                    b(this.f1641h, this.f1635b.M().f1564f.f1641h, this.f1635b.a0());
                    c(this.f1642i, this.f1641h, 1, this.f1638e);
                    if (this.f1635b.b0()) {
                        c(this.f1691k, this.f1641h, 1, this.f1692l);
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.f1637d;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour5 && this.f1635b.x() > 0.0f) {
                        j jVar2 = this.f1635b.f1562e;
                        if (jVar2.f1637d == dimensionBehaviour5) {
                            jVar2.f1638e.f1623k.add(this.f1638e);
                            this.f1638e.f1624l.add(this.f1635b.f1562e.f1638e);
                            this.f1638e.f1613a = this;
                        }
                    }
                }
            }
        }
        if (this.f1638e.f1624l.size() == 0) {
            this.f1638e.f1615c = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        DependencyNode dependencyNode = this.f1641h;
        if (dependencyNode.f1622j) {
            this.f1635b.s1(dependencyNode.f1619g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void f() {
        this.f1636c = null;
        this.f1641h.c();
        this.f1642i.c();
        this.f1691k.c();
        this.f1638e.c();
        this.f1640g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    boolean m() {
        return this.f1637d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f1635b.f1600x == 0;
    }

    void q() {
        this.f1640g = false;
        this.f1641h.c();
        this.f1641h.f1622j = false;
        this.f1642i.c();
        this.f1642i.f1622j = false;
        this.f1691k.c();
        this.f1691k.f1622j = false;
        this.f1638e.f1622j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f1635b.v();
    }
}

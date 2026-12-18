package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class l extends WidgetRun {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public DependencyNode f1696k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    e f1697l;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1698a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f1698a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1698a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1698a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.f1696k = dependencyNode;
        this.f1697l = null;
        this.f1646h.f1622e = DependencyNode.Type.TOP;
        this.f1647i.f1622e = DependencyNode.Type.BOTTOM;
        dependencyNode.f1622e = DependencyNode.Type.BASELINE;
        this.f1644f = 1;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, z.a
    public void a(z.a aVar) {
        float f10;
        float fX;
        float fX2;
        int i10;
        int i11 = a.f1698a[this.f1648j.ordinal()];
        if (i11 == 1) {
            p(aVar);
        } else if (i11 == 2) {
            o(aVar);
        } else if (i11 == 3) {
            ConstraintWidget constraintWidget = this.f1640b;
            n(aVar, constraintWidget.R, constraintWidget.T, 1);
            return;
        }
        e eVar = this.f1643e;
        if (eVar.f1620c && !eVar.f1627j && this.f1642d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f1640b;
            int i12 = constraintWidget2.f1605x;
            if (i12 == 2) {
                ConstraintWidget constraintWidgetM = constraintWidget2.M();
                if (constraintWidgetM != null) {
                    e eVar2 = constraintWidgetM.f1569f.f1643e;
                    if (eVar2.f1627j) {
                        this.f1643e.d((int) ((eVar2.f1624g * this.f1640b.E) + 0.5f));
                    }
                }
            } else if (i12 == 3 && constraintWidget2.f1567e.f1643e.f1627j) {
                int iY = constraintWidget2.y();
                if (iY != -1) {
                    if (iY == 0) {
                        ConstraintWidget constraintWidget3 = this.f1640b;
                        fX2 = constraintWidget3.f1567e.f1643e.f1624g * constraintWidget3.x();
                        i10 = (int) (fX2 + 0.5f);
                    } else if (iY != 1) {
                        i10 = 0;
                    } else {
                        ConstraintWidget constraintWidget4 = this.f1640b;
                        f10 = constraintWidget4.f1567e.f1643e.f1624g;
                        fX = constraintWidget4.x();
                    }
                    this.f1643e.d(i10);
                } else {
                    ConstraintWidget constraintWidget5 = this.f1640b;
                    f10 = constraintWidget5.f1567e.f1643e.f1624g;
                    fX = constraintWidget5.x();
                }
                fX2 = f10 / fX;
                i10 = (int) (fX2 + 0.5f);
                this.f1643e.d(i10);
            }
        }
        DependencyNode dependencyNode = this.f1646h;
        if (dependencyNode.f1620c) {
            DependencyNode dependencyNode2 = this.f1647i;
            if (dependencyNode2.f1620c) {
                if (dependencyNode.f1627j && dependencyNode2.f1627j && this.f1643e.f1627j) {
                    return;
                }
                if (!this.f1643e.f1627j && this.f1642d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget6 = this.f1640b;
                    if (constraintWidget6.f1603w == 0 && !constraintWidget6.m0()) {
                        DependencyNode dependencyNode3 = (DependencyNode) this.f1646h.f1629l.get(0);
                        DependencyNode dependencyNode4 = (DependencyNode) this.f1647i.f1629l.get(0);
                        int i13 = dependencyNode3.f1624g;
                        DependencyNode dependencyNode5 = this.f1646h;
                        int i14 = i13 + dependencyNode5.f1623f;
                        int i15 = dependencyNode4.f1624g + this.f1647i.f1623f;
                        dependencyNode5.d(i14);
                        this.f1647i.d(i15);
                        this.f1643e.d(i15 - i14);
                        return;
                    }
                }
                if (!this.f1643e.f1627j && this.f1642d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f1639a == 1 && this.f1646h.f1629l.size() > 0 && this.f1647i.f1629l.size() > 0) {
                    DependencyNode dependencyNode6 = (DependencyNode) this.f1646h.f1629l.get(0);
                    int i16 = (((DependencyNode) this.f1647i.f1629l.get(0)).f1624g + this.f1647i.f1623f) - (dependencyNode6.f1624g + this.f1646h.f1623f);
                    e eVar3 = this.f1643e;
                    int i17 = eVar3.f1682m;
                    if (i16 < i17) {
                        eVar3.d(i16);
                    } else {
                        eVar3.d(i17);
                    }
                }
                if (this.f1643e.f1627j && this.f1646h.f1629l.size() > 0 && this.f1647i.f1629l.size() > 0) {
                    DependencyNode dependencyNode7 = (DependencyNode) this.f1646h.f1629l.get(0);
                    DependencyNode dependencyNode8 = (DependencyNode) this.f1647i.f1629l.get(0);
                    int i18 = dependencyNode7.f1624g + this.f1646h.f1623f;
                    int i19 = dependencyNode8.f1624g + this.f1647i.f1623f;
                    float fT = this.f1640b.T();
                    if (dependencyNode7 == dependencyNode8) {
                        i18 = dependencyNode7.f1624g;
                        i19 = dependencyNode8.f1624g;
                        fT = 0.5f;
                    }
                    this.f1646h.d((int) (i18 + 0.5f + (((i19 - i18) - this.f1643e.f1624g) * fT)));
                    this.f1647i.d(this.f1646h.f1624g + this.f1643e.f1624g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void d() {
        ConstraintWidget constraintWidgetM;
        ConstraintWidget constraintWidgetM2;
        ConstraintWidget constraintWidget = this.f1640b;
        if (constraintWidget.f1559a) {
            this.f1643e.d(constraintWidget.z());
        }
        if (!this.f1643e.f1627j) {
            this.f1642d = this.f1640b.V();
            if (this.f1640b.b0()) {
                this.f1697l = new androidx.constraintlayout.core.widgets.analyzer.a(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f1642d;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidgetM2 = this.f1640b.M()) != null && constraintWidgetM2.V() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int iZ = (constraintWidgetM2.z() - this.f1640b.R.f()) - this.f1640b.T.f();
                    b(this.f1646h, constraintWidgetM2.f1569f.f1646h, this.f1640b.R.f());
                    b(this.f1647i, constraintWidgetM2.f1569f.f1647i, -this.f1640b.T.f());
                    this.f1643e.d(iZ);
                    return;
                }
                if (this.f1642d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f1643e.d(this.f1640b.z());
                }
            }
        } else if (this.f1642d == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidgetM = this.f1640b.M()) != null && constraintWidgetM.V() == ConstraintWidget.DimensionBehaviour.FIXED) {
            b(this.f1646h, constraintWidgetM.f1569f.f1646h, this.f1640b.R.f());
            b(this.f1647i, constraintWidgetM.f1569f.f1647i, -this.f1640b.T.f());
            return;
        }
        e eVar = this.f1643e;
        boolean z10 = eVar.f1627j;
        if (z10) {
            ConstraintWidget constraintWidget2 = this.f1640b;
            if (constraintWidget2.f1559a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.Y;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[2];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f1545f;
                if (constraintAnchor2 != null && constraintAnchorArr[3].f1545f != null) {
                    if (constraintWidget2.m0()) {
                        this.f1646h.f1623f = this.f1640b.Y[2].f();
                        this.f1647i.f1623f = -this.f1640b.Y[3].f();
                    } else {
                        DependencyNode dependencyNodeH = h(this.f1640b.Y[2]);
                        if (dependencyNodeH != null) {
                            b(this.f1646h, dependencyNodeH, this.f1640b.Y[2].f());
                        }
                        DependencyNode dependencyNodeH2 = h(this.f1640b.Y[3]);
                        if (dependencyNodeH2 != null) {
                            b(this.f1647i, dependencyNodeH2, -this.f1640b.Y[3].f());
                        }
                        this.f1646h.f1619b = true;
                        this.f1647i.f1619b = true;
                    }
                    if (this.f1640b.b0()) {
                        b(this.f1696k, this.f1646h, this.f1640b.r());
                        return;
                    }
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeH3 = h(constraintAnchor);
                    if (dependencyNodeH3 != null) {
                        b(this.f1646h, dependencyNodeH3, this.f1640b.Y[2].f());
                        b(this.f1647i, this.f1646h, this.f1643e.f1624g);
                        if (this.f1640b.b0()) {
                            b(this.f1696k, this.f1646h, this.f1640b.r());
                            return;
                        }
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[3];
                if (constraintAnchor3.f1545f != null) {
                    DependencyNode dependencyNodeH4 = h(constraintAnchor3);
                    if (dependencyNodeH4 != null) {
                        b(this.f1647i, dependencyNodeH4, -this.f1640b.Y[3].f());
                        b(this.f1646h, this.f1647i, -this.f1643e.f1624g);
                    }
                    if (this.f1640b.b0()) {
                        b(this.f1696k, this.f1646h, this.f1640b.r());
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor4 = constraintAnchorArr[4];
                if (constraintAnchor4.f1545f != null) {
                    DependencyNode dependencyNodeH5 = h(constraintAnchor4);
                    if (dependencyNodeH5 != null) {
                        b(this.f1696k, dependencyNodeH5, 0);
                        b(this.f1646h, this.f1696k, -this.f1640b.r());
                        b(this.f1647i, this.f1646h, this.f1643e.f1624g);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof y.a) || constraintWidget2.M() == null || this.f1640b.q(ConstraintAnchor.Type.CENTER).f1545f != null) {
                    return;
                }
                b(this.f1646h, this.f1640b.M().f1569f.f1646h, this.f1640b.a0());
                b(this.f1647i, this.f1646h, this.f1643e.f1624g);
                if (this.f1640b.b0()) {
                    b(this.f1696k, this.f1646h, this.f1640b.r());
                    return;
                }
                return;
            }
        }
        if (z10 || this.f1642d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            eVar.b(this);
        } else {
            ConstraintWidget constraintWidget3 = this.f1640b;
            int i10 = constraintWidget3.f1605x;
            if (i10 == 2) {
                ConstraintWidget constraintWidgetM3 = constraintWidget3.M();
                if (constraintWidgetM3 != null) {
                    e eVar2 = constraintWidgetM3.f1569f.f1643e;
                    this.f1643e.f1629l.add(eVar2);
                    eVar2.f1628k.add(this.f1643e);
                    e eVar3 = this.f1643e;
                    eVar3.f1619b = true;
                    eVar3.f1628k.add(this.f1646h);
                    this.f1643e.f1628k.add(this.f1647i);
                }
            } else if (i10 == 3 && !constraintWidget3.m0()) {
                ConstraintWidget constraintWidget4 = this.f1640b;
                if (constraintWidget4.f1603w != 3) {
                    e eVar4 = constraintWidget4.f1567e.f1643e;
                    this.f1643e.f1629l.add(eVar4);
                    eVar4.f1628k.add(this.f1643e);
                    e eVar5 = this.f1643e;
                    eVar5.f1619b = true;
                    eVar5.f1628k.add(this.f1646h);
                    this.f1643e.f1628k.add(this.f1647i);
                }
            }
        }
        ConstraintWidget constraintWidget5 = this.f1640b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget5.Y;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[2];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.f1545f;
        if (constraintAnchor6 != null && constraintAnchorArr2[3].f1545f != null) {
            if (constraintWidget5.m0()) {
                this.f1646h.f1623f = this.f1640b.Y[2].f();
                this.f1647i.f1623f = -this.f1640b.Y[3].f();
            } else {
                DependencyNode dependencyNodeH6 = h(this.f1640b.Y[2]);
                DependencyNode dependencyNodeH7 = h(this.f1640b.Y[3]);
                if (dependencyNodeH6 != null) {
                    dependencyNodeH6.b(this);
                }
                if (dependencyNodeH7 != null) {
                    dependencyNodeH7.b(this);
                }
                this.f1648j = WidgetRun.RunType.CENTER;
            }
            if (this.f1640b.b0()) {
                c(this.f1696k, this.f1646h, 1, this.f1697l);
            }
        } else if (constraintAnchor6 != null) {
            DependencyNode dependencyNodeH8 = h(constraintAnchor5);
            if (dependencyNodeH8 != null) {
                b(this.f1646h, dependencyNodeH8, this.f1640b.Y[2].f());
                c(this.f1647i, this.f1646h, 1, this.f1643e);
                if (this.f1640b.b0()) {
                    c(this.f1696k, this.f1646h, 1, this.f1697l);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.f1642d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour2 == dimensionBehaviour3 && this.f1640b.x() > 0.0f) {
                    j jVar = this.f1640b.f1567e;
                    if (jVar.f1642d == dimensionBehaviour3) {
                        jVar.f1643e.f1628k.add(this.f1643e);
                        this.f1643e.f1629l.add(this.f1640b.f1567e.f1643e);
                        this.f1643e.f1618a = this;
                    }
                }
            }
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[3];
            if (constraintAnchor7.f1545f != null) {
                DependencyNode dependencyNodeH9 = h(constraintAnchor7);
                if (dependencyNodeH9 != null) {
                    b(this.f1647i, dependencyNodeH9, -this.f1640b.Y[3].f());
                    c(this.f1646h, this.f1647i, -1, this.f1643e);
                    if (this.f1640b.b0()) {
                        c(this.f1696k, this.f1646h, 1, this.f1697l);
                    }
                }
            } else {
                ConstraintAnchor constraintAnchor8 = constraintAnchorArr2[4];
                if (constraintAnchor8.f1545f != null) {
                    DependencyNode dependencyNodeH10 = h(constraintAnchor8);
                    if (dependencyNodeH10 != null) {
                        b(this.f1696k, dependencyNodeH10, 0);
                        c(this.f1646h, this.f1696k, -1, this.f1697l);
                        c(this.f1647i, this.f1646h, 1, this.f1643e);
                    }
                } else if (!(constraintWidget5 instanceof y.a) && constraintWidget5.M() != null) {
                    b(this.f1646h, this.f1640b.M().f1569f.f1646h, this.f1640b.a0());
                    c(this.f1647i, this.f1646h, 1, this.f1643e);
                    if (this.f1640b.b0()) {
                        c(this.f1696k, this.f1646h, 1, this.f1697l);
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.f1642d;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour5 && this.f1640b.x() > 0.0f) {
                        j jVar2 = this.f1640b.f1567e;
                        if (jVar2.f1642d == dimensionBehaviour5) {
                            jVar2.f1643e.f1628k.add(this.f1643e);
                            this.f1643e.f1629l.add(this.f1640b.f1567e.f1643e);
                            this.f1643e.f1618a = this;
                        }
                    }
                }
            }
        }
        if (this.f1643e.f1629l.size() == 0) {
            this.f1643e.f1620c = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        DependencyNode dependencyNode = this.f1646h;
        if (dependencyNode.f1627j) {
            this.f1640b.s1(dependencyNode.f1624g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void f() {
        this.f1641c = null;
        this.f1646h.c();
        this.f1647i.c();
        this.f1696k.c();
        this.f1643e.c();
        this.f1645g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    boolean m() {
        return this.f1642d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f1640b.f1605x == 0;
    }

    void q() {
        this.f1645g = false;
        this.f1646h.c();
        this.f1646h.f1627j = false;
        this.f1647i.c();
        this.f1647i.f1627j = false;
        this.f1696k.c();
        this.f1696k.f1627j = false;
        this.f1643e.f1627j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f1640b.v();
    }
}

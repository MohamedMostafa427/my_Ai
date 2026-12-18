package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class WidgetRun implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ConstraintWidget f1640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    k f1641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ConstraintWidget.DimensionBehaviour f1642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    e f1643e = new e(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1644f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f1645g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public DependencyNode f1646h = new DependencyNode(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DependencyNode f1647i = new DependencyNode(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected RunType f1648j = RunType.NONE;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1654a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f1654a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1654a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1654a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1654a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1654a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f1640b = constraintWidget;
    }

    private void l(int i10, int i11) {
        int i12 = this.f1639a;
        if (i12 == 0) {
            this.f1643e.d(g(i11, i10));
            return;
        }
        if (i12 == 1) {
            this.f1643e.d(Math.min(g(this.f1643e.f1682m, i10), i11));
            return;
        }
        if (i12 == 2) {
            ConstraintWidget constraintWidgetM = this.f1640b.M();
            if (constraintWidgetM != null) {
                e eVar = (i10 == 0 ? constraintWidgetM.f1567e : constraintWidgetM.f1569f).f1643e;
                if (eVar.f1627j) {
                    this.f1643e.d(g((int) ((eVar.f1624g * (i10 == 0 ? this.f1640b.B : this.f1640b.E)) + 0.5f), i10));
                    return;
                }
                return;
            }
            return;
        }
        if (i12 != 3) {
            return;
        }
        ConstraintWidget constraintWidget = this.f1640b;
        WidgetRun widgetRun = constraintWidget.f1567e;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = widgetRun.f1642d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (dimensionBehaviour == dimensionBehaviour2 && widgetRun.f1639a == 3) {
            l lVar = constraintWidget.f1569f;
            if (lVar.f1642d == dimensionBehaviour2 && lVar.f1639a == 3) {
                return;
            }
        }
        if (i10 == 0) {
            widgetRun = constraintWidget.f1569f;
        }
        if (widgetRun.f1643e.f1627j) {
            float fX = constraintWidget.x();
            this.f1643e.d(i10 == 1 ? (int) ((widgetRun.f1643e.f1624g / fX) + 0.5f) : (int) ((fX * widgetRun.f1643e.f1624g) + 0.5f));
        }
    }

    @Override // z.a
    public abstract void a(z.a aVar);

    protected final void b(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10) {
        dependencyNode.f1629l.add(dependencyNode2);
        dependencyNode.f1623f = i10;
        dependencyNode2.f1628k.add(dependencyNode);
    }

    protected final void c(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10, e eVar) {
        dependencyNode.f1629l.add(dependencyNode2);
        dependencyNode.f1629l.add(this.f1643e);
        dependencyNode.f1625h = i10;
        dependencyNode.f1626i = eVar;
        dependencyNode2.f1628k.add(dependencyNode);
        eVar.f1628k.add(dependencyNode);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i10, int i11) {
        if (i11 == 0) {
            ConstraintWidget constraintWidget = this.f1640b;
            int i12 = constraintWidget.A;
            int iMax = Math.max(constraintWidget.f1609z, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f1640b;
            int i13 = constraintWidget2.D;
            int iMax2 = Math.max(constraintWidget2.C, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    protected final DependencyNode h(ConstraintAnchor constraintAnchor) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1545f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f1543d;
        int i10 = a.f1654a[constraintAnchor2.f1544e.ordinal()];
        if (i10 == 1) {
            return constraintWidget.f1567e.f1646h;
        }
        if (i10 == 2) {
            return constraintWidget.f1567e.f1647i;
        }
        if (i10 == 3) {
            return constraintWidget.f1569f.f1646h;
        }
        if (i10 == 4) {
            return constraintWidget.f1569f.f1696k;
        }
        if (i10 != 5) {
            return null;
        }
        return constraintWidget.f1569f.f1647i;
    }

    protected final DependencyNode i(ConstraintAnchor constraintAnchor, int i10) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1545f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f1543d;
        WidgetRun widgetRun = i10 == 0 ? constraintWidget.f1567e : constraintWidget.f1569f;
        int i11 = a.f1654a[constraintAnchor2.f1544e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.f1647i;
        }
        return widgetRun.f1646h;
    }

    public long j() {
        e eVar = this.f1643e;
        if (eVar.f1627j) {
            return eVar.f1624g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f1645g;
    }

    abstract boolean m();

    protected void n(z.a aVar, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10) {
        DependencyNode dependencyNodeH = h(constraintAnchor);
        DependencyNode dependencyNodeH2 = h(constraintAnchor2);
        if (dependencyNodeH.f1627j && dependencyNodeH2.f1627j) {
            int iF = dependencyNodeH.f1624g + constraintAnchor.f();
            int iF2 = dependencyNodeH2.f1624g - constraintAnchor2.f();
            int i11 = iF2 - iF;
            if (!this.f1643e.f1627j && this.f1642d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                l(i10, i11);
            }
            e eVar = this.f1643e;
            if (eVar.f1627j) {
                if (eVar.f1624g == i11) {
                    this.f1646h.d(iF);
                    this.f1647i.d(iF2);
                    return;
                }
                float fA = i10 == 0 ? this.f1640b.A() : this.f1640b.T();
                if (dependencyNodeH == dependencyNodeH2) {
                    iF = dependencyNodeH.f1624g;
                    iF2 = dependencyNodeH2.f1624g;
                    fA = 0.5f;
                }
                this.f1646h.d((int) (iF + 0.5f + (((iF2 - iF) - this.f1643e.f1624g) * fA)));
                this.f1647i.d(this.f1646h.f1624g + this.f1643e.f1624g);
            }
        }
    }

    protected void o(z.a aVar) {
    }

    protected void p(z.a aVar) {
    }
}

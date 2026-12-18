package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class WidgetRun implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ConstraintWidget f1635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    k f1636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ConstraintWidget.DimensionBehaviour f1637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    e f1638e = new e(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1639f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f1640g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public DependencyNode f1641h = new DependencyNode(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DependencyNode f1642i = new DependencyNode(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected RunType f1643j = RunType.NONE;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1649a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f1649a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1649a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1649a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1649a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1649a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f1635b = constraintWidget;
    }

    private void l(int i10, int i11) {
        int i12 = this.f1634a;
        if (i12 == 0) {
            this.f1638e.d(g(i11, i10));
            return;
        }
        if (i12 == 1) {
            this.f1638e.d(Math.min(g(this.f1638e.f1677m, i10), i11));
            return;
        }
        if (i12 == 2) {
            ConstraintWidget constraintWidgetM = this.f1635b.M();
            if (constraintWidgetM != null) {
                e eVar = (i10 == 0 ? constraintWidgetM.f1562e : constraintWidgetM.f1564f).f1638e;
                if (eVar.f1622j) {
                    this.f1638e.d(g((int) ((eVar.f1619g * (i10 == 0 ? this.f1635b.B : this.f1635b.E)) + 0.5f), i10));
                    return;
                }
                return;
            }
            return;
        }
        if (i12 != 3) {
            return;
        }
        ConstraintWidget constraintWidget = this.f1635b;
        WidgetRun widgetRun = constraintWidget.f1562e;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = widgetRun.f1637d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (dimensionBehaviour == dimensionBehaviour2 && widgetRun.f1634a == 3) {
            l lVar = constraintWidget.f1564f;
            if (lVar.f1637d == dimensionBehaviour2 && lVar.f1634a == 3) {
                return;
            }
        }
        if (i10 == 0) {
            widgetRun = constraintWidget.f1564f;
        }
        if (widgetRun.f1638e.f1622j) {
            float fX = constraintWidget.x();
            this.f1638e.d(i10 == 1 ? (int) ((widgetRun.f1638e.f1619g / fX) + 0.5f) : (int) ((fX * widgetRun.f1638e.f1619g) + 0.5f));
        }
    }

    @Override // z.a
    public abstract void a(z.a aVar);

    protected final void b(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10) {
        dependencyNode.f1624l.add(dependencyNode2);
        dependencyNode.f1618f = i10;
        dependencyNode2.f1623k.add(dependencyNode);
    }

    protected final void c(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10, e eVar) {
        dependencyNode.f1624l.add(dependencyNode2);
        dependencyNode.f1624l.add(this.f1638e);
        dependencyNode.f1620h = i10;
        dependencyNode.f1621i = eVar;
        dependencyNode2.f1623k.add(dependencyNode);
        eVar.f1623k.add(dependencyNode);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i10, int i11) {
        if (i11 == 0) {
            ConstraintWidget constraintWidget = this.f1635b;
            int i12 = constraintWidget.A;
            int iMax = Math.max(constraintWidget.f1604z, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f1635b;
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
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1540f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f1538d;
        int i10 = a.f1649a[constraintAnchor2.f1539e.ordinal()];
        if (i10 == 1) {
            return constraintWidget.f1562e.f1641h;
        }
        if (i10 == 2) {
            return constraintWidget.f1562e.f1642i;
        }
        if (i10 == 3) {
            return constraintWidget.f1564f.f1641h;
        }
        if (i10 == 4) {
            return constraintWidget.f1564f.f1691k;
        }
        if (i10 != 5) {
            return null;
        }
        return constraintWidget.f1564f.f1642i;
    }

    protected final DependencyNode i(ConstraintAnchor constraintAnchor, int i10) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1540f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f1538d;
        WidgetRun widgetRun = i10 == 0 ? constraintWidget.f1562e : constraintWidget.f1564f;
        int i11 = a.f1649a[constraintAnchor2.f1539e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.f1642i;
        }
        return widgetRun.f1641h;
    }

    public long j() {
        e eVar = this.f1638e;
        if (eVar.f1622j) {
            return eVar.f1619g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f1640g;
    }

    abstract boolean m();

    protected void n(z.a aVar, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10) {
        DependencyNode dependencyNodeH = h(constraintAnchor);
        DependencyNode dependencyNodeH2 = h(constraintAnchor2);
        if (dependencyNodeH.f1622j && dependencyNodeH2.f1622j) {
            int iF = dependencyNodeH.f1619g + constraintAnchor.f();
            int iF2 = dependencyNodeH2.f1619g - constraintAnchor2.f();
            int i11 = iF2 - iF;
            if (!this.f1638e.f1622j && this.f1637d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                l(i10, i11);
            }
            e eVar = this.f1638e;
            if (eVar.f1622j) {
                if (eVar.f1619g == i11) {
                    this.f1641h.d(iF);
                    this.f1642i.d(iF2);
                    return;
                }
                float fA = i10 == 0 ? this.f1635b.A() : this.f1635b.T();
                if (dependencyNodeH == dependencyNodeH2) {
                    iF = dependencyNodeH.f1619g;
                    iF2 = dependencyNodeH2.f1619g;
                    fA = 0.5f;
                }
                this.f1641h.d((int) (iF + 0.5f + (((iF2 - iF) - this.f1638e.f1619g) * fA)));
                this.f1642i.d(this.f1641h.f1619g + this.f1638e.f1619g);
            }
        }
    }

    protected void o(z.a aVar) {
    }

    protected void p(z.a aVar) {
    }
}

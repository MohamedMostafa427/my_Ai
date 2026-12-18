package androidx.constraintlayout.core.widgets;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends y.b {
    private int X0 = 0;
    private int Y0 = 0;
    private int Z0 = 0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f1786a1 = 0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f1787b1 = 0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private int f1788c1 = 0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f1789d1 = 0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private int f1790e1 = 0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private boolean f1791f1 = false;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private int f1792g1 = 0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private int f1793h1 = 0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    protected androidx.constraintlayout.core.widgets.analyzer.b.a f1794i1 = new androidx.constraintlayout.core.widgets.analyzer.b.a();

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0026b f1795j1 = null;

    public boolean A1(HashSet hashSet) {
        for (int i10 = 0; i10 < this.W0; i10++) {
            if (hashSet.contains(this.V0[i10])) {
                return true;
            }
        }
        return false;
    }

    public int B1() {
        return this.f1793h1;
    }

    public int C1() {
        return this.f1792g1;
    }

    public int D1() {
        return this.Y0;
    }

    public int E1() {
        return this.f1789d1;
    }

    public int F1() {
        return this.f1790e1;
    }

    public int G1() {
        return this.X0;
    }

    public abstract void H1(int i10, int i11, int i12, int i13);

    protected void I1(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i10, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i11) {
        while (this.f1795j1 == null && M() != null) {
            this.f1795j1 = ((d) M()).O1();
        }
        androidx.constraintlayout.core.widgets.analyzer.b.a aVar = this.f1794i1;
        aVar.f1661a = dimensionBehaviour;
        aVar.f1662b = dimensionBehaviour2;
        aVar.f1663c = i10;
        aVar.f1664d = i11;
        this.f1795j1.b(constraintWidget, aVar);
        constraintWidget.p1(this.f1794i1.f1665e);
        constraintWidget.Q0(this.f1794i1.f1666f);
        constraintWidget.P0(this.f1794i1.f1668h);
        constraintWidget.F0(this.f1794i1.f1667g);
    }

    protected boolean J1() {
        ConstraintWidget constraintWidget = this.f1564c0;
        androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0026b interfaceC0026bO1 = constraintWidget != null ? ((d) constraintWidget).O1() : null;
        if (interfaceC0026bO1 == null) {
            return false;
        }
        for (int i10 = 0; i10 < this.W0; i10++) {
            ConstraintWidget constraintWidget2 = this.V0[i10];
            if (constraintWidget2 != null && !(constraintWidget2 instanceof f)) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviourW = constraintWidget2.w(0);
                ConstraintWidget.DimensionBehaviour dimensionBehaviourW2 = constraintWidget2.w(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourW != dimensionBehaviour || constraintWidget2.f1603w == 1 || dimensionBehaviourW2 != dimensionBehaviour || constraintWidget2.f1605x == 1) {
                    if (dimensionBehaviourW == dimensionBehaviour) {
                        dimensionBehaviourW = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    if (dimensionBehaviourW2 == dimensionBehaviour) {
                        dimensionBehaviourW2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    androidx.constraintlayout.core.widgets.analyzer.b.a aVar = this.f1794i1;
                    aVar.f1661a = dimensionBehaviourW;
                    aVar.f1662b = dimensionBehaviourW2;
                    aVar.f1663c = constraintWidget2.Y();
                    this.f1794i1.f1664d = constraintWidget2.z();
                    interfaceC0026bO1.b(constraintWidget2, this.f1794i1);
                    constraintWidget2.p1(this.f1794i1.f1665e);
                    constraintWidget2.Q0(this.f1794i1.f1666f);
                    constraintWidget2.F0(this.f1794i1.f1667g);
                }
            }
        }
        return true;
    }

    public boolean K1() {
        return this.f1791f1;
    }

    protected void L1(boolean z10) {
        this.f1791f1 = z10;
    }

    public void M1(int i10, int i11) {
        this.f1792g1 = i10;
        this.f1793h1 = i11;
    }

    public void N1(int i10) {
        this.Z0 = i10;
        this.X0 = i10;
        this.f1786a1 = i10;
        this.Y0 = i10;
        this.f1787b1 = i10;
        this.f1788c1 = i10;
    }

    public void O1(int i10) {
        this.Y0 = i10;
    }

    public void P1(int i10) {
        this.f1788c1 = i10;
    }

    public void Q1(int i10) {
        this.Z0 = i10;
        this.f1789d1 = i10;
    }

    public void R1(int i10) {
        this.f1786a1 = i10;
        this.f1790e1 = i10;
    }

    public void S1(int i10) {
        this.f1787b1 = i10;
        this.f1789d1 = i10;
        this.f1790e1 = i10;
    }

    public void T1(int i10) {
        this.X0 = i10;
    }

    @Override // y.b, y.a
    public void c(d dVar) {
        z1();
    }

    public void y1(boolean z10) {
        int i10 = this.f1787b1;
        if (i10 > 0 || this.f1788c1 > 0) {
            if (z10) {
                this.f1789d1 = this.f1788c1;
                this.f1790e1 = i10;
            } else {
                this.f1789d1 = i10;
                this.f1790e1 = this.f1788c1;
            }
        }
    }

    public void z1() {
        for (int i10 = 0; i10 < this.W0; i10++) {
            ConstraintWidget constraintWidget = this.V0[i10];
            if (constraintWidget != null) {
                constraintWidget.Z0(true);
            }
        }
    }
}

package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class h extends WidgetRun {
    h(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.f1562e.f();
        constraintWidget.f1564f.f();
        this.f1639f = ((androidx.constraintlayout.core.widgets.f) constraintWidget).x1();
    }

    private void q(DependencyNode dependencyNode) {
        this.f1641h.f1623k.add(dependencyNode);
        dependencyNode.f1624l.add(this.f1641h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, z.a
    public void a(z.a aVar) {
        DependencyNode dependencyNode = this.f1641h;
        if (dependencyNode.f1615c && !dependencyNode.f1622j) {
            this.f1641h.d((int) ((((DependencyNode) dependencyNode.f1624l.get(0)).f1619g * ((androidx.constraintlayout.core.widgets.f) this.f1635b).A1()) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void d() {
        androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) this.f1635b;
        int iY1 = fVar.y1();
        int iZ1 = fVar.z1();
        fVar.A1();
        if (fVar.x1() == 1) {
            if (iY1 != -1) {
                this.f1641h.f1624l.add(this.f1635b.f1559c0.f1562e.f1641h);
                this.f1635b.f1559c0.f1562e.f1641h.f1623k.add(this.f1641h);
                this.f1641h.f1618f = iY1;
            } else if (iZ1 != -1) {
                this.f1641h.f1624l.add(this.f1635b.f1559c0.f1562e.f1642i);
                this.f1635b.f1559c0.f1562e.f1642i.f1623k.add(this.f1641h);
                this.f1641h.f1618f = -iZ1;
            } else {
                DependencyNode dependencyNode = this.f1641h;
                dependencyNode.f1614b = true;
                dependencyNode.f1624l.add(this.f1635b.f1559c0.f1562e.f1642i);
                this.f1635b.f1559c0.f1562e.f1642i.f1623k.add(this.f1641h);
            }
            q(this.f1635b.f1562e.f1641h);
            q(this.f1635b.f1562e.f1642i);
            return;
        }
        if (iY1 != -1) {
            this.f1641h.f1624l.add(this.f1635b.f1559c0.f1564f.f1641h);
            this.f1635b.f1559c0.f1564f.f1641h.f1623k.add(this.f1641h);
            this.f1641h.f1618f = iY1;
        } else if (iZ1 != -1) {
            this.f1641h.f1624l.add(this.f1635b.f1559c0.f1564f.f1642i);
            this.f1635b.f1559c0.f1564f.f1642i.f1623k.add(this.f1641h);
            this.f1641h.f1618f = -iZ1;
        } else {
            DependencyNode dependencyNode2 = this.f1641h;
            dependencyNode2.f1614b = true;
            dependencyNode2.f1624l.add(this.f1635b.f1559c0.f1564f.f1642i);
            this.f1635b.f1559c0.f1564f.f1642i.f1623k.add(this.f1641h);
        }
        q(this.f1635b.f1564f.f1641h);
        q(this.f1635b.f1564f.f1642i);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        if (((androidx.constraintlayout.core.widgets.f) this.f1635b).x1() == 1) {
            this.f1635b.r1(this.f1641h.f1619g);
        } else {
            this.f1635b.s1(this.f1641h.f1619g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void f() {
        this.f1641h.c();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    boolean m() {
        return false;
    }
}

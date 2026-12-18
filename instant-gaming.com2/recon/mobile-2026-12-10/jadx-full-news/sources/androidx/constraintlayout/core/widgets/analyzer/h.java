package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class h extends WidgetRun {
    h(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.f1567e.f();
        constraintWidget.f1569f.f();
        this.f1644f = ((androidx.constraintlayout.core.widgets.f) constraintWidget).x1();
    }

    private void q(DependencyNode dependencyNode) {
        this.f1646h.f1628k.add(dependencyNode);
        dependencyNode.f1629l.add(this.f1646h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, z.a
    public void a(z.a aVar) {
        DependencyNode dependencyNode = this.f1646h;
        if (dependencyNode.f1620c && !dependencyNode.f1627j) {
            this.f1646h.d((int) ((((DependencyNode) dependencyNode.f1629l.get(0)).f1624g * ((androidx.constraintlayout.core.widgets.f) this.f1640b).A1()) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void d() {
        androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) this.f1640b;
        int iY1 = fVar.y1();
        int iZ1 = fVar.z1();
        fVar.A1();
        if (fVar.x1() == 1) {
            if (iY1 != -1) {
                this.f1646h.f1629l.add(this.f1640b.f1564c0.f1567e.f1646h);
                this.f1640b.f1564c0.f1567e.f1646h.f1628k.add(this.f1646h);
                this.f1646h.f1623f = iY1;
            } else if (iZ1 != -1) {
                this.f1646h.f1629l.add(this.f1640b.f1564c0.f1567e.f1647i);
                this.f1640b.f1564c0.f1567e.f1647i.f1628k.add(this.f1646h);
                this.f1646h.f1623f = -iZ1;
            } else {
                DependencyNode dependencyNode = this.f1646h;
                dependencyNode.f1619b = true;
                dependencyNode.f1629l.add(this.f1640b.f1564c0.f1567e.f1647i);
                this.f1640b.f1564c0.f1567e.f1647i.f1628k.add(this.f1646h);
            }
            q(this.f1640b.f1567e.f1646h);
            q(this.f1640b.f1567e.f1647i);
            return;
        }
        if (iY1 != -1) {
            this.f1646h.f1629l.add(this.f1640b.f1564c0.f1569f.f1646h);
            this.f1640b.f1564c0.f1569f.f1646h.f1628k.add(this.f1646h);
            this.f1646h.f1623f = iY1;
        } else if (iZ1 != -1) {
            this.f1646h.f1629l.add(this.f1640b.f1564c0.f1569f.f1647i);
            this.f1640b.f1564c0.f1569f.f1647i.f1628k.add(this.f1646h);
            this.f1646h.f1623f = -iZ1;
        } else {
            DependencyNode dependencyNode2 = this.f1646h;
            dependencyNode2.f1619b = true;
            dependencyNode2.f1629l.add(this.f1640b.f1564c0.f1569f.f1647i);
            this.f1640b.f1564c0.f1569f.f1647i.f1628k.add(this.f1646h);
        }
        q(this.f1640b.f1569f.f1646h);
        q(this.f1640b.f1569f.f1647i);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        if (((androidx.constraintlayout.core.widgets.f) this.f1640b).x1() == 1) {
            this.f1640b.r1(this.f1646h.f1624g);
        } else {
            this.f1640b.s1(this.f1646h.f1624g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void f() {
        this.f1646h.c();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    boolean m() {
        return false;
    }
}

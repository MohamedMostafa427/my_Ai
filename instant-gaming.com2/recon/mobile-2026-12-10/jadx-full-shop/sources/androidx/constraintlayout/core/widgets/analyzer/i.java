package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class i extends WidgetRun {
    i(ConstraintWidget constraintWidget) {
        super(constraintWidget);
    }

    private void q(DependencyNode dependencyNode) {
        this.f1641h.f1623k.add(dependencyNode);
        dependencyNode.f1624l.add(this.f1641h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, z.a
    public void a(z.a aVar) {
        androidx.constraintlayout.core.widgets.a aVar2 = (androidx.constraintlayout.core.widgets.a) this.f1635b;
        int iA1 = aVar2.A1();
        Iterator it = this.f1641h.f1624l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = ((DependencyNode) it.next()).f1619g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (iA1 == 0 || iA1 == 2) {
            this.f1641h.d(i11 + aVar2.B1());
        } else {
            this.f1641h.d(i10 + aVar2.B1());
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void d() {
        ConstraintWidget constraintWidget = this.f1635b;
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.a) {
            this.f1641h.f1614b = true;
            androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) constraintWidget;
            int iA1 = aVar.A1();
            boolean zZ1 = aVar.z1();
            int i10 = 0;
            if (iA1 == 0) {
                this.f1641h.f1617e = DependencyNode.Type.LEFT;
                while (i10 < aVar.W0) {
                    ConstraintWidget constraintWidget2 = aVar.V0[i10];
                    if (zZ1 || constraintWidget2.X() != 8) {
                        DependencyNode dependencyNode = constraintWidget2.f1562e.f1641h;
                        dependencyNode.f1623k.add(this.f1641h);
                        this.f1641h.f1624l.add(dependencyNode);
                    }
                    i10++;
                }
                q(this.f1635b.f1562e.f1641h);
                q(this.f1635b.f1562e.f1642i);
                return;
            }
            if (iA1 == 1) {
                this.f1641h.f1617e = DependencyNode.Type.RIGHT;
                while (i10 < aVar.W0) {
                    ConstraintWidget constraintWidget3 = aVar.V0[i10];
                    if (zZ1 || constraintWidget3.X() != 8) {
                        DependencyNode dependencyNode2 = constraintWidget3.f1562e.f1642i;
                        dependencyNode2.f1623k.add(this.f1641h);
                        this.f1641h.f1624l.add(dependencyNode2);
                    }
                    i10++;
                }
                q(this.f1635b.f1562e.f1641h);
                q(this.f1635b.f1562e.f1642i);
                return;
            }
            if (iA1 == 2) {
                this.f1641h.f1617e = DependencyNode.Type.TOP;
                while (i10 < aVar.W0) {
                    ConstraintWidget constraintWidget4 = aVar.V0[i10];
                    if (zZ1 || constraintWidget4.X() != 8) {
                        DependencyNode dependencyNode3 = constraintWidget4.f1564f.f1641h;
                        dependencyNode3.f1623k.add(this.f1641h);
                        this.f1641h.f1624l.add(dependencyNode3);
                    }
                    i10++;
                }
                q(this.f1635b.f1564f.f1641h);
                q(this.f1635b.f1564f.f1642i);
                return;
            }
            if (iA1 != 3) {
                return;
            }
            this.f1641h.f1617e = DependencyNode.Type.BOTTOM;
            while (i10 < aVar.W0) {
                ConstraintWidget constraintWidget5 = aVar.V0[i10];
                if (zZ1 || constraintWidget5.X() != 8) {
                    DependencyNode dependencyNode4 = constraintWidget5.f1564f.f1642i;
                    dependencyNode4.f1623k.add(this.f1641h);
                    this.f1641h.f1624l.add(dependencyNode4);
                }
                i10++;
            }
            q(this.f1635b.f1564f.f1641h);
            q(this.f1635b.f1564f.f1642i);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        ConstraintWidget constraintWidget = this.f1635b;
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.a) {
            int iA1 = ((androidx.constraintlayout.core.widgets.a) constraintWidget).A1();
            if (iA1 == 0 || iA1 == 1) {
                this.f1635b.r1(this.f1641h.f1619g);
            } else {
                this.f1635b.s1(this.f1641h.f1619g);
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void f() {
        this.f1636c = null;
        this.f1641h.c();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    boolean m() {
        return false;
    }
}

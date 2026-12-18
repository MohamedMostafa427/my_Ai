package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.d f1673a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.d f1676d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1674b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1675c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f1677e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f1678f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.InterfaceC0026b f1679g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f1680h = new b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList f1681i = new ArrayList();

    public d(androidx.constraintlayout.core.widgets.d dVar) {
        this.f1673a = dVar;
        this.f1676d = dVar;
    }

    private void a(DependencyNode dependencyNode, int i10, int i11, DependencyNode dependencyNode2, ArrayList arrayList, k kVar) {
        int i12;
        DependencyNode dependencyNode3;
        ArrayList arrayList2;
        WidgetRun widgetRun = dependencyNode.f1621d;
        if (widgetRun.f1641c == null) {
            androidx.constraintlayout.core.widgets.d dVar = this.f1673a;
            if (widgetRun == dVar.f1567e || widgetRun == dVar.f1569f) {
                return;
            }
            if (kVar == null) {
                kVar = new k(widgetRun, i11);
                arrayList.add(kVar);
            }
            k kVar2 = kVar;
            widgetRun.f1641c = kVar2;
            kVar2.a(widgetRun);
            for (z.a aVar : widgetRun.f1646h.f1628k) {
                if (aVar instanceof DependencyNode) {
                    i12 = i10;
                    dependencyNode3 = dependencyNode2;
                    arrayList2 = arrayList;
                    a((DependencyNode) aVar, i12, 0, dependencyNode3, arrayList2, kVar2);
                } else {
                    i12 = i10;
                    dependencyNode3 = dependencyNode2;
                    arrayList2 = arrayList;
                }
                i10 = i12;
                dependencyNode2 = dependencyNode3;
                arrayList = arrayList2;
            }
            int i13 = i10;
            DependencyNode dependencyNode4 = dependencyNode2;
            ArrayList arrayList3 = arrayList;
            for (z.a aVar2 : widgetRun.f1647i.f1628k) {
                if (aVar2 instanceof DependencyNode) {
                    a((DependencyNode) aVar2, i13, 1, dependencyNode4, arrayList3, kVar2);
                }
            }
            if (i13 == 1 && (widgetRun instanceof l)) {
                for (z.a aVar3 : ((l) widgetRun).f1696k.f1628k) {
                    if (aVar3 instanceof DependencyNode) {
                        a((DependencyNode) aVar3, i13, 2, dependencyNode4, arrayList3, kVar2);
                    }
                }
            }
            for (DependencyNode dependencyNode5 : widgetRun.f1646h.f1629l) {
                if (dependencyNode5 == dependencyNode4) {
                    kVar2.f1690b = true;
                }
                a(dependencyNode5, i13, 0, dependencyNode4, arrayList3, kVar2);
            }
            for (DependencyNode dependencyNode6 : widgetRun.f1647i.f1629l) {
                if (dependencyNode6 == dependencyNode4) {
                    kVar2.f1690b = true;
                }
                a(dependencyNode6, i13, 1, dependencyNode4, arrayList3, kVar2);
            }
            if (i13 == 1 && (widgetRun instanceof l)) {
                Iterator it = ((l) widgetRun).f1696k.f1629l.iterator();
                while (it.hasNext()) {
                    a((DependencyNode) it.next(), i13, 2, dependencyNode4, arrayList3, kVar2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0224 A[PHI: r9
      0x0224: PHI (r9v10 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) = 
      (r9v8 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour)
      (r9v11 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour)
     binds: [B:122:0x0263, B:115:0x0221] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    private boolean b(androidx.constraintlayout.core.widgets.d dVar) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        int i10;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        float f10;
        float f11;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ArrayList arrayList = dVar.V0;
        int size = arrayList.size();
        char c10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ConstraintWidget constraintWidget = (ConstraintWidget) obj;
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f1562b0;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr[c10];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = dimensionBehaviourArr[1];
            if (constraintWidget.X() == 8) {
                constraintWidget.f1559a = true;
            } else {
                if (constraintWidget.B < 1.0f && dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.f1603w = 2;
                }
                if (constraintWidget.E < 1.0f && dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.f1605x = 2;
                }
                if (constraintWidget.x() > 0.0f) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour6 == dimensionBehaviour8 && (dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        constraintWidget.f1603w = 3;
                    } else if (dimensionBehaviour7 == dimensionBehaviour8 && (dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        constraintWidget.f1605x = 3;
                    } else if (dimensionBehaviour6 == dimensionBehaviour8 && dimensionBehaviour7 == dimensionBehaviour8) {
                        if (constraintWidget.f1603w == 0) {
                            constraintWidget.f1603w = 3;
                        }
                        if (constraintWidget.f1605x == 0) {
                            constraintWidget.f1605x = 3;
                        }
                    }
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour6 == dimensionBehaviour9 && constraintWidget.f1603w == 1 && (constraintWidget.Q.f1545f == null || constraintWidget.S.f1545f == null)) {
                    dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                if (dimensionBehaviour7 == dimensionBehaviour9 && constraintWidget.f1605x == 1 && (constraintWidget.R.f1545f == null || constraintWidget.T.f1545f == null)) {
                    dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                j jVar = constraintWidget.f1567e;
                jVar.f1642d = dimensionBehaviour6;
                int i12 = constraintWidget.f1603w;
                jVar.f1639a = i12;
                l lVar = constraintWidget.f1569f;
                lVar.f1642d = dimensionBehaviour7;
                int i13 = constraintWidget.f1605x;
                lVar.f1639a = i13;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour10 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                char c11 = c10;
                if ((dimensionBehaviour6 == dimensionBehaviour10 || dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (dimensionBehaviour7 == dimensionBehaviour10 || dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = dimensionBehaviour7;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = dimensionBehaviour6;
                    int iY = constraintWidget.Y();
                    if (dimensionBehaviour12 == dimensionBehaviour10) {
                        iY = (dVar.Y() - constraintWidget.Q.f1546g) - constraintWidget.S.f1546g;
                        dimensionBehaviour12 = ConstraintWidget.DimensionBehaviour.FIXED;
                    }
                    int i14 = iY;
                    int iZ = constraintWidget.z();
                    if (dimensionBehaviour11 == dimensionBehaviour10) {
                        iZ = (dVar.z() - constraintWidget.R.f1546g) - constraintWidget.T.f1546g;
                        dimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.FIXED;
                    }
                    l(constraintWidget, dimensionBehaviour12, i14, dimensionBehaviour11, iZ);
                    constraintWidget.f1567e.f1643e.d(constraintWidget.Y());
                    constraintWidget.f1569f.f1643e.d(constraintWidget.z());
                    constraintWidget.f1559a = true;
                } else {
                    if (dimensionBehaviour6 == dimensionBehaviour9) {
                        dimensionBehaviour2 = dimensionBehaviour9;
                        f11 = 0.5f;
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        f10 = 1.0f;
                        if (dimensionBehaviour7 != dimensionBehaviour13 && dimensionBehaviour7 != ConstraintWidget.DimensionBehaviour.FIXED) {
                            dimensionBehaviour = dimensionBehaviour7;
                            i10 = 3;
                        } else if (i12 == 3) {
                            if (dimensionBehaviour7 == dimensionBehaviour13) {
                                l(constraintWidget, dimensionBehaviour13, 0, dimensionBehaviour13, 0);
                            }
                            int iZ2 = constraintWidget.z();
                            int i15 = (int) ((iZ2 * constraintWidget.f1570f0) + 0.5f);
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = ConstraintWidget.DimensionBehaviour.FIXED;
                            l(constraintWidget, dimensionBehaviour14, i15, dimensionBehaviour14, iZ2);
                            constraintWidget.f1567e.f1643e.d(constraintWidget.Y());
                            constraintWidget.f1569f.f1643e.d(constraintWidget.z());
                            constraintWidget.f1559a = true;
                        } else if (i12 == 1) {
                            l(constraintWidget, dimensionBehaviour13, 0, dimensionBehaviour7, 0);
                            constraintWidget.f1567e.f1643e.f1682m = constraintWidget.Y();
                        } else {
                            dimensionBehaviour = dimensionBehaviour7;
                            i10 = 3;
                            if (i12 == 2) {
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour15 = dVar.f1562b0[c11];
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour16 = ConstraintWidget.DimensionBehaviour.FIXED;
                                if (dimensionBehaviour15 == dimensionBehaviour16 || dimensionBehaviour15 == dimensionBehaviour10) {
                                    l(constraintWidget, dimensionBehaviour16, (int) ((constraintWidget.B * dVar.Y()) + 0.5f), dimensionBehaviour, constraintWidget.z());
                                    constraintWidget.f1567e.f1643e.d(constraintWidget.Y());
                                    constraintWidget.f1569f.f1643e.d(constraintWidget.z());
                                    constraintWidget.f1559a = true;
                                }
                            } else {
                                ConstraintAnchor[] constraintAnchorArr = constraintWidget.Y;
                                if (constraintAnchorArr[c11].f1545f == null || constraintAnchorArr[1].f1545f == null) {
                                    l(constraintWidget, dimensionBehaviour13, 0, dimensionBehaviour, 0);
                                    constraintWidget.f1567e.f1643e.d(constraintWidget.Y());
                                    constraintWidget.f1569f.f1643e.d(constraintWidget.z());
                                    constraintWidget.f1559a = true;
                                }
                            }
                        }
                    } else {
                        dimensionBehaviour = dimensionBehaviour7;
                        i10 = 3;
                        dimensionBehaviour2 = dimensionBehaviour9;
                        f10 = 1.0f;
                        f11 = 0.5f;
                    }
                    if (dimensionBehaviour != dimensionBehaviour2 || (dimensionBehaviour6 != (dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && dimensionBehaviour6 != ConstraintWidget.DimensionBehaviour.FIXED)) {
                        dimensionBehaviour3 = dimensionBehaviour6;
                    } else if (i13 == i10) {
                        if (dimensionBehaviour6 == dimensionBehaviour4) {
                            l(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour4, 0);
                        }
                        int iY2 = constraintWidget.Y();
                        float f12 = constraintWidget.f1570f0;
                        if (constraintWidget.y() == -1) {
                            f12 = f10 / f12;
                        }
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour17 = ConstraintWidget.DimensionBehaviour.FIXED;
                        l(constraintWidget, dimensionBehaviour17, iY2, dimensionBehaviour17, (int) ((iY2 * f12) + f11));
                        constraintWidget.f1567e.f1643e.d(constraintWidget.Y());
                        constraintWidget.f1569f.f1643e.d(constraintWidget.z());
                        constraintWidget.f1559a = true;
                    } else if (i13 == 1) {
                        l(constraintWidget, dimensionBehaviour6, 0, dimensionBehaviour4, 0);
                        constraintWidget.f1569f.f1643e.f1682m = constraintWidget.z();
                    } else {
                        dimensionBehaviour3 = dimensionBehaviour6;
                        if (i13 == 2) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour18 = dVar.f1562b0[1];
                            dimensionBehaviour5 = dimensionBehaviour;
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour19 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour18 == dimensionBehaviour19 || dimensionBehaviour18 == dimensionBehaviour10) {
                                l(constraintWidget, dimensionBehaviour3, constraintWidget.Y(), dimensionBehaviour19, (int) ((constraintWidget.E * dVar.z()) + f11));
                                constraintWidget.f1567e.f1643e.d(constraintWidget.Y());
                                constraintWidget.f1569f.f1643e.d(constraintWidget.z());
                                constraintWidget.f1559a = true;
                            } else {
                                dimensionBehaviour = dimensionBehaviour5;
                            }
                        } else {
                            dimensionBehaviour5 = dimensionBehaviour;
                            ConstraintAnchor[] constraintAnchorArr2 = constraintWidget.Y;
                            if (constraintAnchorArr2[2].f1545f == null || constraintAnchorArr2[i10].f1545f == null) {
                                l(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour5, 0);
                                constraintWidget.f1567e.f1643e.d(constraintWidget.Y());
                                constraintWidget.f1569f.f1643e.d(constraintWidget.z());
                                constraintWidget.f1559a = true;
                            } else {
                                dimensionBehaviour = dimensionBehaviour5;
                            }
                        }
                    }
                    if (dimensionBehaviour3 == dimensionBehaviour2 && dimensionBehaviour == dimensionBehaviour2) {
                        if (i12 == 1 || i13 == 1) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour20 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            l(constraintWidget, dimensionBehaviour20, 0, dimensionBehaviour20, 0);
                            constraintWidget.f1567e.f1643e.f1682m = constraintWidget.Y();
                            constraintWidget.f1569f.f1643e.f1682m = constraintWidget.z();
                        } else if (i13 == 2 && i12 == 2) {
                            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = dVar.f1562b0;
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour21 = dimensionBehaviourArr2[c11];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour22 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour21 == dimensionBehaviour22 && dimensionBehaviourArr2[1] == dimensionBehaviour22) {
                                l(constraintWidget, dimensionBehaviour22, (int) ((constraintWidget.B * dVar.Y()) + f11), dimensionBehaviour22, (int) ((constraintWidget.E * dVar.z()) + f11));
                                constraintWidget.f1567e.f1643e.d(constraintWidget.Y());
                                constraintWidget.f1569f.f1643e.d(constraintWidget.z());
                                constraintWidget.f1559a = true;
                            }
                        }
                    }
                }
                c10 = c11;
            }
        }
        return c10;
    }

    private int e(androidx.constraintlayout.core.widgets.d dVar, int i10) {
        int size = this.f1681i.size();
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, ((k) this.f1681i.get(i11)).b(dVar, i10));
        }
        return (int) jMax;
    }

    private void i(WidgetRun widgetRun, int i10, ArrayList arrayList) {
        for (z.a aVar : widgetRun.f1646h.f1628k) {
            if (aVar instanceof DependencyNode) {
                a((DependencyNode) aVar, i10, 0, widgetRun.f1647i, arrayList, null);
            } else if (aVar instanceof WidgetRun) {
                a(((WidgetRun) aVar).f1646h, i10, 0, widgetRun.f1647i, arrayList, null);
            }
        }
        for (z.a aVar2 : widgetRun.f1647i.f1628k) {
            if (aVar2 instanceof DependencyNode) {
                a((DependencyNode) aVar2, i10, 1, widgetRun.f1646h, arrayList, null);
            } else if (aVar2 instanceof WidgetRun) {
                a(((WidgetRun) aVar2).f1647i, i10, 1, widgetRun.f1646h, arrayList, null);
            }
        }
        int i11 = i10;
        if (i11 == 1) {
            for (z.a aVar3 : ((l) widgetRun).f1696k.f1628k) {
                if (aVar3 instanceof DependencyNode) {
                    a((DependencyNode) aVar3, i11, 2, null, arrayList, null);
                }
                i11 = i10;
            }
        }
    }

    private void l(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i10, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i11) {
        b.a aVar = this.f1680h;
        aVar.f1661a = dimensionBehaviour;
        aVar.f1662b = dimensionBehaviour2;
        aVar.f1663c = i10;
        aVar.f1664d = i11;
        this.f1679g.b(constraintWidget, aVar);
        constraintWidget.p1(this.f1680h.f1665e);
        constraintWidget.Q0(this.f1680h.f1666f);
        constraintWidget.P0(this.f1680h.f1668h);
        constraintWidget.F0(this.f1680h.f1667g);
    }

    public void c() {
        d(this.f1677e);
        this.f1681i.clear();
        k.f1688h = 0;
        i(this.f1673a.f1567e, 0, this.f1681i);
        i(this.f1673a.f1569f, 1, this.f1681i);
        this.f1674b = false;
    }

    public void d(ArrayList arrayList) {
        arrayList.clear();
        this.f1676d.f1567e.f();
        this.f1676d.f1569f.f();
        arrayList.add(this.f1676d.f1567e);
        arrayList.add(this.f1676d.f1569f);
        ArrayList arrayList2 = this.f1676d.V0;
        int size = arrayList2.size();
        HashSet hashSet = null;
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList2.get(i11);
            i11++;
            ConstraintWidget constraintWidget = (ConstraintWidget) obj;
            if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
                arrayList.add(new h(constraintWidget));
            } else {
                if (constraintWidget.k0()) {
                    if (constraintWidget.f1563c == null) {
                        constraintWidget.f1563c = new c(constraintWidget, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f1563c);
                } else {
                    arrayList.add(constraintWidget.f1567e);
                }
                if (constraintWidget.m0()) {
                    if (constraintWidget.f1565d == null) {
                        constraintWidget.f1565d = new c(constraintWidget, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f1565d);
                } else {
                    arrayList.add(constraintWidget.f1569f);
                }
                if (constraintWidget instanceof y.b) {
                    arrayList.add(new i(constraintWidget));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        int size2 = arrayList.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj2 = arrayList.get(i12);
            i12++;
            ((WidgetRun) obj2).f();
        }
        int size3 = arrayList.size();
        while (i10 < size3) {
            Object obj3 = arrayList.get(i10);
            i10++;
            WidgetRun widgetRun = (WidgetRun) obj3;
            if (widgetRun.f1640b != this.f1676d) {
                widgetRun.d();
            }
        }
    }

    public boolean f(boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (this.f1674b || this.f1675c) {
            ArrayList arrayList = this.f1673a.V0;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ConstraintWidget constraintWidget = (ConstraintWidget) obj;
                constraintWidget.p();
                constraintWidget.f1559a = false;
                constraintWidget.f1567e.r();
                constraintWidget.f1569f.q();
            }
            this.f1673a.p();
            androidx.constraintlayout.core.widgets.d dVar = this.f1673a;
            dVar.f1559a = false;
            dVar.f1567e.r();
            this.f1673a.f1569f.q();
            this.f1675c = false;
        }
        if (b(this.f1676d)) {
            return false;
        }
        this.f1673a.r1(0);
        this.f1673a.s1(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourW = this.f1673a.w(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourW2 = this.f1673a.w(1);
        if (this.f1674b) {
            c();
        }
        int iZ = this.f1673a.Z();
        int iA0 = this.f1673a.a0();
        this.f1673a.f1567e.f1646h.d(iZ);
        this.f1673a.f1569f.f1646h.d(iA0);
        m();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviourW == dimensionBehaviour || dimensionBehaviourW2 == dimensionBehaviour) {
            if (z10) {
                ArrayList arrayList2 = this.f1677e;
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList2.get(i11);
                    i11++;
                    if (!((WidgetRun) obj2).m()) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10 && dimensionBehaviourW == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f1673a.U0(ConstraintWidget.DimensionBehaviour.FIXED);
                androidx.constraintlayout.core.widgets.d dVar2 = this.f1673a;
                dVar2.p1(e(dVar2, 0));
                androidx.constraintlayout.core.widgets.d dVar3 = this.f1673a;
                dVar3.f1567e.f1643e.d(dVar3.Y());
            }
            if (z10 && dimensionBehaviourW2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f1673a.l1(ConstraintWidget.DimensionBehaviour.FIXED);
                androidx.constraintlayout.core.widgets.d dVar4 = this.f1673a;
                dVar4.Q0(e(dVar4, 1));
                androidx.constraintlayout.core.widgets.d dVar5 = this.f1673a;
                dVar5.f1569f.f1643e.d(dVar5.z());
            }
        }
        androidx.constraintlayout.core.widgets.d dVar6 = this.f1673a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dVar6.f1562b0[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviour2 == dimensionBehaviour3 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int iY = dVar6.Y() + iZ;
            this.f1673a.f1567e.f1647i.d(iY);
            this.f1673a.f1567e.f1643e.d(iY - iZ);
            m();
            androidx.constraintlayout.core.widgets.d dVar7 = this.f1673a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = dVar7.f1562b0[1];
            if (dimensionBehaviour4 == dimensionBehaviour3 || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iZ2 = dVar7.z() + iA0;
                this.f1673a.f1569f.f1647i.d(iZ2);
                this.f1673a.f1569f.f1643e.d(iZ2 - iA0);
            }
            m();
            z11 = true;
        } else {
            z11 = false;
        }
        ArrayList arrayList3 = this.f1677e;
        int size3 = arrayList3.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj3 = arrayList3.get(i12);
            i12++;
            WidgetRun widgetRun = (WidgetRun) obj3;
            if (widgetRun.f1640b != this.f1673a || widgetRun.f1645g) {
                widgetRun.e();
            }
        }
        ArrayList arrayList4 = this.f1677e;
        int size4 = arrayList4.size();
        int i13 = 0;
        while (i13 < size4) {
            Object obj4 = arrayList4.get(i13);
            i13++;
            WidgetRun widgetRun2 = (WidgetRun) obj4;
            if (z11 || widgetRun2.f1640b != this.f1673a) {
                if (!widgetRun2.f1646h.f1627j || ((!widgetRun2.f1647i.f1627j && !(widgetRun2 instanceof h)) || (!widgetRun2.f1643e.f1627j && !(widgetRun2 instanceof c) && !(widgetRun2 instanceof h)))) {
                    this.f1673a.U0(dimensionBehaviourW);
                    this.f1673a.l1(dimensionBehaviourW2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f1673a.U0(dimensionBehaviourW);
        this.f1673a.l1(dimensionBehaviourW2);
        return z12;
    }

    public boolean g(boolean z10) {
        if (this.f1674b) {
            ArrayList arrayList = this.f1673a.V0;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ConstraintWidget constraintWidget = (ConstraintWidget) obj;
                constraintWidget.p();
                constraintWidget.f1559a = false;
                j jVar = constraintWidget.f1567e;
                jVar.f1643e.f1627j = false;
                jVar.f1645g = false;
                jVar.r();
                l lVar = constraintWidget.f1569f;
                lVar.f1643e.f1627j = false;
                lVar.f1645g = false;
                lVar.q();
            }
            this.f1673a.p();
            androidx.constraintlayout.core.widgets.d dVar = this.f1673a;
            dVar.f1559a = false;
            j jVar2 = dVar.f1567e;
            jVar2.f1643e.f1627j = false;
            jVar2.f1645g = false;
            jVar2.r();
            l lVar2 = this.f1673a.f1569f;
            lVar2.f1643e.f1627j = false;
            lVar2.f1645g = false;
            lVar2.q();
            c();
        }
        if (b(this.f1676d)) {
            return false;
        }
        this.f1673a.r1(0);
        this.f1673a.s1(0);
        this.f1673a.f1567e.f1646h.d(0);
        this.f1673a.f1569f.f1646h.d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    public boolean h(boolean z10, int i10) {
        boolean z11;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        boolean z12 = false;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourW = this.f1673a.w(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourW2 = this.f1673a.w(1);
        int iZ = this.f1673a.Z();
        int iA0 = this.f1673a.a0();
        if (z10 && (dimensionBehaviourW == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviourW2 == dimensionBehaviour)) {
            ArrayList arrayList = this.f1677e;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                WidgetRun widgetRun = (WidgetRun) obj;
                if (widgetRun.f1644f == i10 && !widgetRun.m()) {
                    z10 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z10 && dimensionBehaviourW == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    this.f1673a.U0(ConstraintWidget.DimensionBehaviour.FIXED);
                    androidx.constraintlayout.core.widgets.d dVar = this.f1673a;
                    dVar.p1(e(dVar, 0));
                    androidx.constraintlayout.core.widgets.d dVar2 = this.f1673a;
                    dVar2.f1567e.f1643e.d(dVar2.Y());
                }
            } else if (z10 && dimensionBehaviourW2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f1673a.l1(ConstraintWidget.DimensionBehaviour.FIXED);
                androidx.constraintlayout.core.widgets.d dVar3 = this.f1673a;
                dVar3.Q0(e(dVar3, 1));
                androidx.constraintlayout.core.widgets.d dVar4 = this.f1673a;
                dVar4.f1569f.f1643e.d(dVar4.z());
            }
        }
        if (i10 == 0) {
            androidx.constraintlayout.core.widgets.d dVar5 = this.f1673a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dVar5.f1562b0[0];
            if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iY = dVar5.Y() + iZ;
                this.f1673a.f1567e.f1647i.d(iY);
                this.f1673a.f1567e.f1643e.d(iY - iZ);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            androidx.constraintlayout.core.widgets.d dVar6 = this.f1673a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = dVar6.f1562b0[1];
            if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iZ2 = dVar6.z() + iA0;
                this.f1673a.f1569f.f1647i.d(iZ2);
                this.f1673a.f1569f.f1643e.d(iZ2 - iA0);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        m();
        ArrayList arrayList2 = this.f1677e;
        int size2 = arrayList2.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj2 = arrayList2.get(i12);
            i12++;
            WidgetRun widgetRun2 = (WidgetRun) obj2;
            if (widgetRun2.f1644f == i10 && (widgetRun2.f1640b != this.f1673a || widgetRun2.f1645g)) {
                widgetRun2.e();
            }
        }
        ArrayList arrayList3 = this.f1677e;
        int size3 = arrayList3.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj3 = arrayList3.get(i13);
            i13++;
            WidgetRun widgetRun3 = (WidgetRun) obj3;
            if (widgetRun3.f1644f == i10 && (z11 || widgetRun3.f1640b != this.f1673a)) {
                if (!widgetRun3.f1646h.f1627j || !widgetRun3.f1647i.f1627j || (!(widgetRun3 instanceof c) && !widgetRun3.f1643e.f1627j)) {
                    this.f1673a.U0(dimensionBehaviourW);
                    this.f1673a.l1(dimensionBehaviourW2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f1673a.U0(dimensionBehaviourW);
        this.f1673a.l1(dimensionBehaviourW2);
        return z12;
    }

    public void j() {
        this.f1674b = true;
    }

    public void k() {
        this.f1675c = true;
    }

    public void m() {
        e eVar;
        ArrayList arrayList = this.f1673a.V0;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ConstraintWidget constraintWidget = (ConstraintWidget) obj;
            if (!constraintWidget.f1559a) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f1562b0;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i11 = constraintWidget.f1603w;
                int i12 = constraintWidget.f1605x;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                boolean z10 = dimensionBehaviour == dimensionBehaviour3 || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i11 == 1);
                boolean z11 = dimensionBehaviour2 == dimensionBehaviour3 || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i12 == 1);
                e eVar2 = constraintWidget.f1567e.f1643e;
                boolean z12 = eVar2.f1627j;
                e eVar3 = constraintWidget.f1569f.f1643e;
                boolean z13 = eVar3.f1627j;
                if (z12 && z13) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    l(constraintWidget, dimensionBehaviour4, eVar2.f1624g, dimensionBehaviour4, eVar3.f1624g);
                    constraintWidget.f1559a = true;
                } else if (z12 && z11) {
                    l(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, eVar2.f1624g, dimensionBehaviour3, eVar3.f1624g);
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.f1569f.f1643e.f1682m = constraintWidget.z();
                    } else {
                        constraintWidget.f1569f.f1643e.d(constraintWidget.z());
                        constraintWidget.f1559a = true;
                    }
                } else if (z13 && z10) {
                    l(constraintWidget, dimensionBehaviour3, eVar2.f1624g, ConstraintWidget.DimensionBehaviour.FIXED, eVar3.f1624g);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.f1567e.f1643e.f1682m = constraintWidget.Y();
                    } else {
                        constraintWidget.f1567e.f1643e.d(constraintWidget.Y());
                        constraintWidget.f1559a = true;
                    }
                }
                if (constraintWidget.f1559a && (eVar = constraintWidget.f1569f.f1697l) != null) {
                    eVar.d(constraintWidget.r());
                }
            }
        }
    }

    public void n(b.InterfaceC0026b interfaceC0026b) {
        this.f1679g = interfaceC0026b;
    }
}

package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static z.b a(ConstraintWidget constraintWidget, int i10, ArrayList arrayList, z.b bVar) {
        int iX1;
        int i11 = i10 == 0 ? constraintWidget.S0 : constraintWidget.T0;
        if (i11 != -1 && (bVar == null || i11 != bVar.c())) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                z.b bVar2 = (z.b) arrayList.get(i12);
                if (bVar2.c() == i11) {
                    if (bVar != null) {
                        bVar.g(i10, bVar2);
                        arrayList.remove(bVar);
                    }
                    bVar = bVar2;
                    break;
                }
            }
        } else if (i11 != -1) {
            return bVar;
        }
        if (bVar == null) {
            if ((constraintWidget instanceof y.b) && (iX1 = ((y.b) constraintWidget).x1(i10)) != -1) {
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    z.b bVar3 = (z.b) arrayList.get(i13);
                    if (bVar3.c() == iX1) {
                        bVar = bVar3;
                        break;
                    }
                }
            }
            if (bVar == null) {
                bVar = new z.b(i10);
            }
            arrayList.add(bVar);
        }
        if (bVar.a(constraintWidget)) {
            if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
                androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) constraintWidget;
                fVar.w1().c(fVar.x1() == 0 ? 1 : 0, arrayList, bVar);
            }
            if (i10 == 0) {
                constraintWidget.S0 = bVar.c();
                constraintWidget.Q.c(i10, arrayList, bVar);
                constraintWidget.S.c(i10, arrayList, bVar);
            } else {
                constraintWidget.T0 = bVar.c();
                constraintWidget.R.c(i10, arrayList, bVar);
                constraintWidget.U.c(i10, arrayList, bVar);
                constraintWidget.T.c(i10, arrayList, bVar);
            }
            constraintWidget.X.c(i10, arrayList, bVar);
        }
        return bVar;
    }

    private static z.b b(ArrayList arrayList, int i10) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            z.b bVar = (z.b) arrayList.get(i11);
            if (i10 == bVar.c()) {
                return bVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0341  */
    public static boolean c(androidx.constraintlayout.core.widgets.d dVar, b.InterfaceC0026b interfaceC0026b) {
        z.b bVar;
        boolean z10;
        z.b bVar2;
        ArrayList arrayListW1 = dVar.w1();
        int size = arrayListW1.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) arrayListW1.get(i11);
            if (!d(dVar.C(), dVar.V(), constraintWidget.C(), constraintWidget.V()) || (constraintWidget instanceof androidx.constraintlayout.core.widgets.e)) {
                return false;
            }
        }
        int i12 = 0;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i12 < size) {
            ConstraintWidget constraintWidget2 = (ConstraintWidget) arrayListW1.get(i12);
            if (!d(dVar.C(), dVar.V(), constraintWidget2.C(), constraintWidget2.V())) {
                androidx.constraintlayout.core.widgets.d.Y1(i10, constraintWidget2, interfaceC0026b, dVar.f1741z1, b.a.f1653k);
            }
            boolean z11 = constraintWidget2 instanceof androidx.constraintlayout.core.widgets.f;
            if (z11) {
                androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) constraintWidget2;
                if (fVar.x1() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(fVar);
                }
                if (fVar.x1() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(fVar);
                }
            }
            if (constraintWidget2 instanceof y.b) {
                if (constraintWidget2 instanceof androidx.constraintlayout.core.widgets.a) {
                    androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) constraintWidget2;
                    if (aVar.C1() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(aVar);
                    }
                    if (aVar.C1() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(aVar);
                    }
                } else {
                    y.b bVar3 = (y.b) constraintWidget2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(bVar3);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(bVar3);
                }
            }
            if (constraintWidget2.Q.f1540f == null && constraintWidget2.S.f1540f == null && !z11 && !(constraintWidget2 instanceof androidx.constraintlayout.core.widgets.a)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(constraintWidget2);
            }
            if (constraintWidget2.R.f1540f == null && constraintWidget2.T.f1540f == null && constraintWidget2.U.f1540f == null && !z11 && !(constraintWidget2 instanceof androidx.constraintlayout.core.widgets.a)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(constraintWidget2);
            }
            i12++;
            i10 = 0;
        }
        ArrayList arrayList7 = new ArrayList();
        if (arrayList != null) {
            int size2 = arrayList.size();
            int i13 = 0;
            while (i13 < size2) {
                Object obj = arrayList.get(i13);
                i13++;
                a((androidx.constraintlayout.core.widgets.f) obj, 0, arrayList7, null);
            }
        }
        if (arrayList2 != null) {
            int size3 = arrayList2.size();
            int i14 = 0;
            while (i14 < size3) {
                Object obj2 = arrayList2.get(i14);
                i14++;
                y.b bVar4 = (y.b) obj2;
                z.b bVarA = a(bVar4, 0, arrayList7, null);
                bVar4.w1(arrayList7, 0, bVarA);
                bVarA.b(arrayList7);
            }
        }
        ConstraintAnchor constraintAnchorQ = dVar.q(ConstraintAnchor.Type.LEFT);
        if (constraintAnchorQ.d() != null) {
            Iterator it = constraintAnchorQ.d().iterator();
            while (it.hasNext()) {
                a(((ConstraintAnchor) it.next()).f1538d, 0, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorQ2 = dVar.q(ConstraintAnchor.Type.RIGHT);
        if (constraintAnchorQ2.d() != null) {
            Iterator it2 = constraintAnchorQ2.d().iterator();
            while (it2.hasNext()) {
                a(((ConstraintAnchor) it2.next()).f1538d, 0, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorQ3 = dVar.q(ConstraintAnchor.Type.CENTER);
        if (constraintAnchorQ3.d() != null) {
            Iterator it3 = constraintAnchorQ3.d().iterator();
            while (it3.hasNext()) {
                a(((ConstraintAnchor) it3.next()).f1538d, 0, arrayList7, null);
            }
        }
        if (arrayList5 != null) {
            int size4 = arrayList5.size();
            int i15 = 0;
            while (i15 < size4) {
                Object obj3 = arrayList5.get(i15);
                i15++;
                a((ConstraintWidget) obj3, 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            int size5 = arrayList3.size();
            int i16 = 0;
            while (i16 < size5) {
                Object obj4 = arrayList3.get(i16);
                i16++;
                a((androidx.constraintlayout.core.widgets.f) obj4, 1, arrayList7, null);
            }
        }
        if (arrayList4 != null) {
            int size6 = arrayList4.size();
            int i17 = 0;
            while (i17 < size6) {
                Object obj5 = arrayList4.get(i17);
                i17++;
                y.b bVar5 = (y.b) obj5;
                z.b bVarA2 = a(bVar5, 1, arrayList7, null);
                bVar5.w1(arrayList7, 1, bVarA2);
                bVarA2.b(arrayList7);
            }
        }
        ConstraintAnchor constraintAnchorQ4 = dVar.q(ConstraintAnchor.Type.TOP);
        if (constraintAnchorQ4.d() != null) {
            Iterator it4 = constraintAnchorQ4.d().iterator();
            while (it4.hasNext()) {
                a(((ConstraintAnchor) it4.next()).f1538d, 1, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorQ5 = dVar.q(ConstraintAnchor.Type.BASELINE);
        if (constraintAnchorQ5.d() != null) {
            Iterator it5 = constraintAnchorQ5.d().iterator();
            while (it5.hasNext()) {
                a(((ConstraintAnchor) it5.next()).f1538d, 1, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorQ6 = dVar.q(ConstraintAnchor.Type.BOTTOM);
        if (constraintAnchorQ6.d() != null) {
            Iterator it6 = constraintAnchorQ6.d().iterator();
            while (it6.hasNext()) {
                a(((ConstraintAnchor) it6.next()).f1538d, 1, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorQ7 = dVar.q(ConstraintAnchor.Type.CENTER);
        if (constraintAnchorQ7.d() != null) {
            Iterator it7 = constraintAnchorQ7.d().iterator();
            while (it7.hasNext()) {
                a(((ConstraintAnchor) it7.next()).f1538d, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            int size7 = arrayList6.size();
            int i18 = 0;
            while (i18 < size7) {
                Object obj6 = arrayList6.get(i18);
                i18++;
                a((ConstraintWidget) obj6, 1, arrayList7, null);
            }
        }
        for (int i19 = 0; i19 < size; i19++) {
            ConstraintWidget constraintWidget3 = (ConstraintWidget) arrayListW1.get(i19);
            if (constraintWidget3.u0()) {
                z.b bVarB = b(arrayList7, constraintWidget3.S0);
                z.b bVarB2 = b(arrayList7, constraintWidget3.T0);
                if (bVarB != null && bVarB2 != null) {
                    bVarB.g(0, bVarB2);
                    bVarB2.i(2);
                    arrayList7.remove(bVarB);
                }
            }
        }
        if (arrayList7.size() <= 1) {
            return false;
        }
        if (dVar.C() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            int size8 = arrayList7.size();
            bVar = null;
            int i20 = 0;
            int i21 = 0;
            while (i21 < size8) {
                Object obj7 = arrayList7.get(i21);
                i21++;
                z.b bVar6 = (z.b) obj7;
                if (bVar6.d() != 1) {
                    bVar6.h(false);
                    int iF = bVar6.f(dVar.Q1(), 0);
                    if (iF > i20) {
                        bVar = bVar6;
                        i20 = iF;
                    }
                }
            }
            if (bVar != null) {
                dVar.U0(ConstraintWidget.DimensionBehaviour.FIXED);
                dVar.p1(i20);
                bVar.h(true);
            } else {
                bVar = null;
            }
        } else {
            bVar = null;
        }
        if (dVar.V() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            int size9 = arrayList7.size();
            bVar2 = null;
            int i22 = 0;
            int i23 = 0;
            while (i22 < size9) {
                Object obj8 = arrayList7.get(i22);
                i22++;
                z.b bVar7 = (z.b) obj8;
                if (bVar7.d() != 0) {
                    bVar7.h(false);
                    int iF2 = bVar7.f(dVar.Q1(), 1);
                    if (iF2 > i23) {
                        bVar2 = bVar7;
                        i23 = iF2;
                    }
                }
            }
            z10 = true;
            if (bVar2 != null) {
                dVar.l1(ConstraintWidget.DimensionBehaviour.FIXED);
                dVar.Q0(i23);
                bVar2.h(true);
            }
            if (bVar == null || bVar2 != null) {
                return z10;
            }
            return false;
        }
        z10 = true;
        bVar2 = null;
        if (bVar == null) {
        }
        return z10;
    }

    public static boolean d(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, ConstraintWidget.DimensionBehaviour dimensionBehaviour3, ConstraintWidget.DimensionBehaviour dimensionBehaviour4) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour6;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.FIXED;
        return (dimensionBehaviour3 == dimensionBehaviour7 || dimensionBehaviour3 == (dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour != dimensionBehaviour6)) || (dimensionBehaviour4 == dimensionBehaviour7 || dimensionBehaviour4 == (dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour2 != dimensionBehaviour5));
    }
}

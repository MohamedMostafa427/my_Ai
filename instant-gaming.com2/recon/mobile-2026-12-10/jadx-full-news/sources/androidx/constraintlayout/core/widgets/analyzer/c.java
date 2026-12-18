package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class c extends WidgetRun {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList f1671k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1672l;

    public c(ConstraintWidget constraintWidget, int i10) {
        super(constraintWidget);
        this.f1671k = new ArrayList();
        this.f1644f = i10;
        q();
    }

    private void q() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2 = this.f1640b;
        ConstraintWidget constraintWidgetN = constraintWidget2.N(this.f1644f);
        while (true) {
            ConstraintWidget constraintWidget3 = constraintWidgetN;
            constraintWidget = constraintWidget2;
            constraintWidget2 = constraintWidget3;
            if (constraintWidget2 == null) {
                break;
            } else {
                constraintWidgetN = constraintWidget2.N(this.f1644f);
            }
        }
        this.f1640b = constraintWidget;
        this.f1671k.add(constraintWidget.P(this.f1644f));
        ConstraintWidget constraintWidgetL = constraintWidget.L(this.f1644f);
        while (constraintWidgetL != null) {
            this.f1671k.add(constraintWidgetL.P(this.f1644f));
            constraintWidgetL = constraintWidgetL.L(this.f1644f);
        }
        ArrayList arrayList = this.f1671k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            WidgetRun widgetRun = (WidgetRun) obj;
            int i11 = this.f1644f;
            if (i11 == 0) {
                widgetRun.f1640b.f1563c = this;
            } else if (i11 == 1) {
                widgetRun.f1640b.f1565d = this;
            }
        }
        if (this.f1644f == 0 && ((androidx.constraintlayout.core.widgets.d) this.f1640b.M()).V1() && this.f1671k.size() > 1) {
            ArrayList arrayList2 = this.f1671k;
            this.f1640b = ((WidgetRun) arrayList2.get(arrayList2.size() - 1)).f1640b;
        }
        this.f1672l = this.f1644f == 0 ? this.f1640b.B() : this.f1640b.U();
    }

    private ConstraintWidget r() {
        for (int i10 = 0; i10 < this.f1671k.size(); i10++) {
            WidgetRun widgetRun = (WidgetRun) this.f1671k.get(i10);
            if (widgetRun.f1640b.X() != 8) {
                return widgetRun.f1640b;
            }
        }
        return null;
    }

    private ConstraintWidget s() {
        for (int size = this.f1671k.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = (WidgetRun) this.f1671k.get(size);
            if (widgetRun.f1640b.X() != 8) {
                return widgetRun.f1640b;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, z.a
    public void a(z.a aVar) {
        int i10;
        int i11;
        boolean z10;
        float f10;
        float f11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f12;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z11;
        if (this.f1646h.f1627j && this.f1647i.f1627j) {
            ConstraintWidget constraintWidgetM = this.f1640b.M();
            boolean zV1 = constraintWidgetM instanceof androidx.constraintlayout.core.widgets.d ? ((androidx.constraintlayout.core.widgets.d) constraintWidgetM).V1() : false;
            int i20 = this.f1647i.f1624g - this.f1646h.f1624g;
            int size = this.f1671k.size();
            int i21 = 0;
            while (true) {
                i10 = -1;
                i11 = 8;
                if (i21 >= size) {
                    i21 = -1;
                    break;
                } else if (((WidgetRun) this.f1671k.get(i21)).f1640b.X() != 8) {
                    break;
                } else {
                    i21++;
                }
            }
            int i22 = size - 1;
            for (int i23 = i22; i23 >= 0; i23--) {
                if (((WidgetRun) this.f1671k.get(i23)).f1640b.X() != 8) {
                    i10 = i23;
                    break;
                }
            }
            int i24 = 0;
            while (true) {
                if (i24 >= 2) {
                    z10 = zV1;
                    f10 = 0.0f;
                    f11 = 0.0f;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                    break;
                }
                int i25 = 0;
                i13 = 0;
                i14 = 0;
                int i26 = 0;
                f11 = 0.0f;
                while (i25 < size) {
                    WidgetRun widgetRun = (WidgetRun) this.f1671k.get(i25);
                    if (widgetRun.f1640b.X() == i11) {
                        z11 = zV1;
                    } else {
                        i26++;
                        if (i25 > 0 && i25 >= i21) {
                            i13 += widgetRun.f1646h.f1623f;
                        }
                        e eVar = widgetRun.f1643e;
                        int i27 = eVar.f1624g;
                        boolean z12 = widgetRun.f1642d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (z12) {
                            int i28 = this.f1644f;
                            if (i28 == 0 && !widgetRun.f1640b.f1567e.f1643e.f1627j) {
                                return;
                            }
                            if (i28 == 1 && !widgetRun.f1640b.f1569f.f1643e.f1627j) {
                                return;
                            } else {
                                z11 = zV1;
                            }
                        } else {
                            z11 = zV1;
                            if (widgetRun.f1639a == 1 && i24 == 0) {
                                i27 = eVar.f1682m;
                                i14++;
                            } else if (eVar.f1627j) {
                            }
                            z12 = true;
                        }
                        if (z12) {
                            i13 += i27;
                        } else {
                            i14++;
                            float f13 = widgetRun.f1640b.N0[this.f1644f];
                            if (f13 >= 0.0f) {
                                f11 += f13;
                            }
                        }
                        if (i25 < i22 && i25 < i10) {
                            i13 += -widgetRun.f1647i.f1623f;
                        }
                    }
                    i25++;
                    zV1 = z11;
                    i11 = 8;
                }
                z10 = zV1;
                f10 = 0.0f;
                if (i13 < i20 || i14 == 0) {
                    i12 = i26;
                    break;
                } else {
                    i24++;
                    zV1 = z10;
                    i11 = 8;
                }
            }
            int i29 = this.f1646h.f1624g;
            if (z10) {
                i29 = this.f1647i.f1624g;
            }
            float f14 = 0.5f;
            if (i13 > i20) {
                i29 = z10 ? i29 + ((int) (((i13 - i20) / 2.0f) + 0.5f)) : i29 - ((int) (((i13 - i20) / 2.0f) + 0.5f));
            }
            if (i14 > 0) {
                float f15 = i20 - i13;
                int i30 = (int) ((f15 / i14) + 0.5f);
                int i31 = 0;
                int i32 = 0;
                while (i31 < size) {
                    WidgetRun widgetRun2 = (WidgetRun) this.f1671k.get(i31);
                    float f16 = f14;
                    int i33 = i29;
                    if (widgetRun2.f1640b.X() != 8 && widgetRun2.f1642d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        e eVar2 = widgetRun2.f1643e;
                        if (eVar2.f1627j) {
                            i30 = i30;
                            i32 = i32;
                        } else {
                            int i34 = f11 > f10 ? (int) (((widgetRun2.f1640b.N0[this.f1644f] * f15) / f11) + f16) : i30;
                            if (this.f1644f == 0) {
                                ConstraintWidget constraintWidget = widgetRun2.f1640b;
                                i18 = constraintWidget.A;
                                i19 = constraintWidget.f1609z;
                            } else {
                                ConstraintWidget constraintWidget2 = widgetRun2.f1640b;
                                i18 = constraintWidget2.D;
                                i19 = constraintWidget2.C;
                            }
                            int i35 = i32;
                            int iMax = Math.max(i19, widgetRun2.f1639a == 1 ? Math.min(i34, eVar2.f1682m) : i34);
                            if (i18 > 0) {
                                iMax = Math.min(i18, iMax);
                            }
                            if (iMax != i34) {
                                i32 = i35 + 1;
                                i34 = iMax;
                            } else {
                                i32 = i35;
                            }
                            widgetRun2.f1643e.d(i34);
                        }
                    } else {
                        i30 = i30;
                        i32 = i32;
                    }
                    i31++;
                    f14 = f16;
                    i29 = i33;
                    f15 = f15;
                    i30 = i30;
                }
                i15 = i29;
                f12 = f14;
                int i36 = i32;
                if (i36 > 0) {
                    i14 -= i36;
                    i13 = 0;
                    for (int i37 = 0; i37 < size; i37++) {
                        WidgetRun widgetRun3 = (WidgetRun) this.f1671k.get(i37);
                        if (widgetRun3.f1640b.X() != 8) {
                            if (i37 > 0 && i37 >= i21) {
                                i13 += widgetRun3.f1646h.f1623f;
                            }
                            i13 += widgetRun3.f1643e.f1624g;
                            if (i37 < i22 && i37 < i10) {
                                i13 += -widgetRun3.f1647i.f1623f;
                            }
                        }
                    }
                }
                i17 = 2;
                if (this.f1672l == 2 && i36 == 0) {
                    i16 = 0;
                    this.f1672l = 0;
                } else {
                    i16 = 0;
                }
            } else {
                i15 = i29;
                f12 = 0.5f;
                i16 = 0;
                i17 = 2;
            }
            if (i13 > i20) {
                this.f1672l = i17;
            }
            if (i12 > 0 && i14 == 0 && i21 == i10) {
                this.f1672l = i17;
            }
            int i38 = this.f1672l;
            if (i38 == 1) {
                int i39 = i12 > 1 ? (i20 - i13) / (i12 - 1) : i12 == 1 ? (i20 - i13) / 2 : i16;
                if (i14 > 0) {
                    i39 = i16;
                }
                int i40 = i15;
                while (i16 < size) {
                    WidgetRun widgetRun4 = (WidgetRun) this.f1671k.get(z10 ? size - (i16 + 1) : i16);
                    if (widgetRun4.f1640b.X() == 8) {
                        widgetRun4.f1646h.d(i40);
                        widgetRun4.f1647i.d(i40);
                    } else {
                        if (i16 > 0) {
                            i40 = z10 ? i40 - i39 : i40 + i39;
                        }
                        if (i16 > 0 && i16 >= i21) {
                            i40 = z10 ? i40 - widgetRun4.f1646h.f1623f : i40 + widgetRun4.f1646h.f1623f;
                        }
                        if (z10) {
                            widgetRun4.f1647i.d(i40);
                        } else {
                            widgetRun4.f1646h.d(i40);
                        }
                        e eVar3 = widgetRun4.f1643e;
                        int i41 = eVar3.f1624g;
                        if (widgetRun4.f1642d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun4.f1639a == 1) {
                            i41 = eVar3.f1682m;
                        }
                        i40 = z10 ? i40 - i41 : i40 + i41;
                        if (z10) {
                            widgetRun4.f1646h.d(i40);
                        } else {
                            widgetRun4.f1647i.d(i40);
                        }
                        widgetRun4.f1645g = true;
                        if (i16 < i22 && i16 < i10) {
                            i40 = z10 ? i40 - (-widgetRun4.f1647i.f1623f) : i40 + (-widgetRun4.f1647i.f1623f);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i38 == 0) {
                int i42 = (i20 - i13) / (i12 + 1);
                if (i14 > 0) {
                    i42 = i16;
                }
                int i43 = i15;
                while (i16 < size) {
                    WidgetRun widgetRun5 = (WidgetRun) this.f1671k.get(z10 ? size - (i16 + 1) : i16);
                    if (widgetRun5.f1640b.X() == 8) {
                        widgetRun5.f1646h.d(i43);
                        widgetRun5.f1647i.d(i43);
                    } else {
                        int i44 = z10 ? i43 - i42 : i43 + i42;
                        if (i16 > 0 && i16 >= i21) {
                            i44 = z10 ? i44 - widgetRun5.f1646h.f1623f : i44 + widgetRun5.f1646h.f1623f;
                        }
                        if (z10) {
                            widgetRun5.f1647i.d(i44);
                        } else {
                            widgetRun5.f1646h.d(i44);
                        }
                        e eVar4 = widgetRun5.f1643e;
                        int iMin = eVar4.f1624g;
                        if (widgetRun5.f1642d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun5.f1639a == 1) {
                            iMin = Math.min(iMin, eVar4.f1682m);
                        }
                        i43 = z10 ? i44 - iMin : i44 + iMin;
                        if (z10) {
                            widgetRun5.f1646h.d(i43);
                        } else {
                            widgetRun5.f1647i.d(i43);
                        }
                        if (i16 < i22 && i16 < i10) {
                            i43 = z10 ? i43 - (-widgetRun5.f1647i.f1623f) : i43 + (-widgetRun5.f1647i.f1623f);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i38 == 2) {
                float fA = this.f1644f == 0 ? this.f1640b.A() : this.f1640b.T();
                if (z10) {
                    fA = 1.0f - fA;
                }
                int i45 = (int) (((i20 - i13) * fA) + f12);
                if (i45 < 0 || i14 > 0) {
                    i45 = i16;
                }
                int i46 = z10 ? i15 - i45 : i15 + i45;
                while (i16 < size) {
                    WidgetRun widgetRun6 = (WidgetRun) this.f1671k.get(z10 ? size - (i16 + 1) : i16);
                    if (widgetRun6.f1640b.X() == 8) {
                        widgetRun6.f1646h.d(i46);
                        widgetRun6.f1647i.d(i46);
                    } else {
                        if (i16 > 0 && i16 >= i21) {
                            i46 = z10 ? i46 - widgetRun6.f1646h.f1623f : i46 + widgetRun6.f1646h.f1623f;
                        }
                        if (z10) {
                            widgetRun6.f1647i.d(i46);
                        } else {
                            widgetRun6.f1646h.d(i46);
                        }
                        e eVar5 = widgetRun6.f1643e;
                        int i47 = eVar5.f1624g;
                        if (widgetRun6.f1642d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun6.f1639a == 1) {
                            i47 = eVar5.f1682m;
                        }
                        i46 = z10 ? i46 - i47 : i46 + i47;
                        if (z10) {
                            widgetRun6.f1646h.d(i46);
                        } else {
                            widgetRun6.f1647i.d(i46);
                        }
                        if (i16 < i22 && i16 < i10) {
                            i46 = z10 ? i46 - (-widgetRun6.f1647i.f1623f) : i46 + (-widgetRun6.f1647i.f1623f);
                        }
                    }
                    i16++;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void d() {
        ArrayList arrayList = this.f1671k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((WidgetRun) obj).d();
        }
        int size2 = this.f1671k.size();
        if (size2 < 1) {
            return;
        }
        ConstraintWidget constraintWidget = ((WidgetRun) this.f1671k.get(0)).f1640b;
        ConstraintWidget constraintWidget2 = ((WidgetRun) this.f1671k.get(size2 - 1)).f1640b;
        if (this.f1644f == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.Q;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.S;
            DependencyNode dependencyNodeI = i(constraintAnchor, 0);
            int iF = constraintAnchor.f();
            ConstraintWidget constraintWidgetR = r();
            if (constraintWidgetR != null) {
                iF = constraintWidgetR.Q.f();
            }
            if (dependencyNodeI != null) {
                b(this.f1646h, dependencyNodeI, iF);
            }
            DependencyNode dependencyNodeI2 = i(constraintAnchor2, 0);
            int iF2 = constraintAnchor2.f();
            ConstraintWidget constraintWidgetS = s();
            if (constraintWidgetS != null) {
                iF2 = constraintWidgetS.S.f();
            }
            if (dependencyNodeI2 != null) {
                b(this.f1647i, dependencyNodeI2, -iF2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.R;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.T;
            DependencyNode dependencyNodeI3 = i(constraintAnchor3, 1);
            int iF3 = constraintAnchor3.f();
            ConstraintWidget constraintWidgetR2 = r();
            if (constraintWidgetR2 != null) {
                iF3 = constraintWidgetR2.R.f();
            }
            if (dependencyNodeI3 != null) {
                b(this.f1646h, dependencyNodeI3, iF3);
            }
            DependencyNode dependencyNodeI4 = i(constraintAnchor4, 1);
            int iF4 = constraintAnchor4.f();
            ConstraintWidget constraintWidgetS2 = s();
            if (constraintWidgetS2 != null) {
                iF4 = constraintWidgetS2.T.f();
            }
            if (dependencyNodeI4 != null) {
                b(this.f1647i, dependencyNodeI4, -iF4);
            }
        }
        this.f1646h.f1618a = this;
        this.f1647i.f1618a = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        for (int i10 = 0; i10 < this.f1671k.size(); i10++) {
            ((WidgetRun) this.f1671k.get(i10)).e();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void f() {
        this.f1641c = null;
        ArrayList arrayList = this.f1671k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((WidgetRun) obj).f();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public long j() {
        int size = this.f1671k.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            WidgetRun widgetRun = (WidgetRun) this.f1671k.get(i10);
            j10 = j10 + ((long) widgetRun.f1646h.f1623f) + widgetRun.j() + ((long) widgetRun.f1647i.f1623f);
        }
        return j10;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    boolean m() {
        int size = this.f1671k.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!((WidgetRun) this.f1671k.get(i10)).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f1644f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.f1671k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            sb.append("<");
            sb.append((WidgetRun) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}

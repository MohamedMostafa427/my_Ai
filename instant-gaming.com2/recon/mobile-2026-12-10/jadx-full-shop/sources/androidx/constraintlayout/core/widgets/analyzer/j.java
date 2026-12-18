package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class j extends WidgetRun {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f1681k = new int[2];

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1682a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f1682a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1682a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1682a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f1641h.f1617e = DependencyNode.Type.LEFT;
        this.f1642i.f1617e = DependencyNode.Type.RIGHT;
        this.f1639f = 0;
    }

    private void q(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d9  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, z.a
    public void a(z.a aVar) {
        int iG;
        int i10;
        int iG2;
        float f10;
        float fX;
        float fX2;
        int i11;
        int i12 = a.f1682a[this.f1643j.ordinal()];
        if (i12 == 1) {
            p(aVar);
        } else if (i12 == 2) {
            o(aVar);
        } else if (i12 == 3) {
            ConstraintWidget constraintWidget = this.f1635b;
            n(aVar, constraintWidget.Q, constraintWidget.S, 0);
            return;
        }
        if (!this.f1638e.f1622j && this.f1637d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f1635b;
            int i13 = constraintWidget2.f1598w;
            if (i13 == 2) {
                ConstraintWidget constraintWidgetM = constraintWidget2.M();
                if (constraintWidgetM != null) {
                    e eVar = constraintWidgetM.f1562e.f1638e;
                    if (eVar.f1622j) {
                        this.f1638e.d((int) ((eVar.f1619g * this.f1635b.B) + 0.5f));
                    }
                }
            } else if (i13 == 3) {
                int i14 = constraintWidget2.f1600x;
                if (i14 == 0 || i14 == 3) {
                    l lVar = constraintWidget2.f1564f;
                    DependencyNode dependencyNode = lVar.f1641h;
                    DependencyNode dependencyNode2 = lVar.f1642i;
                    boolean z10 = constraintWidget2.Q.f1540f != null;
                    boolean z11 = constraintWidget2.R.f1540f != null;
                    boolean z12 = constraintWidget2.S.f1540f != null;
                    boolean z13 = constraintWidget2.T.f1540f != null;
                    int iY = constraintWidget2.y();
                    if (z10 && z11 && z12 && z13) {
                        float fX3 = this.f1635b.x();
                        if (dependencyNode.f1622j && dependencyNode2.f1622j) {
                            DependencyNode dependencyNode3 = this.f1641h;
                            if (dependencyNode3.f1615c && this.f1642i.f1615c) {
                                q(f1681k, this.f1641h.f1618f + ((DependencyNode) dependencyNode3.f1624l.get(0)).f1619g, ((DependencyNode) this.f1642i.f1624l.get(0)).f1619g - this.f1642i.f1618f, dependencyNode.f1618f + dependencyNode.f1619g, dependencyNode2.f1619g - dependencyNode2.f1618f, fX3, iY);
                                this.f1638e.d(f1681k[0]);
                                this.f1635b.f1564f.f1638e.d(f1681k[1]);
                                return;
                            }
                            return;
                        }
                        DependencyNode dependencyNode4 = this.f1641h;
                        if (dependencyNode4.f1622j) {
                            DependencyNode dependencyNode5 = this.f1642i;
                            if (dependencyNode5.f1622j) {
                                if (!dependencyNode.f1615c || !dependencyNode2.f1615c) {
                                    return;
                                }
                                q(f1681k, dependencyNode4.f1619g + dependencyNode4.f1618f, dependencyNode5.f1619g - dependencyNode5.f1618f, dependencyNode.f1618f + ((DependencyNode) dependencyNode.f1624l.get(0)).f1619g, ((DependencyNode) dependencyNode2.f1624l.get(0)).f1619g - dependencyNode2.f1618f, fX3, iY);
                                this.f1638e.d(f1681k[0]);
                                this.f1635b.f1564f.f1638e.d(f1681k[1]);
                            }
                        }
                        DependencyNode dependencyNode6 = this.f1641h;
                        if (!dependencyNode6.f1615c || !this.f1642i.f1615c || !dependencyNode.f1615c || !dependencyNode2.f1615c) {
                            return;
                        }
                        q(f1681k, this.f1641h.f1618f + ((DependencyNode) dependencyNode6.f1624l.get(0)).f1619g, ((DependencyNode) this.f1642i.f1624l.get(0)).f1619g - this.f1642i.f1618f, dependencyNode.f1618f + ((DependencyNode) dependencyNode.f1624l.get(0)).f1619g, ((DependencyNode) dependencyNode2.f1624l.get(0)).f1619g - dependencyNode2.f1618f, fX3, iY);
                        this.f1638e.d(f1681k[0]);
                        this.f1635b.f1564f.f1638e.d(f1681k[1]);
                    } else if (z10 && z12) {
                        if (!this.f1641h.f1615c || !this.f1642i.f1615c) {
                            return;
                        }
                        float fX4 = this.f1635b.x();
                        int i15 = ((DependencyNode) this.f1641h.f1624l.get(0)).f1619g + this.f1641h.f1618f;
                        int i16 = ((DependencyNode) this.f1642i.f1624l.get(0)).f1619g - this.f1642i.f1618f;
                        if (iY == -1 || iY == 0) {
                            int iG3 = g(i16 - i15, 0);
                            int i17 = (int) ((iG3 * fX4) + 0.5f);
                            int iG4 = g(i17, 1);
                            if (i17 != iG4) {
                                iG3 = (int) ((iG4 / fX4) + 0.5f);
                            }
                            this.f1638e.d(iG3);
                            this.f1635b.f1564f.f1638e.d(iG4);
                        } else if (iY == 1) {
                            int iG5 = g(i16 - i15, 0);
                            int i18 = (int) ((iG5 / fX4) + 0.5f);
                            int iG6 = g(i18, 1);
                            if (i18 != iG6) {
                                iG5 = (int) ((iG6 * fX4) + 0.5f);
                            }
                            this.f1638e.d(iG5);
                            this.f1635b.f1564f.f1638e.d(iG6);
                        }
                    } else if (z11 && z13) {
                        if (!dependencyNode.f1615c || !dependencyNode2.f1615c) {
                            return;
                        }
                        float fX5 = this.f1635b.x();
                        int i19 = ((DependencyNode) dependencyNode.f1624l.get(0)).f1619g + dependencyNode.f1618f;
                        int i20 = ((DependencyNode) dependencyNode2.f1624l.get(0)).f1619g - dependencyNode2.f1618f;
                        if (iY == -1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fX5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fX5) + 0.5f);
                            }
                            this.f1638e.d(iG2);
                            this.f1635b.f1564f.f1638e.d(iG);
                        } else if (iY == 0) {
                            int iG7 = g(i20 - i19, 1);
                            int i21 = (int) ((iG7 * fX5) + 0.5f);
                            int iG8 = g(i21, 0);
                            if (i21 != iG8) {
                                iG7 = (int) ((iG8 / fX5) + 0.5f);
                            }
                            this.f1638e.d(iG8);
                            this.f1635b.f1564f.f1638e.d(iG7);
                        } else if (iY == 1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fX5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fX5) + 0.5f);
                            }
                            this.f1638e.d(iG2);
                            this.f1635b.f1564f.f1638e.d(iG);
                        }
                    }
                } else {
                    int iY2 = constraintWidget2.y();
                    if (iY2 != -1) {
                        if (iY2 == 0) {
                            ConstraintWidget constraintWidget3 = this.f1635b;
                            fX2 = constraintWidget3.f1564f.f1638e.f1619g / constraintWidget3.x();
                            i11 = (int) (fX2 + 0.5f);
                        } else if (iY2 != 1) {
                            i11 = 0;
                        } else {
                            ConstraintWidget constraintWidget4 = this.f1635b;
                            f10 = constraintWidget4.f1564f.f1638e.f1619g;
                            fX = constraintWidget4.x();
                        }
                        this.f1638e.d(i11);
                    } else {
                        ConstraintWidget constraintWidget5 = this.f1635b;
                        f10 = constraintWidget5.f1564f.f1638e.f1619g;
                        fX = constraintWidget5.x();
                    }
                    fX2 = f10 * fX;
                    i11 = (int) (fX2 + 0.5f);
                    this.f1638e.d(i11);
                }
            }
        }
        DependencyNode dependencyNode7 = this.f1641h;
        if (dependencyNode7.f1615c) {
            DependencyNode dependencyNode8 = this.f1642i;
            if (dependencyNode8.f1615c) {
                if (dependencyNode7.f1622j && dependencyNode8.f1622j && this.f1638e.f1622j) {
                    return;
                }
                if (!this.f1638e.f1622j && this.f1637d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget6 = this.f1635b;
                    if (constraintWidget6.f1598w == 0 && !constraintWidget6.k0()) {
                        DependencyNode dependencyNode9 = (DependencyNode) this.f1641h.f1624l.get(0);
                        DependencyNode dependencyNode10 = (DependencyNode) this.f1642i.f1624l.get(0);
                        int i22 = dependencyNode9.f1619g;
                        DependencyNode dependencyNode11 = this.f1641h;
                        int i23 = i22 + dependencyNode11.f1618f;
                        int i24 = dependencyNode10.f1619g + this.f1642i.f1618f;
                        dependencyNode11.d(i23);
                        this.f1642i.d(i24);
                        this.f1638e.d(i24 - i23);
                        return;
                    }
                }
                if (!this.f1638e.f1622j && this.f1637d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f1634a == 1 && this.f1641h.f1624l.size() > 0 && this.f1642i.f1624l.size() > 0) {
                    int iMin = Math.min((((DependencyNode) this.f1642i.f1624l.get(0)).f1619g + this.f1642i.f1618f) - (((DependencyNode) this.f1641h.f1624l.get(0)).f1619g + this.f1641h.f1618f), this.f1638e.f1677m);
                    ConstraintWidget constraintWidget7 = this.f1635b;
                    int i25 = constraintWidget7.A;
                    int iMax = Math.max(constraintWidget7.f1604z, iMin);
                    if (i25 > 0) {
                        iMax = Math.min(i25, iMax);
                    }
                    this.f1638e.d(iMax);
                }
                if (this.f1638e.f1622j) {
                    DependencyNode dependencyNode12 = (DependencyNode) this.f1641h.f1624l.get(0);
                    DependencyNode dependencyNode13 = (DependencyNode) this.f1642i.f1624l.get(0);
                    int i26 = dependencyNode12.f1619g + this.f1641h.f1618f;
                    int i27 = dependencyNode13.f1619g + this.f1642i.f1618f;
                    float fA = this.f1635b.A();
                    if (dependencyNode12 == dependencyNode13) {
                        i26 = dependencyNode12.f1619g;
                        i27 = dependencyNode13.f1619g;
                        fA = 0.5f;
                    }
                    this.f1641h.d((int) (i26 + 0.5f + (((i27 - i26) - this.f1638e.f1619g) * fA)));
                    this.f1642i.d(this.f1641h.f1619g + this.f1638e.f1619g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void d() {
        ConstraintWidget constraintWidgetM;
        ConstraintWidget constraintWidgetM2;
        ConstraintWidget constraintWidget = this.f1635b;
        if (constraintWidget.f1554a) {
            this.f1638e.d(constraintWidget.Y());
        }
        if (this.f1638e.f1622j) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f1637d;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour == dimensionBehaviour2 && (constraintWidgetM = this.f1635b.M()) != null && (constraintWidgetM.C() == ConstraintWidget.DimensionBehaviour.FIXED || constraintWidgetM.C() == dimensionBehaviour2)) {
                b(this.f1641h, constraintWidgetM.f1562e.f1641h, this.f1635b.Q.f());
                b(this.f1642i, constraintWidgetM.f1562e.f1642i, -this.f1635b.S.f());
                return;
            }
        } else {
            ConstraintWidget.DimensionBehaviour dimensionBehaviourC = this.f1635b.C();
            this.f1637d = dimensionBehaviourC;
            if (dimensionBehaviourC != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (dimensionBehaviourC == dimensionBehaviour3 && (constraintWidgetM2 = this.f1635b.M()) != null && (constraintWidgetM2.C() == ConstraintWidget.DimensionBehaviour.FIXED || constraintWidgetM2.C() == dimensionBehaviour3)) {
                    int iY = (constraintWidgetM2.Y() - this.f1635b.Q.f()) - this.f1635b.S.f();
                    b(this.f1641h, constraintWidgetM2.f1562e.f1641h, this.f1635b.Q.f());
                    b(this.f1642i, constraintWidgetM2.f1562e.f1642i, -this.f1635b.S.f());
                    this.f1638e.d(iY);
                    return;
                }
                if (this.f1637d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f1638e.d(this.f1635b.Y());
                }
            }
        }
        e eVar = this.f1638e;
        if (eVar.f1622j) {
            ConstraintWidget constraintWidget2 = this.f1635b;
            if (constraintWidget2.f1554a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.Y;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f1540f;
                if (constraintAnchor2 != null && constraintAnchorArr[1].f1540f != null) {
                    if (constraintWidget2.k0()) {
                        this.f1641h.f1618f = this.f1635b.Y[0].f();
                        this.f1642i.f1618f = -this.f1635b.Y[1].f();
                        return;
                    }
                    DependencyNode dependencyNodeH = h(this.f1635b.Y[0]);
                    if (dependencyNodeH != null) {
                        b(this.f1641h, dependencyNodeH, this.f1635b.Y[0].f());
                    }
                    DependencyNode dependencyNodeH2 = h(this.f1635b.Y[1]);
                    if (dependencyNodeH2 != null) {
                        b(this.f1642i, dependencyNodeH2, -this.f1635b.Y[1].f());
                    }
                    this.f1641h.f1614b = true;
                    this.f1642i.f1614b = true;
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeH3 = h(constraintAnchor);
                    if (dependencyNodeH3 != null) {
                        b(this.f1641h, dependencyNodeH3, this.f1635b.Y[0].f());
                        b(this.f1642i, this.f1641h, this.f1638e.f1619g);
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[1];
                if (constraintAnchor3.f1540f != null) {
                    DependencyNode dependencyNodeH4 = h(constraintAnchor3);
                    if (dependencyNodeH4 != null) {
                        b(this.f1642i, dependencyNodeH4, -this.f1635b.Y[1].f());
                        b(this.f1641h, this.f1642i, -this.f1638e.f1619g);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof y.a) || constraintWidget2.M() == null || this.f1635b.q(ConstraintAnchor.Type.CENTER).f1540f != null) {
                    return;
                }
                b(this.f1641h, this.f1635b.M().f1562e.f1641h, this.f1635b.Z());
                b(this.f1642i, this.f1641h, this.f1638e.f1619g);
                return;
            }
        }
        if (this.f1637d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.f1635b;
            int i10 = constraintWidget3.f1598w;
            if (i10 == 2) {
                ConstraintWidget constraintWidgetM3 = constraintWidget3.M();
                if (constraintWidgetM3 != null) {
                    e eVar2 = constraintWidgetM3.f1564f.f1638e;
                    this.f1638e.f1624l.add(eVar2);
                    eVar2.f1623k.add(this.f1638e);
                    e eVar3 = this.f1638e;
                    eVar3.f1614b = true;
                    eVar3.f1623k.add(this.f1641h);
                    this.f1638e.f1623k.add(this.f1642i);
                }
            } else if (i10 == 3) {
                if (constraintWidget3.f1600x == 3) {
                    this.f1641h.f1613a = this;
                    this.f1642i.f1613a = this;
                    l lVar = constraintWidget3.f1564f;
                    lVar.f1641h.f1613a = this;
                    lVar.f1642i.f1613a = this;
                    eVar.f1613a = this;
                    if (constraintWidget3.m0()) {
                        this.f1638e.f1624l.add(this.f1635b.f1564f.f1638e);
                        this.f1635b.f1564f.f1638e.f1623k.add(this.f1638e);
                        l lVar2 = this.f1635b.f1564f;
                        lVar2.f1638e.f1613a = this;
                        this.f1638e.f1624l.add(lVar2.f1641h);
                        this.f1638e.f1624l.add(this.f1635b.f1564f.f1642i);
                        this.f1635b.f1564f.f1641h.f1623k.add(this.f1638e);
                        this.f1635b.f1564f.f1642i.f1623k.add(this.f1638e);
                    } else if (this.f1635b.k0()) {
                        this.f1635b.f1564f.f1638e.f1624l.add(this.f1638e);
                        this.f1638e.f1623k.add(this.f1635b.f1564f.f1638e);
                    } else {
                        this.f1635b.f1564f.f1638e.f1624l.add(this.f1638e);
                    }
                } else {
                    e eVar4 = constraintWidget3.f1564f.f1638e;
                    eVar.f1624l.add(eVar4);
                    eVar4.f1623k.add(this.f1638e);
                    this.f1635b.f1564f.f1641h.f1623k.add(this.f1638e);
                    this.f1635b.f1564f.f1642i.f1623k.add(this.f1638e);
                    e eVar5 = this.f1638e;
                    eVar5.f1614b = true;
                    eVar5.f1623k.add(this.f1641h);
                    this.f1638e.f1623k.add(this.f1642i);
                    this.f1641h.f1624l.add(this.f1638e);
                    this.f1642i.f1624l.add(this.f1638e);
                }
            }
        }
        ConstraintWidget constraintWidget4 = this.f1635b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget4.Y;
        ConstraintAnchor constraintAnchor4 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor5 = constraintAnchor4.f1540f;
        if (constraintAnchor5 != null && constraintAnchorArr2[1].f1540f != null) {
            if (constraintWidget4.k0()) {
                this.f1641h.f1618f = this.f1635b.Y[0].f();
                this.f1642i.f1618f = -this.f1635b.Y[1].f();
                return;
            }
            DependencyNode dependencyNodeH5 = h(this.f1635b.Y[0]);
            DependencyNode dependencyNodeH6 = h(this.f1635b.Y[1]);
            if (dependencyNodeH5 != null) {
                dependencyNodeH5.b(this);
            }
            if (dependencyNodeH6 != null) {
                dependencyNodeH6.b(this);
            }
            this.f1643j = WidgetRun.RunType.CENTER;
            return;
        }
        if (constraintAnchor5 != null) {
            DependencyNode dependencyNodeH7 = h(constraintAnchor4);
            if (dependencyNodeH7 != null) {
                b(this.f1641h, dependencyNodeH7, this.f1635b.Y[0].f());
                c(this.f1642i, this.f1641h, 1, this.f1638e);
                return;
            }
            return;
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchorArr2[1];
        if (constraintAnchor6.f1540f != null) {
            DependencyNode dependencyNodeH8 = h(constraintAnchor6);
            if (dependencyNodeH8 != null) {
                b(this.f1642i, dependencyNodeH8, -this.f1635b.Y[1].f());
                c(this.f1641h, this.f1642i, -1, this.f1638e);
                return;
            }
            return;
        }
        if ((constraintWidget4 instanceof y.a) || constraintWidget4.M() == null) {
            return;
        }
        b(this.f1641h, this.f1635b.M().f1562e.f1641h, this.f1635b.Z());
        c(this.f1642i, this.f1641h, 1, this.f1638e);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        DependencyNode dependencyNode = this.f1641h;
        if (dependencyNode.f1622j) {
            this.f1635b.r1(dependencyNode.f1619g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void f() {
        this.f1636c = null;
        this.f1641h.c();
        this.f1642i.c();
        this.f1638e.c();
        this.f1640g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    boolean m() {
        return this.f1637d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f1635b.f1598w == 0;
    }

    void r() {
        this.f1640g = false;
        this.f1641h.c();
        this.f1641h.f1622j = false;
        this.f1642i.c();
        this.f1642i.f1622j = false;
        this.f1638e.f1622j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f1635b.v();
    }
}

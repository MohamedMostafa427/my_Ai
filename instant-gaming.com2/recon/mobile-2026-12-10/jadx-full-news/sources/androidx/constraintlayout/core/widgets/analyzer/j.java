package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class j extends WidgetRun {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f1686k = new int[2];

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1687a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f1687a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1687a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1687a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f1646h.f1622e = DependencyNode.Type.LEFT;
        this.f1647i.f1622e = DependencyNode.Type.RIGHT;
        this.f1644f = 0;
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
        int i12 = a.f1687a[this.f1648j.ordinal()];
        if (i12 == 1) {
            p(aVar);
        } else if (i12 == 2) {
            o(aVar);
        } else if (i12 == 3) {
            ConstraintWidget constraintWidget = this.f1640b;
            n(aVar, constraintWidget.Q, constraintWidget.S, 0);
            return;
        }
        if (!this.f1643e.f1627j && this.f1642d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f1640b;
            int i13 = constraintWidget2.f1603w;
            if (i13 == 2) {
                ConstraintWidget constraintWidgetM = constraintWidget2.M();
                if (constraintWidgetM != null) {
                    e eVar = constraintWidgetM.f1567e.f1643e;
                    if (eVar.f1627j) {
                        this.f1643e.d((int) ((eVar.f1624g * this.f1640b.B) + 0.5f));
                    }
                }
            } else if (i13 == 3) {
                int i14 = constraintWidget2.f1605x;
                if (i14 == 0 || i14 == 3) {
                    l lVar = constraintWidget2.f1569f;
                    DependencyNode dependencyNode = lVar.f1646h;
                    DependencyNode dependencyNode2 = lVar.f1647i;
                    boolean z10 = constraintWidget2.Q.f1545f != null;
                    boolean z11 = constraintWidget2.R.f1545f != null;
                    boolean z12 = constraintWidget2.S.f1545f != null;
                    boolean z13 = constraintWidget2.T.f1545f != null;
                    int iY = constraintWidget2.y();
                    if (z10 && z11 && z12 && z13) {
                        float fX3 = this.f1640b.x();
                        if (dependencyNode.f1627j && dependencyNode2.f1627j) {
                            DependencyNode dependencyNode3 = this.f1646h;
                            if (dependencyNode3.f1620c && this.f1647i.f1620c) {
                                q(f1686k, this.f1646h.f1623f + ((DependencyNode) dependencyNode3.f1629l.get(0)).f1624g, ((DependencyNode) this.f1647i.f1629l.get(0)).f1624g - this.f1647i.f1623f, dependencyNode.f1623f + dependencyNode.f1624g, dependencyNode2.f1624g - dependencyNode2.f1623f, fX3, iY);
                                this.f1643e.d(f1686k[0]);
                                this.f1640b.f1569f.f1643e.d(f1686k[1]);
                                return;
                            }
                            return;
                        }
                        DependencyNode dependencyNode4 = this.f1646h;
                        if (dependencyNode4.f1627j) {
                            DependencyNode dependencyNode5 = this.f1647i;
                            if (dependencyNode5.f1627j) {
                                if (!dependencyNode.f1620c || !dependencyNode2.f1620c) {
                                    return;
                                }
                                q(f1686k, dependencyNode4.f1624g + dependencyNode4.f1623f, dependencyNode5.f1624g - dependencyNode5.f1623f, dependencyNode.f1623f + ((DependencyNode) dependencyNode.f1629l.get(0)).f1624g, ((DependencyNode) dependencyNode2.f1629l.get(0)).f1624g - dependencyNode2.f1623f, fX3, iY);
                                this.f1643e.d(f1686k[0]);
                                this.f1640b.f1569f.f1643e.d(f1686k[1]);
                            }
                        }
                        DependencyNode dependencyNode6 = this.f1646h;
                        if (!dependencyNode6.f1620c || !this.f1647i.f1620c || !dependencyNode.f1620c || !dependencyNode2.f1620c) {
                            return;
                        }
                        q(f1686k, this.f1646h.f1623f + ((DependencyNode) dependencyNode6.f1629l.get(0)).f1624g, ((DependencyNode) this.f1647i.f1629l.get(0)).f1624g - this.f1647i.f1623f, dependencyNode.f1623f + ((DependencyNode) dependencyNode.f1629l.get(0)).f1624g, ((DependencyNode) dependencyNode2.f1629l.get(0)).f1624g - dependencyNode2.f1623f, fX3, iY);
                        this.f1643e.d(f1686k[0]);
                        this.f1640b.f1569f.f1643e.d(f1686k[1]);
                    } else if (z10 && z12) {
                        if (!this.f1646h.f1620c || !this.f1647i.f1620c) {
                            return;
                        }
                        float fX4 = this.f1640b.x();
                        int i15 = ((DependencyNode) this.f1646h.f1629l.get(0)).f1624g + this.f1646h.f1623f;
                        int i16 = ((DependencyNode) this.f1647i.f1629l.get(0)).f1624g - this.f1647i.f1623f;
                        if (iY == -1 || iY == 0) {
                            int iG3 = g(i16 - i15, 0);
                            int i17 = (int) ((iG3 * fX4) + 0.5f);
                            int iG4 = g(i17, 1);
                            if (i17 != iG4) {
                                iG3 = (int) ((iG4 / fX4) + 0.5f);
                            }
                            this.f1643e.d(iG3);
                            this.f1640b.f1569f.f1643e.d(iG4);
                        } else if (iY == 1) {
                            int iG5 = g(i16 - i15, 0);
                            int i18 = (int) ((iG5 / fX4) + 0.5f);
                            int iG6 = g(i18, 1);
                            if (i18 != iG6) {
                                iG5 = (int) ((iG6 * fX4) + 0.5f);
                            }
                            this.f1643e.d(iG5);
                            this.f1640b.f1569f.f1643e.d(iG6);
                        }
                    } else if (z11 && z13) {
                        if (!dependencyNode.f1620c || !dependencyNode2.f1620c) {
                            return;
                        }
                        float fX5 = this.f1640b.x();
                        int i19 = ((DependencyNode) dependencyNode.f1629l.get(0)).f1624g + dependencyNode.f1623f;
                        int i20 = ((DependencyNode) dependencyNode2.f1629l.get(0)).f1624g - dependencyNode2.f1623f;
                        if (iY == -1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fX5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fX5) + 0.5f);
                            }
                            this.f1643e.d(iG2);
                            this.f1640b.f1569f.f1643e.d(iG);
                        } else if (iY == 0) {
                            int iG7 = g(i20 - i19, 1);
                            int i21 = (int) ((iG7 * fX5) + 0.5f);
                            int iG8 = g(i21, 0);
                            if (i21 != iG8) {
                                iG7 = (int) ((iG8 / fX5) + 0.5f);
                            }
                            this.f1643e.d(iG8);
                            this.f1640b.f1569f.f1643e.d(iG7);
                        } else if (iY == 1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fX5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fX5) + 0.5f);
                            }
                            this.f1643e.d(iG2);
                            this.f1640b.f1569f.f1643e.d(iG);
                        }
                    }
                } else {
                    int iY2 = constraintWidget2.y();
                    if (iY2 != -1) {
                        if (iY2 == 0) {
                            ConstraintWidget constraintWidget3 = this.f1640b;
                            fX2 = constraintWidget3.f1569f.f1643e.f1624g / constraintWidget3.x();
                            i11 = (int) (fX2 + 0.5f);
                        } else if (iY2 != 1) {
                            i11 = 0;
                        } else {
                            ConstraintWidget constraintWidget4 = this.f1640b;
                            f10 = constraintWidget4.f1569f.f1643e.f1624g;
                            fX = constraintWidget4.x();
                        }
                        this.f1643e.d(i11);
                    } else {
                        ConstraintWidget constraintWidget5 = this.f1640b;
                        f10 = constraintWidget5.f1569f.f1643e.f1624g;
                        fX = constraintWidget5.x();
                    }
                    fX2 = f10 * fX;
                    i11 = (int) (fX2 + 0.5f);
                    this.f1643e.d(i11);
                }
            }
        }
        DependencyNode dependencyNode7 = this.f1646h;
        if (dependencyNode7.f1620c) {
            DependencyNode dependencyNode8 = this.f1647i;
            if (dependencyNode8.f1620c) {
                if (dependencyNode7.f1627j && dependencyNode8.f1627j && this.f1643e.f1627j) {
                    return;
                }
                if (!this.f1643e.f1627j && this.f1642d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget6 = this.f1640b;
                    if (constraintWidget6.f1603w == 0 && !constraintWidget6.k0()) {
                        DependencyNode dependencyNode9 = (DependencyNode) this.f1646h.f1629l.get(0);
                        DependencyNode dependencyNode10 = (DependencyNode) this.f1647i.f1629l.get(0);
                        int i22 = dependencyNode9.f1624g;
                        DependencyNode dependencyNode11 = this.f1646h;
                        int i23 = i22 + dependencyNode11.f1623f;
                        int i24 = dependencyNode10.f1624g + this.f1647i.f1623f;
                        dependencyNode11.d(i23);
                        this.f1647i.d(i24);
                        this.f1643e.d(i24 - i23);
                        return;
                    }
                }
                if (!this.f1643e.f1627j && this.f1642d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f1639a == 1 && this.f1646h.f1629l.size() > 0 && this.f1647i.f1629l.size() > 0) {
                    int iMin = Math.min((((DependencyNode) this.f1647i.f1629l.get(0)).f1624g + this.f1647i.f1623f) - (((DependencyNode) this.f1646h.f1629l.get(0)).f1624g + this.f1646h.f1623f), this.f1643e.f1682m);
                    ConstraintWidget constraintWidget7 = this.f1640b;
                    int i25 = constraintWidget7.A;
                    int iMax = Math.max(constraintWidget7.f1609z, iMin);
                    if (i25 > 0) {
                        iMax = Math.min(i25, iMax);
                    }
                    this.f1643e.d(iMax);
                }
                if (this.f1643e.f1627j) {
                    DependencyNode dependencyNode12 = (DependencyNode) this.f1646h.f1629l.get(0);
                    DependencyNode dependencyNode13 = (DependencyNode) this.f1647i.f1629l.get(0);
                    int i26 = dependencyNode12.f1624g + this.f1646h.f1623f;
                    int i27 = dependencyNode13.f1624g + this.f1647i.f1623f;
                    float fA = this.f1640b.A();
                    if (dependencyNode12 == dependencyNode13) {
                        i26 = dependencyNode12.f1624g;
                        i27 = dependencyNode13.f1624g;
                        fA = 0.5f;
                    }
                    this.f1646h.d((int) (i26 + 0.5f + (((i27 - i26) - this.f1643e.f1624g) * fA)));
                    this.f1647i.d(this.f1646h.f1624g + this.f1643e.f1624g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void d() {
        ConstraintWidget constraintWidgetM;
        ConstraintWidget constraintWidgetM2;
        ConstraintWidget constraintWidget = this.f1640b;
        if (constraintWidget.f1559a) {
            this.f1643e.d(constraintWidget.Y());
        }
        if (this.f1643e.f1627j) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f1642d;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour == dimensionBehaviour2 && (constraintWidgetM = this.f1640b.M()) != null && (constraintWidgetM.C() == ConstraintWidget.DimensionBehaviour.FIXED || constraintWidgetM.C() == dimensionBehaviour2)) {
                b(this.f1646h, constraintWidgetM.f1567e.f1646h, this.f1640b.Q.f());
                b(this.f1647i, constraintWidgetM.f1567e.f1647i, -this.f1640b.S.f());
                return;
            }
        } else {
            ConstraintWidget.DimensionBehaviour dimensionBehaviourC = this.f1640b.C();
            this.f1642d = dimensionBehaviourC;
            if (dimensionBehaviourC != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (dimensionBehaviourC == dimensionBehaviour3 && (constraintWidgetM2 = this.f1640b.M()) != null && (constraintWidgetM2.C() == ConstraintWidget.DimensionBehaviour.FIXED || constraintWidgetM2.C() == dimensionBehaviour3)) {
                    int iY = (constraintWidgetM2.Y() - this.f1640b.Q.f()) - this.f1640b.S.f();
                    b(this.f1646h, constraintWidgetM2.f1567e.f1646h, this.f1640b.Q.f());
                    b(this.f1647i, constraintWidgetM2.f1567e.f1647i, -this.f1640b.S.f());
                    this.f1643e.d(iY);
                    return;
                }
                if (this.f1642d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f1643e.d(this.f1640b.Y());
                }
            }
        }
        e eVar = this.f1643e;
        if (eVar.f1627j) {
            ConstraintWidget constraintWidget2 = this.f1640b;
            if (constraintWidget2.f1559a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.Y;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f1545f;
                if (constraintAnchor2 != null && constraintAnchorArr[1].f1545f != null) {
                    if (constraintWidget2.k0()) {
                        this.f1646h.f1623f = this.f1640b.Y[0].f();
                        this.f1647i.f1623f = -this.f1640b.Y[1].f();
                        return;
                    }
                    DependencyNode dependencyNodeH = h(this.f1640b.Y[0]);
                    if (dependencyNodeH != null) {
                        b(this.f1646h, dependencyNodeH, this.f1640b.Y[0].f());
                    }
                    DependencyNode dependencyNodeH2 = h(this.f1640b.Y[1]);
                    if (dependencyNodeH2 != null) {
                        b(this.f1647i, dependencyNodeH2, -this.f1640b.Y[1].f());
                    }
                    this.f1646h.f1619b = true;
                    this.f1647i.f1619b = true;
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeH3 = h(constraintAnchor);
                    if (dependencyNodeH3 != null) {
                        b(this.f1646h, dependencyNodeH3, this.f1640b.Y[0].f());
                        b(this.f1647i, this.f1646h, this.f1643e.f1624g);
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[1];
                if (constraintAnchor3.f1545f != null) {
                    DependencyNode dependencyNodeH4 = h(constraintAnchor3);
                    if (dependencyNodeH4 != null) {
                        b(this.f1647i, dependencyNodeH4, -this.f1640b.Y[1].f());
                        b(this.f1646h, this.f1647i, -this.f1643e.f1624g);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof y.a) || constraintWidget2.M() == null || this.f1640b.q(ConstraintAnchor.Type.CENTER).f1545f != null) {
                    return;
                }
                b(this.f1646h, this.f1640b.M().f1567e.f1646h, this.f1640b.Z());
                b(this.f1647i, this.f1646h, this.f1643e.f1624g);
                return;
            }
        }
        if (this.f1642d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.f1640b;
            int i10 = constraintWidget3.f1603w;
            if (i10 == 2) {
                ConstraintWidget constraintWidgetM3 = constraintWidget3.M();
                if (constraintWidgetM3 != null) {
                    e eVar2 = constraintWidgetM3.f1569f.f1643e;
                    this.f1643e.f1629l.add(eVar2);
                    eVar2.f1628k.add(this.f1643e);
                    e eVar3 = this.f1643e;
                    eVar3.f1619b = true;
                    eVar3.f1628k.add(this.f1646h);
                    this.f1643e.f1628k.add(this.f1647i);
                }
            } else if (i10 == 3) {
                if (constraintWidget3.f1605x == 3) {
                    this.f1646h.f1618a = this;
                    this.f1647i.f1618a = this;
                    l lVar = constraintWidget3.f1569f;
                    lVar.f1646h.f1618a = this;
                    lVar.f1647i.f1618a = this;
                    eVar.f1618a = this;
                    if (constraintWidget3.m0()) {
                        this.f1643e.f1629l.add(this.f1640b.f1569f.f1643e);
                        this.f1640b.f1569f.f1643e.f1628k.add(this.f1643e);
                        l lVar2 = this.f1640b.f1569f;
                        lVar2.f1643e.f1618a = this;
                        this.f1643e.f1629l.add(lVar2.f1646h);
                        this.f1643e.f1629l.add(this.f1640b.f1569f.f1647i);
                        this.f1640b.f1569f.f1646h.f1628k.add(this.f1643e);
                        this.f1640b.f1569f.f1647i.f1628k.add(this.f1643e);
                    } else if (this.f1640b.k0()) {
                        this.f1640b.f1569f.f1643e.f1629l.add(this.f1643e);
                        this.f1643e.f1628k.add(this.f1640b.f1569f.f1643e);
                    } else {
                        this.f1640b.f1569f.f1643e.f1629l.add(this.f1643e);
                    }
                } else {
                    e eVar4 = constraintWidget3.f1569f.f1643e;
                    eVar.f1629l.add(eVar4);
                    eVar4.f1628k.add(this.f1643e);
                    this.f1640b.f1569f.f1646h.f1628k.add(this.f1643e);
                    this.f1640b.f1569f.f1647i.f1628k.add(this.f1643e);
                    e eVar5 = this.f1643e;
                    eVar5.f1619b = true;
                    eVar5.f1628k.add(this.f1646h);
                    this.f1643e.f1628k.add(this.f1647i);
                    this.f1646h.f1629l.add(this.f1643e);
                    this.f1647i.f1629l.add(this.f1643e);
                }
            }
        }
        ConstraintWidget constraintWidget4 = this.f1640b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget4.Y;
        ConstraintAnchor constraintAnchor4 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor5 = constraintAnchor4.f1545f;
        if (constraintAnchor5 != null && constraintAnchorArr2[1].f1545f != null) {
            if (constraintWidget4.k0()) {
                this.f1646h.f1623f = this.f1640b.Y[0].f();
                this.f1647i.f1623f = -this.f1640b.Y[1].f();
                return;
            }
            DependencyNode dependencyNodeH5 = h(this.f1640b.Y[0]);
            DependencyNode dependencyNodeH6 = h(this.f1640b.Y[1]);
            if (dependencyNodeH5 != null) {
                dependencyNodeH5.b(this);
            }
            if (dependencyNodeH6 != null) {
                dependencyNodeH6.b(this);
            }
            this.f1648j = WidgetRun.RunType.CENTER;
            return;
        }
        if (constraintAnchor5 != null) {
            DependencyNode dependencyNodeH7 = h(constraintAnchor4);
            if (dependencyNodeH7 != null) {
                b(this.f1646h, dependencyNodeH7, this.f1640b.Y[0].f());
                c(this.f1647i, this.f1646h, 1, this.f1643e);
                return;
            }
            return;
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchorArr2[1];
        if (constraintAnchor6.f1545f != null) {
            DependencyNode dependencyNodeH8 = h(constraintAnchor6);
            if (dependencyNodeH8 != null) {
                b(this.f1647i, dependencyNodeH8, -this.f1640b.Y[1].f());
                c(this.f1646h, this.f1647i, -1, this.f1643e);
                return;
            }
            return;
        }
        if ((constraintWidget4 instanceof y.a) || constraintWidget4.M() == null) {
            return;
        }
        b(this.f1646h, this.f1640b.M().f1567e.f1646h, this.f1640b.Z());
        c(this.f1647i, this.f1646h, 1, this.f1643e);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        DependencyNode dependencyNode = this.f1646h;
        if (dependencyNode.f1627j) {
            this.f1640b.r1(dependencyNode.f1624g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void f() {
        this.f1641c = null;
        this.f1646h.c();
        this.f1647i.c();
        this.f1643e.c();
        this.f1645g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    boolean m() {
        return this.f1642d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f1640b.f1603w == 0;
    }

    void r() {
        this.f1645g = false;
        this.f1646h.c();
        this.f1646h.f1627j = false;
        this.f1647i.c();
        this.f1647i.f1627j = false;
        this.f1643e.f1627j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f1640b.v();
    }
}

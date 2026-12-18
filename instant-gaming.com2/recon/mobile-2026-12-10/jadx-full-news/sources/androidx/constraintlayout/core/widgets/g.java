package androidx.constraintlayout.core.widgets;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean[] f1785a = new boolean[3];

    static void a(d dVar, androidx.constraintlayout.core.d dVar2, ConstraintWidget constraintWidget) {
        constraintWidget.f1597t = -1;
        constraintWidget.f1599u = -1;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dVar.f1562b0[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour != dimensionBehaviour2 && constraintWidget.f1562b0[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i10 = constraintWidget.Q.f1546g;
            int iY = dVar.Y() - constraintWidget.S.f1546g;
            ConstraintAnchor constraintAnchor = constraintWidget.Q;
            constraintAnchor.f1548i = dVar2.q(constraintAnchor);
            ConstraintAnchor constraintAnchor2 = constraintWidget.S;
            constraintAnchor2.f1548i = dVar2.q(constraintAnchor2);
            dVar2.f(constraintWidget.Q.f1548i, i10);
            dVar2.f(constraintWidget.S.f1548i, iY);
            constraintWidget.f1597t = 2;
            constraintWidget.T0(i10, iY);
        }
        if (dVar.f1562b0[1] == dimensionBehaviour2 || constraintWidget.f1562b0[1] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            return;
        }
        int i11 = constraintWidget.R.f1546g;
        int iZ = dVar.z() - constraintWidget.T.f1546g;
        ConstraintAnchor constraintAnchor3 = constraintWidget.R;
        constraintAnchor3.f1548i = dVar2.q(constraintAnchor3);
        ConstraintAnchor constraintAnchor4 = constraintWidget.T;
        constraintAnchor4.f1548i = dVar2.q(constraintAnchor4);
        dVar2.f(constraintWidget.R.f1548i, i11);
        dVar2.f(constraintWidget.T.f1548i, iZ);
        if (constraintWidget.f1586n0 > 0 || constraintWidget.X() == 8) {
            ConstraintAnchor constraintAnchor5 = constraintWidget.U;
            constraintAnchor5.f1548i = dVar2.q(constraintAnchor5);
            dVar2.f(constraintWidget.U.f1548i, constraintWidget.f1586n0 + i11);
        }
        constraintWidget.f1599u = 2;
        constraintWidget.k1(i11, iZ);
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}

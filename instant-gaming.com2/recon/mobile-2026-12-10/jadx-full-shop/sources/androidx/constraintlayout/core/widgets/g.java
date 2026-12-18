package androidx.constraintlayout.core.widgets;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean[] f1780a = new boolean[3];

    static void a(d dVar, androidx.constraintlayout.core.d dVar2, ConstraintWidget constraintWidget) {
        constraintWidget.f1592t = -1;
        constraintWidget.f1594u = -1;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dVar.f1557b0[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour != dimensionBehaviour2 && constraintWidget.f1557b0[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i10 = constraintWidget.Q.f1541g;
            int iY = dVar.Y() - constraintWidget.S.f1541g;
            ConstraintAnchor constraintAnchor = constraintWidget.Q;
            constraintAnchor.f1543i = dVar2.q(constraintAnchor);
            ConstraintAnchor constraintAnchor2 = constraintWidget.S;
            constraintAnchor2.f1543i = dVar2.q(constraintAnchor2);
            dVar2.f(constraintWidget.Q.f1543i, i10);
            dVar2.f(constraintWidget.S.f1543i, iY);
            constraintWidget.f1592t = 2;
            constraintWidget.T0(i10, iY);
        }
        if (dVar.f1557b0[1] == dimensionBehaviour2 || constraintWidget.f1557b0[1] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            return;
        }
        int i11 = constraintWidget.R.f1541g;
        int iZ = dVar.z() - constraintWidget.T.f1541g;
        ConstraintAnchor constraintAnchor3 = constraintWidget.R;
        constraintAnchor3.f1543i = dVar2.q(constraintAnchor3);
        ConstraintAnchor constraintAnchor4 = constraintWidget.T;
        constraintAnchor4.f1543i = dVar2.q(constraintAnchor4);
        dVar2.f(constraintWidget.R.f1543i, i11);
        dVar2.f(constraintWidget.T.f1543i, iZ);
        if (constraintWidget.f1581n0 > 0 || constraintWidget.X() == 8) {
            ConstraintAnchor constraintAnchor5 = constraintWidget.U;
            constraintAnchor5.f1543i = dVar2.q(constraintAnchor5);
            dVar2.f(constraintWidget.U.f1543i, constraintWidget.f1581n0 + i11);
        }
        constraintWidget.f1594u = 2;
        constraintWidget.k1(i11, iZ);
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}

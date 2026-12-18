package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintAnchor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintWidget f1543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Type f1544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ConstraintAnchor f1545f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    SolverVariable f1548i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet f1540a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1546g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f1547h = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f1543d = constraintWidget;
        this.f1544e = type;
    }

    public boolean a(ConstraintAnchor constraintAnchor, int i10) {
        return b(constraintAnchor, i10, RecyclerView.UNDEFINED_DURATION, false);
    }

    public boolean b(ConstraintAnchor constraintAnchor, int i10, int i11, boolean z10) {
        if (constraintAnchor == null) {
            q();
            return true;
        }
        if (!z10 && !p(constraintAnchor)) {
            return false;
        }
        this.f1545f = constraintAnchor;
        if (constraintAnchor.f1540a == null) {
            constraintAnchor.f1540a = new HashSet();
        }
        HashSet hashSet = this.f1545f.f1540a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f1546g = i10;
        this.f1547h = i11;
        return true;
    }

    public void c(int i10, ArrayList arrayList, z.b bVar) {
        HashSet hashSet = this.f1540a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                androidx.constraintlayout.core.widgets.analyzer.g.a(((ConstraintAnchor) it.next()).f1543d, i10, arrayList, bVar);
            }
        }
    }

    public HashSet d() {
        return this.f1540a;
    }

    public int e() {
        if (this.f1542c) {
            return this.f1541b;
        }
        return 0;
    }

    public int f() {
        ConstraintAnchor constraintAnchor;
        if (this.f1543d.X() == 8) {
            return 0;
        }
        return (this.f1547h == Integer.MIN_VALUE || (constraintAnchor = this.f1545f) == null || constraintAnchor.f1543d.X() != 8) ? this.f1546g : this.f1547h;
    }

    public final ConstraintAnchor g() {
        switch (this.f1544e) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
                return this.f1543d.S;
            case TOP:
                return this.f1543d.T;
            case RIGHT:
                return this.f1543d.Q;
            case BOTTOM:
                return this.f1543d.R;
            default:
                throw new AssertionError(this.f1544e.name());
        }
    }

    public ConstraintWidget h() {
        return this.f1543d;
    }

    public SolverVariable i() {
        return this.f1548i;
    }

    public ConstraintAnchor j() {
        return this.f1545f;
    }

    public Type k() {
        return this.f1544e;
    }

    public boolean l() {
        HashSet hashSet = this.f1540a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((ConstraintAnchor) it.next()).g().o()) {
                return true;
            }
        }
        return false;
    }

    public boolean m() {
        HashSet hashSet = this.f1540a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean n() {
        return this.f1542c;
    }

    public boolean o() {
        return this.f1545f != null;
    }

    public boolean p(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type typeK = constraintAnchor.k();
        Type type = this.f1544e;
        if (typeK == type) {
            return type != Type.BASELINE || (constraintAnchor.h().b0() && h().b0());
        }
        switch (type) {
            case NONE:
            case CENTER_X:
            case CENTER_Y:
                return false;
            case LEFT:
            case RIGHT:
                boolean z10 = typeK == Type.LEFT || typeK == Type.RIGHT;
                if (constraintAnchor.h() instanceof f) {
                    return z10 || typeK == Type.CENTER_X;
                }
                return z10;
            case TOP:
            case BOTTOM:
                boolean z11 = typeK == Type.TOP || typeK == Type.BOTTOM;
                if (constraintAnchor.h() instanceof f) {
                    return z11 || typeK == Type.CENTER_Y;
                }
                return z11;
            case BASELINE:
                return (typeK == Type.LEFT || typeK == Type.RIGHT) ? false : true;
            case CENTER:
                return (typeK == Type.BASELINE || typeK == Type.CENTER_X || typeK == Type.CENTER_Y) ? false : true;
            default:
                throw new AssertionError(this.f1544e.name());
        }
    }

    public void q() {
        HashSet hashSet;
        ConstraintAnchor constraintAnchor = this.f1545f;
        if (constraintAnchor != null && (hashSet = constraintAnchor.f1540a) != null) {
            hashSet.remove(this);
            if (this.f1545f.f1540a.size() == 0) {
                this.f1545f.f1540a = null;
            }
        }
        this.f1540a = null;
        this.f1545f = null;
        this.f1546g = 0;
        this.f1547h = RecyclerView.UNDEFINED_DURATION;
        this.f1542c = false;
        this.f1541b = 0;
    }

    public void r() {
        this.f1542c = false;
        this.f1541b = 0;
    }

    public void s(androidx.constraintlayout.core.c cVar) {
        SolverVariable solverVariable = this.f1548i;
        if (solverVariable == null) {
            this.f1548i = new SolverVariable(SolverVariable.Type.UNRESTRICTED, null);
        } else {
            solverVariable.g();
        }
    }

    public void t(int i10) {
        this.f1541b = i10;
        this.f1542c = true;
    }

    public String toString() {
        return this.f1543d.v() + ":" + this.f1544e.toString();
    }

    public void u(int i10) {
        if (o()) {
            this.f1547h = i10;
        }
    }
}

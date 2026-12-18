package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintAnchor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintWidget f1538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Type f1539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ConstraintAnchor f1540f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    SolverVariable f1543i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet f1535a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1541g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f1542h = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f1538d = constraintWidget;
        this.f1539e = type;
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
        this.f1540f = constraintAnchor;
        if (constraintAnchor.f1535a == null) {
            constraintAnchor.f1535a = new HashSet();
        }
        HashSet hashSet = this.f1540f.f1535a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f1541g = i10;
        this.f1542h = i11;
        return true;
    }

    public void c(int i10, ArrayList arrayList, z.b bVar) {
        HashSet hashSet = this.f1535a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                androidx.constraintlayout.core.widgets.analyzer.g.a(((ConstraintAnchor) it.next()).f1538d, i10, arrayList, bVar);
            }
        }
    }

    public HashSet d() {
        return this.f1535a;
    }

    public int e() {
        if (this.f1537c) {
            return this.f1536b;
        }
        return 0;
    }

    public int f() {
        ConstraintAnchor constraintAnchor;
        if (this.f1538d.X() == 8) {
            return 0;
        }
        return (this.f1542h == Integer.MIN_VALUE || (constraintAnchor = this.f1540f) == null || constraintAnchor.f1538d.X() != 8) ? this.f1541g : this.f1542h;
    }

    public final ConstraintAnchor g() {
        switch (this.f1539e) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
                return this.f1538d.S;
            case TOP:
                return this.f1538d.T;
            case RIGHT:
                return this.f1538d.Q;
            case BOTTOM:
                return this.f1538d.R;
            default:
                throw new AssertionError(this.f1539e.name());
        }
    }

    public ConstraintWidget h() {
        return this.f1538d;
    }

    public SolverVariable i() {
        return this.f1543i;
    }

    public ConstraintAnchor j() {
        return this.f1540f;
    }

    public Type k() {
        return this.f1539e;
    }

    public boolean l() {
        HashSet hashSet = this.f1535a;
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
        HashSet hashSet = this.f1535a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean n() {
        return this.f1537c;
    }

    public boolean o() {
        return this.f1540f != null;
    }

    public boolean p(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type typeK = constraintAnchor.k();
        Type type = this.f1539e;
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
                throw new AssertionError(this.f1539e.name());
        }
    }

    public void q() {
        HashSet hashSet;
        ConstraintAnchor constraintAnchor = this.f1540f;
        if (constraintAnchor != null && (hashSet = constraintAnchor.f1535a) != null) {
            hashSet.remove(this);
            if (this.f1540f.f1535a.size() == 0) {
                this.f1540f.f1535a = null;
            }
        }
        this.f1535a = null;
        this.f1540f = null;
        this.f1541g = 0;
        this.f1542h = RecyclerView.UNDEFINED_DURATION;
        this.f1537c = false;
        this.f1536b = 0;
    }

    public void r() {
        this.f1537c = false;
        this.f1536b = 0;
    }

    public void s(androidx.constraintlayout.core.c cVar) {
        SolverVariable solverVariable = this.f1543i;
        if (solverVariable == null) {
            this.f1543i = new SolverVariable(SolverVariable.Type.UNRESTRICTED, null);
        } else {
            solverVariable.g();
        }
    }

    public void t(int i10) {
        this.f1536b = i10;
        this.f1537c = true;
    }

    public String toString() {
        return this.f1538d.v() + ":" + this.f1539e.toString();
    }

    public void u(int i10) {
        if (o()) {
            this.f1542h = i10;
        }
    }
}

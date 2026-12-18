package androidx.constraintlayout.core;

import com.google.firebase.crashlytics.internal.common.IdManager;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f1478e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SolverVariable f1474a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f1475b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f1476c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList f1477d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f1479f = false;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        int a();

        boolean b(SolverVariable solverVariable);

        float c(b bVar, boolean z10);

        void clear();

        void d(SolverVariable solverVariable, float f10);

        SolverVariable e(int i10);

        void f(SolverVariable solverVariable, float f10, boolean z10);

        void g();

        float h(int i10);

        float i(SolverVariable solverVariable, boolean z10);

        float j(SolverVariable solverVariable);

        void k(float f10);
    }

    public b() {
    }

    private boolean u(SolverVariable solverVariable, d dVar) {
        return solverVariable.f1451q <= 1;
    }

    private SolverVariable w(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int iA = this.f1478e.a();
        SolverVariable solverVariable2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < iA; i10++) {
            float fH = this.f1478e.h(i10);
            if (fH < 0.0f) {
                SolverVariable solverVariableE = this.f1478e.e(i10);
                if ((zArr == null || !zArr[solverVariableE.f1441e]) && solverVariableE != solverVariable && (((type = solverVariableE.f1448n) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && fH < f10)) {
                    f10 = fH;
                    solverVariable2 = solverVariableE;
                }
            }
        }
        return solverVariable2;
    }

    public void A(d dVar, SolverVariable solverVariable, boolean z10) {
        if (solverVariable == null || !solverVariable.f1445k) {
            return;
        }
        this.f1475b += solverVariable.f1444j * this.f1478e.j(solverVariable);
        this.f1478e.i(solverVariable, z10);
        if (z10) {
            solverVariable.d(this);
        }
        if (d.f1486u && this.f1478e.a() == 0) {
            this.f1479f = true;
            dVar.f1492b = true;
        }
    }

    public void B(d dVar, b bVar, boolean z10) {
        this.f1475b += bVar.f1475b * this.f1478e.c(bVar, z10);
        if (z10) {
            bVar.f1474a.d(this);
        }
        if (d.f1486u && this.f1474a != null && this.f1478e.a() == 0) {
            this.f1479f = true;
            dVar.f1492b = true;
        }
    }

    public void C(d dVar, SolverVariable solverVariable, boolean z10) {
        if (solverVariable == null || !solverVariable.f1452r) {
            return;
        }
        float fJ = this.f1478e.j(solverVariable);
        this.f1475b += solverVariable.f1454t * fJ;
        this.f1478e.i(solverVariable, z10);
        if (z10) {
            solverVariable.d(this);
        }
        this.f1478e.f(dVar.f1505o.f1483d[solverVariable.f1453s], fJ, z10);
        if (d.f1486u && this.f1478e.a() == 0) {
            this.f1479f = true;
            dVar.f1492b = true;
        }
    }

    public void D(d dVar) {
        if (dVar.f1498h.length == 0) {
            return;
        }
        boolean z10 = false;
        while (!z10) {
            int iA = this.f1478e.a();
            for (int i10 = 0; i10 < iA; i10++) {
                SolverVariable solverVariableE = this.f1478e.e(i10);
                if (solverVariableE.f1442h != -1 || solverVariableE.f1445k || solverVariableE.f1452r) {
                    this.f1477d.add(solverVariableE);
                }
            }
            int size = this.f1477d.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    SolverVariable solverVariable = (SolverVariable) this.f1477d.get(i11);
                    if (solverVariable.f1445k) {
                        A(dVar, solverVariable, true);
                    } else if (solverVariable.f1452r) {
                        C(dVar, solverVariable, true);
                    } else {
                        B(dVar, dVar.f1498h[solverVariable.f1442h], true);
                    }
                }
                this.f1477d.clear();
            } else {
                z10 = true;
            }
        }
        if (d.f1486u && this.f1474a != null && this.f1478e.a() == 0) {
            this.f1479f = true;
            dVar.f1492b = true;
        }
    }

    @Override // androidx.constraintlayout.core.d.a
    public void a(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f1474a = null;
            this.f1478e.clear();
            for (int i10 = 0; i10 < bVar.f1478e.a(); i10++) {
                this.f1478e.f(bVar.f1478e.e(i10), bVar.f1478e.h(i10), true);
            }
        }
    }

    @Override // androidx.constraintlayout.core.d.a
    public SolverVariable b(d dVar, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // androidx.constraintlayout.core.d.a
    public void c(SolverVariable solverVariable) {
        int i10 = solverVariable.f1443i;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f1478e.d(solverVariable, f10);
    }

    @Override // androidx.constraintlayout.core.d.a
    public void clear() {
        this.f1478e.clear();
        this.f1474a = null;
        this.f1475b = 0.0f;
    }

    public b d(d dVar, int i10) {
        this.f1478e.d(dVar.o(i10, "ep"), 1.0f);
        this.f1478e.d(dVar.o(i10, "em"), -1.0f);
        return this;
    }

    b e(SolverVariable solverVariable, int i10) {
        this.f1478e.d(solverVariable, i10);
        return this;
    }

    boolean f(d dVar) {
        boolean z10;
        SolverVariable solverVariableG = g(dVar);
        if (solverVariableG == null) {
            z10 = true;
        } else {
            x(solverVariableG);
            z10 = false;
        }
        if (this.f1478e.a() == 0) {
            this.f1479f = true;
        }
        return z10;
    }

    SolverVariable g(d dVar) {
        int iA = this.f1478e.a();
        SolverVariable solverVariable = null;
        float f10 = 0.0f;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        SolverVariable solverVariable2 = null;
        for (int i10 = 0; i10 < iA; i10++) {
            float fH = this.f1478e.h(i10);
            SolverVariable solverVariableE = this.f1478e.e(i10);
            if (solverVariableE.f1448n == SolverVariable.Type.UNRESTRICTED) {
                if (solverVariable == null || f10 > fH) {
                    boolean zU = u(solverVariableE, dVar);
                    z10 = zU;
                    f10 = fH;
                    solverVariable = solverVariableE;
                } else if (!z10 && u(solverVariableE, dVar)) {
                    f10 = fH;
                    solverVariable = solverVariableE;
                    z10 = true;
                }
            } else if (solverVariable == null && fH < 0.0f) {
                if (solverVariable2 == null || f11 > fH) {
                    boolean zU2 = u(solverVariableE, dVar);
                    z11 = zU2;
                    f11 = fH;
                    solverVariable2 = solverVariableE;
                } else if (!z11 && u(solverVariableE, dVar)) {
                    f11 = fH;
                    solverVariable2 = solverVariableE;
                    z11 = true;
                }
            }
        }
        return solverVariable != null ? solverVariable : solverVariable2;
    }

    @Override // androidx.constraintlayout.core.d.a
    public SolverVariable getKey() {
        return this.f1474a;
    }

    b h(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, float f10, SolverVariable solverVariable3, SolverVariable solverVariable4, int i11) {
        if (solverVariable2 == solverVariable3) {
            this.f1478e.d(solverVariable, 1.0f);
            this.f1478e.d(solverVariable4, 1.0f);
            this.f1478e.d(solverVariable2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f1478e.d(solverVariable, 1.0f);
            this.f1478e.d(solverVariable2, -1.0f);
            this.f1478e.d(solverVariable3, -1.0f);
            this.f1478e.d(solverVariable4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                this.f1475b = (-i10) + i11;
                return this;
            }
        } else {
            if (f10 <= 0.0f) {
                this.f1478e.d(solverVariable, -1.0f);
                this.f1478e.d(solverVariable2, 1.0f);
                this.f1475b = i10;
                return this;
            }
            if (f10 >= 1.0f) {
                this.f1478e.d(solverVariable4, -1.0f);
                this.f1478e.d(solverVariable3, 1.0f);
                this.f1475b = -i11;
                return this;
            }
            float f11 = 1.0f - f10;
            this.f1478e.d(solverVariable, f11 * 1.0f);
            this.f1478e.d(solverVariable2, f11 * (-1.0f));
            this.f1478e.d(solverVariable3, (-1.0f) * f10);
            this.f1478e.d(solverVariable4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                this.f1475b = ((-i10) * f11) + (i11 * f10);
                return this;
            }
        }
        return this;
    }

    b i(SolverVariable solverVariable, int i10) {
        this.f1474a = solverVariable;
        float f10 = i10;
        solverVariable.f1444j = f10;
        this.f1475b = f10;
        this.f1479f = true;
        return this;
    }

    @Override // androidx.constraintlayout.core.d.a
    public boolean isEmpty() {
        return this.f1474a == null && this.f1475b == 0.0f && this.f1478e.a() == 0;
    }

    b j(SolverVariable solverVariable, SolverVariable solverVariable2, float f10) {
        this.f1478e.d(solverVariable, -1.0f);
        this.f1478e.d(solverVariable2, f10);
        return this;
    }

    public b k(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f10) {
        this.f1478e.d(solverVariable, -1.0f);
        this.f1478e.d(solverVariable2, 1.0f);
        this.f1478e.d(solverVariable3, f10);
        this.f1478e.d(solverVariable4, -f10);
        return this;
    }

    public b l(float f10, float f11, float f12, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f1475b = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.f1478e.d(solverVariable, 1.0f);
            this.f1478e.d(solverVariable2, -1.0f);
            this.f1478e.d(solverVariable4, 1.0f);
            this.f1478e.d(solverVariable3, -1.0f);
            return this;
        }
        if (f10 == 0.0f) {
            this.f1478e.d(solverVariable, 1.0f);
            this.f1478e.d(solverVariable2, -1.0f);
            return this;
        }
        if (f12 == 0.0f) {
            this.f1478e.d(solverVariable3, 1.0f);
            this.f1478e.d(solverVariable4, -1.0f);
            return this;
        }
        float f13 = (f10 / f11) / (f12 / f11);
        this.f1478e.d(solverVariable, 1.0f);
        this.f1478e.d(solverVariable2, -1.0f);
        this.f1478e.d(solverVariable4, f13);
        this.f1478e.d(solverVariable3, -f13);
        return this;
    }

    public b m(SolverVariable solverVariable, int i10) {
        if (i10 < 0) {
            this.f1475b = i10 * (-1);
            this.f1478e.d(solverVariable, 1.0f);
            return this;
        }
        this.f1475b = i10;
        this.f1478e.d(solverVariable, -1.0f);
        return this;
    }

    public b n(SolverVariable solverVariable, SolverVariable solverVariable2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f1475b = i10;
        }
        if (z10) {
            this.f1478e.d(solverVariable, 1.0f);
            this.f1478e.d(solverVariable2, -1.0f);
            return this;
        }
        this.f1478e.d(solverVariable, -1.0f);
        this.f1478e.d(solverVariable2, 1.0f);
        return this;
    }

    public b o(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f1475b = i10;
        }
        if (z10) {
            this.f1478e.d(solverVariable, 1.0f);
            this.f1478e.d(solverVariable2, -1.0f);
            this.f1478e.d(solverVariable3, -1.0f);
            return this;
        }
        this.f1478e.d(solverVariable, -1.0f);
        this.f1478e.d(solverVariable2, 1.0f);
        this.f1478e.d(solverVariable3, 1.0f);
        return this;
    }

    public b p(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f1475b = i10;
        }
        if (z10) {
            this.f1478e.d(solverVariable, 1.0f);
            this.f1478e.d(solverVariable2, -1.0f);
            this.f1478e.d(solverVariable3, 1.0f);
            return this;
        }
        this.f1478e.d(solverVariable, -1.0f);
        this.f1478e.d(solverVariable2, 1.0f);
        this.f1478e.d(solverVariable3, -1.0f);
        return this;
    }

    public b q(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f10) {
        this.f1478e.d(solverVariable3, 0.5f);
        this.f1478e.d(solverVariable4, 0.5f);
        this.f1478e.d(solverVariable, -0.5f);
        this.f1478e.d(solverVariable2, -0.5f);
        this.f1475b = -f10;
        return this;
    }

    void r() {
        float f10 = this.f1475b;
        if (f10 < 0.0f) {
            this.f1475b = f10 * (-1.0f);
            this.f1478e.g();
        }
    }

    boolean s() {
        SolverVariable solverVariable = this.f1474a;
        if (solverVariable != null) {
            return solverVariable.f1448n == SolverVariable.Type.UNRESTRICTED || this.f1475b >= 0.0f;
        }
        return false;
    }

    boolean t(SolverVariable solverVariable) {
        return this.f1478e.b(solverVariable);
    }

    public String toString() {
        return z();
    }

    public SolverVariable v(SolverVariable solverVariable) {
        return w(null, solverVariable);
    }

    void x(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f1474a;
        if (solverVariable2 != null) {
            this.f1478e.d(solverVariable2, -1.0f);
            this.f1474a.f1442h = -1;
            this.f1474a = null;
        }
        float fI = this.f1478e.i(solverVariable, true) * (-1.0f);
        this.f1474a = solverVariable;
        if (fI == 1.0f) {
            return;
        }
        this.f1475b /= fI;
        this.f1478e.k(fI);
    }

    public void y() {
        this.f1474a = null;
        this.f1478e.clear();
        this.f1475b = 0.0f;
        this.f1479f = false;
    }

    String z() {
        boolean z10;
        String str = (this.f1474a == null ? "0" : "" + this.f1474a) + " = ";
        if (this.f1475b != 0.0f) {
            str = str + this.f1475b;
            z10 = true;
        } else {
            z10 = false;
        }
        int iA = this.f1478e.a();
        for (int i10 = 0; i10 < iA; i10++) {
            SolverVariable solverVariableE = this.f1478e.e(i10);
            if (solverVariableE != null) {
                float fH = this.f1478e.h(i10);
                if (fH != 0.0f) {
                    String string = solverVariableE.toString();
                    if (z10) {
                        if (fH > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fH *= -1.0f;
                        }
                    } else if (fH < 0.0f) {
                        str = str + "- ";
                        fH *= -1.0f;
                    }
                    str = fH == 1.0f ? str + string : str + fH + " " + string;
                    z10 = true;
                }
            }
        }
        if (z10) {
            return str;
        }
        return str + IdManager.DEFAULT_VERSION_NAME;
    }

    public b(c cVar) {
        this.f1478e = new androidx.constraintlayout.core.a(this, cVar);
    }
}

package androidx.constraintlayout.core;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class h implements b.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static float f1521n = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1522a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1523b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1524c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f1525d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f1526e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f1527f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float[] f1528g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f1529h = new int[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f1530i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f1531j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f1532k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f1533l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final c f1534m;

    h(b bVar, c cVar) {
        this.f1533l = bVar;
        this.f1534m = cVar;
        clear();
    }

    private void l(SolverVariable solverVariable, int i10) {
        int[] iArr;
        int i11 = solverVariable.f1441e % this.f1524c;
        int[] iArr2 = this.f1525d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f1526e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f1526e[i10] = -1;
    }

    private void m(int i10, SolverVariable solverVariable, float f10) {
        this.f1527f[i10] = solverVariable.f1441e;
        this.f1528g[i10] = f10;
        this.f1529h[i10] = -1;
        this.f1530i[i10] = -1;
        solverVariable.a(this.f1533l);
        solverVariable.f1451q++;
        this.f1531j++;
    }

    private int n() {
        for (int i10 = 0; i10 < this.f1523b; i10++) {
            if (this.f1527f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    private void o() {
        int i10 = this.f1523b * 2;
        this.f1527f = Arrays.copyOf(this.f1527f, i10);
        this.f1528g = Arrays.copyOf(this.f1528g, i10);
        this.f1529h = Arrays.copyOf(this.f1529h, i10);
        this.f1530i = Arrays.copyOf(this.f1530i, i10);
        this.f1526e = Arrays.copyOf(this.f1526e, i10);
        for (int i11 = this.f1523b; i11 < i10; i11++) {
            this.f1527f[i11] = -1;
            this.f1526e[i11] = -1;
        }
        this.f1523b = i10;
    }

    private void q(int i10, SolverVariable solverVariable, float f10) {
        int iN = n();
        m(iN, solverVariable, f10);
        if (i10 != -1) {
            this.f1529h[iN] = i10;
            int[] iArr = this.f1530i;
            iArr[iN] = iArr[i10];
            iArr[i10] = iN;
        } else {
            this.f1529h[iN] = -1;
            if (this.f1531j > 0) {
                this.f1530i[iN] = this.f1532k;
                this.f1532k = iN;
            } else {
                this.f1530i[iN] = -1;
            }
        }
        int i11 = this.f1530i[iN];
        if (i11 != -1) {
            this.f1529h[i11] = iN;
        }
        l(solverVariable, iN);
    }

    private void r(SolverVariable solverVariable) {
        int[] iArr;
        int i10;
        int i11 = solverVariable.f1441e;
        int i12 = i11 % this.f1524c;
        int[] iArr2 = this.f1525d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f1527f[i13] == i11) {
            int[] iArr3 = this.f1526e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f1526e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f1527f[i10] == i11) {
                break;
            } else {
                i13 = i10;
            }
        }
        if (i10 == -1 || this.f1527f[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int a() {
        return this.f1531j;
    }

    @Override // androidx.constraintlayout.core.b.a
    public boolean b(SolverVariable solverVariable) {
        return p(solverVariable) != -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float c(b bVar, boolean z10) {
        float fJ = j(bVar.f1474a);
        i(bVar.f1474a, z10);
        h hVar = (h) bVar.f1478e;
        int iA = hVar.a();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iA) {
            int i12 = hVar.f1527f[i11];
            if (i12 != -1) {
                f(this.f1534m.f1483d[i12], hVar.f1528g[i11] * fJ, z10);
                i10++;
            }
            i11++;
        }
        return fJ;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void clear() {
        int i10 = this.f1531j;
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable solverVariableE = e(i11);
            if (solverVariableE != null) {
                solverVariableE.d(this.f1533l);
            }
        }
        for (int i12 = 0; i12 < this.f1523b; i12++) {
            this.f1527f[i12] = -1;
            this.f1526e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f1524c; i13++) {
            this.f1525d[i13] = -1;
        }
        this.f1531j = 0;
        this.f1532k = -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void d(SolverVariable solverVariable, float f10) {
        float f11 = f1521n;
        if (f10 > (-f11) && f10 < f11) {
            i(solverVariable, true);
            return;
        }
        if (this.f1531j == 0) {
            m(0, solverVariable, f10);
            l(solverVariable, 0);
            this.f1532k = 0;
            return;
        }
        int iP = p(solverVariable);
        if (iP != -1) {
            this.f1528g[iP] = f10;
            return;
        }
        if (this.f1531j + 1 >= this.f1523b) {
            o();
        }
        int i10 = this.f1531j;
        int i11 = this.f1532k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f1527f[i11];
            int i15 = solverVariable.f1441e;
            if (i14 == i15) {
                this.f1528g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f1530i[i11];
            if (i11 == -1) {
                break;
            }
        }
        q(i12, solverVariable, f10);
    }

    @Override // androidx.constraintlayout.core.b.a
    public SolverVariable e(int i10) {
        int i11 = this.f1531j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f1532k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f1534m.f1483d[this.f1527f[i12]];
            }
            i12 = this.f1530i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void f(SolverVariable solverVariable, float f10, boolean z10) {
        float f11 = f1521n;
        if (f10 <= (-f11) || f10 >= f11) {
            int iP = p(solverVariable);
            if (iP == -1) {
                d(solverVariable, f10);
                return;
            }
            float[] fArr = this.f1528g;
            float f12 = fArr[iP] + f10;
            fArr[iP] = f12;
            float f13 = f1521n;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[iP] = 0.0f;
            i(solverVariable, z10);
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public void g() {
        int i10 = this.f1531j;
        int i11 = this.f1532k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f1528g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f1530i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public float h(int i10) {
        int i11 = this.f1531j;
        int i12 = this.f1532k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f1528g[i12];
            }
            i12 = this.f1530i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float i(SolverVariable solverVariable, boolean z10) {
        int iP = p(solverVariable);
        if (iP == -1) {
            return 0.0f;
        }
        r(solverVariable);
        float f10 = this.f1528g[iP];
        if (this.f1532k == iP) {
            this.f1532k = this.f1530i[iP];
        }
        this.f1527f[iP] = -1;
        int[] iArr = this.f1529h;
        int i10 = iArr[iP];
        if (i10 != -1) {
            int[] iArr2 = this.f1530i;
            iArr2[i10] = iArr2[iP];
        }
        int i11 = this.f1530i[iP];
        if (i11 != -1) {
            iArr[i11] = iArr[iP];
        }
        this.f1531j--;
        solverVariable.f1451q--;
        if (z10) {
            solverVariable.d(this.f1533l);
        }
        return f10;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float j(SolverVariable solverVariable) {
        int iP = p(solverVariable);
        if (iP != -1) {
            return this.f1528g[iP];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void k(float f10) {
        int i10 = this.f1531j;
        int i11 = this.f1532k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f1528g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f1530i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    public int p(SolverVariable solverVariable) {
        if (this.f1531j != 0 && solverVariable != null) {
            int i10 = solverVariable.f1441e;
            int i11 = this.f1525d[i10 % this.f1524c];
            if (i11 == -1) {
                return -1;
            }
            if (this.f1527f[i11] == i10) {
                return i11;
            }
            do {
                i11 = this.f1526e[i11];
                if (i11 == -1) {
                    break;
                }
            } while (this.f1527f[i11] != i10);
            if (i11 != -1 && this.f1527f[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i10 = this.f1531j;
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable solverVariableE = e(i11);
            if (solverVariableE != null) {
                String str2 = str + solverVariableE + " = " + h(i11) + " ";
                int iP = p(solverVariableE);
                String str3 = str2 + "[p: ";
                String str4 = (this.f1529h[iP] != -1 ? str3 + this.f1534m.f1483d[this.f1527f[this.f1529h[iP]]] : str3 + DevicePublicKeyStringDef.NONE) + ", n: ";
                str = (this.f1530i[iP] != -1 ? str4 + this.f1534m.f1483d[this.f1527f[this.f1530i[iP]]] : str4 + DevicePublicKeyStringDef.NONE) + "]";
            }
        }
        return str + " }";
    }
}

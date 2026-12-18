package androidx.constraintlayout.core;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class h implements b.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static float f1526n = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1527a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1528b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1529c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f1530d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f1531e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f1532f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float[] f1533g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f1534h = new int[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f1535i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f1536j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f1537k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f1538l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final c f1539m;

    h(b bVar, c cVar) {
        this.f1538l = bVar;
        this.f1539m = cVar;
        clear();
    }

    private void l(SolverVariable solverVariable, int i10) {
        int[] iArr;
        int i11 = solverVariable.f1446e % this.f1529c;
        int[] iArr2 = this.f1530d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f1531e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f1531e[i10] = -1;
    }

    private void m(int i10, SolverVariable solverVariable, float f10) {
        this.f1532f[i10] = solverVariable.f1446e;
        this.f1533g[i10] = f10;
        this.f1534h[i10] = -1;
        this.f1535i[i10] = -1;
        solverVariable.a(this.f1538l);
        solverVariable.f1456q++;
        this.f1536j++;
    }

    private int n() {
        for (int i10 = 0; i10 < this.f1528b; i10++) {
            if (this.f1532f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    private void o() {
        int i10 = this.f1528b * 2;
        this.f1532f = Arrays.copyOf(this.f1532f, i10);
        this.f1533g = Arrays.copyOf(this.f1533g, i10);
        this.f1534h = Arrays.copyOf(this.f1534h, i10);
        this.f1535i = Arrays.copyOf(this.f1535i, i10);
        this.f1531e = Arrays.copyOf(this.f1531e, i10);
        for (int i11 = this.f1528b; i11 < i10; i11++) {
            this.f1532f[i11] = -1;
            this.f1531e[i11] = -1;
        }
        this.f1528b = i10;
    }

    private void q(int i10, SolverVariable solverVariable, float f10) {
        int iN = n();
        m(iN, solverVariable, f10);
        if (i10 != -1) {
            this.f1534h[iN] = i10;
            int[] iArr = this.f1535i;
            iArr[iN] = iArr[i10];
            iArr[i10] = iN;
        } else {
            this.f1534h[iN] = -1;
            if (this.f1536j > 0) {
                this.f1535i[iN] = this.f1537k;
                this.f1537k = iN;
            } else {
                this.f1535i[iN] = -1;
            }
        }
        int i11 = this.f1535i[iN];
        if (i11 != -1) {
            this.f1534h[i11] = iN;
        }
        l(solverVariable, iN);
    }

    private void r(SolverVariable solverVariable) {
        int[] iArr;
        int i10;
        int i11 = solverVariable.f1446e;
        int i12 = i11 % this.f1529c;
        int[] iArr2 = this.f1530d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f1532f[i13] == i11) {
            int[] iArr3 = this.f1531e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f1531e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f1532f[i10] == i11) {
                break;
            } else {
                i13 = i10;
            }
        }
        if (i10 == -1 || this.f1532f[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int a() {
        return this.f1536j;
    }

    @Override // androidx.constraintlayout.core.b.a
    public boolean b(SolverVariable solverVariable) {
        return p(solverVariable) != -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float c(b bVar, boolean z10) {
        float fJ = j(bVar.f1479a);
        i(bVar.f1479a, z10);
        h hVar = (h) bVar.f1483e;
        int iA = hVar.a();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iA) {
            int i12 = hVar.f1532f[i11];
            if (i12 != -1) {
                f(this.f1539m.f1488d[i12], hVar.f1533g[i11] * fJ, z10);
                i10++;
            }
            i11++;
        }
        return fJ;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void clear() {
        int i10 = this.f1536j;
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable solverVariableE = e(i11);
            if (solverVariableE != null) {
                solverVariableE.d(this.f1538l);
            }
        }
        for (int i12 = 0; i12 < this.f1528b; i12++) {
            this.f1532f[i12] = -1;
            this.f1531e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f1529c; i13++) {
            this.f1530d[i13] = -1;
        }
        this.f1536j = 0;
        this.f1537k = -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void d(SolverVariable solverVariable, float f10) {
        float f11 = f1526n;
        if (f10 > (-f11) && f10 < f11) {
            i(solverVariable, true);
            return;
        }
        if (this.f1536j == 0) {
            m(0, solverVariable, f10);
            l(solverVariable, 0);
            this.f1537k = 0;
            return;
        }
        int iP = p(solverVariable);
        if (iP != -1) {
            this.f1533g[iP] = f10;
            return;
        }
        if (this.f1536j + 1 >= this.f1528b) {
            o();
        }
        int i10 = this.f1536j;
        int i11 = this.f1537k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f1532f[i11];
            int i15 = solverVariable.f1446e;
            if (i14 == i15) {
                this.f1533g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f1535i[i11];
            if (i11 == -1) {
                break;
            }
        }
        q(i12, solverVariable, f10);
    }

    @Override // androidx.constraintlayout.core.b.a
    public SolverVariable e(int i10) {
        int i11 = this.f1536j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f1537k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f1539m.f1488d[this.f1532f[i12]];
            }
            i12 = this.f1535i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void f(SolverVariable solverVariable, float f10, boolean z10) {
        float f11 = f1526n;
        if (f10 <= (-f11) || f10 >= f11) {
            int iP = p(solverVariable);
            if (iP == -1) {
                d(solverVariable, f10);
                return;
            }
            float[] fArr = this.f1533g;
            float f12 = fArr[iP] + f10;
            fArr[iP] = f12;
            float f13 = f1526n;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[iP] = 0.0f;
            i(solverVariable, z10);
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public void g() {
        int i10 = this.f1536j;
        int i11 = this.f1537k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f1533g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f1535i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public float h(int i10) {
        int i11 = this.f1536j;
        int i12 = this.f1537k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f1533g[i12];
            }
            i12 = this.f1535i[i12];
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
        float f10 = this.f1533g[iP];
        if (this.f1537k == iP) {
            this.f1537k = this.f1535i[iP];
        }
        this.f1532f[iP] = -1;
        int[] iArr = this.f1534h;
        int i10 = iArr[iP];
        if (i10 != -1) {
            int[] iArr2 = this.f1535i;
            iArr2[i10] = iArr2[iP];
        }
        int i11 = this.f1535i[iP];
        if (i11 != -1) {
            iArr[i11] = iArr[iP];
        }
        this.f1536j--;
        solverVariable.f1456q--;
        if (z10) {
            solverVariable.d(this.f1538l);
        }
        return f10;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float j(SolverVariable solverVariable) {
        int iP = p(solverVariable);
        if (iP != -1) {
            return this.f1533g[iP];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void k(float f10) {
        int i10 = this.f1536j;
        int i11 = this.f1537k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f1533g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f1535i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    public int p(SolverVariable solverVariable) {
        if (this.f1536j != 0 && solverVariable != null) {
            int i10 = solverVariable.f1446e;
            int i11 = this.f1530d[i10 % this.f1529c];
            if (i11 == -1) {
                return -1;
            }
            if (this.f1532f[i11] == i10) {
                return i11;
            }
            do {
                i11 = this.f1531e[i11];
                if (i11 == -1) {
                    break;
                }
            } while (this.f1532f[i11] != i10);
            if (i11 != -1 && this.f1532f[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i10 = this.f1536j;
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable solverVariableE = e(i11);
            if (solverVariableE != null) {
                String str2 = str + solverVariableE + " = " + h(i11) + " ";
                int iP = p(solverVariableE);
                String str3 = str2 + "[p: ";
                String str4 = (this.f1534h[iP] != -1 ? str3 + this.f1539m.f1488d[this.f1532f[this.f1534h[iP]]] : str3 + DevicePublicKeyStringDef.NONE) + ", n: ";
                str = (this.f1535i[iP] != -1 ? str4 + this.f1539m.f1488d[this.f1532f[this.f1535i[iP]]] : str4 + DevicePublicKeyStringDef.NONE) + "]";
            }
        }
        return str + " }";
    }
}

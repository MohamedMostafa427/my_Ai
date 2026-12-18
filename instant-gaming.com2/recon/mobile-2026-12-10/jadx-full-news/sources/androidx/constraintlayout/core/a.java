package androidx.constraintlayout.core;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static float f1467l = 0.001f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f1469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c f1470c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f1468a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1471d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SolverVariable f1472e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f1473f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f1474g = new int[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f1475h = new float[8];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1476i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1477j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1478k = false;

    a(b bVar, c cVar) {
        this.f1469b = bVar;
        this.f1470c = cVar;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int a() {
        return this.f1468a;
    }

    @Override // androidx.constraintlayout.core.b.a
    public boolean b(SolverVariable solverVariable) {
        int i10 = this.f1476i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f1468a; i11++) {
            if (this.f1473f[i10] == solverVariable.f1446e) {
                return true;
            }
            i10 = this.f1474g[i10];
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float c(b bVar, boolean z10) {
        float fJ = j(bVar.f1479a);
        i(bVar.f1479a, z10);
        b.a aVar = bVar.f1483e;
        int iA = aVar.a();
        for (int i10 = 0; i10 < iA; i10++) {
            SolverVariable solverVariableE = aVar.e(i10);
            f(solverVariableE, aVar.j(solverVariableE) * fJ, z10);
        }
        return fJ;
    }

    @Override // androidx.constraintlayout.core.b.a
    public final void clear() {
        int i10 = this.f1476i;
        for (int i11 = 0; i10 != -1 && i11 < this.f1468a; i11++) {
            SolverVariable solverVariable = this.f1470c.f1488d[this.f1473f[i10]];
            if (solverVariable != null) {
                solverVariable.d(this.f1469b);
            }
            i10 = this.f1474g[i10];
        }
        this.f1476i = -1;
        this.f1477j = -1;
        this.f1478k = false;
        this.f1468a = 0;
    }

    @Override // androidx.constraintlayout.core.b.a
    public final void d(SolverVariable solverVariable, float f10) {
        if (f10 == 0.0f) {
            i(solverVariable, true);
            return;
        }
        int i10 = this.f1476i;
        if (i10 == -1) {
            this.f1476i = 0;
            this.f1475h[0] = f10;
            this.f1473f[0] = solverVariable.f1446e;
            this.f1474g[0] = -1;
            solverVariable.f1456q++;
            solverVariable.a(this.f1469b);
            this.f1468a++;
            if (this.f1478k) {
                return;
            }
            int i11 = this.f1477j + 1;
            this.f1477j = i11;
            int[] iArr = this.f1473f;
            if (i11 >= iArr.length) {
                this.f1478k = true;
                this.f1477j = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f1468a; i13++) {
            int i14 = this.f1473f[i10];
            int i15 = solverVariable.f1446e;
            if (i14 == i15) {
                this.f1475h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f1474g[i10];
        }
        int length = this.f1477j;
        int i16 = length + 1;
        if (this.f1478k) {
            int[] iArr2 = this.f1473f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f1473f;
        if (length >= iArr3.length && this.f1468a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f1473f;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f1473f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f1471d * 2;
            this.f1471d = i18;
            this.f1478k = false;
            this.f1477j = length - 1;
            this.f1475h = Arrays.copyOf(this.f1475h, i18);
            this.f1473f = Arrays.copyOf(this.f1473f, this.f1471d);
            this.f1474g = Arrays.copyOf(this.f1474g, this.f1471d);
        }
        this.f1473f[length] = solverVariable.f1446e;
        this.f1475h[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f1474g;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f1474g[length] = this.f1476i;
            this.f1476i = length;
        }
        solverVariable.f1456q++;
        solverVariable.a(this.f1469b);
        int i19 = this.f1468a + 1;
        this.f1468a = i19;
        if (!this.f1478k) {
            this.f1477j++;
        }
        int[] iArr7 = this.f1473f;
        if (i19 >= iArr7.length) {
            this.f1478k = true;
        }
        if (this.f1477j >= iArr7.length) {
            this.f1478k = true;
            this.f1477j = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public SolverVariable e(int i10) {
        int i11 = this.f1476i;
        for (int i12 = 0; i11 != -1 && i12 < this.f1468a; i12++) {
            if (i12 == i10) {
                return this.f1470c.f1488d[this.f1473f[i11]];
            }
            i11 = this.f1474g[i11];
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void f(SolverVariable solverVariable, float f10, boolean z10) {
        float f11 = f1467l;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f1476i;
            if (i10 == -1) {
                this.f1476i = 0;
                this.f1475h[0] = f10;
                this.f1473f[0] = solverVariable.f1446e;
                this.f1474g[0] = -1;
                solverVariable.f1456q++;
                solverVariable.a(this.f1469b);
                this.f1468a++;
                if (this.f1478k) {
                    return;
                }
                int i11 = this.f1477j + 1;
                this.f1477j = i11;
                int[] iArr = this.f1473f;
                if (i11 >= iArr.length) {
                    this.f1478k = true;
                    this.f1477j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f1468a; i13++) {
                int i14 = this.f1473f[i10];
                int i15 = solverVariable.f1446e;
                if (i14 == i15) {
                    float[] fArr = this.f1475h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f1467l;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f1476i) {
                            this.f1476i = this.f1474g[i10];
                        } else {
                            int[] iArr2 = this.f1474g;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            solverVariable.d(this.f1469b);
                        }
                        if (this.f1478k) {
                            this.f1477j = i10;
                        }
                        solverVariable.f1456q--;
                        this.f1468a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f1474g[i10];
            }
            int length = this.f1477j;
            int i16 = length + 1;
            if (this.f1478k) {
                int[] iArr3 = this.f1473f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f1473f;
            if (length >= iArr4.length && this.f1468a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f1473f;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f1473f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f1471d * 2;
                this.f1471d = i18;
                this.f1478k = false;
                this.f1477j = length - 1;
                this.f1475h = Arrays.copyOf(this.f1475h, i18);
                this.f1473f = Arrays.copyOf(this.f1473f, this.f1471d);
                this.f1474g = Arrays.copyOf(this.f1474g, this.f1471d);
            }
            this.f1473f[length] = solverVariable.f1446e;
            this.f1475h[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f1474g;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f1474g[length] = this.f1476i;
                this.f1476i = length;
            }
            solverVariable.f1456q++;
            solverVariable.a(this.f1469b);
            this.f1468a++;
            if (!this.f1478k) {
                this.f1477j++;
            }
            int i19 = this.f1477j;
            int[] iArr8 = this.f1473f;
            if (i19 >= iArr8.length) {
                this.f1478k = true;
                this.f1477j = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public void g() {
        int i10 = this.f1476i;
        for (int i11 = 0; i10 != -1 && i11 < this.f1468a; i11++) {
            float[] fArr = this.f1475h;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f1474g[i10];
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public float h(int i10) {
        int i11 = this.f1476i;
        for (int i12 = 0; i11 != -1 && i12 < this.f1468a; i12++) {
            if (i12 == i10) {
                return this.f1475h[i11];
            }
            i11 = this.f1474g[i11];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public final float i(SolverVariable solverVariable, boolean z10) {
        if (this.f1472e == solverVariable) {
            this.f1472e = null;
        }
        int i10 = this.f1476i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f1468a) {
            if (this.f1473f[i10] == solverVariable.f1446e) {
                if (i10 == this.f1476i) {
                    this.f1476i = this.f1474g[i10];
                } else {
                    int[] iArr = this.f1474g;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    solverVariable.d(this.f1469b);
                }
                solverVariable.f1456q--;
                this.f1468a--;
                this.f1473f[i10] = -1;
                if (this.f1478k) {
                    this.f1477j = i10;
                }
                return this.f1475h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f1474g[i10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public final float j(SolverVariable solverVariable) {
        int i10 = this.f1476i;
        for (int i11 = 0; i10 != -1 && i11 < this.f1468a; i11++) {
            if (this.f1473f[i10] == solverVariable.f1446e) {
                return this.f1475h[i10];
            }
            i10 = this.f1474g[i10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void k(float f10) {
        int i10 = this.f1476i;
        for (int i11 = 0; i10 != -1 && i11 < this.f1468a; i11++) {
            float[] fArr = this.f1475h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f1474g[i10];
        }
    }

    public String toString() {
        int i10 = this.f1476i;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f1468a; i11++) {
            str = ((str + " -> ") + this.f1475h[i10] + " : ") + this.f1470c.f1488d[this.f1473f[i10]];
            i10 = this.f1474g[i10];
        }
        return str;
    }
}

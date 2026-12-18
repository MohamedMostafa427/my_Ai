package androidx.constraintlayout.core;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class g extends androidx.constraintlayout.core.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SolverVariable[] f1517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SolverVariable[] f1518i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1519j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b f1520k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c f1521l;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(SolverVariable solverVariable, SolverVariable solverVariable2) {
            return solverVariable.f1446e - solverVariable2.f1446e;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SolverVariable f1523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f1524b;

        b(g gVar) {
            this.f1524b = gVar;
        }

        public boolean a(SolverVariable solverVariable, float f10) {
            boolean z10 = true;
            if (!this.f1523a.f1444a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = solverVariable.f1452m[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.f1523a.f1452m[i10] = f12;
                    } else {
                        this.f1523a.f1452m[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f1523a.f1452m;
                float f13 = fArr[i11] + (solverVariable.f1452m[i11] * f10);
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.f1523a.f1452m[i11] = 0.0f;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                g.this.G(this.f1523a);
            }
            return false;
        }

        public void b(SolverVariable solverVariable) {
            this.f1523a = solverVariable;
        }

        public final boolean c() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f1523a.f1452m[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean d(SolverVariable solverVariable) {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = solverVariable.f1452m[i10];
                float f11 = this.f1523a.f1452m[i10];
                if (f11 != f10) {
                    if (f11 < f10) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f1523a.f1452m, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f1523a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f1523a.f1452m[i10] + " ";
                }
            }
            return str + "] " + this.f1523a;
        }
    }

    public g(c cVar) {
        super(cVar);
        this.f1516g = 128;
        this.f1517h = new SolverVariable[128];
        this.f1518i = new SolverVariable[128];
        this.f1519j = 0;
        this.f1520k = new b(this);
        this.f1521l = cVar;
    }

    private void F(SolverVariable solverVariable) {
        int i10;
        int i11 = this.f1519j + 1;
        SolverVariable[] solverVariableArr = this.f1517h;
        if (i11 > solverVariableArr.length) {
            SolverVariable[] solverVariableArr2 = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            this.f1517h = solverVariableArr2;
            this.f1518i = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.f1517h;
        int i12 = this.f1519j;
        solverVariableArr3[i12] = solverVariable;
        int i13 = i12 + 1;
        this.f1519j = i13;
        if (i13 > 1 && solverVariableArr3[i12].f1446e > solverVariable.f1446e) {
            int i14 = 0;
            while (true) {
                i10 = this.f1519j;
                if (i14 >= i10) {
                    break;
                }
                this.f1518i[i14] = this.f1517h[i14];
                i14++;
            }
            Arrays.sort(this.f1518i, 0, i10, new a());
            for (int i15 = 0; i15 < this.f1519j; i15++) {
                this.f1517h[i15] = this.f1518i[i15];
            }
        }
        solverVariable.f1444a = true;
        solverVariable.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(SolverVariable solverVariable) {
        int i10 = 0;
        while (i10 < this.f1519j) {
            if (this.f1517h[i10] == solverVariable) {
                while (true) {
                    int i11 = this.f1519j;
                    if (i10 >= i11 - 1) {
                        this.f1519j = i11 - 1;
                        solverVariable.f1444a = false;
                        return;
                    } else {
                        SolverVariable[] solverVariableArr = this.f1517h;
                        int i12 = i10 + 1;
                        solverVariableArr[i10] = solverVariableArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b
    public void B(d dVar, androidx.constraintlayout.core.b bVar, boolean z10) {
        SolverVariable solverVariable = bVar.f1479a;
        if (solverVariable == null) {
            return;
        }
        androidx.constraintlayout.core.b.a aVar = bVar.f1483e;
        int iA = aVar.a();
        for (int i10 = 0; i10 < iA; i10++) {
            SolverVariable solverVariableE = aVar.e(i10);
            float fH = aVar.h(i10);
            this.f1520k.b(solverVariableE);
            if (this.f1520k.a(solverVariable, fH)) {
                F(solverVariableE);
            }
            this.f1480b += bVar.f1480b * fH;
        }
        G(solverVariable);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public SolverVariable b(d dVar, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f1519j; i11++) {
            SolverVariable solverVariable = this.f1517h[i11];
            if (!zArr[solverVariable.f1446e]) {
                this.f1520k.b(solverVariable);
                if (i10 == -1) {
                    if (this.f1520k.c()) {
                        i10 = i11;
                    }
                } else if (this.f1520k.d(this.f1517h[i10])) {
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f1517h[i10];
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public void c(SolverVariable solverVariable) {
        this.f1520k.b(solverVariable);
        this.f1520k.e();
        solverVariable.f1452m[solverVariable.f1448i] = 1.0f;
        F(solverVariable);
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public void clear() {
        this.f1519j = 0;
        this.f1480b = 0.0f;
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public boolean isEmpty() {
        return this.f1519j == 0;
    }

    @Override // androidx.constraintlayout.core.b
    public String toString() {
        String str = " goal -> (" + this.f1480b + ") : ";
        for (int i10 = 0; i10 < this.f1519j; i10++) {
            this.f1520k.b(this.f1517h[i10]);
            str = str + this.f1520k + " ";
        }
        return str;
    }
}

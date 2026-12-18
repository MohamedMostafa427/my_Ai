package androidx.constraintlayout.core;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class SolverVariable implements Comparable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static int f1443v = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1444a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1445c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1449j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    Type f1453n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1446e = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f1447h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1448i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1450k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float[] f1451l = new float[9];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float[] f1452m = new float[9];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    b[] f1454o = new b[16];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f1455p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1456q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f1457r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f1458s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    float f1459t = 0.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    HashSet f1460u = null;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(Type type, String str) {
        this.f1453n = type;
    }

    static void c() {
        f1443v++;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f1455p;
            if (i10 >= i11) {
                b[] bVarArr = this.f1454o;
                if (i11 >= bVarArr.length) {
                    this.f1454o = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f1454o;
                int i12 = this.f1455p;
                bVarArr2[i12] = bVar;
                this.f1455p = i12 + 1;
                return;
            }
            if (this.f1454o[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(SolverVariable solverVariable) {
        return this.f1446e - solverVariable.f1446e;
    }

    public final void d(b bVar) {
        int i10 = this.f1455p;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f1454o[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f1454o;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f1455p--;
                return;
            }
            i11++;
        }
    }

    public void g() {
        this.f1445c = null;
        this.f1453n = Type.UNKNOWN;
        this.f1448i = 0;
        this.f1446e = -1;
        this.f1447h = -1;
        this.f1449j = 0.0f;
        this.f1450k = false;
        this.f1457r = false;
        this.f1458s = -1;
        this.f1459t = 0.0f;
        int i10 = this.f1455p;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f1454o[i11] = null;
        }
        this.f1455p = 0;
        this.f1456q = 0;
        this.f1444a = false;
        Arrays.fill(this.f1452m, 0.0f);
    }

    public void h(d dVar, float f10) {
        this.f1449j = f10;
        this.f1450k = true;
        this.f1457r = false;
        this.f1458s = -1;
        this.f1459t = 0.0f;
        int i10 = this.f1455p;
        this.f1447h = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f1454o[i11].A(dVar, this, false);
        }
        this.f1455p = 0;
    }

    public void i(Type type, String str) {
        this.f1453n = type;
    }

    public final void j(d dVar, b bVar) {
        int i10 = this.f1455p;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f1454o[i11].B(dVar, bVar, false);
        }
        this.f1455p = 0;
    }

    public String toString() {
        if (this.f1445c != null) {
            return "" + this.f1445c;
        }
        return "" + this.f1446e;
    }
}

package androidx.constraintlayout.core;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class SolverVariable implements Comparable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static int f1438v = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1439a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1440c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1444j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    Type f1448n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1441e = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f1442h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1443i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1445k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float[] f1446l = new float[9];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float[] f1447m = new float[9];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    b[] f1449o = new b[16];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f1450p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1451q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f1452r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f1453s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    float f1454t = 0.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    HashSet f1455u = null;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(Type type, String str) {
        this.f1448n = type;
    }

    static void c() {
        f1438v++;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f1450p;
            if (i10 >= i11) {
                b[] bVarArr = this.f1449o;
                if (i11 >= bVarArr.length) {
                    this.f1449o = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f1449o;
                int i12 = this.f1450p;
                bVarArr2[i12] = bVar;
                this.f1450p = i12 + 1;
                return;
            }
            if (this.f1449o[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(SolverVariable solverVariable) {
        return this.f1441e - solverVariable.f1441e;
    }

    public final void d(b bVar) {
        int i10 = this.f1450p;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f1449o[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f1449o;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f1450p--;
                return;
            }
            i11++;
        }
    }

    public void g() {
        this.f1440c = null;
        this.f1448n = Type.UNKNOWN;
        this.f1443i = 0;
        this.f1441e = -1;
        this.f1442h = -1;
        this.f1444j = 0.0f;
        this.f1445k = false;
        this.f1452r = false;
        this.f1453s = -1;
        this.f1454t = 0.0f;
        int i10 = this.f1450p;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f1449o[i11] = null;
        }
        this.f1450p = 0;
        this.f1451q = 0;
        this.f1439a = false;
        Arrays.fill(this.f1447m, 0.0f);
    }

    public void h(d dVar, float f10) {
        this.f1444j = f10;
        this.f1445k = true;
        this.f1452r = false;
        this.f1453s = -1;
        this.f1454t = 0.0f;
        int i10 = this.f1450p;
        this.f1442h = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f1449o[i11].A(dVar, this, false);
        }
        this.f1450p = 0;
    }

    public void i(Type type, String str) {
        this.f1448n = type;
    }

    public final void j(d dVar, b bVar) {
        int i10 = this.f1450p;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f1449o[i11].B(dVar, bVar, false);
        }
        this.f1450p = 0;
    }

    public String toString() {
        if (this.f1440c != null) {
            return "" + this.f1440c;
        }
        return "" + this.f1441e;
    }
}

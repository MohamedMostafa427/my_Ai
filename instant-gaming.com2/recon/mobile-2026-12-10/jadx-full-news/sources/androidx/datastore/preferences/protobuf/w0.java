package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final w0 f3315f = new w0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f3317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f3318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3320e;

    private w0() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i10) {
        int[] iArr = this.f3317b;
        if (i10 > iArr.length) {
            int i11 = this.f3316a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f3317b = Arrays.copyOf(iArr, i10);
            this.f3318c = Arrays.copyOf(this.f3318c, i10);
        }
    }

    public static w0 c() {
        return f3315f;
    }

    private static int f(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    private static int g(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    static w0 j(w0 w0Var, w0 w0Var2) {
        int i10 = w0Var.f3316a + w0Var2.f3316a;
        int[] iArrCopyOf = Arrays.copyOf(w0Var.f3317b, i10);
        System.arraycopy(w0Var2.f3317b, 0, iArrCopyOf, w0Var.f3316a, w0Var2.f3316a);
        Object[] objArrCopyOf = Arrays.copyOf(w0Var.f3318c, i10);
        System.arraycopy(w0Var2.f3318c, 0, objArrCopyOf, w0Var.f3316a, w0Var2.f3316a);
        return new w0(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static w0 k() {
        return new w0();
    }

    private static boolean l(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    private static void q(int i10, Object obj, Writer writer) {
        int iA = WireFormat.a(i10);
        int iB = WireFormat.b(i10);
        if (iB == 0) {
            writer.n(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            writer.h(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            writer.L(iA, (ByteString) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.e());
            }
            writer.d(iA, ((Integer) obj).intValue());
        } else if (writer.i() == Writer.FieldOrder.ASCENDING) {
            writer.q(iA);
            ((w0) obj).r(writer);
            writer.B(iA);
        } else {
            writer.B(iA);
            ((w0) obj).r(writer);
            writer.q(iA);
        }
    }

    void a() {
        if (!this.f3320e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iR;
        int i10 = this.f3319d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f3316a; i12++) {
            int i13 = this.f3317b[i12];
            int iA = WireFormat.a(i13);
            int iB = WireFormat.b(i13);
            if (iB == 0) {
                iR = CodedOutputStream.R(iA, ((Long) this.f3318c[i12]).longValue());
            } else if (iB == 1) {
                iR = CodedOutputStream.n(iA, ((Long) this.f3318c[i12]).longValue());
            } else if (iB == 2) {
                iR = CodedOutputStream.f(iA, (ByteString) this.f3318c[i12]);
            } else if (iB == 3) {
                iR = (CodedOutputStream.O(iA) * 2) + ((w0) this.f3318c[i12]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.e());
                }
                iR = CodedOutputStream.l(iA, ((Integer) this.f3318c[i12]).intValue());
            }
            i11 += iR;
        }
        this.f3319d = i11;
        return i11;
    }

    public int e() {
        int i10 = this.f3319d;
        if (i10 != -1) {
            return i10;
        }
        int iD = 0;
        for (int i11 = 0; i11 < this.f3316a; i11++) {
            iD += CodedOutputStream.D(WireFormat.a(this.f3317b[i11]), (ByteString) this.f3318c[i11]);
        }
        this.f3319d = iD;
        return iD;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        int i10 = this.f3316a;
        return i10 == w0Var.f3316a && o(this.f3317b, w0Var.f3317b, i10) && l(this.f3318c, w0Var.f3318c, this.f3316a);
    }

    public void h() {
        if (this.f3320e) {
            this.f3320e = false;
        }
    }

    public int hashCode() {
        int i10 = this.f3316a;
        return ((((527 + i10) * 31) + f(this.f3317b, i10)) * 31) + g(this.f3318c, this.f3316a);
    }

    w0 i(w0 w0Var) {
        if (w0Var.equals(c())) {
            return this;
        }
        a();
        int i10 = this.f3316a + w0Var.f3316a;
        b(i10);
        System.arraycopy(w0Var.f3317b, 0, this.f3317b, this.f3316a, w0Var.f3316a);
        System.arraycopy(w0Var.f3318c, 0, this.f3318c, this.f3316a, w0Var.f3316a);
        this.f3316a = i10;
        return this;
    }

    final void m(StringBuilder sb, int i10) {
        for (int i11 = 0; i11 < this.f3316a; i11++) {
            e0.d(sb, i10, String.valueOf(WireFormat.a(this.f3317b[i11])), this.f3318c[i11]);
        }
    }

    void n(int i10, Object obj) {
        a();
        b(this.f3316a + 1);
        int[] iArr = this.f3317b;
        int i11 = this.f3316a;
        iArr[i11] = i10;
        this.f3318c[i11] = obj;
        this.f3316a = i11 + 1;
    }

    void p(Writer writer) {
        if (writer.i() == Writer.FieldOrder.DESCENDING) {
            for (int i10 = this.f3316a - 1; i10 >= 0; i10--) {
                writer.c(WireFormat.a(this.f3317b[i10]), this.f3318c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f3316a; i11++) {
            writer.c(WireFormat.a(this.f3317b[i11]), this.f3318c[i11]);
        }
    }

    public void r(Writer writer) {
        if (this.f3316a == 0) {
            return;
        }
        if (writer.i() == Writer.FieldOrder.ASCENDING) {
            for (int i10 = 0; i10 < this.f3316a; i10++) {
                q(this.f3317b[i10], this.f3318c[i10], writer);
            }
            return;
        }
        for (int i11 = this.f3316a - 1; i11 >= 0; i11--) {
            q(this.f3317b[i11], this.f3318c[i11], writer);
        }
    }

    private w0(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f3319d = -1;
        this.f3316a = i10;
        this.f3317b = iArr;
        this.f3318c = objArr;
        this.f3320e = z10;
    }
}

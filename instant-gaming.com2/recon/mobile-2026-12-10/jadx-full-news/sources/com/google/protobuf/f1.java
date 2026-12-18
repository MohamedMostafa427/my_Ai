package com.google.protobuf;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class f1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f1 f12649f = new f1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f12651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f12652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12654e;

    private f1() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i10) {
        int[] iArr = this.f12651b;
        if (i10 > iArr.length) {
            int i11 = this.f12650a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f12651b = Arrays.copyOf(iArr, i10);
            this.f12652c = Arrays.copyOf(this.f12652c, i10);
        }
    }

    public static f1 c() {
        return f12649f;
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

    private f1 j(h hVar) {
        int iF;
        do {
            iF = hVar.F();
            if (iF == 0) {
                break;
            }
        } while (i(iF, hVar));
        return this;
    }

    static f1 n(f1 f1Var, f1 f1Var2) {
        int i10 = f1Var.f12650a + f1Var2.f12650a;
        int[] iArrCopyOf = Arrays.copyOf(f1Var.f12651b, i10);
        System.arraycopy(f1Var2.f12651b, 0, iArrCopyOf, f1Var.f12650a, f1Var2.f12650a);
        Object[] objArrCopyOf = Arrays.copyOf(f1Var.f12652c, i10);
        System.arraycopy(f1Var2.f12652c, 0, objArrCopyOf, f1Var.f12650a, f1Var2.f12650a);
        return new f1(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static f1 o() {
        return new f1();
    }

    private static boolean p(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    private static boolean s(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    private static void u(int i10, Object obj, Writer writer) {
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
            writer.N(iA, (ByteString) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.e());
            }
            writer.d(iA, ((Integer) obj).intValue());
        } else if (writer.i() == Writer.FieldOrder.ASCENDING) {
            writer.q(iA);
            ((f1) obj).v(writer);
            writer.B(iA);
        } else {
            writer.B(iA);
            ((f1) obj).v(writer);
            writer.q(iA);
        }
    }

    void a() {
        if (!this.f12654e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iV;
        int i10 = this.f12653d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f12650a; i12++) {
            int i13 = this.f12651b[i12];
            int iA = WireFormat.a(i13);
            int iB = WireFormat.b(i13);
            if (iB == 0) {
                iV = CodedOutputStream.V(iA, ((Long) this.f12652c[i12]).longValue());
            } else if (iB == 1) {
                iV = CodedOutputStream.p(iA, ((Long) this.f12652c[i12]).longValue());
            } else if (iB == 2) {
                iV = CodedOutputStream.h(iA, (ByteString) this.f12652c[i12]);
            } else if (iB == 3) {
                iV = (CodedOutputStream.S(iA) * 2) + ((f1) this.f12652c[i12]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.e());
                }
                iV = CodedOutputStream.n(iA, ((Integer) this.f12652c[i12]).intValue());
            }
            i11 += iV;
        }
        this.f12653d = i11;
        return i11;
    }

    public int e() {
        int i10 = this.f12653d;
        if (i10 != -1) {
            return i10;
        }
        int iH = 0;
        for (int i11 = 0; i11 < this.f12650a; i11++) {
            iH += CodedOutputStream.H(WireFormat.a(this.f12651b[i11]), (ByteString) this.f12652c[i11]);
        }
        this.f12653d = iH;
        return iH;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        int i10 = this.f12650a;
        return i10 == f1Var.f12650a && s(this.f12651b, f1Var.f12651b, i10) && p(this.f12652c, f1Var.f12652c, this.f12650a);
    }

    public void h() {
        if (this.f12654e) {
            this.f12654e = false;
        }
    }

    public int hashCode() {
        int i10 = this.f12650a;
        return ((((527 + i10) * 31) + f(this.f12651b, i10)) * 31) + g(this.f12652c, this.f12650a);
    }

    boolean i(int i10, h hVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        a();
        int iA = WireFormat.a(i10);
        int iB = WireFormat.b(i10);
        if (iB == 0) {
            r(i10, Long.valueOf(hVar.x()));
            return true;
        }
        if (iB == 1) {
            r(i10, Long.valueOf(hVar.u()));
            return true;
        }
        if (iB == 2) {
            r(i10, hVar.q());
            return true;
        }
        if (iB == 3) {
            f1 f1Var = new f1();
            f1Var.j(hVar);
            hVar.a(WireFormat.c(iA, 4));
            r(i10, f1Var);
            return true;
        }
        if (iB == 4) {
            return false;
        }
        if (iB != 5) {
            throw InvalidProtocolBufferException.e();
        }
        r(i10, Integer.valueOf(hVar.t()));
        return true;
    }

    f1 k(f1 f1Var) {
        if (f1Var.equals(c())) {
            return this;
        }
        a();
        int i10 = this.f12650a + f1Var.f12650a;
        b(i10);
        System.arraycopy(f1Var.f12651b, 0, this.f12651b, this.f12650a, f1Var.f12650a);
        System.arraycopy(f1Var.f12652c, 0, this.f12652c, this.f12650a, f1Var.f12650a);
        this.f12650a = i10;
        return this;
    }

    f1 l(int i10, ByteString byteString) {
        a();
        if (i10 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        r(WireFormat.c(i10, 2), byteString);
        return this;
    }

    f1 m(int i10, int i11) {
        a();
        if (i10 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        r(WireFormat.c(i10, 0), Long.valueOf(i11));
        return this;
    }

    final void q(StringBuilder sb, int i10) {
        for (int i11 = 0; i11 < this.f12650a; i11++) {
            m0.d(sb, i10, String.valueOf(WireFormat.a(this.f12651b[i11])), this.f12652c[i11]);
        }
    }

    void r(int i10, Object obj) {
        a();
        b(this.f12650a + 1);
        int[] iArr = this.f12651b;
        int i11 = this.f12650a;
        iArr[i11] = i10;
        this.f12652c[i11] = obj;
        this.f12650a = i11 + 1;
    }

    void t(Writer writer) {
        if (writer.i() == Writer.FieldOrder.DESCENDING) {
            for (int i10 = this.f12650a - 1; i10 >= 0; i10--) {
                writer.c(WireFormat.a(this.f12651b[i10]), this.f12652c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f12650a; i11++) {
            writer.c(WireFormat.a(this.f12651b[i11]), this.f12652c[i11]);
        }
    }

    public void v(Writer writer) {
        if (this.f12650a == 0) {
            return;
        }
        if (writer.i() == Writer.FieldOrder.ASCENDING) {
            for (int i10 = 0; i10 < this.f12650a; i10++) {
                u(this.f12651b[i10], this.f12652c[i10], writer);
            }
            return;
        }
        for (int i11 = this.f12650a - 1; i11 >= 0; i11--) {
            u(this.f12651b[i11], this.f12652c[i11], writer);
        }
    }

    private f1(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f12653d = -1;
        this.f12650a = i10;
        this.f12651b = iArr;
        this.f12652c = objArr;
        this.f12654e = z10;
    }
}

package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b1 f11693f = new b1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f11695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f11696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11698e;

    private b1() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i10) {
        int[] iArr = this.f11695b;
        if (i10 > iArr.length) {
            int i11 = this.f11694a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f11695b = Arrays.copyOf(iArr, i10);
            this.f11696c = Arrays.copyOf(this.f11696c, i10);
        }
    }

    public static b1 c() {
        return f11693f;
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

    static b1 j(b1 b1Var, b1 b1Var2) {
        int i10 = b1Var.f11694a + b1Var2.f11694a;
        int[] iArrCopyOf = Arrays.copyOf(b1Var.f11695b, i10);
        System.arraycopy(b1Var2.f11695b, 0, iArrCopyOf, b1Var.f11694a, b1Var2.f11694a);
        Object[] objArrCopyOf = Arrays.copyOf(b1Var.f11696c, i10);
        System.arraycopy(b1Var2.f11696c, 0, objArrCopyOf, b1Var.f11694a, b1Var2.f11694a);
        return new b1(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static b1 k() {
        return new b1();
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
            writer.O(iA, (ByteString) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.e());
            }
            writer.d(iA, ((Integer) obj).intValue());
        } else if (writer.i() == Writer.FieldOrder.ASCENDING) {
            writer.q(iA);
            ((b1) obj).r(writer);
            writer.B(iA);
        } else {
            writer.B(iA);
            ((b1) obj).r(writer);
            writer.q(iA);
        }
    }

    void a() {
        if (!this.f11698e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iO;
        int i10 = this.f11697d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f11694a; i12++) {
            int i13 = this.f11695b[i12];
            int iA = WireFormat.a(i13);
            int iB = WireFormat.b(i13);
            if (iB == 0) {
                iO = CodedOutputStream.O(iA, ((Long) this.f11696c[i12]).longValue());
            } else if (iB == 1) {
                iO = CodedOutputStream.n(iA, ((Long) this.f11696c[i12]).longValue());
            } else if (iB == 2) {
                iO = CodedOutputStream.f(iA, (ByteString) this.f11696c[i12]);
            } else if (iB == 3) {
                iO = (CodedOutputStream.L(iA) * 2) + ((b1) this.f11696c[i12]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.e());
                }
                iO = CodedOutputStream.l(iA, ((Integer) this.f11696c[i12]).intValue());
            }
            i11 += iO;
        }
        this.f11697d = i11;
        return i11;
    }

    public int e() {
        int i10 = this.f11697d;
        if (i10 != -1) {
            return i10;
        }
        int iA = 0;
        for (int i11 = 0; i11 < this.f11694a; i11++) {
            iA += CodedOutputStream.A(WireFormat.a(this.f11695b[i11]), (ByteString) this.f11696c[i11]);
        }
        this.f11697d = iA;
        return iA;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        int i10 = this.f11694a;
        return i10 == b1Var.f11694a && o(this.f11695b, b1Var.f11695b, i10) && l(this.f11696c, b1Var.f11696c, this.f11694a);
    }

    public void h() {
        this.f11698e = false;
    }

    public int hashCode() {
        int i10 = this.f11694a;
        return ((((527 + i10) * 31) + f(this.f11695b, i10)) * 31) + g(this.f11696c, this.f11694a);
    }

    b1 i(b1 b1Var) {
        if (b1Var.equals(c())) {
            return this;
        }
        a();
        int i10 = this.f11694a + b1Var.f11694a;
        b(i10);
        System.arraycopy(b1Var.f11695b, 0, this.f11695b, this.f11694a, b1Var.f11694a);
        System.arraycopy(b1Var.f11696c, 0, this.f11696c, this.f11694a, b1Var.f11694a);
        this.f11694a = i10;
        return this;
    }

    final void m(StringBuilder sb, int i10) {
        for (int i11 = 0; i11 < this.f11694a; i11++) {
            j0.d(sb, i10, String.valueOf(WireFormat.a(this.f11695b[i11])), this.f11696c[i11]);
        }
    }

    void n(int i10, Object obj) {
        a();
        b(this.f11694a + 1);
        int[] iArr = this.f11695b;
        int i11 = this.f11694a;
        iArr[i11] = i10;
        this.f11696c[i11] = obj;
        this.f11694a = i11 + 1;
    }

    void p(Writer writer) {
        if (writer.i() == Writer.FieldOrder.DESCENDING) {
            for (int i10 = this.f11694a - 1; i10 >= 0; i10--) {
                writer.c(WireFormat.a(this.f11695b[i10]), this.f11696c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f11694a; i11++) {
            writer.c(WireFormat.a(this.f11695b[i11]), this.f11696c[i11]);
        }
    }

    public void r(Writer writer) {
        if (this.f11694a == 0) {
            return;
        }
        if (writer.i() == Writer.FieldOrder.ASCENDING) {
            for (int i10 = 0; i10 < this.f11694a; i10++) {
                q(this.f11695b[i10], this.f11696c[i10], writer);
            }
            return;
        }
        for (int i11 = this.f11694a - 1; i11 >= 0; i11--) {
            q(this.f11695b[i11], this.f11696c[i11], writer);
        }
    }

    private b1(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f11697d = -1;
        this.f11694a = i10;
        this.f11695b = iArr;
        this.f11696c = objArr;
        this.f11698e = z10;
    }
}

package com.google.crypto.tink.shaded.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class j implements Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CodedOutputStream f11780a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11781a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f11781a = iArr;
            try {
                iArr[WireFormat.FieldType.f11678l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11781a[WireFormat.FieldType.f11677k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11781a[WireFormat.FieldType.f11675i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11781a[WireFormat.FieldType.f11685s.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11781a[WireFormat.FieldType.f11687u.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11781a[WireFormat.FieldType.f11683q.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11781a[WireFormat.FieldType.f11676j.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11781a[WireFormat.FieldType.f11673e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11781a[WireFormat.FieldType.f11686t.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11781a[WireFormat.FieldType.f11688v.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11781a[WireFormat.FieldType.f11674h.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11781a[WireFormat.FieldType.f11679m.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private j(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) v.b(codedOutputStream, "output");
        this.f11780a = codedOutputStream2;
        codedOutputStream2.f11599a = this;
    }

    public static j P(CodedOutputStream codedOutputStream) {
        j jVar = codedOutputStream.f11599a;
        return jVar != null ? jVar : new j(codedOutputStream);
    }

    private void Q(int i10, b0.a aVar, Map map) {
        int[] iArr = a.f11781a;
        throw null;
    }

    private void R(int i10, Object obj) {
        if (obj instanceof String) {
            this.f11780a.C0(i10, (String) obj);
        } else {
            this.f11780a.a0(i10, (ByteString) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void A(int i10, float f10) {
        this.f11780a.j0(i10, f10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void B(int i10) {
        this.f11780a.D0(i10, 4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void C(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11780a.y0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f11780a.D0(i10, 2);
        int iG = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iG += CodedOutputStream.G(((Integer) list.get(i12)).intValue());
        }
        this.f11780a.F0(iG);
        while (i11 < list.size()) {
            this.f11780a.z0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void D(int i10, int i11) {
        this.f11780a.d0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void E(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11780a.p0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f11780a.D0(i10, 2);
        int iW = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iW += CodedOutputStream.w(((Long) list.get(i12)).longValue());
        }
        this.f11780a.F0(iW);
        while (i11 < list.size()) {
            this.f11780a.q0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void F(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11780a.d0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f11780a.D0(i10, 2);
        int iK = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iK += CodedOutputStream.k(((Integer) list.get(i12)).intValue());
        }
        this.f11780a.F0(iK);
        while (i11 < list.size()) {
            this.f11780a.e0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void G(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11780a.b0(i10, ((Double) list.get(i11)).doubleValue());
                i11++;
            }
            return;
        }
        this.f11780a.D0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += CodedOutputStream.i(((Double) list.get(i13)).doubleValue());
        }
        this.f11780a.F0(i12);
        while (i11 < list.size()) {
            this.f11780a.c0(((Double) list.get(i11)).doubleValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void H(int i10, int i11) {
        this.f11780a.y0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void I(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f11780a.a0(i10, (ByteString) list.get(i11));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void J(int i10, Object obj, v0 v0Var) {
        this.f11780a.r0(i10, (h0) obj, v0Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void K(int i10, b0.a aVar, Map map) {
        if (this.f11780a.T()) {
            Q(i10, aVar, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f11780a.D0(i10, 2);
            this.f11780a.F0(b0.a(aVar, entry.getKey(), entry.getValue()));
            b0.b(this.f11780a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void L(int i10, Object obj, v0 v0Var) {
        this.f11780a.l0(i10, (h0) obj, v0Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void M(int i10, List list, v0 v0Var) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            L(i10, list.get(i11), v0Var);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void N(int i10, List list, v0 v0Var) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            J(i10, list.get(i11), v0Var);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void O(int i10, ByteString byteString) {
        this.f11780a.a0(i10, byteString);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void a(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11780a.j0(i10, ((Float) list.get(i11)).floatValue());
                i11++;
            }
            return;
        }
        this.f11780a.D0(i10, 2);
        int iQ = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iQ += CodedOutputStream.q(((Float) list.get(i12)).floatValue());
        }
        this.f11780a.F0(iQ);
        while (i11 < list.size()) {
            this.f11780a.k0(((Float) list.get(i11)).floatValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void b(int i10, int i11) {
        this.f11780a.E0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void c(int i10, Object obj) {
        if (obj instanceof ByteString) {
            this.f11780a.t0(i10, (ByteString) obj);
        } else {
            this.f11780a.s0(i10, (h0) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void d(int i10, int i11) {
        this.f11780a.f0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void e(int i10, double d10) {
        this.f11780a.b0(i10, d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void f(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11780a.w0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f11780a.D0(i10, 2);
        int iE = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iE += CodedOutputStream.E(((Long) list.get(i12)).longValue());
        }
        this.f11780a.F0(iE);
        while (i11 < list.size()) {
            this.f11780a.x0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void g(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11780a.G0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f11780a.D0(i10, 2);
        int iP = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iP += CodedOutputStream.P(((Long) list.get(i12)).longValue());
        }
        this.f11780a.F0(iP);
        while (i11 < list.size()) {
            this.f11780a.H0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void h(int i10, long j10) {
        this.f11780a.h0(i10, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public Writer.FieldOrder i() {
        return Writer.FieldOrder.ASCENDING;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void j(int i10, List list) {
        int i11 = 0;
        if (!(list instanceof x)) {
            while (i11 < list.size()) {
                this.f11780a.C0(i10, (String) list.get(i11));
                i11++;
            }
        } else {
            x xVar = (x) list;
            while (i11 < list.size()) {
                R(i10, xVar.o(i11));
                i11++;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void k(int i10, String str) {
        this.f11780a.C0(i10, str);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void l(int i10, long j10) {
        this.f11780a.G0(i10, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void m(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11780a.n0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f11780a.D0(i10, 2);
        int iU = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iU += CodedOutputStream.u(((Integer) list.get(i12)).intValue());
        }
        this.f11780a.F0(iU);
        while (i11 < list.size()) {
            this.f11780a.o0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void n(int i10, long j10) {
        this.f11780a.p0(i10, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void o(int i10, boolean z10) {
        this.f11780a.Y(i10, z10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void p(int i10, int i11) {
        this.f11780a.u0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void q(int i10) {
        this.f11780a.D0(i10, 3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void r(int i10, int i11) {
        this.f11780a.n0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void s(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11780a.h0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f11780a.D0(i10, 2);
        int iO = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iO += CodedOutputStream.o(((Long) list.get(i12)).longValue());
        }
        this.f11780a.F0(iO);
        while (i11 < list.size()) {
            this.f11780a.i0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void t(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11780a.u0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f11780a.D0(i10, 2);
        int iC = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iC += CodedOutputStream.C(((Integer) list.get(i12)).intValue());
        }
        this.f11780a.F0(iC);
        while (i11 < list.size()) {
            this.f11780a.v0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void u(int i10, long j10) {
        this.f11780a.w0(i10, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void v(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11780a.f0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f11780a.D0(i10, 2);
        int iM = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM += CodedOutputStream.m(((Integer) list.get(i12)).intValue());
        }
        this.f11780a.F0(iM);
        while (i11 < list.size()) {
            this.f11780a.g0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void w(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11780a.Y(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        this.f11780a.D0(i10, 2);
        int iE = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iE += CodedOutputStream.e(((Boolean) list.get(i12)).booleanValue());
        }
        this.f11780a.F0(iE);
        while (i11 < list.size()) {
            this.f11780a.Z(((Boolean) list.get(i11)).booleanValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void x(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11780a.E0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f11780a.D0(i10, 2);
        int iN = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iN += CodedOutputStream.N(((Integer) list.get(i12)).intValue());
        }
        this.f11780a.F0(iN);
        while (i11 < list.size()) {
            this.f11780a.F0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void y(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f11780a.A0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f11780a.D0(i10, 2);
        int I = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            I += CodedOutputStream.I(((Long) list.get(i12)).longValue());
        }
        this.f11780a.F0(I);
        while (i11 < list.size()) {
            this.f11780a.B0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void z(int i10, long j10) {
        this.f11780a.A0(i10, j10);
    }
}

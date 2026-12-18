package com.google.protobuf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class j implements Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CodedOutputStream f12725a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12726a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f12726a = iArr;
            try {
                iArr[WireFormat.FieldType.f12566l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12726a[WireFormat.FieldType.f12565k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12726a[WireFormat.FieldType.f12563i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12726a[WireFormat.FieldType.f12573s.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12726a[WireFormat.FieldType.f12575u.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12726a[WireFormat.FieldType.f12571q.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12726a[WireFormat.FieldType.f12564j.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12726a[WireFormat.FieldType.f12561e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12726a[WireFormat.FieldType.f12574t.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12726a[WireFormat.FieldType.f12576v.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f12726a[WireFormat.FieldType.f12562h.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f12726a[WireFormat.FieldType.f12567m.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private j(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) v.b(codedOutputStream, "output");
        this.f12725a = codedOutputStream2;
        codedOutputStream2.f12474a = this;
    }

    public static j P(CodedOutputStream codedOutputStream) {
        j jVar = codedOutputStream.f12474a;
        return jVar != null ? jVar : new j(codedOutputStream);
    }

    private void Q(int i10, boolean z10, Object obj, e0.a aVar) {
        this.f12725a.T0(i10, 2);
        this.f12725a.V0(e0.b(aVar, Boolean.valueOf(z10), obj));
        e0.e(this.f12725a, aVar, Boolean.valueOf(z10), obj);
    }

    private void R(int i10, e0.a aVar, Map map) {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = ((Integer) it.next()).intValue();
            i11++;
        }
        Arrays.sort(iArr);
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = iArr[i12];
            Object obj = map.get(Integer.valueOf(i13));
            this.f12725a.T0(i10, 2);
            this.f12725a.V0(e0.b(aVar, Integer.valueOf(i13), obj));
            e0.e(this.f12725a, aVar, Integer.valueOf(i13), obj);
        }
    }

    private void S(int i10, e0.a aVar, Map map) {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            jArr[i11] = ((Long) it.next()).longValue();
            i11++;
        }
        Arrays.sort(jArr);
        for (int i12 = 0; i12 < size; i12++) {
            long j10 = jArr[i12];
            Object obj = map.get(Long.valueOf(j10));
            this.f12725a.T0(i10, 2);
            this.f12725a.V0(e0.b(aVar, Long.valueOf(j10), obj));
            e0.e(this.f12725a, aVar, Long.valueOf(j10), obj);
        }
    }

    private void T(int i10, e0.a aVar, Map map) {
        switch (a.f12726a[aVar.f12641a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    Q(i10, false, obj, aVar);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    Q(i10, true, obj2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                R(i10, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                S(i10, aVar, map);
                return;
            case 12:
                U(i10, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f12641a);
        }
    }

    private void U(int i10, e0.a aVar, Map map) {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            strArr[i11] = (String) it.next();
            i11++;
        }
        Arrays.sort(strArr);
        for (int i12 = 0; i12 < size; i12++) {
            String str = strArr[i12];
            Object obj = map.get(str);
            this.f12725a.T0(i10, 2);
            this.f12725a.V0(e0.b(aVar, str, obj));
            e0.e(this.f12725a, aVar, str, obj);
        }
    }

    private void V(int i10, Object obj) {
        if (obj instanceof String) {
            this.f12725a.R0(i10, (String) obj);
        } else {
            this.f12725a.l0(i10, (ByteString) obj);
        }
    }

    @Override // com.google.protobuf.Writer
    public void A(int i10, float f10) {
        this.f12725a.v0(i10, f10);
    }

    @Override // com.google.protobuf.Writer
    public void B(int i10) {
        this.f12725a.T0(i10, 4);
    }

    @Override // com.google.protobuf.Writer
    public void C(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f12725a.N0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f12725a.T0(i10, 2);
        int iN = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iN += CodedOutputStream.N(((Integer) list.get(i12)).intValue());
        }
        this.f12725a.V0(iN);
        while (i11 < list.size()) {
            this.f12725a.O0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void D(int i10, int i11) {
        this.f12725a.p0(i10, i11);
    }

    @Override // com.google.protobuf.Writer
    public void E(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f12725a.D0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f12725a.T0(i10, 2);
        int iZ = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZ += CodedOutputStream.z(((Long) list.get(i12)).longValue());
        }
        this.f12725a.V0(iZ);
        while (i11 < list.size()) {
            this.f12725a.E0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void F(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f12725a.p0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f12725a.T0(i10, 2);
        int iM = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM += CodedOutputStream.m(((Integer) list.get(i12)).intValue());
        }
        this.f12725a.V0(iM);
        while (i11 < list.size()) {
            this.f12725a.q0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void G(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f12725a.n0(i10, ((Double) list.get(i11)).doubleValue());
                i11++;
            }
            return;
        }
        this.f12725a.T0(i10, 2);
        int iK = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iK += CodedOutputStream.k(((Double) list.get(i12)).doubleValue());
        }
        this.f12725a.V0(iK);
        while (i11 < list.size()) {
            this.f12725a.o0(((Double) list.get(i11)).doubleValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void H(int i10, int i11) {
        this.f12725a.N0(i10, i11);
    }

    @Override // com.google.protobuf.Writer
    public void I(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f12725a.l0(i10, (ByteString) list.get(i11));
        }
    }

    @Override // com.google.protobuf.Writer
    public void J(int i10, List list, y0 y0Var) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            L(i10, list.get(i11), y0Var);
        }
    }

    @Override // com.google.protobuf.Writer
    public void K(int i10, List list, y0 y0Var) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            M(i10, list.get(i11), y0Var);
        }
    }

    @Override // com.google.protobuf.Writer
    public void L(int i10, Object obj, y0 y0Var) {
        this.f12725a.F0(i10, (k0) obj, y0Var);
    }

    @Override // com.google.protobuf.Writer
    public void M(int i10, Object obj, y0 y0Var) {
        this.f12725a.y0(i10, (k0) obj, y0Var);
    }

    @Override // com.google.protobuf.Writer
    public void N(int i10, ByteString byteString) {
        this.f12725a.l0(i10, byteString);
    }

    @Override // com.google.protobuf.Writer
    public void O(int i10, e0.a aVar, Map map) {
        if (this.f12725a.b0()) {
            T(i10, aVar, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f12725a.T0(i10, 2);
            this.f12725a.V0(e0.b(aVar, entry.getKey(), entry.getValue()));
            e0.e(this.f12725a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.protobuf.Writer
    public void a(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f12725a.v0(i10, ((Float) list.get(i11)).floatValue());
                i11++;
            }
            return;
        }
        this.f12725a.T0(i10, 2);
        int iS = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iS += CodedOutputStream.s(((Float) list.get(i12)).floatValue());
        }
        this.f12725a.V0(iS);
        while (i11 < list.size()) {
            this.f12725a.w0(((Float) list.get(i11)).floatValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void b(int i10, int i11) {
        this.f12725a.U0(i10, i11);
    }

    @Override // com.google.protobuf.Writer
    public final void c(int i10, Object obj) {
        if (obj instanceof ByteString) {
            this.f12725a.I0(i10, (ByteString) obj);
        } else {
            this.f12725a.H0(i10, (k0) obj);
        }
    }

    @Override // com.google.protobuf.Writer
    public void d(int i10, int i11) {
        this.f12725a.r0(i10, i11);
    }

    @Override // com.google.protobuf.Writer
    public void e(int i10, double d10) {
        this.f12725a.n0(i10, d10);
    }

    @Override // com.google.protobuf.Writer
    public void f(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f12725a.L0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f12725a.T0(i10, 2);
        int iL = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iL += CodedOutputStream.L(((Long) list.get(i12)).longValue());
        }
        this.f12725a.V0(iL);
        while (i11 < list.size()) {
            this.f12725a.M0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void g(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f12725a.W0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f12725a.T0(i10, 2);
        int iW = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iW += CodedOutputStream.W(((Long) list.get(i12)).longValue());
        }
        this.f12725a.V0(iW);
        while (i11 < list.size()) {
            this.f12725a.X0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void h(int i10, long j10) {
        this.f12725a.t0(i10, j10);
    }

    @Override // com.google.protobuf.Writer
    public Writer.FieldOrder i() {
        return Writer.FieldOrder.ASCENDING;
    }

    @Override // com.google.protobuf.Writer
    public void j(int i10, List list) {
        int i11 = 0;
        if (!(list instanceof a0)) {
            while (i11 < list.size()) {
                this.f12725a.R0(i10, (String) list.get(i11));
                i11++;
            }
        } else {
            a0 a0Var = (a0) list;
            while (i11 < list.size()) {
                V(i10, a0Var.o(i11));
                i11++;
            }
        }
    }

    @Override // com.google.protobuf.Writer
    public void k(int i10, String str) {
        this.f12725a.R0(i10, str);
    }

    @Override // com.google.protobuf.Writer
    public void l(int i10, long j10) {
        this.f12725a.W0(i10, j10);
    }

    @Override // com.google.protobuf.Writer
    public void m(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f12725a.B0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f12725a.T0(i10, 2);
        int iX = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iX += CodedOutputStream.x(((Integer) list.get(i12)).intValue());
        }
        this.f12725a.V0(iX);
        while (i11 < list.size()) {
            this.f12725a.C0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void n(int i10, long j10) {
        this.f12725a.D0(i10, j10);
    }

    @Override // com.google.protobuf.Writer
    public void o(int i10, boolean z10) {
        this.f12725a.h0(i10, z10);
    }

    @Override // com.google.protobuf.Writer
    public void p(int i10, int i11) {
        this.f12725a.J0(i10, i11);
    }

    @Override // com.google.protobuf.Writer
    public void q(int i10) {
        this.f12725a.T0(i10, 3);
    }

    @Override // com.google.protobuf.Writer
    public void r(int i10, int i11) {
        this.f12725a.B0(i10, i11);
    }

    @Override // com.google.protobuf.Writer
    public void s(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f12725a.t0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f12725a.T0(i10, 2);
        int iQ = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iQ += CodedOutputStream.q(((Long) list.get(i12)).longValue());
        }
        this.f12725a.V0(iQ);
        while (i11 < list.size()) {
            this.f12725a.u0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void t(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f12725a.J0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f12725a.T0(i10, 2);
        int iJ = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iJ += CodedOutputStream.J(((Integer) list.get(i12)).intValue());
        }
        this.f12725a.V0(iJ);
        while (i11 < list.size()) {
            this.f12725a.K0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void u(int i10, long j10) {
        this.f12725a.L0(i10, j10);
    }

    @Override // com.google.protobuf.Writer
    public void v(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f12725a.r0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f12725a.T0(i10, 2);
        int iO = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iO += CodedOutputStream.o(((Integer) list.get(i12)).intValue());
        }
        this.f12725a.V0(iO);
        while (i11 < list.size()) {
            this.f12725a.s0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void w(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f12725a.h0(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        this.f12725a.T0(i10, 2);
        int iF = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iF += CodedOutputStream.f(((Boolean) list.get(i12)).booleanValue());
        }
        this.f12725a.V0(iF);
        while (i11 < list.size()) {
            this.f12725a.i0(((Boolean) list.get(i11)).booleanValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void x(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f12725a.U0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f12725a.T0(i10, 2);
        int iU = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iU += CodedOutputStream.U(((Integer) list.get(i12)).intValue());
        }
        this.f12725a.V0(iU);
        while (i11 < list.size()) {
            this.f12725a.V0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void y(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f12725a.P0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f12725a.T0(i10, 2);
        int iP = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iP += CodedOutputStream.P(((Long) list.get(i12)).longValue());
        }
        this.f12725a.V0(iP);
        while (i11 < list.size()) {
            this.f12725a.Q0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void z(int i10, long j10) {
        this.f12725a.P0(i10, j10);
    }
}

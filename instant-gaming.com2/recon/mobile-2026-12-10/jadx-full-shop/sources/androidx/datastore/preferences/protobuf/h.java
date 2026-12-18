package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class h implements Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CodedOutputStream f3237a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3238a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f3238a = iArr;
            try {
                iArr[WireFormat.FieldType.f3155l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3238a[WireFormat.FieldType.f3154k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3238a[WireFormat.FieldType.f3152i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3238a[WireFormat.FieldType.f3162s.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3238a[WireFormat.FieldType.f3164u.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3238a[WireFormat.FieldType.f3160q.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3238a[WireFormat.FieldType.f3153j.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3238a[WireFormat.FieldType.f3150e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3238a[WireFormat.FieldType.f3163t.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3238a[WireFormat.FieldType.f3165v.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3238a[WireFormat.FieldType.f3151h.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3238a[WireFormat.FieldType.f3156m.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private h(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) q.b(codedOutputStream, "output");
        this.f3237a = codedOutputStream2;
        codedOutputStream2.f3074a = this;
    }

    public static h P(CodedOutputStream codedOutputStream) {
        h hVar = codedOutputStream.f3074a;
        return hVar != null ? hVar : new h(codedOutputStream);
    }

    private void Q(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f3237a.a0(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        this.f3237a.M0(i10, 2);
        int iD = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iD += CodedOutputStream.d(((Boolean) list.get(i12)).booleanValue());
        }
        this.f3237a.O0(iD);
        while (i11 < list.size()) {
            this.f3237a.b0(((Boolean) list.get(i11)).booleanValue());
            i11++;
        }
    }

    private void R(int i10, boolean z10, Object obj, w.a aVar) {
        this.f3237a.M0(i10, 2);
        this.f3237a.O0(w.b(aVar, Boolean.valueOf(z10), obj));
        w.e(this.f3237a, aVar, Boolean.valueOf(z10), obj);
    }

    private void S(int i10, w.a aVar, Map map) {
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
            this.f3237a.M0(i10, 2);
            this.f3237a.O0(w.b(aVar, Integer.valueOf(i13), obj));
            w.e(this.f3237a, aVar, Integer.valueOf(i13), obj);
        }
    }

    private void T(int i10, w.a aVar, Map map) {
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
            this.f3237a.M0(i10, 2);
            this.f3237a.O0(w.b(aVar, Long.valueOf(j10), obj));
            w.e(this.f3237a, aVar, Long.valueOf(j10), obj);
        }
    }

    private void U(int i10, w.a aVar, Map map) {
        switch (a.f3238a[aVar.f3306a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    R(i10, false, obj, aVar);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    R(i10, true, obj2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                S(i10, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                T(i10, aVar, map);
                return;
            case 12:
                V(i10, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f3306a);
        }
    }

    private void V(int i10, w.a aVar, Map map) {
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
            this.f3237a.M0(i10, 2);
            this.f3237a.O0(w.b(aVar, str, obj));
            w.e(this.f3237a, aVar, str, obj);
        }
    }

    private void W(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f3237a.g0(i10, ((Double) list.get(i11)).doubleValue());
                i11++;
            }
            return;
        }
        this.f3237a.M0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += CodedOutputStream.i(((Double) list.get(i13)).doubleValue());
        }
        this.f3237a.O0(i12);
        while (i11 < list.size()) {
            this.f3237a.h0(((Double) list.get(i11)).doubleValue());
            i11++;
        }
    }

    private void X(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f3237a.i0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f3237a.M0(i10, 2);
        int iK = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iK += CodedOutputStream.k(((Integer) list.get(i12)).intValue());
        }
        this.f3237a.O0(iK);
        while (i11 < list.size()) {
            this.f3237a.j0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    private void Y(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f3237a.k0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f3237a.M0(i10, 2);
        int iM = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM += CodedOutputStream.m(((Integer) list.get(i12)).intValue());
        }
        this.f3237a.O0(iM);
        while (i11 < list.size()) {
            this.f3237a.l0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    private void Z(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f3237a.m0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f3237a.M0(i10, 2);
        int iO = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iO += CodedOutputStream.o(((Long) list.get(i12)).longValue());
        }
        this.f3237a.O0(iO);
        while (i11 < list.size()) {
            this.f3237a.n0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    private void a0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f3237a.o0(i10, ((Float) list.get(i11)).floatValue());
                i11++;
            }
            return;
        }
        this.f3237a.M0(i10, 2);
        int iQ = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iQ += CodedOutputStream.q(((Float) list.get(i12)).floatValue());
        }
        this.f3237a.O0(iQ);
        while (i11 < list.size()) {
            this.f3237a.p0(((Float) list.get(i11)).floatValue());
            i11++;
        }
    }

    private void b0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f3237a.u0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f3237a.M0(i10, 2);
        int iV = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iV += CodedOutputStream.v(((Integer) list.get(i12)).intValue());
        }
        this.f3237a.O0(iV);
        while (i11 < list.size()) {
            this.f3237a.v0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    private void c0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f3237a.w0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f3237a.M0(i10, 2);
        int iX = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iX += CodedOutputStream.x(((Long) list.get(i12)).longValue());
        }
        this.f3237a.O0(iX);
        while (i11 < list.size()) {
            this.f3237a.x0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    private void d0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f3237a.C0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f3237a.M0(i10, 2);
        int iF = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iF += CodedOutputStream.F(((Integer) list.get(i12)).intValue());
        }
        this.f3237a.O0(iF);
        while (i11 < list.size()) {
            this.f3237a.D0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    private void e0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f3237a.E0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f3237a.M0(i10, 2);
        int iH = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iH += CodedOutputStream.H(((Long) list.get(i12)).longValue());
        }
        this.f3237a.O0(iH);
        while (i11 < list.size()) {
            this.f3237a.F0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    private void g0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f3237a.I0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f3237a.M0(i10, 2);
        int iL = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iL += CodedOutputStream.L(((Long) list.get(i12)).longValue());
        }
        this.f3237a.O0(iL);
        while (i11 < list.size()) {
            this.f3237a.J0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    private void i0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f3237a.P0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f3237a.M0(i10, 2);
        int iS = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iS += CodedOutputStream.S(((Long) list.get(i12)).longValue());
        }
        this.f3237a.O0(iS);
        while (i11 < list.size()) {
            this.f3237a.Q0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void A(int i10, float f10) {
        this.f3237a.o0(i10, f10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void B(int i10) {
        this.f3237a.M0(i10, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void C(int i10, List list, boolean z10) {
        f0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void D(int i10, int i11) {
        this.f3237a.i0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void E(int i10, List list, boolean z10) {
        c0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void F(int i10, List list, boolean z10) {
        X(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void G(int i10, List list, boolean z10) {
        W(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void H(int i10, int i11) {
        this.f3237a.G0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void I(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f3237a.e0(i10, (ByteString) list.get(i11));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void J(int i10, List list, p0 p0Var) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            M(i10, list.get(i11), p0Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void K(int i10, List list, p0 p0Var) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            O(i10, list.get(i11), p0Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void L(int i10, ByteString byteString) {
        this.f3237a.e0(i10, byteString);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void M(int i10, Object obj, p0 p0Var) {
        this.f3237a.y0(i10, (c0) obj, p0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void N(int i10, w.a aVar, Map map) {
        if (this.f3237a.X()) {
            U(i10, aVar, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f3237a.M0(i10, 2);
            this.f3237a.O0(w.b(aVar, entry.getKey(), entry.getValue()));
            w.e(this.f3237a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void O(int i10, Object obj, p0 p0Var) {
        this.f3237a.r0(i10, (c0) obj, p0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void a(int i10, List list, boolean z10) {
        a0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void b(int i10, int i11) {
        this.f3237a.N0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void c(int i10, Object obj) {
        if (obj instanceof ByteString) {
            this.f3237a.B0(i10, (ByteString) obj);
        } else {
            this.f3237a.A0(i10, (c0) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void d(int i10, int i11) {
        this.f3237a.k0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void e(int i10, double d10) {
        this.f3237a.g0(i10, d10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void f(int i10, List list, boolean z10) {
        e0(i10, list, z10);
    }

    public void f0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f3237a.G0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f3237a.M0(i10, 2);
        int iJ = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iJ += CodedOutputStream.J(((Integer) list.get(i12)).intValue());
        }
        this.f3237a.O0(iJ);
        while (i11 < list.size()) {
            this.f3237a.H0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void g(int i10, List list, boolean z10) {
        i0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void h(int i10, long j10) {
        this.f3237a.m0(i10, j10);
    }

    public void h0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f3237a.N0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f3237a.M0(i10, 2);
        int iQ = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iQ += CodedOutputStream.Q(((Integer) list.get(i12)).intValue());
        }
        this.f3237a.O0(iQ);
        while (i11 < list.size()) {
            this.f3237a.O0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public Writer.FieldOrder i() {
        return Writer.FieldOrder.ASCENDING;
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void j(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f3237a.K0(i10, (String) list.get(i11));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void k(int i10, String str) {
        this.f3237a.K0(i10, str);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void l(int i10, long j10) {
        this.f3237a.P0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void m(int i10, List list, boolean z10) {
        b0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void n(int i10, long j10) {
        this.f3237a.w0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void o(int i10, boolean z10) {
        this.f3237a.a0(i10, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void p(int i10, int i11) {
        this.f3237a.C0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void q(int i10) {
        this.f3237a.M0(i10, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void r(int i10, int i11) {
        this.f3237a.u0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void s(int i10, List list, boolean z10) {
        Z(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void t(int i10, List list, boolean z10) {
        d0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void u(int i10, long j10) {
        this.f3237a.E0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void v(int i10, List list, boolean z10) {
        Y(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void w(int i10, List list, boolean z10) {
        Q(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void x(int i10, List list, boolean z10) {
        h0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void y(int i10, List list, boolean z10) {
        g0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public void z(int i10, long j10) {
        this.f3237a.I0(i10, j10);
    }
}

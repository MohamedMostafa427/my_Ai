package androidx.datastore.preferences.protobuf;

import com.google.android.gms.common.api.Api;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class g implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f3228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3231d = 0;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3232a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f3232a = iArr;
            try {
                iArr[WireFormat.FieldType.f3155l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3232a[WireFormat.FieldType.f3159p.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3232a[WireFormat.FieldType.f3148a.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3232a[WireFormat.FieldType.f3161r.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3232a[WireFormat.FieldType.f3154k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3232a[WireFormat.FieldType.f3153j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3232a[WireFormat.FieldType.f3149c.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3232a[WireFormat.FieldType.f3152i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3232a[WireFormat.FieldType.f3150e.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3232a[WireFormat.FieldType.f3158o.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3232a[WireFormat.FieldType.f3162s.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3232a[WireFormat.FieldType.f3163t.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3232a[WireFormat.FieldType.f3164u.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3232a[WireFormat.FieldType.f3165v.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3232a[WireFormat.FieldType.f3156m.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3232a[WireFormat.FieldType.f3160q.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3232a[WireFormat.FieldType.f3151h.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private g(f fVar) {
        f fVar2 = (f) q.b(fVar, "input");
        this.f3228a = fVar2;
        fVar2.f3190d = this;
    }

    public static g O(f fVar) {
        g gVar = fVar.f3190d;
        return gVar != null ? gVar : new g(fVar);
    }

    private void P(Object obj, p0 p0Var, k kVar) {
        int i10 = this.f3230c;
        this.f3230c = WireFormat.c(WireFormat.a(this.f3229b), 4);
        try {
            p0Var.h(obj, this, kVar);
            if (this.f3229b != this.f3230c) {
                throw InvalidProtocolBufferException.h();
            }
            this.f3230c = i10;
        } catch (Throwable th) {
            this.f3230c = i10;
            throw th;
        }
    }

    private void Q(Object obj, p0 p0Var, k kVar) throws InvalidProtocolBufferException {
        int iD = this.f3228a.D();
        f fVar = this.f3228a;
        if (fVar.f3187a >= fVar.f3188b) {
            throw InvalidProtocolBufferException.i();
        }
        int iM = fVar.m(iD);
        this.f3228a.f3187a++;
        p0Var.h(obj, this, kVar);
        this.f3228a.a(0);
        f fVar2 = this.f3228a;
        fVar2.f3187a--;
        fVar2.l(iM);
    }

    private Object R(WireFormat.FieldType fieldType, Class cls, k kVar) {
        switch (a.f3232a[fieldType.ordinal()]) {
            case 1:
                return Boolean.valueOf(i());
            case 2:
                return z();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(q());
            case 5:
                return Integer.valueOf(h());
            case 6:
                return Long.valueOf(d());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(B());
            case 9:
                return Long.valueOf(G());
            case 10:
                return U(cls, kVar);
            case 11:
                return Integer.valueOf(D());
            case 12:
                return Long.valueOf(j());
            case 13:
                return Integer.valueOf(s());
            case 14:
                return Long.valueOf(t());
            case 15:
                return H();
            case 16:
                return Integer.valueOf(l());
            case 17:
                return Long.valueOf(c());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private Object S(p0 p0Var, k kVar) {
        Object objF = p0Var.f();
        P(objF, p0Var, kVar);
        p0Var.b(objF);
        return objF;
    }

    private Object T(p0 p0Var, k kVar) throws InvalidProtocolBufferException {
        Object objF = p0Var.f();
        Q(objF, p0Var, kVar);
        p0Var.b(objF);
        return objF;
    }

    private void W(int i10) throws InvalidProtocolBufferException {
        if (this.f3228a.e() != i10) {
            throw InvalidProtocolBufferException.m();
        }
    }

    private void X(int i10) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if (WireFormat.b(this.f3229b) != i10) {
            throw InvalidProtocolBufferException.e();
        }
    }

    private void Y(int i10) throws InvalidProtocolBufferException {
        if ((i10 & 3) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    private void Z(int i10) throws InvalidProtocolBufferException {
        if ((i10 & 7) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void A(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3229b);
        if (iB == 2) {
            int iD = this.f3228a.D();
            Y(iD);
            int iE = this.f3228a.e() + iD;
            do {
                list.add(Float.valueOf(this.f3228a.t()));
            } while (this.f3228a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(Float.valueOf(this.f3228a.t()));
            if (this.f3228a.f()) {
                return;
            } else {
                iC = this.f3228a.C();
            }
        } while (iC == this.f3229b);
        this.f3231d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int B() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3228a.u();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public boolean C() {
        int i10;
        if (this.f3228a.f() || (i10 = this.f3229b) == this.f3230c) {
            return false;
        }
        return this.f3228a.F(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int D() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(5);
        return this.f3228a.w();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void E(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iC;
        if (WireFormat.b(this.f3229b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(z());
            if (this.f3228a.f()) {
                return;
            } else {
                iC = this.f3228a.C();
            }
        } while (iC == this.f3229b);
        this.f3231d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void F(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3229b);
        if (iB == 1) {
            do {
                list.add(Double.valueOf(this.f3228a.p()));
                if (this.f3228a.f()) {
                    return;
                } else {
                    iC = this.f3228a.C();
                }
            } while (iC == this.f3229b);
            this.f3231d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD = this.f3228a.D();
        Z(iD);
        int iE = this.f3228a.e() + iD;
        do {
            list.add(Double.valueOf(this.f3228a.p()));
        } while (this.f3228a.e() < iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public long G() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3228a.v();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public String H() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(2);
        return this.f3228a.B();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void I(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3229b);
        if (iB == 1) {
            do {
                list.add(Long.valueOf(this.f3228a.s()));
                if (this.f3228a.f()) {
                    return;
                } else {
                    iC = this.f3228a.C();
                }
            } while (iC == this.f3229b);
            this.f3231d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD = this.f3228a.D();
        Z(iD);
        int iE = this.f3228a.e() + iD;
        do {
            list.add(Long.valueOf(this.f3228a.s()));
        } while (this.f3228a.e() < iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void J(Object obj, p0 p0Var, k kVar) throws InvalidProtocolBufferException {
        X(2);
        Q(obj, p0Var, kVar);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void K(Map map, w.a aVar, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(2);
        int iM = this.f3228a.m(this.f3228a.D());
        Object objR = aVar.f3307b;
        Object objR2 = aVar.f3309d;
        while (true) {
            try {
                int iW = w();
                if (iW == Integer.MAX_VALUE || this.f3228a.f()) {
                    break;
                }
                if (iW == 1) {
                    objR = R(aVar.f3306a, null, null);
                } else if (iW != 2) {
                    try {
                        if (!C()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!C()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objR2 = R(aVar.f3308c, aVar.f3309d.getClass(), kVar);
                }
            } catch (Throwable th) {
                this.f3228a.l(iM);
                throw th;
            }
        }
        map.put(objR, objR2);
        this.f3228a.l(iM);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void L(Object obj, p0 p0Var, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(3);
        P(obj, p0Var, kVar);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void M(List list, p0 p0Var, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iC;
        if (WireFormat.b(this.f3229b) != 3) {
            throw InvalidProtocolBufferException.e();
        }
        int i10 = this.f3229b;
        do {
            list.add(S(p0Var, kVar));
            if (this.f3228a.f() || this.f3231d != 0) {
                return;
            } else {
                iC = this.f3228a.C();
            }
        } while (iC == i10);
        this.f3231d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void N(List list, p0 p0Var, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iC;
        if (WireFormat.b(this.f3229b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int i10 = this.f3229b;
        do {
            list.add(T(p0Var, kVar));
            if (this.f3228a.f() || this.f3231d != 0) {
                return;
            } else {
                iC = this.f3228a.C();
            }
        } while (iC == i10);
        this.f3231d = iC;
    }

    public Object U(Class cls, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(2);
        return T(l0.a().c(cls), kVar);
    }

    public void V(List list, boolean z10) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iC;
        if (WireFormat.b(this.f3229b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(z10 ? H() : v());
            if (this.f3228a.f()) {
                return;
            } else {
                iC = this.f3228a.C();
            }
        } while (iC == this.f3229b);
        this.f3231d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int a() {
        return this.f3229b;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void b(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3229b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f3228a.y()));
                if (this.f3228a.f()) {
                    return;
                } else {
                    iC = this.f3228a.C();
                }
            } while (iC == this.f3229b);
            this.f3231d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3228a.e() + this.f3228a.D();
        do {
            list.add(Integer.valueOf(this.f3228a.y()));
        } while (this.f3228a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public long c() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3228a.E();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public long d() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(1);
        return this.f3228a.s();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void e(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3229b);
        if (iB == 2) {
            int iD = this.f3228a.D();
            Y(iD);
            int iE = this.f3228a.e() + iD;
            do {
                list.add(Integer.valueOf(this.f3228a.w()));
            } while (this.f3228a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(Integer.valueOf(this.f3228a.w()));
            if (this.f3228a.f()) {
                return;
            } else {
                iC = this.f3228a.C();
            }
        } while (iC == this.f3229b);
        this.f3231d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void f(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3229b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f3228a.z()));
                if (this.f3228a.f()) {
                    return;
                } else {
                    iC = this.f3228a.C();
                }
            } while (iC == this.f3229b);
            this.f3231d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3228a.e() + this.f3228a.D();
        do {
            list.add(Long.valueOf(this.f3228a.z()));
        } while (this.f3228a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void g(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3229b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f3228a.D()));
                if (this.f3228a.f()) {
                    return;
                } else {
                    iC = this.f3228a.C();
                }
            } while (iC == this.f3229b);
            this.f3231d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3228a.e() + this.f3228a.D();
        do {
            list.add(Integer.valueOf(this.f3228a.D()));
        } while (this.f3228a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int h() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(5);
        return this.f3228a.r();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public boolean i() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3228a.n();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public long j() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(1);
        return this.f3228a.x();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void k(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3229b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f3228a.E()));
                if (this.f3228a.f()) {
                    return;
                } else {
                    iC = this.f3228a.C();
                }
            } while (iC == this.f3229b);
            this.f3231d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3228a.e() + this.f3228a.D();
        do {
            list.add(Long.valueOf(this.f3228a.E()));
        } while (this.f3228a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int l() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3228a.D();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void m(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3229b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f3228a.v()));
                if (this.f3228a.f()) {
                    return;
                } else {
                    iC = this.f3228a.C();
                }
            } while (iC == this.f3229b);
            this.f3231d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3228a.e() + this.f3228a.D();
        do {
            list.add(Long.valueOf(this.f3228a.v()));
        } while (this.f3228a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void n(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3229b);
        if (iB == 1) {
            do {
                list.add(Long.valueOf(this.f3228a.x()));
                if (this.f3228a.f()) {
                    return;
                } else {
                    iC = this.f3228a.C();
                }
            } while (iC == this.f3229b);
            this.f3231d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD = this.f3228a.D();
        Z(iD);
        int iE = this.f3228a.e() + iD;
        do {
            list.add(Long.valueOf(this.f3228a.x()));
        } while (this.f3228a.e() < iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void o(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3229b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f3228a.u()));
                if (this.f3228a.f()) {
                    return;
                } else {
                    iC = this.f3228a.C();
                }
            } while (iC == this.f3229b);
            this.f3231d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3228a.e() + this.f3228a.D();
        do {
            list.add(Integer.valueOf(this.f3228a.u()));
        } while (this.f3228a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void p(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3229b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f3228a.q()));
                if (this.f3228a.f()) {
                    return;
                } else {
                    iC = this.f3228a.C();
                }
            } while (iC == this.f3229b);
            this.f3231d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3228a.e() + this.f3228a.D();
        do {
            list.add(Integer.valueOf(this.f3228a.q()));
        } while (this.f3228a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int q() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3228a.q();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void r(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3229b);
        if (iB == 2) {
            int iD = this.f3228a.D();
            Y(iD);
            int iE = this.f3228a.e() + iD;
            do {
                list.add(Integer.valueOf(this.f3228a.r()));
            } while (this.f3228a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(Integer.valueOf(this.f3228a.r()));
            if (this.f3228a.f()) {
                return;
            } else {
                iC = this.f3228a.C();
            }
        } while (iC == this.f3229b);
        this.f3231d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(1);
        return this.f3228a.p();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(5);
        return this.f3228a.t();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int s() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3228a.y();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public long t() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3228a.z();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void u(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3229b);
        if (iB == 0) {
            do {
                list.add(Boolean.valueOf(this.f3228a.n()));
                if (this.f3228a.f()) {
                    return;
                } else {
                    iC = this.f3228a.C();
                }
            } while (iC == this.f3229b);
            this.f3231d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3228a.e() + this.f3228a.D();
        do {
            list.add(Boolean.valueOf(this.f3228a.n()));
        } while (this.f3228a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public String v() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(2);
        return this.f3228a.A();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int w() {
        int i10 = this.f3231d;
        if (i10 != 0) {
            this.f3229b = i10;
            this.f3231d = 0;
        } else {
            this.f3229b = this.f3228a.C();
        }
        int i11 = this.f3229b;
        return (i11 == 0 || i11 == this.f3230c) ? Api.BaseClientBuilder.API_PRIORITY_OTHER : WireFormat.a(i11);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void x(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void y(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public ByteString z() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(2);
        return this.f3228a.o();
    }
}

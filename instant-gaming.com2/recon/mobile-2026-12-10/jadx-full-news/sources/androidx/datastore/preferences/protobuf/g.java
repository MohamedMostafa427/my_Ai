package androidx.datastore.preferences.protobuf;

import com.google.android.gms.common.api.Api;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class g implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f3233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3236d = 0;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3237a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f3237a = iArr;
            try {
                iArr[WireFormat.FieldType.f3160l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3237a[WireFormat.FieldType.f3164p.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3237a[WireFormat.FieldType.f3153a.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3237a[WireFormat.FieldType.f3166r.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3237a[WireFormat.FieldType.f3159k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3237a[WireFormat.FieldType.f3158j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3237a[WireFormat.FieldType.f3154c.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3237a[WireFormat.FieldType.f3157i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3237a[WireFormat.FieldType.f3155e.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3237a[WireFormat.FieldType.f3163o.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3237a[WireFormat.FieldType.f3167s.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3237a[WireFormat.FieldType.f3168t.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3237a[WireFormat.FieldType.f3169u.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3237a[WireFormat.FieldType.f3170v.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3237a[WireFormat.FieldType.f3161m.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3237a[WireFormat.FieldType.f3165q.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3237a[WireFormat.FieldType.f3156h.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private g(f fVar) {
        f fVar2 = (f) q.b(fVar, "input");
        this.f3233a = fVar2;
        fVar2.f3195d = this;
    }

    public static g O(f fVar) {
        g gVar = fVar.f3195d;
        return gVar != null ? gVar : new g(fVar);
    }

    private void P(Object obj, p0 p0Var, k kVar) {
        int i10 = this.f3235c;
        this.f3235c = WireFormat.c(WireFormat.a(this.f3234b), 4);
        try {
            p0Var.h(obj, this, kVar);
            if (this.f3234b != this.f3235c) {
                throw InvalidProtocolBufferException.h();
            }
            this.f3235c = i10;
        } catch (Throwable th) {
            this.f3235c = i10;
            throw th;
        }
    }

    private void Q(Object obj, p0 p0Var, k kVar) throws InvalidProtocolBufferException {
        int iD = this.f3233a.D();
        f fVar = this.f3233a;
        if (fVar.f3192a >= fVar.f3193b) {
            throw InvalidProtocolBufferException.i();
        }
        int iM = fVar.m(iD);
        this.f3233a.f3192a++;
        p0Var.h(obj, this, kVar);
        this.f3233a.a(0);
        f fVar2 = this.f3233a;
        fVar2.f3192a--;
        fVar2.l(iM);
    }

    private Object R(WireFormat.FieldType fieldType, Class cls, k kVar) {
        switch (a.f3237a[fieldType.ordinal()]) {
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
        if (this.f3233a.e() != i10) {
            throw InvalidProtocolBufferException.m();
        }
    }

    private void X(int i10) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if (WireFormat.b(this.f3234b) != i10) {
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
        int iB = WireFormat.b(this.f3234b);
        if (iB == 2) {
            int iD = this.f3233a.D();
            Y(iD);
            int iE = this.f3233a.e() + iD;
            do {
                list.add(Float.valueOf(this.f3233a.t()));
            } while (this.f3233a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(Float.valueOf(this.f3233a.t()));
            if (this.f3233a.f()) {
                return;
            } else {
                iC = this.f3233a.C();
            }
        } while (iC == this.f3234b);
        this.f3236d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int B() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3233a.u();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public boolean C() {
        int i10;
        if (this.f3233a.f() || (i10 = this.f3234b) == this.f3235c) {
            return false;
        }
        return this.f3233a.F(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int D() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(5);
        return this.f3233a.w();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void E(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iC;
        if (WireFormat.b(this.f3234b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(z());
            if (this.f3233a.f()) {
                return;
            } else {
                iC = this.f3233a.C();
            }
        } while (iC == this.f3234b);
        this.f3236d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void F(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3234b);
        if (iB == 1) {
            do {
                list.add(Double.valueOf(this.f3233a.p()));
                if (this.f3233a.f()) {
                    return;
                } else {
                    iC = this.f3233a.C();
                }
            } while (iC == this.f3234b);
            this.f3236d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD = this.f3233a.D();
        Z(iD);
        int iE = this.f3233a.e() + iD;
        do {
            list.add(Double.valueOf(this.f3233a.p()));
        } while (this.f3233a.e() < iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public long G() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3233a.v();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public String H() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(2);
        return this.f3233a.B();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void I(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3234b);
        if (iB == 1) {
            do {
                list.add(Long.valueOf(this.f3233a.s()));
                if (this.f3233a.f()) {
                    return;
                } else {
                    iC = this.f3233a.C();
                }
            } while (iC == this.f3234b);
            this.f3236d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD = this.f3233a.D();
        Z(iD);
        int iE = this.f3233a.e() + iD;
        do {
            list.add(Long.valueOf(this.f3233a.s()));
        } while (this.f3233a.e() < iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void J(Object obj, p0 p0Var, k kVar) throws InvalidProtocolBufferException {
        X(2);
        Q(obj, p0Var, kVar);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void K(Map map, w.a aVar, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(2);
        int iM = this.f3233a.m(this.f3233a.D());
        Object objR = aVar.f3312b;
        Object objR2 = aVar.f3314d;
        while (true) {
            try {
                int iW = w();
                if (iW == Integer.MAX_VALUE || this.f3233a.f()) {
                    break;
                }
                if (iW == 1) {
                    objR = R(aVar.f3311a, null, null);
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
                    objR2 = R(aVar.f3313c, aVar.f3314d.getClass(), kVar);
                }
            } catch (Throwable th) {
                this.f3233a.l(iM);
                throw th;
            }
        }
        map.put(objR, objR2);
        this.f3233a.l(iM);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void L(Object obj, p0 p0Var, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(3);
        P(obj, p0Var, kVar);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void M(List list, p0 p0Var, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iC;
        if (WireFormat.b(this.f3234b) != 3) {
            throw InvalidProtocolBufferException.e();
        }
        int i10 = this.f3234b;
        do {
            list.add(S(p0Var, kVar));
            if (this.f3233a.f() || this.f3236d != 0) {
                return;
            } else {
                iC = this.f3233a.C();
            }
        } while (iC == i10);
        this.f3236d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void N(List list, p0 p0Var, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iC;
        if (WireFormat.b(this.f3234b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int i10 = this.f3234b;
        do {
            list.add(T(p0Var, kVar));
            if (this.f3233a.f() || this.f3236d != 0) {
                return;
            } else {
                iC = this.f3233a.C();
            }
        } while (iC == i10);
        this.f3236d = iC;
    }

    public Object U(Class cls, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(2);
        return T(l0.a().c(cls), kVar);
    }

    public void V(List list, boolean z10) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iC;
        if (WireFormat.b(this.f3234b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(z10 ? H() : v());
            if (this.f3233a.f()) {
                return;
            } else {
                iC = this.f3233a.C();
            }
        } while (iC == this.f3234b);
        this.f3236d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int a() {
        return this.f3234b;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void b(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3234b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f3233a.y()));
                if (this.f3233a.f()) {
                    return;
                } else {
                    iC = this.f3233a.C();
                }
            } while (iC == this.f3234b);
            this.f3236d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3233a.e() + this.f3233a.D();
        do {
            list.add(Integer.valueOf(this.f3233a.y()));
        } while (this.f3233a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public long c() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3233a.E();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public long d() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(1);
        return this.f3233a.s();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void e(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3234b);
        if (iB == 2) {
            int iD = this.f3233a.D();
            Y(iD);
            int iE = this.f3233a.e() + iD;
            do {
                list.add(Integer.valueOf(this.f3233a.w()));
            } while (this.f3233a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(Integer.valueOf(this.f3233a.w()));
            if (this.f3233a.f()) {
                return;
            } else {
                iC = this.f3233a.C();
            }
        } while (iC == this.f3234b);
        this.f3236d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void f(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3234b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f3233a.z()));
                if (this.f3233a.f()) {
                    return;
                } else {
                    iC = this.f3233a.C();
                }
            } while (iC == this.f3234b);
            this.f3236d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3233a.e() + this.f3233a.D();
        do {
            list.add(Long.valueOf(this.f3233a.z()));
        } while (this.f3233a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void g(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3234b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f3233a.D()));
                if (this.f3233a.f()) {
                    return;
                } else {
                    iC = this.f3233a.C();
                }
            } while (iC == this.f3234b);
            this.f3236d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3233a.e() + this.f3233a.D();
        do {
            list.add(Integer.valueOf(this.f3233a.D()));
        } while (this.f3233a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int h() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(5);
        return this.f3233a.r();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public boolean i() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3233a.n();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public long j() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(1);
        return this.f3233a.x();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void k(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3234b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f3233a.E()));
                if (this.f3233a.f()) {
                    return;
                } else {
                    iC = this.f3233a.C();
                }
            } while (iC == this.f3234b);
            this.f3236d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3233a.e() + this.f3233a.D();
        do {
            list.add(Long.valueOf(this.f3233a.E()));
        } while (this.f3233a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int l() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3233a.D();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void m(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3234b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f3233a.v()));
                if (this.f3233a.f()) {
                    return;
                } else {
                    iC = this.f3233a.C();
                }
            } while (iC == this.f3234b);
            this.f3236d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3233a.e() + this.f3233a.D();
        do {
            list.add(Long.valueOf(this.f3233a.v()));
        } while (this.f3233a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void n(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3234b);
        if (iB == 1) {
            do {
                list.add(Long.valueOf(this.f3233a.x()));
                if (this.f3233a.f()) {
                    return;
                } else {
                    iC = this.f3233a.C();
                }
            } while (iC == this.f3234b);
            this.f3236d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD = this.f3233a.D();
        Z(iD);
        int iE = this.f3233a.e() + iD;
        do {
            list.add(Long.valueOf(this.f3233a.x()));
        } while (this.f3233a.e() < iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void o(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3234b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f3233a.u()));
                if (this.f3233a.f()) {
                    return;
                } else {
                    iC = this.f3233a.C();
                }
            } while (iC == this.f3234b);
            this.f3236d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3233a.e() + this.f3233a.D();
        do {
            list.add(Integer.valueOf(this.f3233a.u()));
        } while (this.f3233a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void p(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3234b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f3233a.q()));
                if (this.f3233a.f()) {
                    return;
                } else {
                    iC = this.f3233a.C();
                }
            } while (iC == this.f3234b);
            this.f3236d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3233a.e() + this.f3233a.D();
        do {
            list.add(Integer.valueOf(this.f3233a.q()));
        } while (this.f3233a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int q() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3233a.q();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void r(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3234b);
        if (iB == 2) {
            int iD = this.f3233a.D();
            Y(iD);
            int iE = this.f3233a.e() + iD;
            do {
                list.add(Integer.valueOf(this.f3233a.r()));
            } while (this.f3233a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(Integer.valueOf(this.f3233a.r()));
            if (this.f3233a.f()) {
                return;
            } else {
                iC = this.f3233a.C();
            }
        } while (iC == this.f3234b);
        this.f3236d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(1);
        return this.f3233a.p();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(5);
        return this.f3233a.t();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int s() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3233a.y();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public long t() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f3233a.z();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public void u(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = WireFormat.b(this.f3234b);
        if (iB == 0) {
            do {
                list.add(Boolean.valueOf(this.f3233a.n()));
                if (this.f3233a.f()) {
                    return;
                } else {
                    iC = this.f3233a.C();
                }
            } while (iC == this.f3234b);
            this.f3236d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f3233a.e() + this.f3233a.D();
        do {
            list.add(Boolean.valueOf(this.f3233a.n()));
        } while (this.f3233a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public String v() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(2);
        return this.f3233a.A();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int w() {
        int i10 = this.f3236d;
        if (i10 != 0) {
            this.f3234b = i10;
            this.f3236d = 0;
        } else {
            this.f3234b = this.f3233a.C();
        }
        int i11 = this.f3234b;
        return (i11 == 0 || i11 == this.f3235c) ? Api.BaseClientBuilder.API_PRIORITY_OTHER : WireFormat.a(i11);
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
        return this.f3233a.o();
    }
}

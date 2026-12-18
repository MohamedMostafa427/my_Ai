package com.google.protobuf;

import com.google.android.gms.common.api.Api;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class i implements x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f12710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12713d = 0;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12714a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f12714a = iArr;
            try {
                iArr[WireFormat.FieldType.f12580l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12714a[WireFormat.FieldType.f12584p.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12714a[WireFormat.FieldType.f12573a.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12714a[WireFormat.FieldType.f12586r.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12714a[WireFormat.FieldType.f12579k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12714a[WireFormat.FieldType.f12578j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12714a[WireFormat.FieldType.f12574c.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12714a[WireFormat.FieldType.f12577i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12714a[WireFormat.FieldType.f12575e.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12714a[WireFormat.FieldType.f12583o.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f12714a[WireFormat.FieldType.f12587s.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f12714a[WireFormat.FieldType.f12588t.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f12714a[WireFormat.FieldType.f12589u.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f12714a[WireFormat.FieldType.f12590v.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f12714a[WireFormat.FieldType.f12581m.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f12714a[WireFormat.FieldType.f12585q.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f12714a[WireFormat.FieldType.f12576h.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private i(h hVar) {
        h hVar2 = (h) v.b(hVar, "input");
        this.f12710a = hVar2;
        hVar2.f12673d = this;
    }

    public static i Q(h hVar) {
        i iVar = hVar.f12673d;
        return iVar != null ? iVar : new i(hVar);
    }

    private void R(Object obj, y0 y0Var, n nVar) {
        int i10 = this.f12712c;
        this.f12712c = WireFormat.c(WireFormat.a(this.f12711b), 4);
        try {
            y0Var.i(obj, this, nVar);
            if (this.f12711b != this.f12712c) {
                throw InvalidProtocolBufferException.h();
            }
            this.f12712c = i10;
        } catch (Throwable th) {
            this.f12712c = i10;
            throw th;
        }
    }

    private void S(Object obj, y0 y0Var, n nVar) throws InvalidProtocolBufferException {
        int iG = this.f12710a.G();
        h hVar = this.f12710a;
        if (hVar.f12670a >= hVar.f12671b) {
            throw InvalidProtocolBufferException.i();
        }
        int iO = hVar.o(iG);
        this.f12710a.f12670a++;
        y0Var.i(obj, this, nVar);
        this.f12710a.a(0);
        h hVar2 = this.f12710a;
        hVar2.f12670a--;
        hVar2.n(iO);
    }

    private Object T(WireFormat.FieldType fieldType, Class cls, n nVar) {
        switch (a.f12714a[fieldType.ordinal()]) {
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
                return K(cls, nVar);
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

    private Object U(y0 y0Var, n nVar) {
        Object objF = y0Var.f();
        R(objF, y0Var, nVar);
        y0Var.b(objF);
        return objF;
    }

    private Object V(y0 y0Var, n nVar) throws InvalidProtocolBufferException {
        Object objF = y0Var.f();
        S(objF, y0Var, nVar);
        y0Var.b(objF);
        return objF;
    }

    private void X(int i10) throws InvalidProtocolBufferException {
        if (this.f12710a.e() != i10) {
            throw InvalidProtocolBufferException.m();
        }
    }

    private void Y(int i10) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if (WireFormat.b(this.f12711b) != i10) {
            throw InvalidProtocolBufferException.e();
        }
    }

    private void Z(int i10) throws InvalidProtocolBufferException {
        if ((i10 & 3) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    private void a0(int i10) throws InvalidProtocolBufferException {
        if ((i10 & 7) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    @Override // com.google.protobuf.x0
    public void A(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        if (!(list instanceof s)) {
            int iB = WireFormat.b(this.f12711b);
            if (iB == 2) {
                int iG = this.f12710a.G();
                Z(iG);
                int iE = this.f12710a.e() + iG;
                do {
                    list.add(Float.valueOf(this.f12710a.v()));
                } while (this.f12710a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Float.valueOf(this.f12710a.v()));
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF = this.f12710a.F();
                }
            } while (iF == this.f12711b);
            this.f12713d = iF;
            return;
        }
        s sVar = (s) list;
        int iB2 = WireFormat.b(this.f12711b);
        if (iB2 == 2) {
            int iG2 = this.f12710a.G();
            Z(iG2);
            int iE2 = this.f12710a.e() + iG2;
            do {
                sVar.g(this.f12710a.v());
            } while (this.f12710a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            sVar.g(this.f12710a.v());
            if (this.f12710a.f()) {
                return;
            } else {
                iF2 = this.f12710a.F();
            }
        } while (iF2 == this.f12711b);
        this.f12713d = iF2;
    }

    @Override // com.google.protobuf.x0
    public int B() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.f12710a.w();
    }

    @Override // com.google.protobuf.x0
    public boolean C() {
        int i10;
        if (this.f12710a.f() || (i10 = this.f12711b) == this.f12712c) {
            return false;
        }
        return this.f12710a.I(i10);
    }

    @Override // com.google.protobuf.x0
    public int D() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(5);
        return this.f12710a.z();
    }

    @Override // com.google.protobuf.x0
    public void E(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iF;
        if (WireFormat.b(this.f12711b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(z());
            if (this.f12710a.f()) {
                return;
            } else {
                iF = this.f12710a.F();
            }
        } while (iF == this.f12711b);
        this.f12713d = iF;
    }

    @Override // com.google.protobuf.x0
    public void F(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        if (!(list instanceof k)) {
            int iB = WireFormat.b(this.f12711b);
            if (iB == 1) {
                do {
                    list.add(Double.valueOf(this.f12710a.r()));
                    if (this.f12710a.f()) {
                        return;
                    } else {
                        iF = this.f12710a.F();
                    }
                } while (iF == this.f12711b);
                this.f12713d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iG = this.f12710a.G();
            a0(iG);
            int iE = this.f12710a.e() + iG;
            do {
                list.add(Double.valueOf(this.f12710a.r()));
            } while (this.f12710a.e() < iE);
            return;
        }
        k kVar = (k) list;
        int iB2 = WireFormat.b(this.f12711b);
        if (iB2 == 1) {
            do {
                kVar.g(this.f12710a.r());
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF2 = this.f12710a.F();
                }
            } while (iF2 == this.f12711b);
            this.f12713d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iG2 = this.f12710a.G();
        a0(iG2);
        int iE2 = this.f12710a.e() + iG2;
        do {
            kVar.g(this.f12710a.r());
        } while (this.f12710a.e() < iE2);
    }

    @Override // com.google.protobuf.x0
    public long G() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.f12710a.x();
    }

    @Override // com.google.protobuf.x0
    public String H() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        return this.f12710a.E();
    }

    @Override // com.google.protobuf.x0
    public void I(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        if (!(list instanceof c0)) {
            int iB = WireFormat.b(this.f12711b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f12710a.u()));
                    if (this.f12710a.f()) {
                        return;
                    } else {
                        iF = this.f12710a.F();
                    }
                } while (iF == this.f12711b);
                this.f12713d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iG = this.f12710a.G();
            a0(iG);
            int iE = this.f12710a.e() + iG;
            do {
                list.add(Long.valueOf(this.f12710a.u()));
            } while (this.f12710a.e() < iE);
            return;
        }
        c0 c0Var = (c0) list;
        int iB2 = WireFormat.b(this.f12711b);
        if (iB2 == 1) {
            do {
                c0Var.h(this.f12710a.u());
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF2 = this.f12710a.F();
                }
            } while (iF2 == this.f12711b);
            this.f12713d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iG2 = this.f12710a.G();
        a0(iG2);
        int iE2 = this.f12710a.e() + iG2;
        do {
            c0Var.h(this.f12710a.u());
        } while (this.f12710a.e() < iE2);
    }

    @Override // com.google.protobuf.x0
    public void J(List list, y0 y0Var, n nVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iF;
        if (WireFormat.b(this.f12711b) != 3) {
            throw InvalidProtocolBufferException.e();
        }
        int i10 = this.f12711b;
        do {
            list.add(U(y0Var, nVar));
            if (this.f12710a.f() || this.f12713d != 0) {
                return;
            } else {
                iF = this.f12710a.F();
            }
        } while (iF == i10);
        this.f12713d = iF;
    }

    @Override // com.google.protobuf.x0
    public Object K(Class cls, n nVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        return V(u0.a().c(cls), nVar);
    }

    @Override // com.google.protobuf.x0
    public void L(Object obj, y0 y0Var, n nVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(3);
        R(obj, y0Var, nVar);
    }

    @Override // com.google.protobuf.x0
    public void M(List list, y0 y0Var, n nVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iF;
        if (WireFormat.b(this.f12711b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int i10 = this.f12711b;
        do {
            list.add(V(y0Var, nVar));
            if (this.f12710a.f() || this.f12713d != 0) {
                return;
            } else {
                iF = this.f12710a.F();
            }
        } while (iF == i10);
        this.f12713d = iF;
    }

    @Override // com.google.protobuf.x0
    public Object N(Class cls, n nVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(3);
        return U(u0.a().c(cls), nVar);
    }

    @Override // com.google.protobuf.x0
    public void O(Object obj, y0 y0Var, n nVar) throws InvalidProtocolBufferException {
        Y(2);
        S(obj, y0Var, nVar);
    }

    @Override // com.google.protobuf.x0
    public void P(Map map, e0.a aVar, n nVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        int iO = this.f12710a.o(this.f12710a.G());
        Object objT = aVar.f12656b;
        Object objT2 = aVar.f12658d;
        while (true) {
            try {
                int iW = w();
                if (iW == Integer.MAX_VALUE || this.f12710a.f()) {
                    break;
                }
                if (iW == 1) {
                    objT = T(aVar.f12655a, null, null);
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
                    objT2 = T(aVar.f12657c, aVar.f12658d.getClass(), nVar);
                }
            } catch (Throwable th) {
                this.f12710a.n(iO);
                throw th;
            }
        }
        map.put(objT, objT2);
        this.f12710a.n(iO);
    }

    public void W(List list, boolean z10) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iF;
        int iF2;
        if (WireFormat.b(this.f12711b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        if (!(list instanceof a0) || z10) {
            do {
                list.add(z10 ? H() : v());
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF = this.f12710a.F();
                }
            } while (iF == this.f12711b);
            this.f12713d = iF;
            return;
        }
        a0 a0Var = (a0) list;
        do {
            a0Var.E(z());
            if (this.f12710a.f()) {
                return;
            } else {
                iF2 = this.f12710a.F();
            }
        } while (iF2 == this.f12711b);
        this.f12713d = iF2;
    }

    @Override // com.google.protobuf.x0
    public int a() {
        return this.f12711b;
    }

    @Override // com.google.protobuf.x0
    public void b(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        if (!(list instanceof u)) {
            int iB = WireFormat.b(this.f12711b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f12710a.B()));
                    if (this.f12710a.f()) {
                        return;
                    } else {
                        iF = this.f12710a.F();
                    }
                } while (iF == this.f12711b);
                this.f12713d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f12710a.e() + this.f12710a.G();
            do {
                list.add(Integer.valueOf(this.f12710a.B()));
            } while (this.f12710a.e() < iE);
            X(iE);
            return;
        }
        u uVar = (u) list;
        int iB2 = WireFormat.b(this.f12711b);
        if (iB2 == 0) {
            do {
                uVar.F(this.f12710a.B());
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF2 = this.f12710a.F();
                }
            } while (iF2 == this.f12711b);
            this.f12713d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f12710a.e() + this.f12710a.G();
        do {
            uVar.F(this.f12710a.B());
        } while (this.f12710a.e() < iE2);
        X(iE2);
    }

    @Override // com.google.protobuf.x0
    public long c() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.f12710a.H();
    }

    @Override // com.google.protobuf.x0
    public long d() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(1);
        return this.f12710a.u();
    }

    @Override // com.google.protobuf.x0
    public void e(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        if (!(list instanceof u)) {
            int iB = WireFormat.b(this.f12711b);
            if (iB == 2) {
                int iG = this.f12710a.G();
                Z(iG);
                int iE = this.f12710a.e() + iG;
                do {
                    list.add(Integer.valueOf(this.f12710a.z()));
                } while (this.f12710a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f12710a.z()));
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF = this.f12710a.F();
                }
            } while (iF == this.f12711b);
            this.f12713d = iF;
            return;
        }
        u uVar = (u) list;
        int iB2 = WireFormat.b(this.f12711b);
        if (iB2 == 2) {
            int iG2 = this.f12710a.G();
            Z(iG2);
            int iE2 = this.f12710a.e() + iG2;
            do {
                uVar.F(this.f12710a.z());
            } while (this.f12710a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            uVar.F(this.f12710a.z());
            if (this.f12710a.f()) {
                return;
            } else {
                iF2 = this.f12710a.F();
            }
        } while (iF2 == this.f12711b);
        this.f12713d = iF2;
    }

    @Override // com.google.protobuf.x0
    public void f(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        if (!(list instanceof c0)) {
            int iB = WireFormat.b(this.f12711b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f12710a.C()));
                    if (this.f12710a.f()) {
                        return;
                    } else {
                        iF = this.f12710a.F();
                    }
                } while (iF == this.f12711b);
                this.f12713d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f12710a.e() + this.f12710a.G();
            do {
                list.add(Long.valueOf(this.f12710a.C()));
            } while (this.f12710a.e() < iE);
            X(iE);
            return;
        }
        c0 c0Var = (c0) list;
        int iB2 = WireFormat.b(this.f12711b);
        if (iB2 == 0) {
            do {
                c0Var.h(this.f12710a.C());
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF2 = this.f12710a.F();
                }
            } while (iF2 == this.f12711b);
            this.f12713d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f12710a.e() + this.f12710a.G();
        do {
            c0Var.h(this.f12710a.C());
        } while (this.f12710a.e() < iE2);
        X(iE2);
    }

    @Override // com.google.protobuf.x0
    public void g(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        if (!(list instanceof u)) {
            int iB = WireFormat.b(this.f12711b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f12710a.G()));
                    if (this.f12710a.f()) {
                        return;
                    } else {
                        iF = this.f12710a.F();
                    }
                } while (iF == this.f12711b);
                this.f12713d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f12710a.e() + this.f12710a.G();
            do {
                list.add(Integer.valueOf(this.f12710a.G()));
            } while (this.f12710a.e() < iE);
            X(iE);
            return;
        }
        u uVar = (u) list;
        int iB2 = WireFormat.b(this.f12711b);
        if (iB2 == 0) {
            do {
                uVar.F(this.f12710a.G());
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF2 = this.f12710a.F();
                }
            } while (iF2 == this.f12711b);
            this.f12713d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f12710a.e() + this.f12710a.G();
        do {
            uVar.F(this.f12710a.G());
        } while (this.f12710a.e() < iE2);
        X(iE2);
    }

    @Override // com.google.protobuf.x0
    public int h() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(5);
        return this.f12710a.t();
    }

    @Override // com.google.protobuf.x0
    public boolean i() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.f12710a.p();
    }

    @Override // com.google.protobuf.x0
    public long j() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(1);
        return this.f12710a.A();
    }

    @Override // com.google.protobuf.x0
    public void k(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        if (!(list instanceof c0)) {
            int iB = WireFormat.b(this.f12711b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f12710a.H()));
                    if (this.f12710a.f()) {
                        return;
                    } else {
                        iF = this.f12710a.F();
                    }
                } while (iF == this.f12711b);
                this.f12713d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f12710a.e() + this.f12710a.G();
            do {
                list.add(Long.valueOf(this.f12710a.H()));
            } while (this.f12710a.e() < iE);
            X(iE);
            return;
        }
        c0 c0Var = (c0) list;
        int iB2 = WireFormat.b(this.f12711b);
        if (iB2 == 0) {
            do {
                c0Var.h(this.f12710a.H());
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF2 = this.f12710a.F();
                }
            } while (iF2 == this.f12711b);
            this.f12713d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f12710a.e() + this.f12710a.G();
        do {
            c0Var.h(this.f12710a.H());
        } while (this.f12710a.e() < iE2);
        X(iE2);
    }

    @Override // com.google.protobuf.x0
    public int l() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.f12710a.G();
    }

    @Override // com.google.protobuf.x0
    public void m(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        if (!(list instanceof c0)) {
            int iB = WireFormat.b(this.f12711b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f12710a.x()));
                    if (this.f12710a.f()) {
                        return;
                    } else {
                        iF = this.f12710a.F();
                    }
                } while (iF == this.f12711b);
                this.f12713d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f12710a.e() + this.f12710a.G();
            do {
                list.add(Long.valueOf(this.f12710a.x()));
            } while (this.f12710a.e() < iE);
            X(iE);
            return;
        }
        c0 c0Var = (c0) list;
        int iB2 = WireFormat.b(this.f12711b);
        if (iB2 == 0) {
            do {
                c0Var.h(this.f12710a.x());
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF2 = this.f12710a.F();
                }
            } while (iF2 == this.f12711b);
            this.f12713d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f12710a.e() + this.f12710a.G();
        do {
            c0Var.h(this.f12710a.x());
        } while (this.f12710a.e() < iE2);
        X(iE2);
    }

    @Override // com.google.protobuf.x0
    public void n(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        if (!(list instanceof c0)) {
            int iB = WireFormat.b(this.f12711b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f12710a.A()));
                    if (this.f12710a.f()) {
                        return;
                    } else {
                        iF = this.f12710a.F();
                    }
                } while (iF == this.f12711b);
                this.f12713d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iG = this.f12710a.G();
            a0(iG);
            int iE = this.f12710a.e() + iG;
            do {
                list.add(Long.valueOf(this.f12710a.A()));
            } while (this.f12710a.e() < iE);
            return;
        }
        c0 c0Var = (c0) list;
        int iB2 = WireFormat.b(this.f12711b);
        if (iB2 == 1) {
            do {
                c0Var.h(this.f12710a.A());
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF2 = this.f12710a.F();
                }
            } while (iF2 == this.f12711b);
            this.f12713d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iG2 = this.f12710a.G();
        a0(iG2);
        int iE2 = this.f12710a.e() + iG2;
        do {
            c0Var.h(this.f12710a.A());
        } while (this.f12710a.e() < iE2);
    }

    @Override // com.google.protobuf.x0
    public void o(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        if (!(list instanceof u)) {
            int iB = WireFormat.b(this.f12711b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f12710a.w()));
                    if (this.f12710a.f()) {
                        return;
                    } else {
                        iF = this.f12710a.F();
                    }
                } while (iF == this.f12711b);
                this.f12713d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f12710a.e() + this.f12710a.G();
            do {
                list.add(Integer.valueOf(this.f12710a.w()));
            } while (this.f12710a.e() < iE);
            X(iE);
            return;
        }
        u uVar = (u) list;
        int iB2 = WireFormat.b(this.f12711b);
        if (iB2 == 0) {
            do {
                uVar.F(this.f12710a.w());
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF2 = this.f12710a.F();
                }
            } while (iF2 == this.f12711b);
            this.f12713d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f12710a.e() + this.f12710a.G();
        do {
            uVar.F(this.f12710a.w());
        } while (this.f12710a.e() < iE2);
        X(iE2);
    }

    @Override // com.google.protobuf.x0
    public void p(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        if (!(list instanceof u)) {
            int iB = WireFormat.b(this.f12711b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f12710a.s()));
                    if (this.f12710a.f()) {
                        return;
                    } else {
                        iF = this.f12710a.F();
                    }
                } while (iF == this.f12711b);
                this.f12713d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f12710a.e() + this.f12710a.G();
            do {
                list.add(Integer.valueOf(this.f12710a.s()));
            } while (this.f12710a.e() < iE);
            X(iE);
            return;
        }
        u uVar = (u) list;
        int iB2 = WireFormat.b(this.f12711b);
        if (iB2 == 0) {
            do {
                uVar.F(this.f12710a.s());
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF2 = this.f12710a.F();
                }
            } while (iF2 == this.f12711b);
            this.f12713d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f12710a.e() + this.f12710a.G();
        do {
            uVar.F(this.f12710a.s());
        } while (this.f12710a.e() < iE2);
        X(iE2);
    }

    @Override // com.google.protobuf.x0
    public int q() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.f12710a.s();
    }

    @Override // com.google.protobuf.x0
    public void r(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        if (!(list instanceof u)) {
            int iB = WireFormat.b(this.f12711b);
            if (iB == 2) {
                int iG = this.f12710a.G();
                Z(iG);
                int iE = this.f12710a.e() + iG;
                do {
                    list.add(Integer.valueOf(this.f12710a.t()));
                } while (this.f12710a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f12710a.t()));
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF = this.f12710a.F();
                }
            } while (iF == this.f12711b);
            this.f12713d = iF;
            return;
        }
        u uVar = (u) list;
        int iB2 = WireFormat.b(this.f12711b);
        if (iB2 == 2) {
            int iG2 = this.f12710a.G();
            Z(iG2);
            int iE2 = this.f12710a.e() + iG2;
            do {
                uVar.F(this.f12710a.t());
            } while (this.f12710a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            uVar.F(this.f12710a.t());
            if (this.f12710a.f()) {
                return;
            } else {
                iF2 = this.f12710a.F();
            }
        } while (iF2 == this.f12711b);
        this.f12713d = iF2;
    }

    @Override // com.google.protobuf.x0
    public double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(1);
        return this.f12710a.r();
    }

    @Override // com.google.protobuf.x0
    public float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(5);
        return this.f12710a.v();
    }

    @Override // com.google.protobuf.x0
    public int s() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.f12710a.B();
    }

    @Override // com.google.protobuf.x0
    public long t() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.f12710a.C();
    }

    @Override // com.google.protobuf.x0
    public void u(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        if (!(list instanceof f)) {
            int iB = WireFormat.b(this.f12711b);
            if (iB == 0) {
                do {
                    list.add(Boolean.valueOf(this.f12710a.p()));
                    if (this.f12710a.f()) {
                        return;
                    } else {
                        iF = this.f12710a.F();
                    }
                } while (iF == this.f12711b);
                this.f12713d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f12710a.e() + this.f12710a.G();
            do {
                list.add(Boolean.valueOf(this.f12710a.p()));
            } while (this.f12710a.e() < iE);
            X(iE);
            return;
        }
        f fVar = (f) list;
        int iB2 = WireFormat.b(this.f12711b);
        if (iB2 == 0) {
            do {
                fVar.h(this.f12710a.p());
                if (this.f12710a.f()) {
                    return;
                } else {
                    iF2 = this.f12710a.F();
                }
            } while (iF2 == this.f12711b);
            this.f12713d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f12710a.e() + this.f12710a.G();
        do {
            fVar.h(this.f12710a.p());
        } while (this.f12710a.e() < iE2);
        X(iE2);
    }

    @Override // com.google.protobuf.x0
    public String v() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        return this.f12710a.D();
    }

    @Override // com.google.protobuf.x0
    public int w() {
        int i10 = this.f12713d;
        if (i10 != 0) {
            this.f12711b = i10;
            this.f12713d = 0;
        } else {
            this.f12711b = this.f12710a.F();
        }
        int i11 = this.f12711b;
        return (i11 == 0 || i11 == this.f12712c) ? Api.BaseClientBuilder.API_PRIORITY_OTHER : WireFormat.a(i11);
    }

    @Override // com.google.protobuf.x0
    public void x(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(list, false);
    }

    @Override // com.google.protobuf.x0
    public void y(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(list, true);
    }

    @Override // com.google.protobuf.x0
    public ByteString z() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        return this.f12710a.q();
    }
}

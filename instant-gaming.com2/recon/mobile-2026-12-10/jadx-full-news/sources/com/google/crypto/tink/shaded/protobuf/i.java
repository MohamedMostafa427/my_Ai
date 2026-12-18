package com.google.crypto.tink.shaded.protobuf;

import com.google.android.gms.common.api.Api;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class i implements u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f11762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11765d = 0;

    private i(h hVar) {
        h hVar2 = (h) v.b(hVar, "input");
        this.f11762a = hVar2;
        hVar2.f11743d = this;
    }

    public static i O(h hVar) {
        i iVar = hVar.f11743d;
        return iVar != null ? iVar : new i(hVar);
    }

    private void P(Object obj, v0 v0Var, n nVar) {
        int i10 = this.f11764c;
        this.f11764c = WireFormat.c(WireFormat.a(this.f11763b), 4);
        try {
            v0Var.j(obj, this, nVar);
            if (this.f11763b != this.f11764c) {
                throw InvalidProtocolBufferException.h();
            }
            this.f11764c = i10;
        } catch (Throwable th) {
            this.f11764c = i10;
            throw th;
        }
    }

    private void Q(Object obj, v0 v0Var, n nVar) throws InvalidProtocolBufferException {
        int iC = this.f11762a.C();
        h hVar = this.f11762a;
        if (hVar.f11740a >= hVar.f11741b) {
            throw InvalidProtocolBufferException.i();
        }
        int iL = hVar.l(iC);
        this.f11762a.f11740a++;
        v0Var.j(obj, this, nVar);
        this.f11762a.a(0);
        h hVar2 = this.f11762a;
        hVar2.f11740a--;
        hVar2.k(iL);
    }

    private Object R(v0 v0Var, n nVar) {
        Object objF = v0Var.f();
        P(objF, v0Var, nVar);
        v0Var.b(objF);
        return objF;
    }

    private Object S(v0 v0Var, n nVar) throws InvalidProtocolBufferException {
        Object objF = v0Var.f();
        Q(objF, v0Var, nVar);
        v0Var.b(objF);
        return objF;
    }

    private void U(int i10) throws InvalidProtocolBufferException {
        if (this.f11762a.d() != i10) {
            throw InvalidProtocolBufferException.m();
        }
    }

    private void V(int i10) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if (WireFormat.b(this.f11763b) != i10) {
            throw InvalidProtocolBufferException.e();
        }
    }

    private void W(int i10) throws InvalidProtocolBufferException {
        if ((i10 & 3) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    private void X(int i10) throws InvalidProtocolBufferException {
        if ((i10 & 7) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void A(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        if (!(list instanceof s)) {
            int iB3 = WireFormat.b(this.f11763b);
            if (iB3 == 2) {
                int iC = this.f11762a.C();
                W(iC);
                int iD = this.f11762a.d() + iC;
                do {
                    list.add(Float.valueOf(this.f11762a.s()));
                } while (this.f11762a.d() < iD);
                return;
            }
            if (iB3 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Float.valueOf(this.f11762a.s()));
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB = this.f11762a.B();
                }
            } while (iB == this.f11763b);
            this.f11765d = iB;
            return;
        }
        s sVar = (s) list;
        int iB4 = WireFormat.b(this.f11763b);
        if (iB4 == 2) {
            int iC2 = this.f11762a.C();
            W(iC2);
            int iD2 = this.f11762a.d() + iC2;
            do {
                sVar.e(this.f11762a.s());
            } while (this.f11762a.d() < iD2);
            return;
        }
        if (iB4 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            sVar.e(this.f11762a.s());
            if (this.f11762a.e()) {
                return;
            } else {
                iB2 = this.f11762a.B();
            }
        } while (iB2 == this.f11763b);
        this.f11765d = iB2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public int B() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.f11762a.t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public boolean C() {
        int i10;
        if (this.f11762a.e() || (i10 = this.f11763b) == this.f11764c) {
            return false;
        }
        return this.f11762a.E(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public int D() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(5);
        return this.f11762a.v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void E(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iB;
        if (WireFormat.b(this.f11763b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(z());
            if (this.f11762a.e()) {
                return;
            } else {
                iB = this.f11762a.B();
            }
        } while (iB == this.f11763b);
        this.f11765d = iB;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void F(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        if (!(list instanceof k)) {
            int iB3 = WireFormat.b(this.f11763b);
            if (iB3 == 1) {
                do {
                    list.add(Double.valueOf(this.f11762a.o()));
                    if (this.f11762a.e()) {
                        return;
                    } else {
                        iB = this.f11762a.B();
                    }
                } while (iB == this.f11763b);
                this.f11765d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iC = this.f11762a.C();
            X(iC);
            int iD = this.f11762a.d() + iC;
            do {
                list.add(Double.valueOf(this.f11762a.o()));
            } while (this.f11762a.d() < iD);
            return;
        }
        k kVar = (k) list;
        int iB4 = WireFormat.b(this.f11763b);
        if (iB4 == 1) {
            do {
                kVar.e(this.f11762a.o());
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB2 = this.f11762a.B();
                }
            } while (iB2 == this.f11763b);
            this.f11765d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iC2 = this.f11762a.C();
        X(iC2);
        int iD2 = this.f11762a.d() + iC2;
        do {
            kVar.e(this.f11762a.o());
        } while (this.f11762a.d() < iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public long G() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.f11762a.u();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public String H() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(2);
        return this.f11762a.A();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void I(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        if (!(list instanceof z)) {
            int iB3 = WireFormat.b(this.f11763b);
            if (iB3 == 1) {
                do {
                    list.add(Long.valueOf(this.f11762a.r()));
                    if (this.f11762a.e()) {
                        return;
                    } else {
                        iB = this.f11762a.B();
                    }
                } while (iB == this.f11763b);
                this.f11765d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iC = this.f11762a.C();
            X(iC);
            int iD = this.f11762a.d() + iC;
            do {
                list.add(Long.valueOf(this.f11762a.r()));
            } while (this.f11762a.d() < iD);
            return;
        }
        z zVar = (z) list;
        int iB4 = WireFormat.b(this.f11763b);
        if (iB4 == 1) {
            do {
                zVar.e(this.f11762a.r());
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB2 = this.f11762a.B();
                }
            } while (iB2 == this.f11763b);
            this.f11765d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iC2 = this.f11762a.C();
        X(iC2);
        int iD2 = this.f11762a.d() + iC2;
        do {
            zVar.e(this.f11762a.r());
        } while (this.f11762a.d() < iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void J(Object obj, v0 v0Var, n nVar) throws InvalidProtocolBufferException {
        V(2);
        Q(obj, v0Var, nVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void K(List list, v0 v0Var, n nVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iB;
        if (WireFormat.b(this.f11763b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int i10 = this.f11763b;
        do {
            list.add(S(v0Var, nVar));
            if (this.f11762a.e() || this.f11765d != 0) {
                return;
            } else {
                iB = this.f11762a.B();
            }
        } while (iB == i10);
        this.f11765d = iB;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void L(Object obj, v0 v0Var, n nVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(3);
        P(obj, v0Var, nVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void M(Map map, b0.a aVar, n nVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(2);
        this.f11762a.l(this.f11762a.C());
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void N(List list, v0 v0Var, n nVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iB;
        if (WireFormat.b(this.f11763b) != 3) {
            throw InvalidProtocolBufferException.e();
        }
        int i10 = this.f11763b;
        do {
            list.add(R(v0Var, nVar));
            if (this.f11762a.e() || this.f11765d != 0) {
                return;
            } else {
                iB = this.f11762a.B();
            }
        } while (iB == i10);
        this.f11765d = iB;
    }

    public void T(List list, boolean z10) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iB;
        int iB2;
        if (WireFormat.b(this.f11763b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        if (!(list instanceof x) || z10) {
            do {
                list.add(z10 ? H() : v());
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB = this.f11762a.B();
                }
            } while (iB == this.f11763b);
            this.f11765d = iB;
            return;
        }
        x xVar = (x) list;
        do {
            xVar.q0(z());
            if (this.f11762a.e()) {
                return;
            } else {
                iB2 = this.f11762a.B();
            }
        } while (iB2 == this.f11763b);
        this.f11765d = iB2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public int a() {
        return this.f11763b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void b(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        if (!(list instanceof u)) {
            int iB3 = WireFormat.b(this.f11763b);
            if (iB3 == 0) {
                do {
                    list.add(Integer.valueOf(this.f11762a.x()));
                    if (this.f11762a.e()) {
                        return;
                    } else {
                        iB = this.f11762a.B();
                    }
                } while (iB == this.f11763b);
                this.f11765d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f11762a.d() + this.f11762a.C();
            do {
                list.add(Integer.valueOf(this.f11762a.x()));
            } while (this.f11762a.d() < iD);
            U(iD);
            return;
        }
        u uVar = (u) list;
        int iB4 = WireFormat.b(this.f11763b);
        if (iB4 == 0) {
            do {
                uVar.F(this.f11762a.x());
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB2 = this.f11762a.B();
                }
            } while (iB2 == this.f11763b);
            this.f11765d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f11762a.d() + this.f11762a.C();
        do {
            uVar.F(this.f11762a.x());
        } while (this.f11762a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public long c() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.f11762a.D();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public long d() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(1);
        return this.f11762a.r();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void e(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        if (!(list instanceof u)) {
            int iB3 = WireFormat.b(this.f11763b);
            if (iB3 == 2) {
                int iC = this.f11762a.C();
                W(iC);
                int iD = this.f11762a.d() + iC;
                do {
                    list.add(Integer.valueOf(this.f11762a.v()));
                } while (this.f11762a.d() < iD);
                return;
            }
            if (iB3 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f11762a.v()));
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB = this.f11762a.B();
                }
            } while (iB == this.f11763b);
            this.f11765d = iB;
            return;
        }
        u uVar = (u) list;
        int iB4 = WireFormat.b(this.f11763b);
        if (iB4 == 2) {
            int iC2 = this.f11762a.C();
            W(iC2);
            int iD2 = this.f11762a.d() + iC2;
            do {
                uVar.F(this.f11762a.v());
            } while (this.f11762a.d() < iD2);
            return;
        }
        if (iB4 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            uVar.F(this.f11762a.v());
            if (this.f11762a.e()) {
                return;
            } else {
                iB2 = this.f11762a.B();
            }
        } while (iB2 == this.f11763b);
        this.f11765d = iB2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void f(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        if (!(list instanceof z)) {
            int iB3 = WireFormat.b(this.f11763b);
            if (iB3 == 0) {
                do {
                    list.add(Long.valueOf(this.f11762a.y()));
                    if (this.f11762a.e()) {
                        return;
                    } else {
                        iB = this.f11762a.B();
                    }
                } while (iB == this.f11763b);
                this.f11765d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f11762a.d() + this.f11762a.C();
            do {
                list.add(Long.valueOf(this.f11762a.y()));
            } while (this.f11762a.d() < iD);
            U(iD);
            return;
        }
        z zVar = (z) list;
        int iB4 = WireFormat.b(this.f11763b);
        if (iB4 == 0) {
            do {
                zVar.e(this.f11762a.y());
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB2 = this.f11762a.B();
                }
            } while (iB2 == this.f11763b);
            this.f11765d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f11762a.d() + this.f11762a.C();
        do {
            zVar.e(this.f11762a.y());
        } while (this.f11762a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void g(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        if (!(list instanceof u)) {
            int iB3 = WireFormat.b(this.f11763b);
            if (iB3 == 0) {
                do {
                    list.add(Integer.valueOf(this.f11762a.C()));
                    if (this.f11762a.e()) {
                        return;
                    } else {
                        iB = this.f11762a.B();
                    }
                } while (iB == this.f11763b);
                this.f11765d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f11762a.d() + this.f11762a.C();
            do {
                list.add(Integer.valueOf(this.f11762a.C()));
            } while (this.f11762a.d() < iD);
            U(iD);
            return;
        }
        u uVar = (u) list;
        int iB4 = WireFormat.b(this.f11763b);
        if (iB4 == 0) {
            do {
                uVar.F(this.f11762a.C());
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB2 = this.f11762a.B();
                }
            } while (iB2 == this.f11763b);
            this.f11765d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f11762a.d() + this.f11762a.C();
        do {
            uVar.F(this.f11762a.C());
        } while (this.f11762a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public int h() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(5);
        return this.f11762a.q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public boolean i() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.f11762a.m();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public long j() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(1);
        return this.f11762a.w();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void k(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        if (!(list instanceof z)) {
            int iB3 = WireFormat.b(this.f11763b);
            if (iB3 == 0) {
                do {
                    list.add(Long.valueOf(this.f11762a.D()));
                    if (this.f11762a.e()) {
                        return;
                    } else {
                        iB = this.f11762a.B();
                    }
                } while (iB == this.f11763b);
                this.f11765d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f11762a.d() + this.f11762a.C();
            do {
                list.add(Long.valueOf(this.f11762a.D()));
            } while (this.f11762a.d() < iD);
            U(iD);
            return;
        }
        z zVar = (z) list;
        int iB4 = WireFormat.b(this.f11763b);
        if (iB4 == 0) {
            do {
                zVar.e(this.f11762a.D());
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB2 = this.f11762a.B();
                }
            } while (iB2 == this.f11763b);
            this.f11765d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f11762a.d() + this.f11762a.C();
        do {
            zVar.e(this.f11762a.D());
        } while (this.f11762a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public int l() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.f11762a.C();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void m(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        if (!(list instanceof z)) {
            int iB3 = WireFormat.b(this.f11763b);
            if (iB3 == 0) {
                do {
                    list.add(Long.valueOf(this.f11762a.u()));
                    if (this.f11762a.e()) {
                        return;
                    } else {
                        iB = this.f11762a.B();
                    }
                } while (iB == this.f11763b);
                this.f11765d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f11762a.d() + this.f11762a.C();
            do {
                list.add(Long.valueOf(this.f11762a.u()));
            } while (this.f11762a.d() < iD);
            U(iD);
            return;
        }
        z zVar = (z) list;
        int iB4 = WireFormat.b(this.f11763b);
        if (iB4 == 0) {
            do {
                zVar.e(this.f11762a.u());
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB2 = this.f11762a.B();
                }
            } while (iB2 == this.f11763b);
            this.f11765d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f11762a.d() + this.f11762a.C();
        do {
            zVar.e(this.f11762a.u());
        } while (this.f11762a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void n(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        if (!(list instanceof z)) {
            int iB3 = WireFormat.b(this.f11763b);
            if (iB3 == 1) {
                do {
                    list.add(Long.valueOf(this.f11762a.w()));
                    if (this.f11762a.e()) {
                        return;
                    } else {
                        iB = this.f11762a.B();
                    }
                } while (iB == this.f11763b);
                this.f11765d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iC = this.f11762a.C();
            X(iC);
            int iD = this.f11762a.d() + iC;
            do {
                list.add(Long.valueOf(this.f11762a.w()));
            } while (this.f11762a.d() < iD);
            return;
        }
        z zVar = (z) list;
        int iB4 = WireFormat.b(this.f11763b);
        if (iB4 == 1) {
            do {
                zVar.e(this.f11762a.w());
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB2 = this.f11762a.B();
                }
            } while (iB2 == this.f11763b);
            this.f11765d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iC2 = this.f11762a.C();
        X(iC2);
        int iD2 = this.f11762a.d() + iC2;
        do {
            zVar.e(this.f11762a.w());
        } while (this.f11762a.d() < iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void o(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        if (!(list instanceof u)) {
            int iB3 = WireFormat.b(this.f11763b);
            if (iB3 == 0) {
                do {
                    list.add(Integer.valueOf(this.f11762a.t()));
                    if (this.f11762a.e()) {
                        return;
                    } else {
                        iB = this.f11762a.B();
                    }
                } while (iB == this.f11763b);
                this.f11765d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f11762a.d() + this.f11762a.C();
            do {
                list.add(Integer.valueOf(this.f11762a.t()));
            } while (this.f11762a.d() < iD);
            U(iD);
            return;
        }
        u uVar = (u) list;
        int iB4 = WireFormat.b(this.f11763b);
        if (iB4 == 0) {
            do {
                uVar.F(this.f11762a.t());
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB2 = this.f11762a.B();
                }
            } while (iB2 == this.f11763b);
            this.f11765d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f11762a.d() + this.f11762a.C();
        do {
            uVar.F(this.f11762a.t());
        } while (this.f11762a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void p(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        if (!(list instanceof u)) {
            int iB3 = WireFormat.b(this.f11763b);
            if (iB3 == 0) {
                do {
                    list.add(Integer.valueOf(this.f11762a.p()));
                    if (this.f11762a.e()) {
                        return;
                    } else {
                        iB = this.f11762a.B();
                    }
                } while (iB == this.f11763b);
                this.f11765d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f11762a.d() + this.f11762a.C();
            do {
                list.add(Integer.valueOf(this.f11762a.p()));
            } while (this.f11762a.d() < iD);
            U(iD);
            return;
        }
        u uVar = (u) list;
        int iB4 = WireFormat.b(this.f11763b);
        if (iB4 == 0) {
            do {
                uVar.F(this.f11762a.p());
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB2 = this.f11762a.B();
                }
            } while (iB2 == this.f11763b);
            this.f11765d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f11762a.d() + this.f11762a.C();
        do {
            uVar.F(this.f11762a.p());
        } while (this.f11762a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public int q() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.f11762a.p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void r(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        if (!(list instanceof u)) {
            int iB3 = WireFormat.b(this.f11763b);
            if (iB3 == 2) {
                int iC = this.f11762a.C();
                W(iC);
                int iD = this.f11762a.d() + iC;
                do {
                    list.add(Integer.valueOf(this.f11762a.q()));
                } while (this.f11762a.d() < iD);
                return;
            }
            if (iB3 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f11762a.q()));
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB = this.f11762a.B();
                }
            } while (iB == this.f11763b);
            this.f11765d = iB;
            return;
        }
        u uVar = (u) list;
        int iB4 = WireFormat.b(this.f11763b);
        if (iB4 == 2) {
            int iC2 = this.f11762a.C();
            W(iC2);
            int iD2 = this.f11762a.d() + iC2;
            do {
                uVar.F(this.f11762a.q());
            } while (this.f11762a.d() < iD2);
            return;
        }
        if (iB4 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            uVar.F(this.f11762a.q());
            if (this.f11762a.e()) {
                return;
            } else {
                iB2 = this.f11762a.B();
            }
        } while (iB2 == this.f11763b);
        this.f11765d = iB2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(1);
        return this.f11762a.o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(5);
        return this.f11762a.s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public int s() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.f11762a.x();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public long t() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.f11762a.y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void u(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        if (!(list instanceof f)) {
            int iB3 = WireFormat.b(this.f11763b);
            if (iB3 == 0) {
                do {
                    list.add(Boolean.valueOf(this.f11762a.m()));
                    if (this.f11762a.e()) {
                        return;
                    } else {
                        iB = this.f11762a.B();
                    }
                } while (iB == this.f11763b);
                this.f11765d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f11762a.d() + this.f11762a.C();
            do {
                list.add(Boolean.valueOf(this.f11762a.m()));
            } while (this.f11762a.d() < iD);
            U(iD);
            return;
        }
        f fVar = (f) list;
        int iB4 = WireFormat.b(this.f11763b);
        if (iB4 == 0) {
            do {
                fVar.e(this.f11762a.m());
                if (this.f11762a.e()) {
                    return;
                } else {
                    iB2 = this.f11762a.B();
                }
            } while (iB2 == this.f11763b);
            this.f11765d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f11762a.d() + this.f11762a.C();
        do {
            fVar.e(this.f11762a.m());
        } while (this.f11762a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public String v() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(2);
        return this.f11762a.z();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public int w() {
        int i10 = this.f11765d;
        if (i10 != 0) {
            this.f11763b = i10;
            this.f11765d = 0;
        } else {
            this.f11763b = this.f11762a.B();
        }
        int i11 = this.f11763b;
        return (i11 == 0 || i11 == this.f11764c) ? Api.BaseClientBuilder.API_PRIORITY_OTHER : WireFormat.a(i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void x(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        T(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public void y(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        T(list, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u0
    public ByteString z() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(2);
        return this.f11762a.n();
    }
}

package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class l0 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f11788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a1 f11789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f11790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f11791d;

    private l0(a1 a1Var, o oVar, h0 h0Var) {
        this.f11789b = a1Var;
        this.f11790c = oVar.e(h0Var);
        this.f11791d = oVar;
        this.f11788a = h0Var;
    }

    private int k(a1 a1Var, Object obj) {
        return a1Var.i(a1Var.g(obj));
    }

    private void l(a1 a1Var, o oVar, Object obj, u0 u0Var, n nVar) throws Throwable {
        a1 a1Var2;
        Object objF = a1Var.f(obj);
        r rVarD = oVar.d(obj);
        while (u0Var.w() != Integer.MAX_VALUE) {
            try {
                a1Var2 = a1Var;
                o oVar2 = oVar;
                u0 u0Var2 = u0Var;
                n nVar2 = nVar;
                try {
                    if (!n(u0Var2, nVar2, oVar2, rVarD, a1Var2, objF)) {
                        a1Var2.o(obj, objF);
                        return;
                    }
                    u0Var = u0Var2;
                    nVar = nVar2;
                    oVar = oVar2;
                    a1Var = a1Var2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    a1Var2.o(obj, objF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                a1Var2 = a1Var;
            }
        }
        a1Var.o(obj, objF);
    }

    static l0 m(a1 a1Var, o oVar, h0 h0Var) {
        return new l0(a1Var, oVar, h0Var);
    }

    private boolean n(u0 u0Var, n nVar, o oVar, r rVar, a1 a1Var, Object obj) throws InvalidProtocolBufferException {
        int iA = u0Var.a();
        if (iA != WireFormat.f11653a) {
            if (WireFormat.b(iA) != 2) {
                return u0Var.C();
            }
            Object objB = oVar.b(nVar, this.f11788a, WireFormat.a(iA));
            if (objB == null) {
                return a1Var.m(obj, u0Var);
            }
            oVar.h(u0Var, objB, nVar, rVar);
            return true;
        }
        Object objB2 = null;
        int iL = 0;
        ByteString byteStringZ = null;
        while (u0Var.w() != Integer.MAX_VALUE) {
            int iA2 = u0Var.a();
            if (iA2 == WireFormat.f11655c) {
                iL = u0Var.l();
                objB2 = oVar.b(nVar, this.f11788a, iL);
            } else if (iA2 == WireFormat.f11656d) {
                if (objB2 != null) {
                    oVar.h(u0Var, objB2, nVar, rVar);
                } else {
                    byteStringZ = u0Var.z();
                }
            } else if (!u0Var.C()) {
                break;
            }
        }
        if (u0Var.a() != WireFormat.f11654b) {
            throw InvalidProtocolBufferException.b();
        }
        if (byteStringZ != null) {
            if (objB2 != null) {
                oVar.i(byteStringZ, objB2, nVar, rVar);
            } else {
                a1Var.d(obj, iL, byteStringZ);
            }
        }
        return true;
    }

    private void o(a1 a1Var, Object obj, Writer writer) {
        a1Var.s(a1Var.g(obj), writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public void a(Object obj, Object obj2) {
        x0.F(this.f11789b, obj, obj2);
        if (this.f11790c) {
            x0.D(this.f11791d, obj, obj2);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public void b(Object obj) {
        this.f11789b.j(obj);
        this.f11791d.f(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public final boolean c(Object obj) {
        return this.f11791d.c(obj).e();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public boolean d(Object obj, Object obj2) {
        if (!this.f11789b.g(obj).equals(this.f11789b.g(obj2))) {
            return false;
        }
        if (this.f11790c) {
            return this.f11791d.c(obj).equals(this.f11791d.c(obj2));
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public int e(Object obj) {
        int iK = k(this.f11789b, obj);
        return this.f11790c ? iK + this.f11791d.c(obj).b() : iK;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public Object f() {
        h0 h0Var = this.f11788a;
        return h0Var instanceof GeneratedMessageLite ? ((GeneratedMessageLite) h0Var).F() : h0Var.newBuilderForType().buildPartial();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public int g(Object obj) {
        int iHashCode = this.f11789b.g(obj).hashCode();
        return this.f11790c ? (iHashCode * 53) + this.f11791d.c(obj).hashCode() : iHashCode;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public void h(Object obj, byte[] bArr, int i10, int i11, e.a aVar) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        if (generatedMessageLite.unknownFields == b1.c()) {
            generatedMessageLite.unknownFields = b1.k();
        }
        android.support.v4.media.a.a(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public void i(Object obj, Writer writer) {
        Iterator itF = this.f11791d.c(obj).f();
        if (itF.hasNext()) {
            android.support.v4.media.a.a(((Map.Entry) itF.next()).getKey());
            throw null;
        }
        o(this.f11789b, obj, writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public void j(Object obj, u0 u0Var, n nVar) throws Throwable {
        l(this.f11789b, this.f11791d, obj, u0Var, nVar);
    }
}

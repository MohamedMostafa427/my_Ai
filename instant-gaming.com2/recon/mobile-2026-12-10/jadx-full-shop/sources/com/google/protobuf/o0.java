package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class o0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f12772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e1 f12773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f12774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f12775d;

    private o0(e1 e1Var, o oVar, k0 k0Var) {
        this.f12773b = e1Var;
        this.f12774c = oVar.e(k0Var);
        this.f12775d = oVar;
        this.f12772a = k0Var;
    }

    private int k(e1 e1Var, Object obj) {
        return e1Var.i(e1Var.g(obj));
    }

    private void l(e1 e1Var, o oVar, Object obj, x0 x0Var, n nVar) throws Throwable {
        e1 e1Var2;
        Object objF = e1Var.f(obj);
        r rVarD = oVar.d(obj);
        while (x0Var.w() != Integer.MAX_VALUE) {
            try {
                e1Var2 = e1Var;
                o oVar2 = oVar;
                x0 x0Var2 = x0Var;
                n nVar2 = nVar;
                try {
                    if (!n(x0Var2, nVar2, oVar2, rVarD, e1Var2, objF)) {
                        e1Var2.o(obj, objF);
                        return;
                    }
                    x0Var = x0Var2;
                    nVar = nVar2;
                    oVar = oVar2;
                    e1Var = e1Var2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    e1Var2.o(obj, objF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                e1Var2 = e1Var;
            }
        }
        e1Var.o(obj, objF);
    }

    static o0 m(e1 e1Var, o oVar, k0 k0Var) {
        return new o0(e1Var, oVar, k0Var);
    }

    private boolean n(x0 x0Var, n nVar, o oVar, r rVar, e1 e1Var, Object obj) throws InvalidProtocolBufferException {
        int iA = x0Var.a();
        int iL = 0;
        if (iA != WireFormat.f12569a) {
            if (WireFormat.b(iA) != 2) {
                return x0Var.C();
            }
            Object objB = oVar.b(nVar, this.f12772a, WireFormat.a(iA));
            if (objB == null) {
                return e1Var.m(obj, x0Var, 0);
            }
            oVar.h(x0Var, objB, nVar, rVar);
            return true;
        }
        Object objB2 = null;
        ByteString byteStringZ = null;
        while (x0Var.w() != Integer.MAX_VALUE) {
            int iA2 = x0Var.a();
            if (iA2 == WireFormat.f12571c) {
                iL = x0Var.l();
                objB2 = oVar.b(nVar, this.f12772a, iL);
            } else if (iA2 == WireFormat.f12572d) {
                if (objB2 != null) {
                    oVar.h(x0Var, objB2, nVar, rVar);
                } else {
                    byteStringZ = x0Var.z();
                }
            } else if (!x0Var.C()) {
                break;
            }
        }
        if (x0Var.a() != WireFormat.f12570b) {
            throw InvalidProtocolBufferException.b();
        }
        if (byteStringZ != null) {
            if (objB2 != null) {
                oVar.i(byteStringZ, objB2, nVar, rVar);
            } else {
                e1Var.d(obj, iL, byteStringZ);
            }
        }
        return true;
    }

    private void o(e1 e1Var, Object obj, Writer writer) {
        e1Var.s(e1Var.g(obj), writer);
    }

    @Override // com.google.protobuf.y0
    public void a(Object obj, Object obj2) {
        a1.G(this.f12773b, obj, obj2);
        if (this.f12774c) {
            a1.E(this.f12775d, obj, obj2);
        }
    }

    @Override // com.google.protobuf.y0
    public void b(Object obj) {
        this.f12773b.j(obj);
        this.f12775d.f(obj);
    }

    @Override // com.google.protobuf.y0
    public final boolean c(Object obj) {
        return this.f12775d.c(obj).n();
    }

    @Override // com.google.protobuf.y0
    public boolean d(Object obj, Object obj2) {
        if (!this.f12773b.g(obj).equals(this.f12773b.g(obj2))) {
            return false;
        }
        if (this.f12774c) {
            return this.f12775d.c(obj).equals(this.f12775d.c(obj2));
        }
        return true;
    }

    @Override // com.google.protobuf.y0
    public int e(Object obj) {
        int iK = k(this.f12773b, obj);
        return this.f12774c ? iK + this.f12775d.c(obj).i() : iK;
    }

    @Override // com.google.protobuf.y0
    public Object f() {
        k0 k0Var = this.f12772a;
        return k0Var instanceof GeneratedMessageLite ? ((GeneratedMessageLite) k0Var).newMutableInstance() : k0Var.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.y0
    public int g(Object obj) {
        int iHashCode = this.f12773b.g(obj).hashCode();
        return this.f12774c ? (iHashCode * 53) + this.f12775d.c(obj).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.y0
    public void h(Object obj, Writer writer) {
        Iterator itR = this.f12775d.c(obj).r();
        while (itR.hasNext()) {
            Map.Entry entry = (Map.Entry) itR.next();
            r.b bVar = (r.b) entry.getKey();
            if (bVar.w0() != WireFormat.JavaType.MESSAGE || bVar.e() || bVar.p()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof x.a) {
                bVar.getNumber();
                ((x.a) entry).a();
                throw null;
            }
            writer.c(bVar.getNumber(), entry.getValue());
        }
        o(this.f12773b, obj, writer);
    }

    @Override // com.google.protobuf.y0
    public void i(Object obj, x0 x0Var, n nVar) throws Throwable {
        l(this.f12773b, this.f12775d, obj, x0Var, nVar);
    }

    @Override // com.google.protobuf.y0
    public void j(Object obj, byte[] bArr, int i10, int i11, e.a aVar) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        if (generatedMessageLite.unknownFields == f1.c()) {
            generatedMessageLite.unknownFields = f1.o();
        }
        android.support.v4.media.a.a(obj);
        throw null;
    }
}

package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class g0 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c0 f3238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v0 f3239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f3241d;

    private g0(v0 v0Var, l lVar, c0 c0Var) {
        this.f3239b = v0Var;
        this.f3240c = lVar.e(c0Var);
        this.f3241d = lVar;
        this.f3238a = c0Var;
    }

    private int j(v0 v0Var, Object obj) {
        return v0Var.i(v0Var.g(obj));
    }

    private void k(v0 v0Var, l lVar, Object obj, o0 o0Var, k kVar) throws Throwable {
        v0 v0Var2;
        Object objF = v0Var.f(obj);
        o oVarD = lVar.d(obj);
        while (o0Var.w() != Integer.MAX_VALUE) {
            try {
                v0Var2 = v0Var;
                l lVar2 = lVar;
                o0 o0Var2 = o0Var;
                k kVar2 = kVar;
                try {
                    if (!m(o0Var2, kVar2, lVar2, oVarD, v0Var2, objF)) {
                        v0Var2.o(obj, objF);
                        return;
                    }
                    o0Var = o0Var2;
                    kVar = kVar2;
                    lVar = lVar2;
                    v0Var = v0Var2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    v0Var2.o(obj, objF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                v0Var2 = v0Var;
            }
        }
        v0Var.o(obj, objF);
    }

    static g0 l(v0 v0Var, l lVar, c0 c0Var) {
        return new g0(v0Var, lVar, c0Var);
    }

    private boolean m(o0 o0Var, k kVar, l lVar, o oVar, v0 v0Var, Object obj) throws InvalidProtocolBufferException {
        int iA = o0Var.a();
        int iL = 0;
        if (iA != WireFormat.f3149a) {
            if (WireFormat.b(iA) != 2) {
                return o0Var.C();
            }
            Object objB = lVar.b(kVar, this.f3238a, WireFormat.a(iA));
            if (objB == null) {
                return v0Var.m(obj, o0Var, 0);
            }
            lVar.h(o0Var, objB, kVar, oVar);
            return true;
        }
        Object objB2 = null;
        ByteString byteStringZ = null;
        while (o0Var.w() != Integer.MAX_VALUE) {
            int iA2 = o0Var.a();
            if (iA2 == WireFormat.f3151c) {
                iL = o0Var.l();
                objB2 = lVar.b(kVar, this.f3238a, iL);
            } else if (iA2 == WireFormat.f3152d) {
                if (objB2 != null) {
                    lVar.h(o0Var, objB2, kVar, oVar);
                } else {
                    byteStringZ = o0Var.z();
                }
            } else if (!o0Var.C()) {
                break;
            }
        }
        if (o0Var.a() != WireFormat.f3150b) {
            throw InvalidProtocolBufferException.b();
        }
        if (byteStringZ != null) {
            if (objB2 != null) {
                lVar.i(byteStringZ, objB2, kVar, oVar);
            } else {
                v0Var.d(obj, iL, byteStringZ);
            }
        }
        return true;
    }

    private void n(v0 v0Var, Object obj, Writer writer) {
        v0Var.s(v0Var.g(obj), writer);
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public void a(Object obj, Object obj2) {
        r0.F(this.f3239b, obj, obj2);
        if (this.f3240c) {
            r0.D(this.f3241d, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public void b(Object obj) {
        this.f3239b.j(obj);
        this.f3241d.f(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final boolean c(Object obj) {
        return this.f3241d.c(obj).k();
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public boolean d(Object obj, Object obj2) {
        if (!this.f3239b.g(obj).equals(this.f3239b.g(obj2))) {
            return false;
        }
        if (this.f3240c) {
            return this.f3241d.c(obj).equals(this.f3241d.c(obj2));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public int e(Object obj) {
        int iJ = j(this.f3239b, obj);
        return this.f3240c ? iJ + this.f3241d.c(obj).f() : iJ;
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public Object f() {
        c0 c0Var = this.f3238a;
        return c0Var instanceof GeneratedMessageLite ? ((GeneratedMessageLite) c0Var).E() : c0Var.newBuilderForType().buildPartial();
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public int g(Object obj) {
        int iHashCode = this.f3239b.g(obj).hashCode();
        return this.f3240c ? (iHashCode * 53) + this.f3241d.c(obj).hashCode() : iHashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public void h(Object obj, o0 o0Var, k kVar) throws Throwable {
        k(this.f3239b, this.f3241d, obj, o0Var, kVar);
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public void i(Object obj, Writer writer) {
        Iterator itN = this.f3241d.c(obj).n();
        if (itN.hasNext()) {
            android.support.v4.media.a.a(((Map.Entry) itN.next()).getKey());
            throw null;
        }
        n(this.f3239b, obj, writer);
    }
}

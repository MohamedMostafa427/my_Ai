package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class a1 {
    a1() {
    }

    abstract void a(Object obj, int i10, int i11);

    abstract void b(Object obj, int i10, long j10);

    abstract void c(Object obj, int i10, Object obj2);

    abstract void d(Object obj, int i10, ByteString byteString);

    abstract void e(Object obj, int i10, long j10);

    abstract Object f(Object obj);

    abstract Object g(Object obj);

    abstract int h(Object obj);

    abstract int i(Object obj);

    abstract void j(Object obj);

    abstract Object k(Object obj, Object obj2);

    final void l(Object obj, u0 u0Var) {
        while (u0Var.w() != Integer.MAX_VALUE && m(obj, u0Var)) {
        }
    }

    final boolean m(Object obj, u0 u0Var) throws InvalidProtocolBufferException {
        int iA = u0Var.a();
        int iA2 = WireFormat.a(iA);
        int iB = WireFormat.b(iA);
        if (iB == 0) {
            e(obj, iA2, u0Var.G());
            return true;
        }
        if (iB == 1) {
            b(obj, iA2, u0Var.d());
            return true;
        }
        if (iB == 2) {
            d(obj, iA2, u0Var.z());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            a(obj, iA2, u0Var.h());
            return true;
        }
        Object objN = n();
        int iC = WireFormat.c(iA2, 4);
        l(objN, u0Var);
        if (iC != u0Var.a()) {
            throw InvalidProtocolBufferException.b();
        }
        c(obj, iA2, r(objN));
        return true;
    }

    abstract Object n();

    abstract void o(Object obj, Object obj2);

    abstract void p(Object obj, Object obj2);

    abstract boolean q(u0 u0Var);

    abstract Object r(Object obj);

    abstract void s(Object obj, Writer writer);

    abstract void t(Object obj, Writer writer);
}

package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f3302a = 100;

    v0() {
    }

    private final void l(Object obj, o0 o0Var, int i10) {
        while (o0Var.w() != Integer.MAX_VALUE && m(obj, o0Var, i10)) {
        }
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

    final boolean m(Object obj, o0 o0Var, int i10) throws InvalidProtocolBufferException {
        int iA = o0Var.a();
        int iA2 = WireFormat.a(iA);
        int iB = WireFormat.b(iA);
        if (iB == 0) {
            e(obj, iA2, o0Var.G());
            return true;
        }
        if (iB == 1) {
            b(obj, iA2, o0Var.d());
            return true;
        }
        if (iB == 2) {
            d(obj, iA2, o0Var.z());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            a(obj, iA2, o0Var.h());
            return true;
        }
        Object objN = n();
        int iC = WireFormat.c(iA2, 4);
        int i11 = i10 + 1;
        if (i11 >= f3302a) {
            throw InvalidProtocolBufferException.i();
        }
        l(objN, o0Var, i11);
        if (iC != o0Var.a()) {
            throw InvalidProtocolBufferException.b();
        }
        c(obj, iA2, r(objN));
        return true;
    }

    abstract Object n();

    abstract void o(Object obj, Object obj2);

    abstract void p(Object obj, Object obj2);

    abstract boolean q(o0 o0Var);

    abstract Object r(Object obj);

    abstract void s(Object obj, Writer writer);

    abstract void t(Object obj, Writer writer);
}

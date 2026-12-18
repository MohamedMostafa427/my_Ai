package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class x0 extends v0 {
    x0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public w0 g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(w0 w0Var) {
        return w0Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(w0 w0Var) {
        return w0Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public w0 k(w0 w0Var, w0 w0Var2) {
        if (w0.c().equals(w0Var2)) {
            return w0Var;
        }
        return w0.c().equals(w0Var) ? w0.j(w0Var, w0Var2) : w0Var.i(w0Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public w0 n() {
        return w0.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, w0 w0Var) {
        p(obj, w0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, w0 w0Var) {
        ((GeneratedMessageLite) obj).unknownFields = w0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public w0 r(w0 w0Var) {
        w0Var.h();
        return w0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(w0 w0Var, Writer writer) {
        w0Var.p(writer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(w0 w0Var, Writer writer) {
        w0Var.r(writer);
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    void j(Object obj) {
        g(obj).h();
    }

    @Override // androidx.datastore.preferences.protobuf.v0
    boolean q(o0 o0Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(w0 w0Var, int i10, int i11) {
        w0Var.n(WireFormat.c(i10, 5), Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(w0 w0Var, int i10, long j10) {
        w0Var.n(WireFormat.c(i10, 1), Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(w0 w0Var, int i10, w0 w0Var2) {
        w0Var.n(WireFormat.c(i10, 3), w0Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(w0 w0Var, int i10, ByteString byteString) {
        w0Var.n(WireFormat.c(i10, 2), byteString);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(w0 w0Var, int i10, long j10) {
        w0Var.n(WireFormat.c(i10, 0), Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.v0
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public w0 f(Object obj) {
        w0 w0VarG = g(obj);
        if (w0VarG != w0.c()) {
            return w0VarG;
        }
        w0 w0VarK = w0.k();
        p(obj, w0VarK);
        return w0VarK;
    }
}

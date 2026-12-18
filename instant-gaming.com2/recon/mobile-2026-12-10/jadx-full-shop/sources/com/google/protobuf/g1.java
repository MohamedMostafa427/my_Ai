package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
class g1 extends e1 {
    g1() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public f1 g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(f1 f1Var) {
        return f1Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(f1 f1Var) {
        return f1Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public f1 k(f1 f1Var, f1 f1Var2) {
        if (f1.c().equals(f1Var2)) {
            return f1Var;
        }
        return f1.c().equals(f1Var) ? f1.n(f1Var, f1Var2) : f1Var.k(f1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public f1 n() {
        return f1.o();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, f1 f1Var) {
        p(obj, f1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, f1 f1Var) {
        ((GeneratedMessageLite) obj).unknownFields = f1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public f1 r(f1 f1Var) {
        f1Var.h();
        return f1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(f1 f1Var, Writer writer) {
        f1Var.t(writer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(f1 f1Var, Writer writer) {
        f1Var.v(writer);
    }

    @Override // com.google.protobuf.e1
    void j(Object obj) {
        g(obj).h();
    }

    @Override // com.google.protobuf.e1
    boolean q(x0 x0Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(f1 f1Var, int i10, int i11) {
        f1Var.r(WireFormat.c(i10, 5), Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(f1 f1Var, int i10, long j10) {
        f1Var.r(WireFormat.c(i10, 1), Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(f1 f1Var, int i10, f1 f1Var2) {
        f1Var.r(WireFormat.c(i10, 3), f1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(f1 f1Var, int i10, ByteString byteString) {
        f1Var.r(WireFormat.c(i10, 2), byteString);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(f1 f1Var, int i10, long j10) {
        f1Var.r(WireFormat.c(i10, 0), Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public f1 f(Object obj) {
        f1 f1VarG = g(obj);
        if (f1VarG != f1.c()) {
            return f1VarG;
        }
        f1 f1VarO = f1.o();
        p(obj, f1VarO);
        return f1VarO;
    }
}

package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class a0 implements w0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g0 f11689b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0 f11690a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements g0 {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.g0
        public f0 a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.g0
        public boolean b(Class cls) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b implements g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g0[] f11691a;

        b(g0... g0VarArr) {
            this.f11691a = g0VarArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.g0
        public f0 a(Class cls) {
            for (g0 g0Var : this.f11691a) {
                if (g0Var.b(cls)) {
                    return g0Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.g0
        public boolean b(Class cls) {
            for (g0 g0Var : this.f11691a) {
                if (g0Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public a0() {
        this(b());
    }

    private static g0 b() {
        return new b(t.c(), c());
    }

    private static g0 c() {
        try {
            return (g0) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f11689b;
        }
    }

    private static boolean d(f0 f0Var) {
        return f0Var.c() == ProtoSyntax.PROTO2;
    }

    private static v0 e(Class cls, f0 f0Var) {
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            return d(f0Var) ? k0.T(cls, f0Var, o0.b(), y.b(), x0.L(), q.b(), e0.b()) : k0.T(cls, f0Var, o0.b(), y.b(), x0.L(), null, e0.b());
        }
        return d(f0Var) ? k0.T(cls, f0Var, o0.a(), y.a(), x0.G(), q.a(), e0.a()) : k0.T(cls, f0Var, o0.a(), y.a(), x0.H(), null, e0.a());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w0
    public v0 a(Class cls) {
        x0.I(cls);
        f0 f0VarA = this.f11690a.a(cls);
        if (f0VarA.a()) {
            return GeneratedMessageLite.class.isAssignableFrom(cls) ? l0.m(x0.L(), q.b(), f0VarA.b()) : l0.m(x0.G(), q.a(), f0VarA.b());
        }
        return e(cls, f0VarA);
    }

    private a0(g0 g0Var) {
        this.f11690a = (g0) v.b(g0Var, "messageInfoFactory");
    }
}

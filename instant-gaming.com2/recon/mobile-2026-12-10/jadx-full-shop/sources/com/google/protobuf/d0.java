package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class d0 implements z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j0 f12641b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j0 f12642a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements j0 {
        a() {
        }

        @Override // com.google.protobuf.j0
        public i0 a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.protobuf.j0
        public boolean b(Class cls) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12643a;

        static {
            int[] iArr = new int[ProtoSyntax.values().length];
            f12643a = iArr;
            try {
                iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class c implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private j0[] f12644a;

        c(j0... j0VarArr) {
            this.f12644a = j0VarArr;
        }

        @Override // com.google.protobuf.j0
        public i0 a(Class cls) {
            for (j0 j0Var : this.f12644a) {
                if (j0Var.b(cls)) {
                    return j0Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.protobuf.j0
        public boolean b(Class cls) {
            for (j0 j0Var : this.f12644a) {
                if (j0Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public d0() {
        this(c());
    }

    private static boolean b(i0 i0Var) {
        return b.f12643a[i0Var.c().ordinal()] != 1;
    }

    private static j0 c() {
        return new c(t.c(), d());
    }

    private static j0 d() {
        try {
            return (j0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f12641b;
        }
    }

    private static y0 e(Class cls, i0 i0Var) {
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            return b(i0Var) ? n0.T(cls, i0Var, r0.b(), b0.b(), a1.L(), q.b(), h0.b()) : n0.T(cls, i0Var, r0.b(), b0.b(), a1.L(), null, h0.b());
        }
        return b(i0Var) ? n0.T(cls, i0Var, r0.a(), b0.a(), a1.K(), q.a(), h0.a()) : n0.T(cls, i0Var, r0.a(), b0.a(), a1.K(), null, h0.a());
    }

    @Override // com.google.protobuf.z0
    public y0 a(Class cls) {
        a1.H(cls);
        i0 i0VarA = this.f12642a.a(cls);
        if (i0VarA.a()) {
            return GeneratedMessageLite.class.isAssignableFrom(cls) ? o0.m(a1.L(), q.b(), i0VarA.b()) : o0.m(a1.K(), q.a(), i0VarA.b());
        }
        return e(cls, i0VarA);
    }

    private d0(j0 j0Var) {
        this.f12642a = (j0) v.b(j0Var, "messageInfoFactory");
    }
}
